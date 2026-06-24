package com.pro.pap.services.conta;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.OutputStream;
import java.io.PrintWriter;
import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.poi.hssf.usermodel.HSSFWorkbook;
import org.apache.poi.poifs.filesystem.POIFSFileSystem;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jcraft.jsch.Channel;
import com.jcraft.jsch.ChannelSftp;
import com.jcraft.jsch.ChannelSftp.LsEntry;
import com.jcraft.jsch.JSch;
import com.jcraft.jsch.Session;
import com.jcraft.jsch.SftpException;
import com.pro.base.LoadProperties;
import com.pro.pap.beans.BloquePoliza;
import com.pro.pap.beans.GrupoInstrumento;
import com.pro.pap.beans.MapeoCuentaCovafNafin;
import com.pro.pap.beans.PolizaCovafNafinBean;
import com.pro.pap.beans.conta.EnteNafin;
import com.pro.pap.dao.conta.EnvioNafinDao;
import com.pro.pap.mercados.entity.BitacoraNafin;
import com.pro.pap.mercados.entity.CifraControlNafin;
import com.pro.pap.mercados.entity.MatrizDispersion;
import com.pro.pap.mercados.service.BitacoraNafinService;
import com.pro.pap.mercados.service.util.FormatUtil;
import com.pro.pap.mercados.util.ExcelUtilsNew;

@Service
public class PolizaNafinServiceImpl  implements PolizaNafinService{

	private final static Logger LOGGER = LoggerFactory.getLogger(PolizaNafinServiceImpl.class);

	@Autowired
	private BitacoraNafinService bitacoraNafinService;

	private String server;
	private String port;
	private String user;
	private String pass;
	private String cifDir;
	private String localDirPoliza;
	private String localDirProceso;
	private String fileName;
	private String fileErrorName;

	private boolean ignorarDif= false;
	private CellStyle globalstyle;

	@Autowired
	private LoadProperties loadProperties;

	public void loadProperties(Date requestDate) throws Exception {

		server = loadProperties.getProperty("nafin","sftp.nafin.server.cif.poliza");
		port = loadProperties.getProperty("nafin","sftp.nafin.port.cif.poliza");
		user = loadProperties.getProperty("nafin","sftp.nafin.user.cif.poliza");
		pass = loadProperties.getProperty("nafin","sftp.nafin.pass.cif.poliza");
		cifDir = FormatUtil.preProcessDateProperty(loadProperties.getProperty("nafin","xls.nafin.path.cif.poliza"), requestDate);
		localDirPoliza = FormatUtil.preProcessDateProperty(loadProperties.getProperty("nafin","xls.nafin.path.local.poliza"), requestDate);
		localDirProceso = FormatUtil.preProcessDateProperty(loadProperties.getProperty("nafin","xls.nafin.path.local.proceso"), requestDate);
		fileName = FormatUtil.preProcessDateProperty(loadProperties.getProperty("nafin","xls.nafin.file.name.poliza"), requestDate);
		fileErrorName = FormatUtil.preProcessDateProperty(loadProperties.getProperty("nafin","error.nafin.file.name"), requestDate);

		createDirectories(localDirPoliza, localDirProceso);

	}

	public BitacoraNafin copyCifFileToLocal() throws Exception {

		BitacoraNafin bitacoraNafin = new BitacoraNafin();

		Properties config = new Properties();
		config.put("StrictHostKeyChecking", "no");

		JSch ssh = new JSch();
		Session session = ssh.getSession(user, server, Integer.parseInt(port));
		session.setConfig(config);
		session.setPassword(pass);
		session.connect();
		Channel channel = session.openChannel("sftp");
		channel.connect();

		ChannelSftp sftpChannel = (ChannelSftp) channel;
		sftpChannel.cd(cifDir);

		bitacoraNafin = scanLastModifiedSftpFile(cifDir, fileName, sftpChannel);
		fileName = bitacoraNafin.getLastAvailable();

		BufferedInputStream bis = new BufferedInputStream(sftpChannel.get(cifDir + fileName));
		File newFile = new File(localDirPoliza + fileName);
		newFile.getParentFile().mkdirs();
		OutputStream os = new FileOutputStream(newFile);
		BufferedOutputStream bos = new BufferedOutputStream(os);
		byte[] buffer = new byte[1024];
		int readCount;
		while ((readCount = bis.read(buffer)) > 0) {
			bos.write(buffer, 0, readCount);
		}
		bis.close();
		bos.close();

		sftpChannel.exit();
		channel.disconnect();
		session.disconnect();

		LOGGER.info("Archivo " + localDirPoliza + fileName + " copiado con exito.");

		return bitacoraNafin;
	}

