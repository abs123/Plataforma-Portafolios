package com.pro.pap.ctrls.conta;

import java.io.IOException;
import java.io.OutputStream;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.pap.beans.BloquePoliza;
import com.pro.pap.beans.PolizaCovafNafinBean;
import com.pro.pap.beans.conta.CifraControlDTO;
import com.pro.pap.beans.conta.SummaryDetail;
import com.pro.pap.ctrls.utils.DownloadFile;
import com.pro.pap.mercados.entity.BitacoraNafin;
import com.pro.pap.mercados.entity.CifraControlNafin;
import com.pro.pap.mercados.service.BitacoraNafinService;
import com.pro.pap.mercados.service.CifraControlNafinService;
import com.pro.pap.mercados.service.MapeoNafinSnapshotsService;
import com.pro.pap.repositories.conta.PolizaSinConceptoRepository;
import com.pro.pap.services.conta.CifraControlService;
import com.pro.pap.services.conta.PolizaNafinService;

@Controller
public class EnvioNafinCtrl {

	private final static Logger LOGGER = LoggerFactory.getLogger(EnvioNafinCtrl.class);

	@Autowired
	PolizaSinConceptoRepository polizaSinConceptoRepository;

	@Autowired
	BitacoraNafinService bitacoraNafinService;

	@Autowired
	CifraControlNafinService cifraControlNafinService;

	@Autowired
	CifraControlService cifraControlService;

	@Autowired
	MapeoNafinSnapshotsService mapeoNafinSnapshotsService;
	
	@Autowired
	PolizaNafinService polizaNafinService;


	@RequestMapping("/envionafin")
	public ModelAndView envionafin(@RequestParam("date") String fechaRaw) {
		return new ModelAndView("nafin/envionafin", "date", fechaRaw);
	}

