/**
 * 
 */
package com.pro.pap.mercados.service.impl;

import java.io.InputStream;
import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.Normalizer;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.DateUtil;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.stereotype.Service;

import com.pro.base.LoadProperties;
import com.pro.pap.mercados.dao.CorporativosEmisionDAO;
import com.pro.pap.mercados.dao.CorporativosEmisorDAO;
import com.pro.pap.mercados.entity.CorporativosEmision;
import com.pro.pap.mercados.entity.CorporativosEmisor;
import com.pro.pap.mercados.service.AnalisisCorporativosService;
import com.pro.pap.mercados.util.ExcelUtils;
import com.pro.pap.mercados.vo.CorporativosEmisionVO;
import com.pro.pap.mercados.vo.CorporativosEmisorVO;


@Service
public class AnalisisCorporativosServiceImpl implements AnalisisCorporativosService {
	
	private final Logger LOGGER = LoggerFactory.getLogger(AnalisisCorporativosServiceImpl.class);
	
	@Autowired
	ApplicationContext context;
	
	@Autowired
	CorporativosEmisionDAO corporativosEmisionDAO;
	
	@Autowired
	CorporativosEmisorDAO corporativosEmisorDAO;
	
	@Autowired
	LoadProperties loadProperties;
	
	@SuppressWarnings("null")
	@Override
	public Map<String, Sheet> obtenerHojasCorporativos(InputStream archivoExcel){
		Workbook libroExcel = null;
		Map<String, Sheet> corporativosHojas = null;
		Sheet hoja = null;
		String nombreHojaEmisor = loadProperties.getProperty("corporativos", "corporativos.emisor.hoja");
		String nombreHojaEmision = loadProperties.getProperty("corporativos", "corporativos.emision.hoja"); 
		
		try {
			libroExcel = WorkbookFactory.create(archivoExcel);
		
			if(libroExcel != null){
				corporativosHojas = new HashMap<>();
				int encontrados = 0;
				for(int i = 0; i< libroExcel.getNumberOfSheets(); i++){
					if(libroExcel.getSheetName(i).equals(nombreHojaEmisor) || libroExcel.getSheetName(i).equals(nombreHojaEmision)) {
						encontrados ++;
						if(libroExcel.getSheetName(i).equals(nombreHojaEmisor))
							corporativosHojas.put("corporativosEmisor", libroExcel.getSheetAt(i));
						if(libroExcel.getSheetName(i).equals(nombreHojaEmision))
							corporativosHojas.put("corporativosEmision", libroExcel.getSheetAt(i));
						if(encontrados == 2)
							break;
					}
				}			
			}			
		} catch (Exception e) {
			LOGGER.error("Error al intentar leeer el archivo de excel", e);
			return null;
		}	
		return corporativosHojas;		
	}
	