	public List<BloquePoliza> loadExcelBloquesPolizas() throws Exception {
		FileInputStream input;
		POIFSFileSystem fs;
		HSSFWorkbook wb;
		HSSFSheet sheet;

		List<GrupoInstrumento> grupos = EnvioNafinDao.getAllGruposInstrumentosWithoutEmisora();
		List<MapeoCuentaCovafNafin> mapeoCuentas = EnvioNafinDao.getAllMapeosCuentasCovafNafin();

		try {
			input = new FileInputStream(localDirPoliza + fileName);
			fs = new POIFSFileSystem(input);
			wb = new HSSFWorkbook(fs);
			sheet = wb.getSheetAt(0);
		} catch (Exception e) {
			LOGGER.error("", e);
			throw new Exception("Error al leer el archivo: " + fileName);
		}

		int lastNumPoliza = -1;
		int numPoliza = -1;

		List<BloquePoliza> listaBloques = new ArrayList<BloquePoliza>();

		BloquePoliza bloque = null;

		String fechaBus =ExcelUtilsNew.getStringCellValue(sheet, "A",7);
		SimpleDateFormat sdf = new SimpleDateFormat("dd/MM/yyyy");
		Date newDateBus = sdf.parse(fechaBus);		
		SimpleDateFormat sdf1 = new SimpleDateFormat("yyyy-MM-dd");		
		sdf1.format(newDateBus);
		List<MapeoCuentaCovafNafin> mapeoCuentasIgnorar = EnvioNafinDao.getCuentas_ignorar(sdf1.format(newDateBus));


		int lastRow = sheet.getLastRowNum() + 1;
		// Not zero based
		for (int r = 7; r <= lastRow; r++) {

			PolizaCovafNafinBean poliza = new PolizaCovafNafinBean();
			// Columna A - Fecha
			poliza.setFecha(ExcelUtilsNew.getStringCellValue(sheet, "A", r));
			if (poliza.getFecha() != null) {

				// Columna B - Num Poliza
				numPoliza = ExcelUtilsNew.getDoubleCellValue(sheet, "B", r).intValue();

				if (lastNumPoliza != numPoliza) {
					bloque = new BloquePoliza();
					bloque.setNumPoliza(numPoliza);
					listaBloques.add(bloque);
				}				
				// Columna D - Mayor
				poliza.setMayorCovaf(ExcelUtilsNew.getDoubleCellValue(sheet, "D", r).intValue());
				// Columna B - Num Poliza
				poliza.setNumPoliza(numPoliza);
				// Columna E - N2
				poliza.setN2(ExcelUtilsNew.getDoubleCellValue(sheet, "E", r).intValue());
				// Columna F - N3
				poliza.setN3(ExcelUtilsNew.getDoubleCellValue(sheet, "F", r).intValue());
				// Columna G - N4
				poliza.setN4(ExcelUtilsNew.getDoubleCellValue(sheet, "G", r).intValue());
				// Columna H - N5
				poliza.setN5(ExcelUtilsNew.getDoubleCellValue(sheet, "H", r).intValue());
				// Columna I - N6
				poliza.setN6(ExcelUtilsNew.getDoubleCellValue(sheet, "I", r).intValue());
				// Columna J - Desc Cuenta
				poliza.setDescCuenta(ExcelUtilsNew.getStringCellValue(sheet, "J", r));
				// Columna K - Cargo
				poliza.setCargo(ExcelUtilsNew.getDoubleCellValue(sheet, "K", r));
				// Columna L - Abono
				poliza.setAbono(ExcelUtilsNew.getDoubleCellValue(sheet, "L", r));
				// Columna M - Dif
				poliza.setDif(ExcelUtilsNew.getDoubleCellValue(sheet, "M", r));
				// Columna N - Desc Poliza
				poliza.setDescPoliza(ExcelUtilsNew.getStringCellValue(sheet, "N", r));
				// Columna O - Tipo Valor
				poliza.setTipoValor(ExcelUtilsNew.getStringCellValue(sheet, "O", r));
				// Columna P - Emisora
				poliza.setEmisora(ExcelUtilsNew.getStringCellValue(sheet, "P", r));
				// Columna Q - Serie
				poliza.setSerie(ExcelUtilsNew.getStringCellValue(sheet, "Q", r));
				// Columna S - Intermediario
				poliza.setIntermediario(ExcelUtilsNew.getStringCellValue(sheet, "S", r));


				//				poliza.setReglaCA(getReglaCA(poliza.getCargo()));

				setGrupoInstrumento(poliza, grupos);
				
				fillNafinAccount(poliza, mapeoCuentas);

			 


				if (poliza.getGrupoInstr() != null && poliza.getGrupoInstr().equals("ERROR")) {
					poliza.setError("Hay un error con el tipo valor del instrumento.");
					LOGGER.info("numPoliza" + poliza.getNumPoliza()+ "gpoInstrumneto" + poliza.getGrupoInstr() );


				}

				if (poliza.getError() == null && poliza.getMayorNafin() == 0) {
					poliza.setError("No se encontro equivalencia de cuenta.");
				}

				if (poliza.getError() == null && poliza.getMayorNafin() == 1101) {
					poliza.setAplica(true);
					poliza.setChecked(true);
				}

				lastNumPoliza = numPoliza;
				ignorarDif=false;

				if (mapeoCuentasIgnorar.size() != 0) {
					ignorarDif=true;

					boolean ignore = false;
					for (MapeoCuentaCovafNafin mapeo : mapeoCuentasIgnorar) {
						if (poliza.getMayorCovaf() == mapeo.getMayorCovaf() && poliza.getN2() == mapeo.getN2() && poliza.getN3() == mapeo.getN3() 
								&& poliza.getN4() == mapeo.getN4() 	&& poliza.getN5() == mapeo.getN5()	&& poliza.getN6() == mapeo.getN6()) {

							ignore = true;
							LOGGER.info(bloque.getNumPoliza()+"--mayor covaf cuentas no add--<"+ mapeo.getMayorCovaf());
							break;
						}

					}

					if(!ignore){
						bloque.getListPolizas().add(poliza);
					}

				} else {
					bloque.getListPolizas().add(poliza);

				} 
			}
		}
		
		  
		wb.close();
		
	  
		 
		return listaBloques;

	}