	@RequestMapping("/cifrasnafin")
	public ModelAndView cifrasnafin(@RequestParam("date") String fechaRaw) {
		return new ModelAndView("nafin/cifrasnafin", "date", fechaRaw);
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/load/nafin/cifras", method = RequestMethod.GET)
	public @ResponseBody String loadNafinCifras(@RequestParam("date") String fechaRaw) throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		Date requestDate = sdf.parse(fechaRaw);
		Map<String, Object> map = new HashMap<>();

		CifraControlNafin cifrascontrol = cifraControlNafinService.getCifraControlNafin4FechaContable(requestDate);
		List<CifraControlDTO> cifrasControlPap = cifraControlService.getCifrasControl(requestDate, "PAP", "FVIT");
		List<SummaryDetail> cargosAbonosPap = cifraControlService.getCargosAbonos(cifrasControlPap);

		map.put("cifrascontrol", cifrascontrol);
		map.put("cifrasControlPap", cifrasControlPap);
		map.put("cargosAbonosPap", cargosAbonosPap);

		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(map);
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/load/nafin/preview", method = RequestMethod.GET)
	public @ResponseBody String loadNafinPreview(@RequestParam("date") String fechaRaw) throws Exception {

		List<String> errors = new ArrayList<String>();
		List<BloquePoliza> listaBloques = new ArrayList<BloquePoliza>();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		Date requestDate = sdf.parse(fechaRaw);
		BitacoraNafin bitacoraNafin = bitacoraNafinService.getBitacoraNafin4FechaContable(requestDate);
		Boolean allowGen = true;
		Boolean errorDif = false;

		Map<String, Object> map = new HashMap<>();

		if (errors.size() == 0) {
			try {
				polizaNafinService.loadProperties(requestDate);
			} catch (Exception e) {
				errors.add("Error al cargar archivo de configuracion nafin.properties.");
				LOGGER.info("Error al cargar archivo de configuracion nafin.properties.");
				LOGGER.error("", e);
			}
		}


		if (errors.size() == 0) {
			try {
				polizaNafinService.copyCifFileToLocal();
			} catch (Exception e) {
				errors.add("Error al copiar el archivo de poliza de covaf.");
				LOGGER.error("", e);
				LOGGER.info("Error al copiar el archivo de poliza de covaf.");
			}
		}

		if (errors.size() == 0) {
			try {
				listaBloques = polizaNafinService.loadExcelBloquesPolizas();
			} catch (Exception e) {
				errors.add("Error al procesar la informacion del archivo: " + polizaNafinService.getFileName());
				LOGGER.error("", e);
				LOGGER.error("Error al procesar la informacion del archivo: " + polizaNafinService.getFileName());
			}
		}

		// Verifica que si el numero de polizas es cero envia un error
		if (errors.size() == 0) {
			if (listaBloques == null || listaBloques.size() == 0) {
				allowGen = false;
				errors.add("El archivo no contiene polizas.");
				LOGGER.error("El archivo no contiene polizas.");
			}
		}

		if (errors.size() == 0) {
			try {
				CifraControlNafin cifrascontrol = polizaNafinService.getCifrasControlNafin(listaBloques, requestDate);
				List<CifraControlDTO> cifrasControlPap = cifraControlService.getCifrasControl(requestDate, "PAP", "FVIT");
				List<SummaryDetail> cargosAbonosPap = cifraControlService.getCargosAbonos(cifrasControlPap);
				List<SummaryDetail> diferencias = new ArrayList<SummaryDetail>();

				Double diferenciaNafin = Math
						.abs((double) Math.floor(cifrascontrol.getCargo().doubleValue() * 1000d / 1000d)
								- (double) Math.floor(cifrascontrol.getAbono().doubleValue() * 1000d / 1000d));

				if (diferenciaNafin > 0.01) {
					errorDif = true;
				} else
					diferenciaNafin = 0.00;

				if (cifrasControlPap.size() > 0) {
					SummaryDetail dato = new SummaryDetail();

					if (!cargosAbonosPap.isEmpty()) {
						double cdif = ((double) Math.floor(cargosAbonosPap.get(0).getAmount().doubleValue() * 1000d)
								/ 1000d)
								- ((double) Math.floor(cifrascontrol.getCargo().doubleValue() * 1000d) / 1000d);
						double adif = ((double) Math.floor(cargosAbonosPap.get(1).getAmount().doubleValue() * 1000d)
								/ 1000d)
								- ((double) Math.floor(cifrascontrol.getAbono().doubleValue() * 1000d) / 1000d);
						double diferenciaSAP = ((double) Math
								.floor(cargosAbonosPap.get(0).getAmount().doubleValue() * 1000d) / 1000d)
								- ((double) Math.floor(cargosAbonosPap.get(1).getAmount().doubleValue() * 1000d)
										/ 1000d);
						if (diferenciaSAP >= 0.01)
							errorDif = true;

						if (Math.abs(cdif) < 0.01)
							cdif = 0.00;
						else
							errorDif = true;
						if (Math.abs(adif) < 0.01)
							adif = 0.00;
						else
							errorDif = true;

						// dato.setAmount(Math.abs(cdif));
						dato.setAmount(cdif);
						diferencias.add(dato);
						dato = new SummaryDetail();
						// dato.setAmount(Math.abs(adif));
						dato.setAmount(adif);
						diferencias.add(dato);
					}
				}

				if(polizaNafinService.isIgnorarDif()){
				errorDif=false;
				}


				if (errorDif.booleanValue()) {
					errors.add("La diferencia en cifras no corresponde.");
					map.put("fechaBitacora", requestDate);
				} else
					map.put("fechaBitacora", null);

				map.put("cifrascontrol", cifrascontrol);
				map.put("cifrasControlPap", cifrasControlPap);
				map.put("cargosAbonosPap", cargosAbonosPap);
				map.put("diferencias", diferencias);
				map.put("errorDif", errorDif);

			} catch (Exception e) {
				errors.add("Error al procesar la informacion del archivo: " + polizaNafinService.getFileName());
				LOGGER.error("", e);
				LOGGER.info("Error al procesar la informacion del archivo: " + polizaNafinService.getFileName());
			}
		}

		if (errors.size() != 0) {
			map.put("errors", errors);
			allowGen = false;
		}

		map.put("allowGen", allowGen);
		map.put("comentarioBitacora", bitacoraNafin.getComentario());
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(map);
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/download/nafin/process/file", method = RequestMethod.GET)
	public void downloadNafinProcessFile(@RequestParam("fechaRaw") String fechaRaw,
			@RequestParam("filename") String filename, HttpServletResponse response)
			throws ServletException, IOException {

		OutputStream os = response.getOutputStream();
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			Date requestDate = sdf.parse(fechaRaw);
			polizaNafinService.loadProperties(requestDate);

			response.setContentType("application/octet-stream");
			response.setHeader("Content-Disposition", "attachment; filename=\"" + filename + "\"");
			os.write(DownloadFile.getFileToBytes(polizaNafinService.getLocalDirProceso(), filename));
			os.close();

		} catch (Exception e) {
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			os.write("Hubo un error en la operacion. Contacte al area de soporte.".getBytes());
			LOGGER.error("", e);
		}

	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/download/covaf/src/file", method = RequestMethod.GET)
	public void downloadCovafSrcFile(@RequestParam("fechaRaw") String fechaRaw,
			@RequestParam("filename") String filename, HttpServletResponse response)
			throws ServletException, IOException {
		OutputStream os = response.getOutputStream();
		try {
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			Date requestDate = sdf.parse(fechaRaw);
			polizaNafinService.loadProperties(requestDate);

			response.setContentType("application/octet-stream");
			response.setHeader("Content-Disposition", "attachment; filename=\"" + filename + "\"");
			os.write(DownloadFile.getFileToBytes(polizaNafinService.getLocalDirPoliza(), filename));
			os.close();

		} catch (Exception e) {
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			os.write("Hubo un error en la operacion. Contacte al area de soporte.".getBytes());
			LOGGER.error("", e);
		}

	}

	@SuppressWarnings("unchecked")
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "generar/archivo/nafin", method = RequestMethod.GET)
	public @ResponseBody String generarArchivoNafin(@RequestParam("fechaRaw") String fechaRaw, HttpSession session,
			HttpServletResponse response) throws IOException, ParseException {

		List<String> errors = new ArrayList<String>();
		// List<String> erroresReglas = new ArrayList<String>();
		List<BloquePoliza> listaBloques = new ArrayList<BloquePoliza>();
		List<BloquePoliza> bloqErrors = new ArrayList<BloquePoliza>();
		CifraControlNafin cifrascontrol = new CifraControlNafin();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		Date requestDate = sdf.parse(fechaRaw);

		Integer folio = null;

		BitacoraNafin bitacoraNafin = bitacoraNafinService.getBitacoraNafin4FechaContable(requestDate);
		if (bitacoraNafin == null) {
			bitacoraNafin = new BitacoraNafin(requestDate);
		}

		Map<String, Object> map = new HashMap<>();

		if (errors.size() == 0) {
			try {
				polizaNafinService.loadProperties(requestDate);
			} catch (Exception e) {
				errors.add("Error al cargar archivo de configuracion nafin.properties.");
				LOGGER.info("Error al cargar archivo de configuracion nafin.properties.");
				LOGGER.error("", e);
			}
		}

		if (errors.size() == 0) {
			try {
				BitacoraNafin bitacoraNafinFiles = polizaNafinService.copyCifFileToLocal();
				bitacoraNafin.setLastAvailable(bitacoraNafinFiles.getLastAvailable());
				bitacoraNafin.setLastAvailableMtime(bitacoraNafinFiles.getLastAvailableMtime());
				String filePolizaName = bitacoraNafinFiles.getLastAvailable();
				map.put("filePolizaName", filePolizaName);
			} catch (Exception e) {
				errors.add("Error al copiar el archivo de poliza de covaf.");
				LOGGER.error("", e);
				LOGGER.error("Error al copiar el archivo de poliza de covaf.");
			}
		}

		if (errors.size() == 0) {
			try {
				listaBloques = polizaNafinService.loadExcelBloquesPolizas();
				 
			} catch (Exception e) {
				errors.add("Error al procesar la informacion del archivo: " + polizaNafinService.getFileName());
				LOGGER.error("", e);
				LOGGER.error("Error al procesar la informacion del archivo: " + polizaNafinService.getFileName());
			}
		}

		if (errors.size() == 0) {
			try {
				
				cifrascontrol = polizaNafinService.getCifrasControlNafin(listaBloques, requestDate);
				cifraControlNafinService.delete4FechaContable(requestDate);
				cifraControlNafinService.save(cifrascontrol);

			} catch (Exception e) {
				errors.add("Error al procesar las cifras control del archivo: " + polizaNafinService.getFileName());
				LOGGER.error("", e);
				LOGGER.error("Error al procesar las cifras control del archivo: " + polizaNafinService.getFileName());
			}
		}
		List<PolizaCovafNafinBean> exportPolizas = null;
		if (errors.size() == 0) {
			try {
				Map<String, Object> respuesta = polizaNafinService.mapeaPolizas(listaBloques);
				
				bloqErrors = (List<BloquePoliza>) respuesta.get("bloqErrors");
				exportPolizas = (List<PolizaCovafNafinBean>) respuesta.get("exportPolizas");
				
				exportPolizas.forEach(System.out::println);
				
				if (bloqErrors.size() > 0) {
					polizaNafinService.generaArchivoErrores(bloqErrors);
					map.put("fileErrorName", polizaNafinService.getFileErrorName());
					LOGGER.info(
							"No se encontraron mapeos para todas las polizas, el archivo generado solo es parcial.");
				} else {
					LOGGER.info("Se mapearon todas las polizas correctamente.");
				}

			} catch (Exception e) {
				errors.add("Error al mapear las polizas.");
				LOGGER.info("Error al mapear las polizas.", e);
			}
		}

		if (errors.size() == 0) {
			try {
				Map<String, Object> mapGenFile = polizaNafinService.generaArchivoNafin(exportPolizas, requestDate);
				polizaNafinService.setFileName( (String) mapGenFile.get("filename") );
				folio = (Integer) mapGenFile.get("folio");

				map.put("fileName", polizaNafinService.getFileName());
				LOGGER.info("Se genero el archivo contable correctamente.");

			} catch (Exception e) {
				LOGGER.error("", e);
				errors.add("Error al generar el archivo contable.");
				LOGGER.error("Error al generar el archivo contable.");
			}
		}

		if (errors.size() == 0 && bloqErrors.size() == 0) {
			try {
				String username = (String) session.getAttribute("AttrUserName");
				bitacoraNafin.setDateProcessed(new Date());
				bitacoraNafin.setFileMTime(bitacoraNafin.getLastAvailableMtime());
				bitacoraNafin.setFileProcessed(bitacoraNafin.getLastAvailable());
				bitacoraNafin.setProcessed(true);
				bitacoraNafin.setStatus(BitacoraNafin.GENERATED);
				bitacoraNafin.setUsername(username);
				bitacoraNafin.setFolioFecha(folio);
				bitacoraNafinService.saveBitacoraNafin(bitacoraNafin);
				LOGGER.info("Se guardo la bitacora del archivo contable correctamente.");
			} catch (Exception e) {
				LOGGER.error("", e);
				errors.add("Error al guardar la bitacora del archivo contable.");
				LOGGER.error("Error al guardar la bitacora del archivo contable.");
			}
		}

		if (bloqErrors.size() > 0) {
			errors.add("No se encontraron mapeos para todas las polizas, el archivo generado solo es parcial.");
		}

		if (errors.size() != 0) {
			map.put("errors", errors);
		}

		map.put("cifrascontrol", cifrascontrol);

		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(map);

	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "guardar/comentario/nafinDiferencias", method = RequestMethod.GET, produces = "text/html; charset=iso-8859-1")
	public @ResponseBody String guardarComentarioNafin(@RequestParam("fechaRaw") String fechaRaw,
			@RequestParam("coment") String comentario, HttpSession session, HttpServletResponse response)
			throws IOException, ParseException {
 
		List<String> errors = new ArrayList<String>();
		Boolean errorDif = true;

		Map<String, Object> map = new HashMap<>();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		Date requestDate = sdf.parse(fechaRaw);

		BitacoraNafin bitacoraNafin = bitacoraNafinService.getBitacoraNafin4FechaContable(requestDate);
		if (bitacoraNafin == null) {
			bitacoraNafin = new BitacoraNafin(requestDate);
		}
		if (comentario != null && !comentario.equals("")) {
			bitacoraNafin.setComentario(comentario);
			try {
				bitacoraNafinService.updateBitacoraNafin(bitacoraNafin);
				errorDif = false;
			} catch (Exception e) {
				errors.add("Problemas con la base de datos al guardar el comentario");
			}
		} else {
			errors.add("No se pudo agregar el comentario a la base de datos.");
		}

		map.put("errors", errors);
		map.put("errorDif", errorDif);

		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(map);

	}


}