	@Override
	public List<CorporativosEmisionVO> obtenerDatosEmision(Sheet hoja){
		List<CorporativosEmisionVO> coprEmision = null;

		Integer incColumna = ExcelUtils.getNumberToColumnName(loadProperties.getProperty("corporativos", "corporativos.emision.columna.inicio"));
		List<String[]> datos = this.leeinformacionHoja(hoja, incColumna, Integer.parseInt(loadProperties.getProperty("corporativos", "corporativos.emision.renglon.inicio")));
		CorporativosEmisionVO emisionCorporativo = null;
		if(!datos.isEmpty()){
			coprEmision = new ArrayList <CorporativosEmisionVO>();
			for(String[] elemento: datos){
				if(elemento.length >= 23){
					emisionCorporativo = new CorporativosEmisionVO();
					
					emisionCorporativo.setInstrumento(elemento[0].trim());
					emisionCorporativo.setFitchCalifMan(validarCadena(elemento[1]));
					emisionCorporativo.setFitchCalifFitchBmg(validarCadena(elemento[2]));
					emisionCorporativo.setFitchPerManual(elemento[3] != null ? validarCadena(elemento[3]): null);
					emisionCorporativo.setFitchPerBloomberg(validarCadena(elemento[4]));
					emisionCorporativo.setHr(validarCadena(elemento[6]));
					emisionCorporativo.setHrPerManual(elemento[7] != null ? validarCadena(elemento[7]): null);					
					emisionCorporativo.setMoodysCalifMan(validarCadena(elemento[9]));
					emisionCorporativo.setMoodysCalifBmg(validarCadena(elemento[10]));					
					emisionCorporativo.setMoodysPerManual(elemento[11] != null ? validarCadena(elemento[11]) : null);
					emisionCorporativo.setMoodysPerBloomberg(validarCadena(elemento[12]));					
					emisionCorporativo.setSyPCalifMan(validarCadena(elemento[14]));
					emisionCorporativo.setSyPCalifBmg(validarCadena(elemento[15]));
					emisionCorporativo.setSyPPerManual(elemento[16] != null ? validarCadena(elemento[16]): null);
					emisionCorporativo.setSyPPrBloomberg(validarCadena(elemento[17]));					
					emisionCorporativo.setVerum(elemento[19] != null ? validarCadena(elemento[19]): null);
					emisionCorporativo.setVerumPerManual(elemento[20] != null ? validarCadena(elemento[20]): null);						
									
					emisionCorporativo.setNumeroFideicomiso(elemento[23] != null ? validarCadena(elemento[23]): null);
					emisionCorporativo.setFiduciario(elemento[24] != null ? validarCadena(elemento[24]): null);	
					emisionCorporativo.setTipoGarantia(elemento[26] != null ? validarCadena(elemento[26]): null);					
					emisionCorporativo.setColateral(elemento[27] != null ? validarCadena(elemento[27]): null);
					emisionCorporativo.setProspecto(elemento[29] != null ? validarCadena(elemento[29]): null);
					emisionCorporativo.setAvisoColocacion(elemento[30] != null ? validarCadena(elemento[30]): null);
							
					coprEmision.add(emisionCorporativo);
				} 
			}	
		}
		if(coprEmision != null){
			corporativosEmisionDAO.guardar(obtenerEntidadesCorpEmision(coprEmision));
		}
		
		return coprEmision;
	}
	
	@Override
	public List<CorporativosEmisorVO> obtenerRegistrosEmisor(){
		return this.obtenerObjetosCorpEmisor(corporativosEmisorDAO.obtenerTodosRegistros());
	}
	
	public List<CorporativosEmisorVO> obtenerRegistrosEmisor(String columna, List<Map<String,Object>> filtros){
		//agregar funcion 
		return this.obtenerObjetosCorpEmisor(corporativosEmisorDAO.obtenerCorporativosPorFiltro(columna, filtros));
	}
	
	@Override
	public List<CorporativosEmisionVO> obtenerRegistrosEmision(){
		return this.obtenerObjetosCorpEmision(corporativosEmisionDAO.obtenerTodosRegistros());
	}
	