	public Map<String, Object> mapeaPolizas(List<BloquePoliza> listaBloques) throws Exception {

		List<MatrizDispersion> matrizDipersionSP = EnvioNafinDao.getMatrizDispersionSinPuente();
		List<MatrizDispersion> matrizDipersionCP = EnvioNafinDao.getMatrizDispersionConPuente();
		List<EnteNafin> entesNafin = EnvioNafinDao.getAllEntesNafin();

		List<String> errors = new ArrayList<String>();
		List<BloquePoliza> bloqErrors = new ArrayList<BloquePoliza>();
		List<PolizaCovafNafinBean> exportPolizas = new ArrayList<PolizaCovafNafinBean>();
		
	 
		BloquePoliza currentBloque = new BloquePoliza();
		PolizaCovafNafinBean poliza;
		PolizaCovafNafinBean contraPoliza;
		boolean polizaFound = false;
		boolean bloqueHasError = false;
		System.out.println("checa si ya trae concepto la poliza ----------------------->");
		listaBloques.forEach(System.out::println);

		try {

			for (BloquePoliza bloque : listaBloques) {
				System.out.println("------------------------------------------------------>>" +bloque.getNumPoliza()); 

				currentBloque = bloque;
				bloqueHasError = false;

				for (int x = 0; x < bloque.getListPolizas().size(); x++) {
					poliza = bloque.getListPolizas().get(x);
					System.out.println("Poliza Error " +poliza.toStringValida() +" ------->  "+ poliza.getError()  );
					if (poliza.getError() != null) {
						bloqueHasError = true;
						break;
					}
				}

				// Ciclo para encontrar cuenta vs contracuenta con monto iguales
				if (!bloqueHasError) {
					 System.out.println("ENTRA AL BLOQUE  Sin PUENTE montos iguales ------------------"+bloque.getNumPoliza());
					

					for (int x = 0; x < bloque.getListPolizas().size(); x++) {

						poliza = bloque.getListPolizas().get(x);

						if (poliza.getError() != null) {
							bloqueHasError = true;
							break;
						}

						if (!poliza.isChecked()) {

							polizaFound = false;

							for (int y = 0; y < bloque.getListPolizas().size(); y++) {

								contraPoliza = bloque.getListPolizas().get(y);

								if (x != y && !contraPoliza.isChecked()) {

									for (MatrizDispersion matriz : matrizDipersionSP) {
										if (poliza.getReglaCA().equals("C")  && contraPoliza.getReglaCA().equals("A") 
												&& poliza.getMayorNafin() == matriz.getMayorCargo()
												&& poliza.getS1() == matriz.getS1Cargo()
												&& poliza.getS2() == matriz.getS2Cargo()
												&& poliza.getS3() == matriz.getS3Cargo()
												&& poliza.getS4() == matriz.getS4Cargo()
												&& poliza.getS5() == matriz.getS5Cargo()
												&& contraPoliza.getMayorNafin() == matriz.getMayorAbono()
												&& contraPoliza.getS1() == matriz.getS1Abono()
												&& contraPoliza.getS2() == matriz.getS2Abono()
												&& contraPoliza.getS3() == matriz.getS3Abono()
												&& contraPoliza.getS4() == matriz.getS4Abono()
												&& contraPoliza.getS5() == matriz.getS5Abono()) {
											
											 System.out.println("--->Sin PUENTE-- Montos iguales  Cargo -Abono ");
											 
											 System.out.println("--->Poliza"+poliza.toStringValida());
											 System.out.println("--->Contrapoliza"+contraPoliza.toStringValida());											 
											 System.out.println("--->Matriz "+matriz.toStringValida());

											if (poliza.getCargo() == contraPoliza.getAbono()) {														
												 if (addExportPoliza(poliza, matriz, entesNafin, exportPolizas)) {
													poliza.setChecked(true);
													contraPoliza.setChecked(true);
													polizaFound = true;
													break;
												} else {
													poliza.setError("No hay conicidencia en el catalogo de entes. Montos iguales  Cargo -Abono");
													contraPoliza.setError("No hay conicidencia en el catalogo de entes. Montos iguales Cargo -Abono");
													break;
												}

											}

										} else if (poliza.getReglaCA().equals("A")  && contraPoliza.getReglaCA().equals("C") 
												&& poliza.getMayorNafin() == matriz.getMayorAbono()
												&& poliza.getS1() == matriz.getS1Abono()
												&& poliza.getS2() == matriz.getS2Abono()
												&& poliza.getS3() == matriz.getS3Abono()
												&& poliza.getS4() == matriz.getS4Abono()
												&& poliza.getS5() == matriz.getS5Abono()
												&& contraPoliza.getMayorNafin() == matriz.getMayorCargo()
												&& contraPoliza.getS1() == matriz.getS1Cargo()
												&& contraPoliza.getS2() == matriz.getS2Cargo()
												&& contraPoliza.getS3() == matriz.getS3Cargo()
												&& contraPoliza.getS4() == matriz.getS4Cargo()
												&& contraPoliza.getS5() == matriz.getS5Cargo()) {
											System.out.println("--->Sin PUENTE-- Montos iguales  Abono -Cargo ");
											 
											 System.out.println("--->Poliza"+poliza.toStringValida());
											 System.out.println("--->Contrapoliza"+contraPoliza.toStringValida());											 
											 System.out.println("--->Matriz "+matriz.toStringValida());
											 
											if (poliza.getAbono() == contraPoliza.getCargo()) {

												if (addExportPoliza(poliza, matriz, entesNafin, exportPolizas)) {
													poliza.setChecked(true);
													contraPoliza.setChecked(true);
													polizaFound = true;
													break;
												} else {
													poliza.setError("No hay conicidencia en el catalogo de entes. Montos iguales Abono - Cargo");
													contraPoliza.setError("No hay conicidencia en el catalogo de entes. Montos iguales Abono - Cargo");
													break;
												}
											}

										}
									}

								}
                                  //System.out.println("CONTRAPOLIZA  ----------------------------------->" +contraPoliza);
								if (polizaFound) {
									break;
								}

							}

						}

					}

				}else {
					 
					 
				
					 
					
				}
				// Ciclo para encontrar cuenta vs contracuenta con monto iguales

				// Ciclo para encontrar cuenta vs contracuenta con montos diferentes
				if (!bloqueHasError) {
					 System.out.println("ENTRA AL BLOQUE  Sin PUENTE montos diferentes ------------------"+bloque.getNumPoliza());

					for (int x = 0; x < bloque.getListPolizas().size(); x++) {

						poliza = bloque.getListPolizas().get(x);

						if (poliza.getError() != null) {
							bloqueHasError = true;
							break;
						}

						if (!poliza.isChecked()) {

							polizaFound = false;

							for (int y = 0; y < bloque.getListPolizas().size(); y++) {

								contraPoliza = bloque.getListPolizas().get(y);

								if (x != y && !contraPoliza.isChecked()) {

									for (MatrizDispersion matriz : matrizDipersionSP) {
										if (poliza.getReglaCA().equals("C")  && contraPoliza.getReglaCA().equals("A") 
												&& poliza.getMayorNafin() == matriz.getMayorCargo()
												&& poliza.getS1() == matriz.getS1Cargo()
												&& poliza.getS2() == matriz.getS2Cargo()
												&& poliza.getS3() == matriz.getS3Cargo()
												&& poliza.getS4() == matriz.getS4Cargo()
												&& poliza.getS5() == matriz.getS5Cargo()
												&& contraPoliza.getMayorNafin() == matriz.getMayorAbono()
												&& contraPoliza.getS1() == matriz.getS1Abono()
												&& contraPoliza.getS2() == matriz.getS2Abono()
												&& contraPoliza.getS3() == matriz.getS3Abono()
												&& contraPoliza.getS4() == matriz.getS4Abono()
												&& contraPoliza.getS5() == matriz.getS5Abono()) {
											
											System.out.println("--->Sin PUENTE-- Montos diferentes   Cargo -Abono ");
											
											 System.out.println("--->Poliza"+poliza.toStringValida());
											 System.out.println("--->Contrapoliza"+contraPoliza.toStringValida());											 
											 System.out.println("--->Matriz "+matriz.toStringValida());
											

											if (poliza.getCargo() < contraPoliza.getAbono()) {

												if (addExportPoliza(poliza, matriz, entesNafin, exportPolizas)) {
													poliza.setChecked(true);
													contraPoliza.setAbono(
															substract(contraPoliza.getAbono(), poliza.getCargo()));
													if (contraPoliza.getAbono() == 0) {
														contraPoliza.setChecked(true);
													}
													x = 0;
													polizaFound = true;
													break;
												} else {
													poliza.setError("No hay conicidencia en el catalogo de entes. Montos diferentes Cargo - Abono");
													contraPoliza.setError("No hay conicidencia en el catalogo de entes. Montos diferentes Cargo - Abono");
													break;
												}

											} else {

												if (addExportPoliza(contraPoliza, matriz, entesNafin, exportPolizas)) {
													contraPoliza.setChecked(true);
													poliza.setCargo(
															substract(poliza.getCargo(), contraPoliza.getAbono()));
													if (poliza.getCargo() == 0) {
														poliza.setChecked(true);
													}
													x = 0;
													polizaFound = true;
													break;
												} else {
													poliza.setError("No hay conicidencia en el catalogo de entes. Montos diferentes Cargo - Abono");
													contraPoliza.setError("No hay conicidencia en el catalogo de entes. Montos diferentes Cargo - Abono");
													break;
												}

											}

										} else if (poliza.getReglaCA().equals("A")  && contraPoliza.getReglaCA().equals("C") 
												&& poliza.getMayorNafin() == matriz.getMayorAbono()
												&& poliza.getS1() == matriz.getS1Abono()
												&& poliza.getS2() == matriz.getS2Abono()
												&& poliza.getS3() == matriz.getS3Abono()
												&& poliza.getS4() == matriz.getS4Abono()
												&& poliza.getS5() == matriz.getS5Abono()
												&& contraPoliza.getMayorNafin() == matriz.getMayorCargo()
												&& contraPoliza.getS1() == matriz.getS1Cargo()
												&& contraPoliza.getS2() == matriz.getS2Cargo()
												&& contraPoliza.getS3() == matriz.getS3Cargo()
												&& contraPoliza.getS4() == matriz.getS4Cargo()
												&& contraPoliza.getS5() == matriz.getS5Cargo()) {
											System.out.println("--->Sin PUENTE-- Montos diferentes   Abono - Cargo");
											
											System.out.println("--->Poliza"+poliza.toStringValida());
											 System.out.println("--->Contrapoliza"+contraPoliza.toStringValida());											 
											 System.out.println("--->Matriz "+matriz.toStringValida());
											

											if (poliza.getAbono() < contraPoliza.getCargo()) {
												

												if (addExportPoliza(poliza, matriz, entesNafin, exportPolizas)) {
													poliza.setChecked(true);
													contraPoliza.setCargo(
															substract(contraPoliza.getCargo(), poliza.getAbono()));
													if (contraPoliza.getCargo() == 0) {
														contraPoliza.setChecked(true);
													}
													x = 0;
													polizaFound = true;
													break;
												} else {
													poliza.setError("No hay conicidencia en el catalogo de entes. Montos diferentes Abono - Cargo");
													contraPoliza.setError("No hay conicidencia en el catalogo de entes. Montos diferentes Abono - Cargo");
													break;
												}

											} else {

												if (addExportPoliza(contraPoliza, matriz, entesNafin, exportPolizas)) {
													contraPoliza.setChecked(true);
													poliza.setAbono(
															substract(poliza.getAbono(), contraPoliza.getCargo()));
													if (poliza.getAbono() == 0) {
														poliza.setChecked(true);
													}
													x = 0;
													polizaFound = true;
													break;
												} else {
													poliza.setError("No hay conicidencia en el catalogo de entes. Montos diferentes Abono - Cargo");
													contraPoliza.setError("No hay conicidencia en el catalogo de entes. Montos diferentes Abono - Cargo");
													break;
												}

											}

										}
									}

								}

								if (polizaFound) {
									break;
								}

							}

						}

					}

				}else {
				 
				}
				// Ciclo para encontrar cuenta vs contracuenta con montos  diferentes

				// Ciclo para encontrar cuentas vs puente
				if (!bloqueHasError) {

					for (int x = 0; x < bloque.getListPolizas().size(); x++) {

						poliza = bloque.getListPolizas().get(x);

						if (poliza.getError() != null) {
							bloqueHasError = true;
							break;
						}

						if (!poliza.isChecked()) {

							polizaFound = false;

							for (MatrizDispersion matriz : matrizDipersionCP) {

								if (poliza.getReglaCA().equals("C")  && poliza.getMayorNafin() == matriz.getMayorCargo()
										&& poliza.getS1() == matriz.getS1Cargo()
										&& poliza.getS2() == matriz.getS2Cargo()
										&& poliza.getS3() == matriz.getS3Cargo()
										&& poliza.getS4() == matriz.getS4Cargo()
										&& poliza.getS5() == matriz.getS5Cargo()) {
									
									System.out.println("--->Con PUENTE  cuentas vs puente --   Cargo ");
									
									System.out.println("--->Poliza"+poliza.toStringValida());
									// System.out.println("--->Contrapoliza"+contraPoliza.toStringValida());											 
									 System.out.println("--->Matriz "+matriz.toStringValida());

									if (addExportPoliza(poliza, matriz, entesNafin, exportPolizas)) {
										poliza.setChecked(true);
										polizaFound = true;
										break;
									} else {
										poliza.setError("No hay conicidencia en el catalogo de entes. Cuenta vs Puente - Cargo");
										break;
									}

								} else if (poliza.getReglaCA().equals("A")  && poliza.getMayorNafin() == matriz.getMayorAbono()
										&& poliza.getS1() == matriz.getS1Abono()
										&& poliza.getS2() == matriz.getS2Abono()
										&& poliza.getS3() == matriz.getS3Abono()
										&& poliza.getS4() == matriz.getS4Abono()
										&& poliza.getS5() == matriz.getS5Abono()) {
									
									System.out.println("--->Con PUENTE cuentas vs puente --   Abono ");
									System.out.println("--->Poliza"+poliza.toStringValida());
								//	 System.out.println("--->Contrapoliza"+contraPoliza.toStringValida());											 
									 System.out.println("--->Matriz "+matriz.toStringValida());

									if (addExportPoliza(poliza, matriz, entesNafin, exportPolizas)) {
										poliza.setChecked(true);
										polizaFound = true;
										break;
									} else {
										poliza.setError("No hay conicidencia en el catalogo de entes. Cuenta vs Puente - Abono");
										break;
									}

								}

							}

						}

					}

				}else {
					
				
				}
				//// Ciclo para encontrar cuentas vs puente

				for (int x = 0; x < bloque.getListPolizas().size(); x++) {
					poliza = bloque.getListPolizas().get(x);
					if (!poliza.isChecked()) {
						bloqueHasError = true;
						if (poliza.getError() == null) {
							poliza.setError("La poliza quedo sin concepto.");
						}
						errors.add("No se mapearon todas las polizas de la poliza numero : " + bloque.getNumPoliza());
						break;
					}
				}

				if (bloqueHasError) {
					bloqErrors.add(currentBloque);
				}

			}

		} catch (Exception e) {
			LOGGER.error("", e);
			LOGGER.info("La poliza numero " + currentBloque.getNumPoliza()
			+ " contiene un error que no permite continuar con el proceso.");
			throw e;
		}


		Map<String, Object> respuesta = new HashMap<String, Object>();
		respuesta.put("exportPolizas", exportPolizas);
		respuesta.put("bloqErrors", bloqErrors);
		return respuesta;
	}

	private double substract(double n1, double n2) {
		BigDecimal bd1 = BigDecimal.valueOf(n1);
		BigDecimal bd2 = BigDecimal.valueOf(n2);
		return bd1.subtract(bd2).doubleValue();

	}

	private boolean addExportPoliza(PolizaCovafNafinBean poliza, MatrizDispersion matriz, List<EnteNafin> entesNafin, List<PolizaCovafNafinBean> exportPolizas) {

		MatrizDispersion mat = new MatrizDispersion();
		BeanUtils.copyProperties(matriz, mat);
		
		System.out.println("Polizas en addExportPoliza -----------------------------> "+poliza);

		if (!mapeaCatEnte(poliza, mat, entesNafin)) {
			return false;
		}

		PolizaCovafNafinBean expPoliza = new PolizaCovafNafinBean();
		BeanUtils.copyProperties(poliza, expPoliza);

		poliza.setMatrizDispersion(mat);
		expPoliza.setMatrizDispersion(mat);

		exportPolizas.add(expPoliza);
		System.out.println("Polizas en exportPolizas -----------------------------> "+exportPolizas);
		//exportPolizas.forEach(System.out::println);

		return true;
	}

	public Map<String, Object> generaArchivoNafin(List<PolizaCovafNafinBean> polizas, Date requestDate)
			throws Exception {

		Map<String, Object> map = new HashMap<String, Object>();

		SimpleDateFormat sdfyyyy = new SimpleDateFormat("yyyy");
		SimpleDateFormat sdfMM = new SimpleDateFormat("MM");
		SimpleDateFormat sdfdd = new SimpleDateFormat("dd");
		DecimalFormat currencyDf = new DecimalFormat("#.00");
		DecimalFormat fileDf = new DecimalFormat("0000");

		String yyyy = sdfyyyy.format(requestDate);
		String MM = sdfMM.format(requestDate);
		String dd = sdfdd.format(requestDate);

		Integer folio = null;
		// String reproceso = "";
		BitacoraNafin bitacoraNafin = bitacoraNafinService.getBitacoraNafin4FechaContable(requestDate);

		if (bitacoraNafin == null || bitacoraNafin.getFolioFecha() == null) {
			folio = bitacoraNafinService.getFolioFechaNuevo();

		} else {
			folio = bitacoraNafin.getFolioFecha(); 
		}

		String folioStr = fileDf.format(folio);
		String filename = "F715" + folioStr.substring(folioStr.length() - 4, folioStr.length())
		+ formatDate(requestDate, "yyyyMMdd") + ".csv";
		File file = new File(localDirProceso + filename);
		PrintWriter out = new PrintWriter(file);



		for (PolizaCovafNafinBean poliza : polizas) {
			// SIFC_SISTEMA
			out.print("0,");
			// SIFC_AREA
			out.print("0,");
			// SIFC_ANIO
			out.print(yyyy + ",");
			// SIFC_MES
			out.print(MM + ",");
			// SIFC_DIA
			out.print(dd + ",");
			// SIFC_TIPO_POLIZA
			out.print("D,");
			// SIFC_POLIZA
			out.print("9" + MM + dd + ",");
			// SIFC_MONEDA
			out.print("1,");
			// SIFC_CONCEPTO
			out.print(poliza.getMatrizDispersion().getConceptoNafin() + ",");
			// SIFC_OPERACION
			out.print(poliza.getMatrizDispersion().getOperacionNafin() + ",");
			// SIFC_ENTE_CARGO
			out.print(poliza.getMatrizDispersion().getEnteCargo() + ",");
			// SIFC_TIPO_ENTE_CARGO
			out.print(poliza.getMatrizDispersion().getTipoEnteCargo() + ",");
			// SIFC_ENTE_ABONO
			out.print(poliza.getMatrizDispersion().getEnteAbono() + ",");
			// SIFC_TIPO_ENTE_ABONO
			out.print(poliza.getMatrizDispersion().getTipoEnteAbono() + ",");
			// SIFC_SIGNO
			out.print("+,");
			// SIFC_IMPORTE_MON_EXT
			out.print(",");
			// SIFC_IMPORTE_MON_NAC
			String importe = currencyDf.format((poliza.getReglaCA().equals("C")  ? poliza.getCargo() : poliza.getAbono()));
			// out.print( (sign.equals("-") ? "-" : "") + importe + ",");
			out.print(importe + ",");
			// SIFC_TIPO_INIC_CONF
			out.print("0,");
			// SIFC_NO_INIC_CONF
			out.print("0,");
			// SIFC_TIPO_DEUDOR_ACREEDOR
			out.print("0,");
			// SIFC_NO_DEUDOR_ACREEDOR
			out.print("0,");
			// SIFC_DEPENDENCIA
			out.print("0,");
			// SIFC_MON_5000_CARGO
			out.print("0,");
			// SIFC_MON_5000_ABONO
			out.print("0,");
			// SIFC_CENTRO
			out.print("80715,");
			// SIFC_SUBCENTRO
			out.print("1,");
			// SIFC_SUC_1503
			out.print("0,");
			// SIFC_FOLIO
			out.print(folio + ",");
			// SIFC_SUC_ORIGEN
			out.print("80715,");
			// SIFC_PRODUCTO
			out.print("0,");
			// SIFC_SUBPRODUCTO
			out.print("0,");
			// SIFC_FILLER
			out.println("0");
		}

		out.flush();
		out.close();

		try {
			copyFilesServerCif(filename, requestDate);
		} catch (Exception e) {
			e.printStackTrace();
		}
		map.put("filename", filename);
		map.put("folio", folio);

		return map;

	}