	@Override
	public List<CorporativosEmisorVO> obtenerDatosEmisor(Sheet hoja){
		List<CorporativosEmisorVO> corpEmisor = null;
		Integer incColumna = ExcelUtils.getNumberToColumnName(loadProperties.getProperty("corporativos", "corporativos.emisor.columna.inicio"));
		List<String[]> datos = this.leeinformacionHoja(hoja, incColumna, Integer.parseInt(loadProperties.getProperty("corporativos", "corporativos.emisor.renglon.inicio")));
		CorporativosEmisorVO emisorCorporativo = null;
		if(!datos.isEmpty()){
			corpEmisor = new ArrayList <CorporativosEmisorVO>();
			for(String[] elemento: datos){
				if(elemento.length >= 13){
					emisorCorporativo = new CorporativosEmisorVO();
					if(elemento[0] == null)
						break;
					else{
						if(!elemento[0].trim().equals("") && !elemento[0].trim().equals("Banca de desarrollo") && !elemento[0].trim().equals("CKDS cartera FANVIT") && !elemento[0].trim().equals("FIBRAS cartera FANVIT")) {
							emisorCorporativo.setEmisora(elemento[0].trim());
							emisorCorporativo.setFanvit(elemento[1].trim());
							emisorCorporativo.setSectorConsar(elemento[2].trim());
							emisorCorporativo.setSector(elemento[3].trim());
							
							emisorCorporativo.setElaboracionBDStr(obtenerString(elemento[4]));
							emisorCorporativo.setRazonesFinancierasStr(obtenerString(elemento[5]));
							emisorCorporativo.setzScoreStr(obtenerString(elemento[6]));
							emisorCorporativo.setmScoreStr(obtenerString(elemento[7]));
							emisorCorporativo.setElaboracionDocStr(obtenerString(elemento[8]));

							emisorCorporativo.setUltimaActualizacion(obtenerString(elemento[9]));
							emisorCorporativo.setPosicionCartera(validarCadena(elemento[11]) != null ? Double.parseDouble((elemento[11].trim())): new Double(0));
							emisorCorporativo.setPorcentaje(validarCadena(elemento[12]) != null ? Double.parseDouble((elemento[12].trim())): new Double(0));
							emisorCorporativo.setRecomendacionRiesgo(elemento[14] != null ? validarCadena(elemento[14]): null);
							
							emisorCorporativo.setRazonesRentabilidad(elemento[15] != null ? validarCadena(elemento[15]): null);
							emisorCorporativo.setDesMScore(elemento[17] != null ? validarCadena(elemento[17]): null);
							emisorCorporativo.setDscr(elemento[19] != null ? validarCadena(elemento[19]): null);
							emisorCorporativo.setDscrZScore(elemento[21] != null ? validarCadena(elemento[21]): null);
							emisorCorporativo.setGobiernoCorp(elemento[23] != null ? validarCadena(elemento[23]): null);
							emisorCorporativo.setPremiovsFundamental(elemento[25] != null ? validarCadena(elemento[25]): null);
							emisorCorporativo.setGarantia(elemento[27] != null ? validarCadena(elemento[27]): null);
							emisorCorporativo.setFanvitSector(elemento[29] != null ? validarCadena(elemento[29]): null);
							emisorCorporativo.setFanvitSharpeRatio(elemento[31] != null ? validarCadena(elemento[31]): null);
							
							emisorCorporativo.setRuta(elemento[33] != null ? elemento[33].trim(): null);
							emisorCorporativo.setInversionistaNombre(elemento[34] != null ? validarCadena(elemento[34]): null);
							emisorCorporativo.setInversionistaNumero(elemento[36] != null ? validarCadena(elemento[36]): null);
							emisorCorporativo.setInversionistaCorreo(elemento[38] != null ? validarCadena(elemento[38]): null);
													
							corpEmisor.add(emisorCorporativo);
						}	
					}
					
				}				
			}
		}	
		if(corpEmisor != null){
			corporativosEmisorDAO.guardar(obtenerEntidadesCorpEmisor(corpEmisor));
		}
		return corpEmisor;
	}
	
	private List<CorporativosEmisor> obtenerEntidadesCorpEmisor(List<CorporativosEmisorVO> datos){
		List<CorporativosEmisor> corporativosEmisor = null;
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		
		if(datos != null){
			CorporativosEmisor corpAux = null;
			corporativosEmisor = new ArrayList<CorporativosEmisor>();
			for(CorporativosEmisorVO corpEmisor: datos){
				corpAux = new CorporativosEmisor();
				corpAux.setEmisora(corpEmisor.getEmisora());				
				corpAux.setFanvit(corpEmisor.getFanvit());
				corpAux.setSectorConsar(corpEmisor.getSectorConsar());				
				corpAux.setSector(corpEmisor.getSector());
				corpAux.setElaboracionBD(obtenerBooleano(corpEmisor.getElaboracionBDStr()));				
				corpAux.setRazonesFinancieras(obtenerBooleano(corpEmisor.getRazonesFinancierasStr()));
				corpAux.setzScore(obtenerBooleano(corpEmisor.getzScoreStr()));				
				corpAux.setmScore(obtenerBooleano(corpEmisor.getmScoreStr()));
				corpAux.setUltimaActualizacion(corpEmisor.getUltimaActualizacion());
				corpAux.setElaboracionDoc(obtenerBooleano(corpEmisor.getElaboracionDocStr()));
				corpAux.setPosicionCartera(corpEmisor.getPosicionCartera());
				corpAux.setPorcentaje(corpEmisor.getPorcentaje());

				corpAux.setRecomendacionRiesgo(corpEmisor.getRecomendacionRiesgo());
				corpAux.setRazonesRentabilidad(corpEmisor.getRazonesRentabilidad());
				corpAux.setDesMScore(corpEmisor.getDesMScore());
				corpAux.setDscr(corpEmisor.getDscr());
				corpAux.setDscrZScore(corpEmisor.getDscrZScore());
				corpAux.setGobiernoCorp(corpEmisor.getGobiernoCorp());
				corpAux.setPremiovsFundamental(corpEmisor.getPremiovsFundamental());
				corpAux.setGarantia(corpEmisor.getGarantia());
				corpAux.setFanvitSector(corpEmisor.getFanvitSector());
				corpAux.setFanvitSharpeRatio(corpEmisor.getFanvitSharpeRatio());
				corpAux.setRuta(corpEmisor.getRuta());
				corpAux.setInversionistaNombre(corpEmisor.getInversionistaNombre());
				corpAux.setInversionistaNumero(corpEmisor.getInversionistaNumero());
				corpAux.setInversionistaCorreo(corpEmisor.getInversionistaCorreo());
				
				corporativosEmisor.add(corpAux);				
			}
		}
				
		return corporativosEmisor;		
	}
	