	public void copyFilesServerCif(String filename, Date requestDate) {

		String dirSftp = FormatUtil.preProcessDateProperty(loadProperties.getProperty("nafin","xls.nafin.path.cif.archivos"), requestDate);
		String server = loadProperties.getProperty("nafin","sftp.nafin.server.cif.layout");
		String port = loadProperties.getProperty("nafin","sftp.nafin.port.cif.layout");
		String user = loadProperties.getProperty("nafin","sftp.nafin.user.cif.layout");
		String pass = loadProperties.getProperty("nafin","sftp.nafin.pass.cif.layout");
		try {
			Properties config = new Properties();
			config.put("StrictHostKeyChecking", "no");

			JSch ssh = new JSch();
			Session session = ssh.getSession(user, server, Integer.parseInt(port));
			session.setConfig(config);
			session.setPassword(pass);
			session.connect();
			Channel channel = session.openChannel("sftp");
			channel.connect();

			ChannelSftp sftpChannel = (ChannelSftp) channel;

			sftpChannel.cd("/");
			String[] folders = dirSftp.split("/");
			for (int x = 1; x < folders.length; x++) {
				String folder = folders[x];
				try {
					sftpChannel.cd(folder);
				} catch (SftpException e) {
					sftpChannel.mkdir(folder);
					sftpChannel.cd(folder);
				}
			}
			LOGGER.info("localDirProceso-->" + localDirProceso + filename);
			sftpChannel.put(localDirProceso + filename, filename);
			LOGGER.info("localDirProceso-->" + localDirProceso + filename);
			sftpChannel.exit();
			channel.disconnect();
			session.disconnect();
		} catch (Exception e) {
			e.printStackTrace();
		}

	}