	private List<CorporativosEmisorVO> obtenerObjetosCorpEmisor(List<CorporativosEmisor> datos){
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		List<CorporativosEmisorVO> corporativosEmisorVO = null;
		
		if(datos != null){
			CorporativosEmisorVO corpAux = null;
			corporativosEmisorVO = new ArrayList<CorporativosEmisorVO>();
			for(CorporativosEmisor corpEmisor: datos){
				corpAux = new CorporativosEmisorVO();
				corpAux.setEmisora(corpEmisor.getEmisora());				
				corpAux.setFanvit(corpEmisor.getFanvit());
				corpAux.setSectorConsar(corpEmisor.getSectorConsar());				
				corpAux.setSector(corpEmisor.getSector());
				corpAux.setElaboracionBDStr(convertBooleanToString(corpEmisor.getElaboracionBD()));
				corpAux.setRazonesFinancierasStr(convertBooleanToString(corpEmisor.getRazonesFinancieras()));
				corpAux.setzScoreStr(convertBooleanToString(corpEmisor.getzScore()));
				corpAux.setmScoreStr(convertBooleanToString(corpEmisor.getmScore()));
				corpAux.setElaboracionDocStr(convertBooleanToString(corpEmisor.getElaboracionDoc()));
				corpAux.setUltimaActualizacion(corpEmisor.getUltimaActualizacion() != null ? corpEmisor.getUltimaActualizacion() : "En transito");				
				corpAux.setPosicionCartera(corpEmisor.getPosicionCartera());
				corpAux.setPorcentaje(corpEmisor.getPorcentaje());
				corpAux.setRecomendacionRiesgo(corpEmisor.getRecomendacionRiesgo());
				corpAux.setRazonesRentabilidad(corpEmisor.getRazonesRentabilidad());
				corpAux.setDesMScore(corpEmisor.getDesMScore());
				corpAux.setDscr(corpEmisor.getDscr());
				corpAux.setDscrZScore(corpEmisor.getDscrZScore());
				corpAux.setGobiernoCorp(corpEmisor.getGobiernoCorp());
				corpAux.setPremiovsFundamental(corpEmisor.getPremiovsFundamental());
				corpAux.setGarantia(corpEmisor.getGarantia());
				corpAux.setFanvitSector(corpEmisor.getFanvitSector());
				corpAux.setFanvitSharpeRatio(corpEmisor.getFanvitSharpeRatio());
				corpAux.setRuta(corpEmisor.getRuta());
				corpAux.setInversionistaNombre(corpEmisor.getInversionistaNombre());
				corpAux.setInversionistaNumero(corpEmisor.getInversionistaNumero());
				corpAux.setInversionistaCorreo(corpEmisor.getInversionistaCorreo());

				corporativosEmisorVO.add(corpAux);				
			}
		}				
		return corporativosEmisorVO;		
	}
	
	private List<CorporativosEmision> obtenerEntidadesCorpEmision(List<CorporativosEmisionVO> datos){
		List<CorporativosEmision> resultado = null;
		
		if(datos != null){
			CorporativosEmision corpAux = null;
			resultado = new ArrayList<CorporativosEmision>();
			for(CorporativosEmisionVO corpEmision: datos){
				corpAux = new CorporativosEmision();
				corpAux.setInstrumento(corpEmision.getInstrumento());	
				corpAux.setFitchCalifMan(corpEmision.getFitchCalifMan());				
				corpAux.setFitchCalifFitchBmg(corpEmision.getFitchCalifFitchBmg());						
				corpAux.setFitchPerManual(corpEmision.getFitchPerManual());				
				corpAux.setFitchPerBloomberg(corpEmision.getFitchPerBloomberg());				
				corpAux.setHr(corpEmision.getHr());				
				corpAux.setHrPerManual(corpEmision.getHrPerManual());				
				corpAux.setMoodysCalifMan(corpEmision.getMoodysCalifMan());				
				corpAux.setMoodysCalifBmg(corpEmision.getMoodysCalifBmg());				
				corpAux.setMoodysPerManual(corpEmision.getMoodysPerManual());				
				corpAux.setMoodysPerBloomberg(corpEmision.getMoodysPerBloomberg());
				corpAux.setSyPCalifMan(corpEmision.getSyPCalifMan());
				corpAux.setSyPCalifBmg(corpEmision.getSyPCalifBmg());
				corpAux.setSyPPerManual(corpEmision.getSyPPerManual());				
				corpAux.setSyPPrBloomberg(corpEmision.getSyPPrBloomberg());
				corpAux.setVerum(corpEmision.getVerum());				
				corpAux.setVerumPerManual(corpEmision.getVerumPerManual());
				corpAux.setNumeroFideicomiso(corpEmision.getNumeroFideicomiso());				
				corpAux.setFiduciario(corpEmision.getFiduciario());
				corpAux.setTipoGarantia(corpEmision.getTipoGarantia());
				corpAux.setColateral(corpEmision.getColateral());
				corpAux.setProspecto(corpEmision.getProspecto());
				corpAux.setAvisoColocacion(corpEmision.getAvisoColocacion());
				
				resultado.add(corpAux);				
			}
		}				
		return resultado;		
	}
	
	private List<CorporativosEmisionVO> obtenerObjetosCorpEmision(List<CorporativosEmision> datos){
		List<CorporativosEmisionVO> resultado = null;
		
		if(datos != null){
			CorporativosEmisionVO coprAux = null;
			resultado = new ArrayList<CorporativosEmisionVO>();
			for(CorporativosEmision corpEmision: datos){
				coprAux = new CorporativosEmisionVO();
				coprAux.setInstrumento(corpEmision.getInstrumento());	
				coprAux.setFitchCalifMan(corpEmision.getFitchCalifMan());				
				coprAux.setFitchCalifFitchBmg(corpEmision.getFitchCalifFitchBmg());						
				coprAux.setFitchPerManual(corpEmision.getFitchPerManual());				
				coprAux.setFitchPerBloomberg(corpEmision.getFitchPerBloomberg());				
				coprAux.setHr(corpEmision.getHr());				
				coprAux.setHrPerManual(corpEmision.getHrPerManual());				
				coprAux.setMoodysCalifMan(corpEmision.getMoodysCalifMan());				
				coprAux.setMoodysCalifBmg(corpEmision.getMoodysCalifBmg());				
				coprAux.setMoodysPerManual(corpEmision.getMoodysPerManual());				
				coprAux.setMoodysPerBloomberg(corpEmision.getMoodysPerBloomberg());
				coprAux.setSyPCalifMan(corpEmision.getSyPCalifMan());
				coprAux.setSyPCalifBmg(corpEmision.getSyPCalifBmg());
				coprAux.setSyPPerManual(corpEmision.getSyPPerManual());				
				coprAux.setSyPPrBloomberg(corpEmision.getSyPPrBloomberg());
				coprAux.setVerum(corpEmision.getVerum());				
				coprAux.setVerumPerManual(corpEmision.getVerumPerManual());
				coprAux.setNumeroFideicomiso(corpEmision.getNumeroFideicomiso());	
				coprAux.setFiduciario(corpEmision.getFiduciario());
				coprAux.setTipoGarantia(corpEmision.getTipoGarantia());
				coprAux.setColateral(corpEmision.getColateral());
				coprAux.setProspecto(corpEmision.getProspecto());
				coprAux.setAvisoColocacion(corpEmision.getAvisoColocacion());
				resultado.add(coprAux);				
			}
		}				
		return resultado;		
	}
	
	private static String cleanString(String texto) {
		 if(texto != null){
	        texto = Normalizer.normalize(texto, Normalizer.Form.NFD);
	        texto = texto.replaceAll("[\\p{InCombiningDiacriticalMarks}]", "");
		 }   
	    return texto;
    }
	
	private Boolean obtenerBooleano(String valor){
		Boolean resultado = null;
		if(valor !=null){
			valor = cleanString(valor);
			
			if(valor.toUpperCase().equals("SI"))
					resultado = true;
			if(valor.toUpperCase().equals("NO"))
					resultado = false;
		}
		
		return resultado;
	}
	