	public String generaArchivoErrores(List<BloquePoliza> bloqErrors) throws Exception {
		File file = new File(localDirProceso + fileErrorName);
		FileOutputStream fileOut = new FileOutputStream(file);
		Workbook wb = new XSSFWorkbook();

		CellStyle yellowStyle = wb.createCellStyle();
		yellowStyle.setFillForegroundColor(IndexedColors.LIGHT_YELLOW.getIndex());
		yellowStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		Sheet sheet = wb.createSheet("mapeos_faltantes");

		int r = 0;
		int c = 0;

		Row rowHeader = sheet.createRow((short) r++);
		rowHeader.createCell(c++).setCellValue("NUM POLIZA");
		rowHeader.createCell(c++).setCellValue("MAYOR COVAF");
		rowHeader.createCell(c++).setCellValue("NIVEL 2");
		rowHeader.createCell(c++).setCellValue("NIVEL 3");
		rowHeader.createCell(c++).setCellValue("NIVEL 4");
		rowHeader.createCell(c++).setCellValue("NIVEL 5");
		rowHeader.createCell(c++).setCellValue("NIVEL 6");
		rowHeader.createCell(c++).setCellValue("DESCRIPCION CUENTA");
		rowHeader.createCell(c++).setCellValue("CARGO/ABONO");
		rowHeader.createCell(c++).setCellValue("CARGO");
		rowHeader.createCell(c++).setCellValue("ABONO");
		rowHeader.createCell(c++).setCellValue("INSTRUMENTO");
		rowHeader.createCell(c++).setCellValue("GRUPO INSTRUMENTO");

		rowHeader.createCell(c++).setCellValue("DESCRIPCION POLIZA");
		rowHeader.createCell(c++).setCellValue("CHECKED");
		rowHeader.createCell(c++).setCellValue("MAYOR NAFIN");
		rowHeader.createCell(c++).setCellValue("S1");
		rowHeader.createCell(c++).setCellValue("S2");
		rowHeader.createCell(c++).setCellValue("S3");
		rowHeader.createCell(c++).setCellValue("S4");
		rowHeader.createCell(c++).setCellValue("S5");

		rowHeader.createCell(c++).setCellValue("CONCEPTO NAFIN");
		rowHeader.createCell(c++).setCellValue("ERROR");

		for (BloquePoliza bloq : bloqErrors) {
			for (PolizaCovafNafinBean poliza : bloq.getListPolizas()) {
				addRow(poliza, bloq.isDesglosa(), sheet.createRow((short) r++), yellowStyle);
			}
			addBlankRow(sheet.createRow((short) r++), c);
		}

		for (int x = 0; x < c; x++) {
			sheet.autoSizeColumn(x);
		}

		sheet.createFreezePane(0, 1, 0, 1);

		wb.write(fileOut);
		wb.close();
		fileOut.close();
		return fileErrorName;
	}

	private void addBlankRow(Row row, int maxCol) {
		for (int x = 0; x < maxCol; x++) {
			row.createCell(x).setCellValue(" ");
		}
	}

	private void addRow(PolizaCovafNafinBean poliza, boolean desglosa, Row row, CellStyle style) {
		int col = 0;
		boolean mark = false;
		if (poliza.getError() != null && !poliza.getError().trim().isEmpty()) {
			mark = true;
		}
		addCell(poliza.getNumPoliza(), row, col++, mark, style);
		addCell(poliza.getMayorCovaf(), row, col++, mark, style);


		addCell(poliza.getN2(), row, col++, mark, style);
		addCell(poliza.getN3(), row, col++, mark, style);
		addCell(poliza.getN4(), row, col++, mark, style);
		addCell(poliza.getN5(), row, col++, mark, style);
		addCell(poliza.getN6(), row, col++, mark, style);

		addCell(poliza.getDescCuenta(), row, col++, mark, style);
		addCell(poliza.getReglaCA(), row, col++, mark, style);
		addCell(poliza.getCargo(), row, col++, mark, style);
		addCell(poliza.getAbono(), row, col++, mark, style);
		if (poliza.getTipoValor() == null || poliza.getTipoValor().trim().isEmpty()) {
			addCell("", row, col++, mark, style);
		} else {
			addCell(poliza.getTipoValor() + "_" + poliza.getEmisora() + "_" + poliza.getSerie(), row, col++, mark,
					style);
		}
		addCell(poliza.getGrupoInstr(), row, col++, mark, style);

		addCell(poliza.getDescPoliza(), row, col++, mark, style);


		addCell(poliza.isChecked() + "", row, col++, mark, style);

		addCell(poliza.getMayorNafin(), row, col++, mark, style);
		addCell(poliza.getS1(), row, col++, mark, style);
		addCell(poliza.getS2(), row, col++, mark, style);
		addCell(poliza.getS3(), row, col++, mark, style);
		addCell(poliza.getS4(), row, col++, mark, style);
		addCell(poliza.getS5(), row, col++, mark, style);

		if (poliza.getMatrizDispersion() != null) {
			addCell(poliza.getMatrizDispersion().getConceptoNafin() + "-"
					+ poliza.getMatrizDispersion().getOperacionNafin(), row, col++, mark, style);
		} else {
			addCell("", row, col++, mark, style);
		}

		addCell(poliza.getError(), row, col++, mark, style);

	}

	private void addCell(String value, Row row, int col, boolean markCell, CellStyle style) {
		Cell cell = row.createCell((short) col);
		cell.setCellValue(value);
		if (markCell) {
			cell.setCellStyle(style);
		}
	}

	private void addCell(double value, Row row, int col, boolean markCell, CellStyle style) {
		Cell cell = row.createCell((short) col);
		cell.setCellValue(value);
		if (markCell) {
			cell.setCellStyle(style);
		}
	}

	private void createDirectories(String... dirs) throws Exception {
		for (int x = 0; x < dirs.length; x++) {
			File dir = new File(dirs[x]);
			if (!dir.exists()) {
				dir.mkdirs();
			}
		}
	}

	private String formatDate(Date date, String format) throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat(format, new Locale("es", "MX"));
		return sdf.format(date).toUpperCase();
	}

	//	private int getTipoCA(Double cargo) {
	//		if (cargo.doubleValue() != 0) {
	//			return 40;
	//		} else {
	//			return 50;
	//		}
	//	}

	//	private String getReglaCA(Double cargo) {
	//		if (cargo.doubleValue() != 0) {
	//			return "C";
	//		} else {
	//			return "A";
	//		}
	//	}

	private void setGrupoInstrumento(PolizaCovafNafinBean poliza, List<GrupoInstrumento> grupos) {
		String gpo = null;
		String tipoValor = poliza.getTipoValor();

		if (tipoValor != null) {
			gpo = "ERROR";
			for (GrupoInstrumento grupo : grupos) {
				if (tipoValor.trim().equalsIgnoreCase(grupo.getTipoValor().trim())) {
					gpo = grupo.getGrupoInstr();
					break;
				}
			}
		}

		poliza.setGrupoInstr(gpo);



	}

	private void fillNafinAccount(PolizaCovafNafinBean poliza, List<MapeoCuentaCovafNafin> mapeoCuentas) {

		boolean found = false;
		
		

		for (MapeoCuentaCovafNafin mapeo : mapeoCuentas) {
			System.out.println("Poliza [" + poliza.toStringValidaMapeo() + "] Mapeo[" + mapeo.toStringValidaMapeo()+"]") ;
			
		     
			
			if (poliza.getMayorCovaf() == mapeo.getMayorCovaf() && poliza.getN2() == mapeo.getN2()
					&& poliza.getN3() == mapeo.getN3() && poliza.getN4() == mapeo.getN4()
					&& poliza.getN5() == mapeo.getN5() && poliza.getN6() == mapeo.getN6()) {
                System.out.println("Entro -------------------------->>>>");
                
                System.out.println("Entro grupo de instrumento -------------------------->>>>" +poliza.getGrupoInstr() +"---"+mapeo.getGrupoInstr());
				if (mapeo.getGrupoInstr() == null
						|| mapeo.getGrupoInstr().trim().equalsIgnoreCase(poliza.getGrupoInstr())) {
					
					found = true;
					  
				}

				if (found) {
					poliza.setMayorNafin(mapeo.getMayorNafin());
					poliza.setS1(mapeo.getS1());
					poliza.setS2(mapeo.getS2());
					poliza.setS3(mapeo.getS3());
					poliza.setS4(mapeo.getS4());
					poliza.setS5(mapeo.getS5());
					break;
				}
				 
			} 
		}
	}

	private boolean mapeaCatEnte(PolizaCovafNafinBean poliza, MatrizDispersion matriz, List<EnteNafin> entesNafin) {
		boolean flag = false;
		boolean flagCargo = false;
		boolean flagAbono = false;

		if (!String.valueOf(matriz.getEnteCargo()).equalsIgnoreCase("CAT")) { 
		    flagAbono = true; 
		}
		 
		
		if (!String.valueOf(matriz.getEnteAbono()).equalsIgnoreCase("CAT")) { 
			flagCargo = true; 
		}

		if (!flagCargo || !flagAbono) {

			String textoMatrizDispersion = matriz.getTextoNafin() == null ? "" : matriz.getTextoNafin();
			String emisora = poliza.getEmisora() == null ? "" : poliza.getEmisora();
			String serie = poliza.getSerie() == null ? "" : poliza.getSerie();
			String descripcionCuenta = poliza.getDescCuenta();

			// por emisora y serie
			if (emisora.length() !=0 || serie.length() != 0) {
				LOGGER.info("*** match de patron por emisora serie ***");
				for (EnteNafin ente : entesNafin) {
					if (!flagCargo) {
						if (matriz.getTipoEnteCargo().intValue() == ente.getClave().intValue() && matchesPattern(ente.getPatron(), emisora + " " + serie)) {
							matriz.setEnteCargo(Integer.parseInt(ente.getNumero()) + "");
							System.out.println(" 1 Entro emisara-serie");
							flagCargo = true;
						}
					}

					if (!flagAbono) {
						if (matriz.getTipoEnteAbono().intValue() == ente.getClave().intValue() && matchesPattern(ente.getPatron(), emisora + " " + serie)) {
							matriz.setEnteAbono(Integer.parseInt(ente.getNumero()) + "");
							System.out.println(" 2 Entro emisara-serie");
							flagAbono = true;
						}
					}

					if (flagCargo && flagAbono) {
						System.out.println("valida flagCargo y flagabono");
						break;
					}
				}
			} 
			// descripcionPoliza si aun no ha hecho match
			if (!flagCargo || !flagAbono) {
				LOGGER.info("match de patron por descripcionPoliza");
				for (EnteNafin ente : entesNafin) {

					if (!flagCargo) {
						if (matriz.getTipoEnteCargo() == ente.getClave().intValue() && matchesPattern(ente.getPatron(), descripcionCuenta)) {
							matriz.setEnteCargo(Integer.parseInt(ente.getNumero()) + "");
							System.out.println(" 1 Entro descripcionCuenta");
							flagCargo = true;
						}
					}

					if (!flagAbono) {
						if (matriz.getTipoEnteAbono() == ente.getClave().intValue() && matchesPattern(ente.getPatron(), descripcionCuenta)) {
							matriz.setEnteAbono(Integer.parseInt(ente.getNumero()) + "");
							System.out.println(" 2 Entro descripcionCuenta");
							flagAbono = true;
						}
					}

					if (flagCargo && flagAbono) {
						break;
					}
				}
			}

			// textoMatrizDispersion si aun no ha hecho match
			if (!flagCargo || !flagAbono) {
				LOGGER.info("match de patron por textoMatrizDispersion"); 
				for (EnteNafin ente : entesNafin) {

					if (!flagCargo) {
						if (matriz.getTipoEnteCargo() == ente.getClave().intValue() && matchesPattern(ente.getPatron(), textoMatrizDispersion)) {
							matriz.setEnteCargo(Integer.parseInt(ente.getNumero()) + "");
							System.out.println(" 1 Entro textoMatrizDispersion");
							flagCargo = true;
						}
					}

					if (!flagAbono) {
						if (matriz.getTipoEnteAbono() == ente.getClave().intValue() && matchesPattern(ente.getPatron(), textoMatrizDispersion)) {
							matriz.setEnteAbono(Integer.parseInt(ente.getNumero()) + "");
							System.out.println(" 2 Entro textoMatrizDispersion");
							flagAbono = true;
						}
					}

					if (flagCargo && flagAbono) {
						break;
					}
				}
			}
		}

		if (flagCargo && flagAbono) {
			flag = true;
		}
       
		return flag;
	}

	private boolean matchesPattern(String regex, String strs) {
		Pattern pat = Pattern.compile(regex);
		Matcher mat;
		if (strs != null) {
			mat = pat.matcher(strs);
			if (mat.find()) {
				LOGGER.info("PATRON: " + regex + " CADENA: " + strs + " INICIO:"+mat.start() + " FIN:" + mat.end());
				return true;
			}
		}
		return false;
	}

	private boolean matchesPatternEmisoSerie(String regex, String strs) {
		Pattern pat = Pattern.compile(regex);
		Matcher mat;
		boolean respuesta = false;
		if (strs != null) {
			mat = pat.matcher(strs);
			if(regex.equalsIgnoreCase(strs)){
				respuesta = true;
			}else if (mat.find()) {
				LOGGER.info("PATRON: " + regex + " CADENA: " + strs + " INICIO:"+mat.start() + " FIN:" + mat.end());
				respuesta = true;
				LOGGER.info("PATRON: " + regex + " CADENA: " + strs + " ENTRA POR EQUALS ");
			}
		}
		return respuesta;
	}

	private BitacoraNafin scanLastModifiedSftpFile(String scanDir, String srcFileName, ChannelSftp sftpChannel) {

		BitacoraNafin bitacoraNafin = new BitacoraNafin();

		String lastFileName = "";
		int lastAvailableMtime = 0;
		String wildCardFileName = srcFileName;

		if (srcFileName.contains("#")) {
			wildCardFileName = srcFileName.replaceAll("#", "*");
		}

		try {
			@SuppressWarnings("unchecked")
			Vector<LsEntry> entries = sftpChannel.ls(wildCardFileName);

			Collections.sort(entries, new Comparator<LsEntry>() {
				public int compare(LsEntry e1, LsEntry e2) {
					return Long.compare(e2.getAttrs().getMTime(), e1.getAttrs().getMTime());
				}
			});

			if (entries.isEmpty()) {
				LOGGER.error("No se encontro ningun archivo que coincida con el nombre de archivo: " + srcFileName);
			} else {
				lastFileName = entries.get(0).getFilename();
				lastAvailableMtime = entries.get(0).getAttrs().getMTime();
			}
		} catch (Exception e) {
			LOGGER.error("Hubo algun error al buscar el archivo archivo que coincida con el nombre de archivo: "
					+ srcFileName);
			LOGGER.error(e.getMessage());
		}

		bitacoraNafin.setLastAvailable(lastFileName);
		bitacoraNafin.setLastAvailableMtime(lastAvailableMtime);

		return bitacoraNafin;
	}

	public CifraControlNafin getCifrasControlNafin(List<BloquePoliza> bloqs, Date fecha) {
		CifraControlNafin cifra = new CifraControlNafin();
		int numCargos = 0;
		int numAbonos = 0;
		for (BloquePoliza bloq : bloqs) {
			for (PolizaCovafNafinBean poliza : bloq.getListPolizas()) {
				if (poliza.getReglaCA().equals("C") ) {
					numCargos++;
					cifra.add2Cargos(poliza.getCargo());
				} else {
					numAbonos++;
					cifra.add2Abonos(poliza.getAbono());
				}
			}
		}
		cifra.setNumcargos(numCargos);
		cifra.setNumabonos(numAbonos);
		cifra.setFechaContable(fecha);
		cifra.setFechaRegistro(new Date());
		return cifra;
	}

	@Override
	public String getServer() {
		return server;
	}

	@Override
	public void setServer(String server) {
		this.server = server;
	}

	@Override
	public String getPort() {
		return port;
	}

	@Override
	public void setPort(String port) {
		this.port = port;
	}

	@Override
	public String getUser() {
		return user;
	}

	@Override
	public void setUser(String user) {
		this.user = user;
	}

	@Override
	public String getPass() {
		return pass;
	}

	@Override
	public void setPass(String pass) {
		this.pass = pass;
	}

	@Override
	public String getCifDir() {
		return cifDir;
	}

	@Override
	public void setCifDir(String cifDir) {
		this.cifDir = cifDir;
	}

	@Override
	public String getLocalDirPoliza() {
		return localDirPoliza;
	}

	@Override
	public void setLocalDirPoliza(String localDirPoliza) {
		this.localDirPoliza = localDirPoliza;
	}

	@Override
	public String getLocalDirProceso() {
		return localDirProceso;
	}

	@Override
	public void setLocalDirProceso(String localDirProceso) {
		this.localDirProceso = localDirProceso;
	}

	@Override
	public String getFileName() {
		return fileName;
	}

	@Override
	public void setFileName(String fileName) {
		this.fileName = fileName;
	}

	@Override
	public String getFileErrorName() {
		return fileErrorName;
	}

	@Override
	public void setFileErrorName(String fileErrorName) {
		this.fileErrorName = fileErrorName;
	}

	@Override
	public boolean isIgnorarDif() {
		return ignorarDif;
	}

	@Override
	public void setIgnorarDif(boolean ignorarDif) {
		this.ignorarDif = ignorarDif;
	}

	@Override
	public CellStyle getGlobalstyle() {
		return globalstyle;
	}

	@Override
	public void setGlobalstyle(CellStyle globalstyle) {
		this.globalstyle = globalstyle;
	}


	private boolean buscarPatron (String patron, String... strs) {

		for (String str : strs) {
			if (str != null) {


			}
		}
		return false;
	}


}