	private String obtenerString(String valor){		
		if(valor !=null){
			valor = cleanString(valor);
			if(valor.equals("NA"))
				return null;
			else
			 return(valor.toUpperCase());
		}		
		return valor;
	}
	
	private String convertBooleanToString(Boolean valor){		
		if(valor !=null){
			if(valor)
				return("SI");
			else 
				return("NO");
		}else		
		 return null;
	}
	
	private List<String[]> leeinformacionHoja(Sheet hoja, int indiceColumna){
		List<String[]> res = new ArrayList<String[]>();
		String datos[] = null;
		Integer numColumnas = hoja.getRow(2).getPhysicalNumberOfCells();
				
		numColumnas = (int)hoja.getRow(2).getLastCellNum();
		if(hoja != null){
			Iterator filaIterator = hoja.rowIterator();
			int numFila = 0;			
			while (filaIterator.hasNext()) {    
				Row fila = (Row) filaIterator.next();				
								
				if(numFila >= indiceColumna){
					datos = new String[numColumnas +2];
					
					for(int i =0; i< numColumnas +2; i++){
						Cell celda  = fila.getCell(i);
						datos[i] =  obtenerValorCelda(celda);
					}
					res.add(datos);
				}				
				numFila ++;				
			}	
		}
		return res;
	}
	
	private List<String[]> leeinformacionHoja(Sheet hoja, int indiceColumna, int indiceRenglon){
		List<String[]> res = new ArrayList<String[]>();
		String datos[] = null;
		Integer numColumnas = hoja.getRow(indiceRenglon).getPhysicalNumberOfCells();
				
		numColumnas = (int)hoja.getRow(indiceRenglon).getLastCellNum();
		if(hoja != null){
			Iterator filaIterator = hoja.rowIterator();
			Integer columna = null;
			int renglonAux = 0;
			while (filaIterator.hasNext()) {    
				Row fila = (Row) filaIterator.next();	
				columna = 0;
				if(renglonAux >= indiceRenglon) {
//					columna = 0;								
					datos = new String[numColumnas];
					
					for(int i =0; i< numColumnas; i++){
						if(i >= indiceColumna) {
							Cell celda  = fila.getCell(i);
							datos[columna] =  obtenerValorCelda(celda);
							columna ++;							
						}							
					}
					if(datos[0] != null)
						res.add(datos);
				}
				renglonAux ++;
			}				
		}	
		
		return res;
	}
	
	private String obtenerValorCelda(Cell celda){
		String valor = null;
		DecimalFormat dFmt = new DecimalFormat("#.####");
		DateFormat df = new SimpleDateFormat("dd/MM/yyyy");
		
		if(celda != null){
			if(celda.getCachedFormulaResultType() == CellType.NUMERIC) {				
				 if (DateUtil.isCellDateFormatted(celda)) {
					 valor = df.format(celda.getDateCellValue());
				 }else {
					 valor = dFmt.format(celda.getNumericCellValue());
				 }
			}else if(celda.getCachedFormulaResultType() == CellType.STRING){
    			valor = celda.getStringCellValue();
    		}else if(celda.getCachedFormulaResultType() == CellType.NUMERIC){
    			valor = dFmt.format(celda.getNumericCellValue());
    		} else {
    			valor = null;
    		}

		}		
		return valor;
	}
	
	private String validarCadena(String cadena){
		if(cadena != null && (cadena.equals("-") || cadena.equals("NA") || cadena.equals("N/A") || cadena.equals("0") || cadena.equals("N.D."))){
			return null;
		}else 
			return cadena.trim();	
	}

	@Override
	public Map<String, List<Object>> obtenerRegistrosPorFiltro(String columna, String tabla) {
		 Map<String, List<Object>> result = new HashMap <String, List<Object>>();
		 result = corporativosEmisorDAO.obtenerDatosPorFiltro(tabla, columna, null, null);
		 
		return result;
	}
	
	@Override
	public Map<String, List<Object>> obtenerRegistrosPorFiltro(String tabla, String columna, List<Map<String,Object>> filtros, String tipoValores) {
		 Map<String, List<Object>> result = new HashMap <String, List<Object>>();
		 result = corporativosEmisorDAO.obtenerDatosPorFiltro(tabla, columna, filtros, tipoValores);		 
		return result;
	}
	
	@Override
	public List<String> obtenerValoresPorColumna(String tabla, String columna) {
		return corporativosEmisorDAO.obtenerValoresPorColumna(tabla, columna);
	}	
}