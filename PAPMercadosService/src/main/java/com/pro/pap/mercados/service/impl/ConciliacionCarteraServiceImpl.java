package com.pro.pap.mercados.service.impl;

import java.io.File;
import java.nio.file.Files;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.TreeSet;

import javax.transaction.Transactional;

import org.apache.poi.hssf.util.HSSFColor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.pro.base.LoadProperties;
import com.pro.calculadoras.service.Cartera24HService;
import com.pro.calculadoras.service.CarteraLiquidadaCovafService;
import com.pro.calculadoras.service.CarteraLiquidadaCustodioService;
import com.pro.calculadoras.service.MovimientosCovafService;
import com.pro.calculadoras.service.MovimientosCustodioService;
import com.pro.calculadoras.service.PositionCovafService;
import com.pro.email.service.EmailService;
import com.pro.pap.mercados.dao.ConciliacionCarteraDAO;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.BitacoraConciliacionValoresService;
import com.pro.pap.mercados.service.ConciliacionCarteraService;
import com.pro.pap.mercados.service.ConciliacionEmailService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.mercados.service.util.ConciliacionComparator;
import com.pro.pap.mercados.vo.BitacoraConciliacionValoresVO;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

@Service
@Transactional
@Qualifier("conciliacionCarteraServiceImpl")
public class ConciliacionCarteraServiceImpl extends BaseServiceImpl<ConciliacionCarteraVO>  
implements ConciliacionCarteraService  {

	private final Logger LOGGER = LoggerFactory.getLogger(ConciliacionCarteraServiceImpl.class);
	private final String NO_HAY_INFORMACION = "NO HAY INFORMACIÓN";

	public ConciliacionCarteraServiceImpl() {
		super(ConciliacionCarteraVO.class);
	}

	@Autowired
	private ConciliacionCarteraDAO conciliacionCarteraDAO;

	@Autowired
	private MovimientosCovafService movimientosCovafService;

	@Autowired
	private MovimientosCustodioService movimientosCustodioService;

	@Autowired
	private Cartera24HService carteraCovafService;

	@Autowired
	private PortafolioMovimientoService movimientosPlataformaService;

	@Autowired
	private PositionCovafService positionCovafService;

	@Autowired
	private CarteraLiquidadaCustodioService carteraLiquidadaCustodioService;

	@Autowired
	private CarteraLiquidadaCovafService carteraLiquidadaCovafService;

	@Autowired
	private LoadProperties loadProperties;

	@Autowired
	private ConciliacionEmailService conciliacionEmailService;

	@Autowired
	private BitacoraConciliacionValoresService bitacoraConciliacionValoresService;

	@Autowired
	private PortafolioService portafolioService;

	//	@Autowired
	//	private FtpServiceBaseImpl ftpServicePADImpl;

	@Autowired
	private PapParametrosSistemaService papParametrosSistemaService;

	protected ConciliacionCarteraDAO getBaseDAO() {
		return this.conciliacionCarteraDAO;
	}

	@Override
	public List<ConciliacionCarteraVO> buscar(Map<String, Object> parametros) {
		return null;
	}

	@Override
	public int contar(Map<String, Object> parametros) {
		return 0;
	}

	@Override
	public BitacoraConciliacionValoresVO generarConciliacionCartera(Date fechaTe, String usuario, String comentario) throws Exception {

		BitacoraConciliacionValoresVO bitacoraConciliacionValoresVO;

		Long startTime = new Date().getTime();
		Long endTime = new Date().getTime();

		try {
			SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd", new Locale("es","MX"));
			StringBuffer sb = new StringBuffer();
			Boolean generoError = false;
			Boolean enviarEmailSoporte = false;

			LOGGER.info("se busca la fecha habil " + fechaTe);
			Date fechaTeMenosUno = papParametrosSistemaService.getFechaHabilAnterior(fechaTe);
			LOGGER.info("se busca la fecha habil anterior" + fechaTeMenosUno);
			ConciliacionComparator comparador = new ConciliacionComparator();
			Boolean concilUnoTieneError = new Boolean(false), concilDosTieneError = new Boolean(false), concilTreTieneError = new Boolean(false), concilCuaTieneError = new Boolean(false);

			//conciliacion uno
			List<ConciliacionCarteraVO> carteraCovafTeMenosUno_1 = carteraCovafService.getCartera24ByFechaArchivo(fechaTeMenosUno);
			Collections.sort(carteraCovafTeMenosUno_1, comparador);

			List<ConciliacionCarteraVO> carteraCovafTeMenosUnoDesagrupado_1 = carteraCovafService.getCartera24DesagrupadoByFechaArchivo(fechaTeMenosUno);
			Collections.sort(carteraCovafTeMenosUnoDesagrupado_1, comparador);
			if(carteraCovafTeMenosUnoDesagrupado_1.isEmpty())
				carteraCovafTeMenosUnoDesagrupado_1.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "CARTERA COVAF TE -1", HSSFColor.HSSFColorPredefined.RED.getIndex()));
																						
			List<ConciliacionCarteraVO> derechosCustodioTe_1 = movimientosCustodioService.getMovimientosByFechaArchivo(fechaTe);
			Collections.sort(derechosCustodioTe_1, comparador);

			List<ConciliacionCarteraVO> movimieCovafTeMenosUno_1 = movimientosCovafService.getMovimientosAgrupadoByFechaArchivo(fechaTeMenosUno);
			Collections.sort(movimieCovafTeMenosUno_1, comparador);

			List<ConciliacionCarteraVO> movimientosPlataformTe_1 = movimientosPlataformaService.findMovimientosByFechaOperacion(fechaTe);
			Collections.sort(movimientosPlataformTe_1, comparador);

			List<ConciliacionCarteraVO> movimientosPlataformTeDesagrupado_1 = movimientosPlataformaService.findDesAgrupadosByFechaOperacion(fechaTe);
			Collections.sort(movimientosPlataformTeDesagrupado_1, comparador);
			if(movimientosPlataformTeDesagrupado_1.isEmpty())
				movimientosPlataformTeDesagrupado_1.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "MOVIMIENTOS PLATAFORMA TE",HSSFColor.HSSFColorPredefined.RED.getIndex()));

			List<ConciliacionCarteraVO> carteraCovafTe_1 = carteraCovafService.getCartera24ByFechaArchivo(fechaTe);
			Collections.sort(carteraCovafTe_1, comparador);

			derechosCustodioTe_1 = this.getListaDerechos(carteraCovafTe_1, derechosCustodioTe_1);
			Collections.sort(derechosCustodioTe_1, comparador);
			
			//conciliacion dos
			List<ConciliacionCarteraVO> carteraCovafTe_2 = carteraCovafService.getCartera24ByFechaArchivo(fechaTe);
			Collections.sort(carteraCovafTe_2, comparador);

			List<ConciliacionCarteraVO> movimieCovafTe_2 = movimientosCovafService.getMovimientosAgrupadoByFechaArchivo(fechaTe);
			Collections.sort(movimieCovafTe_2, comparador);
			movimieCovafTe_2 = this.eliminarDuplicados(movimieCovafTe_2);

			List<ConciliacionCarteraVO> movimieCovafTeDesAgrupado_2 = movimientosCovafService.getMovimientosByFechaArchivo(fechaTe);
			Collections.sort(movimieCovafTeDesAgrupado_2, comparador);

			List<ConciliacionCarteraVO> positionCovafTe_2 = positionCovafService.getPositionCovafByFechaArchivo(fechaTe);
			Collections.sort(positionCovafTe_2, comparador);

			//conciliacion tres
			
			
			List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3 = carteraLiquidadaCustodioService.getCarteraByFechaArchivo(fechaTe);
			Collections.sort(carteraLiquidadaCustodioTe_3, comparador);

			List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3 = carteraLiquidadaCovafService.getCarteraByFechaArchivo(fechaTe);
			Collections.sort(carteraLiquidadaCovafTe_3, comparador);
            
			//conciliacion cuatro
			List<ConciliacionCarteraVO> movimieCovafTeMenosUno_4 = movimientosCovafService.getMovimientosSinTvByFechaArchivo(fechaTeMenosUno);
			Collections.sort(movimieCovafTeMenosUno_4, comparador);

			List<ConciliacionCarteraVO> movimientosCustodioTe_4 = movimientosCustodioService.getMovimientosByFechaArchivo(fechaTe);
			Collections.sort(movimientosCustodioTe_4, comparador);


			List<ConciliacionCarteraVO> concil1 = this.getConciliacionUno(carteraCovafTeMenosUno_1, derechosCustodioTe_1, movimieCovafTeMenosUno_1, movimientosPlataformTe_1, carteraCovafTe_1, comparador);
			List<ConciliacionCarteraVO> concil2 = this.getConciliacionDos(carteraCovafTe_2, movimieCovafTe_2, positionCovafTe_2, comparador);
			
			LOGGER.error("CUSTODIO_3 SIZE = {}", carteraLiquidadaCustodioTe_3.size());
			LOGGER.error("COVAF_3 SIZE = {}", carteraLiquidadaCovafTe_3.size());
			
			List<ConciliacionCarteraVO> concil3 = this.getConciliacionTres(carteraLiquidadaCustodioTe_3, carteraLiquidadaCovafTe_3, comparador);
			List<ConciliacionCarteraVO> concil4 = this.getConciliacionCuatro(movimieCovafTeMenosUno_4, movimientosCustodioTe_4, comparador);

			SimpleDateFormat sdfYYYYMMDD = new SimpleDateFormat("yyyy-MM-dd");
			Map<String, String> mapaParametros = new HashMap<String , String>();
			SimpleDateFormat sdfYYYY = new SimpleDateFormat("yyyy");
			SimpleDateFormat sdfMM = new SimpleDateFormat("MM");
			SimpleDateFormat sdfDD = new SimpleDateFormat("dd");

			String ruta = loadProperties.getProperty("persistence", "conciliacion.ruta").replace("@@yyyy@@", sdfYYYY.format(fechaTe));
			String nombreArchivo = loadProperties.getProperty("persistence", "conciliacion.nombre").replace("@@yyyy@@", sdfYYYY.format(fechaTe)).replace("@@mm@@", sdfMM.format(fechaTe)).replace("@@dd@@", sdfDD.format(fechaTe));

			mapaParametros.put("fecha", sdfYYYYMMDD.format(fechaTe));
			mapaParametros.put("nombreArchivo", nombreArchivo);
			
			LOGGER.error("TAMANIO CONCIL3 = {}", concil3.size());

			for(ConciliacionCarteraVO vo : concil3){
			    LOGGER.error("CONCIL3 -> {}", vo);
			}

			concilUnoTieneError = this.verificarDatos(concil1, "concil1", mapaParametros) || carteraCovafService.existenMasDeDosMovimientosByFechaArchivo(fechaTe);
			concilDosTieneError = this.verificarDatos(concil2, "concil2", mapaParametros);
			concilTreTieneError = this.verificarDatos(concil3, "concil3", mapaParametros);
			concilCuaTieneError = this.verificarDatos(concil4, "concil4", mapaParametros);

			mapaParametros.put("concilUnoTieneError", concilUnoTieneError ? "ERROR" : "OK");
			mapaParametros.put("concilDosTieneError", concilDosTieneError ? "ERROR" : "OK");
			mapaParametros.put("concilTresTieneError", concilTreTieneError ? "ERROR" : "OK");
			mapaParametros.put("concilCuatroTieneError", concilCuaTieneError ? "REVISAR" : "OK");

			if(concilUnoTieneError || concilDosTieneError || concilTreTieneError){
				mapaParametros.put("concilConError", "erronea");
				generoError = true;
				sb.append(" Se genera conciliación de manera INCORRECTA, con fecha: " + formatoFecha.format(fechaTe) );
			}else{
				mapaParametros.put("concilConError", "correcta");
				sb.append(" Se genera conciliación de manera CORRECTA, con fecha: " + formatoFecha.format(fechaTe) );
			}
			mapaParametros.put("usuario", usuario);
			if(generoError && bitacoraConciliacionValoresService.buscarPorFechaAndGeneroError(fechaTe, true).isEmpty()){
				enviarEmailSoporte = true;
			}

			bitacoraConciliacionValoresVO = this.guardarBitacora(fechaTe, usuario, ruta, nombreArchivo, generoError, comentario);

			endTime = new Date().getTime();

			List<Portafolio> portafolios =  portafolioService.findByActivoPortafolio(true);
			LOGGER.error("========== PORTAFOLIOS DESDE BD ==========");

			for(Portafolio p : portafolios){
			    LOGGER.error(
			        "ID={} CLAVE={} ACTIVO={}",
			        p.getPortafolio(),
			        p.getCvePortafolio(),
			        p.getActivo()
			    );
			}

			LOGGER.error("==========================================");
			if(portafolios!= null )
				LOGGER.info(portafolios.size() + portafolios.toString());

			try {
				this.enviarEmail(nombreArchivo, mapaParametros, 
						enviarEmailSoporte,
						concil1, concil2, concil3, concil4, 
						fechaTe, fechaTeMenosUno,
						carteraCovafTeMenosUnoDesagrupado_1, derechosCustodioTe_1, movimieCovafTeMenosUno_1, movimientosPlataformTeDesagrupado_1, carteraCovafTe_1,
						carteraCovafTe_2, movimieCovafTeDesAgrupado_2, positionCovafTe_2, 
						carteraLiquidadaCustodioTe_3, carteraLiquidadaCovafTe_3,
						movimieCovafTeMenosUno_4, movimientosCustodioTe_4, portafolios);
			}catch(Exception e) {
				LOGGER.error("Error en el envio de la conciliacion por correo: " + e.getMessage());
			}

			endTime = new Date().getTime();

			if(((endTime - startTime ) < 9000)){
				LOGGER.info(" Esperando ..................................................................................................................................." + (9000 - (endTime - startTime )) );
				try{
					Thread.sleep(9000 - (endTime - startTime ));
				}catch(InterruptedException ie){

				}
			}		

			bitacoraConciliacionValoresVO.setResultado(sb.toString());

			LOGGER.info("  temina ------------------------------------->  = " + (endTime - startTime )/1000 + " segundos ");
		}catch (Exception e) {
			e.printStackTrace();
			bitacoraConciliacionValoresVO = null; 
			LOGGER.error(" Error al generar la conciliació");
		}
		return bitacoraConciliacionValoresVO;
	}

	private List<ConciliacionCarteraVO>  eliminarDuplicados(List<ConciliacionCarteraVO> movimientos){
		List<ConciliacionCarteraVO> movimientosNew = new ArrayList<ConciliacionCarteraVO>();
		Set<ConciliacionCarteraVO> movimientosTemp = new TreeSet<ConciliacionCarteraVO>();

		if(movimientos != null && movimientos.size()>0)
			for(ConciliacionCarteraVO  conciliacionCarteraVO:movimientos){

				if(movimientosTemp.add(conciliacionCarteraVO)){
					movimientosNew.add(conciliacionCarteraVO);
				}else{
					ConciliacionCarteraVO conciliacionCarteraVOTemp = movimientosNew.get(movimientosNew.size()-1);
					if(conciliacionCarteraVO.getOperacion().equalsIgnoreCase("Venta")){
						movimientosNew.remove(movimientosNew.size()-1);
						movimientosNew.add(conciliacionCarteraVO);
					}else if(conciliacionCarteraVOTemp.getOperacion().equalsIgnoreCase("Venta")){
						LOGGER.info(" ------------------------------------->   ya se agrego  ");
					}
				}
			}

		return movimientosNew;
	}

	private Boolean verificarDatos(List<ConciliacionCarteraVO> listaConciliacion, String nueroConciliacion, Map<String, String> mapaParametros){

		Boolean tieneErrorGeneral = false;
		
		 LOGGER.info("ENTRA verificarDatos {}", nueroConciliacion);

		//LOGGER.info("verificarDatos conciliacion ---> "  + nueroConciliacion );
		try {
			
			LOGGER.info("====================================================");
			for(ConciliacionCarteraVO conciliacionCarteraVO:listaConciliacion){	
			LOGGER.info( "CONCIL={} FONDO=[{}] CONCILFONDO=[{}]",
				    nueroConciliacion,
				    conciliacionCarteraVO.getFondo(),
				    conciliacionCarteraVO.getConcilFondo()
				    
				);
			}			
			LOGGER.info("====================================================");
			
			if(listaConciliacion == null || listaConciliacion.isEmpty()){
				tieneErrorGeneral = true;
				LOGGER.info(" if 1 numeroConciliacion: sin informacion---> "  + nueroConciliacion );
			}else {
				
				
				
				//inicia bucle de validacion
				for(ConciliacionCarteraVO conciliacionCarteraVO:listaConciliacion){
					Boolean tieneError = false;
					Boolean esCustodioInteracional  = false;
					LOGGER.debug(conciliacionCarteraVO.toString());
					
					LOGGER.info(
						    "RESUMEN -> CONCIL={} FONDO=[{}] CONCILFONDO=[{}]",
						    nueroConciliacion,
						    conciliacionCarteraVO.getFondo(),
						    conciliacionCarteraVO.getConcilFondo()
						);
					 
					
					String key = conciliacionCarteraVO.getFondo()+"_"+nueroConciliacion;
					
					String fondo = conciliacionCarteraVO.getFondo();
					
					if(fondo == null || fondo.trim().isEmpty()){
					    fondo = conciliacionCarteraVO.getConcilFondo();
					}

					LOGGER.info("FONDO UTILIZADO PARA MAPA = {}", fondo);
					
				 

					if(mapaParametros.get(key) == null
					        || !mapaParametros.get(key).equalsIgnoreCase("ERROR")) {

					    mapaParametros.put(key, "OK");
					}
					
			 
					//inserta en tabla de resumen
					if(mapaParametros.get(conciliacionCarteraVO.getFondo()+"_"+nueroConciliacion) == null || !mapaParametros.get(conciliacionCarteraVO.getFondo()+"_"+nueroConciliacion).equalsIgnoreCase("ERROR")) {
						mapaParametros.put(conciliacionCarteraVO.getFondo()+"_"+nueroConciliacion, "OK");
						LOGGER.debug("if 2");
					}
				 
					LOGGER.info("====================================================");
					LOGGER.info(
					    "AGREGANDO MAPA -> key={} valor={}",
					    key,
					    mapaParametros.get(key)
					);
					LOGGER.info("====================================================");

					if(conciliacionCarteraVO != null && conciliacionCarteraVO.getFondo() != null && conciliacionCarteraVO.getFondo().equalsIgnoreCase(NO_HAY_INFORMACION)){
						tieneError = true;
						tieneErrorGeneral = true;
						LOGGER.info(" if 3 numeroConciliacion: sin informacion ---> "  + nueroConciliacion + " fondo:" + conciliacionCarteraVO.getFondo());
						mapaParametros.put(conciliacionCarteraVO.getFondo()+"_"+nueroConciliacion, "ERROR");
					} else if(( conciliacionCarteraVO.getConcilEmisora() != null && (conciliacionCarteraVO.getConcilEmisora().equals("ABNGOA")|| conciliacionCarteraVO.getConcilEmisora().equals("UNIFIN") ||conciliacionCarteraVO.getConcilEmisora().equals("BACOMER"))) ||
							  (conciliacionCarteraVO.getEmisora() != null && (conciliacionCarteraVO.getEmisora().equals("ABNGOA")|| conciliacionCarteraVO.getEmisora().equals("UNIFIN")||conciliacionCarteraVO.getEmisora().equals("BACOMER")))){
						LOGGER.debug("if 4 registro de BACOMER, ABNGOA o UNIFIN");
						conciliacionCarteraVO.setBackGroundColor(HSSFColor.HSSFColorPredefined.SEA_GREEN.getIndex());
						conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.YELLOW.getIndex());

						//Diferencias cutodio vs cartera
					}else if(conciliacionCarteraVO.getTipoInversion() == null &&
							conciliacionCarteraVO.getConcilEmisora() != null && conciliacionCarteraVO.getConcilTipoInversion().equalsIgnoreCase("D") ) {
						LOGGER.info("if 4 diferencias concil 1 y 2 - " + conciliacionCarteraVO.toString());
						tieneError = true;
						tieneErrorGeneral = true;
					}else if((conciliacionCarteraVO.getTipoInversion() == null||(conciliacionCarteraVO.getTipoInversion() != null && conciliacionCarteraVO.getTipoInversion().equalsIgnoreCase(""))) && conciliacionCarteraVO.getConcilTipoInversion() != null && (conciliacionCarteraVO.getConcilTipoInversion().equals("")||conciliacionCarteraVO.getConcilTipoInversion().equalsIgnoreCase("D"))){

						LOGGER.debug("if 5 Concil 3");
						if((conciliacionCarteraVO.getSerie()== null ||  conciliacionCarteraVO.getSerie().equals("") )&& conciliacionCarteraVO.getConcilSerie()!= null && !conciliacionCarteraVO.getConcilSerie().equals("")){
							//si los valores de los titulos tienen una diferencia mayor a 1
							LOGGER.debug("if 5.2 identificar registros de custodio internacional -" + conciliacionCarteraVO.getConcilSerie() + "-");
							if(!conciliacionCarteraVO.getConcilSerie().equalsIgnoreCase("US")  && !conciliacionCarteraVO.getConcilSerie().equalsIgnoreCase("IE") ) {
								LOGGER.info(" 5.21 No tiene informacion en custodio y no es un registro de custorio internacional -" + conciliacionCarteraVO.toString());
								tieneError = true;
								tieneErrorGeneral = true;	
								
							}else {
								LOGGER.debug("else  5.22 es un registro de custodio internacional!!! se setea comentarioInternacional");
								esCustodioInteracional = true; 
							}
						}else if(conciliacionCarteraVO.getTitulosTotal() == null || conciliacionCarteraVO.getConcilTitulos() == null) {// custodio o covaf no encontro coincidencia
							LOGGER.info("if 5.1 valmer o covaf no contiene informacion -" + conciliacionCarteraVO.toString());
							tieneError = true;
							tieneErrorGeneral = true;	
						}else if((conciliacionCarteraVO.getConcilEmisora()!= null && conciliacionCarteraVO.getConcilEmisora().equals(""))){
							//si los valores de los titulos tienen una diferencia mayor a 1
							LOGGER.info("if 5.3 No existe informacion en covaf  -" + conciliacionCarteraVO.toString());
							tieneError = true;
							tieneErrorGeneral = true;	
						}else if(Math.abs(conciliacionCarteraVO.getTitulosTotal().doubleValue()-conciliacionCarteraVO.getConcilTitulos().doubleValue())>1){
							//si los valores de los titulos tienen una diferencia mayor a 1
							LOGGER.info("if 5.4 validacion de diferencia en numero de titulos mayor a 1  -" + conciliacionCarteraVO.toString());
							tieneError = true;
							tieneErrorGeneral = true;
						}else {
							LOGGER.debug("else  5.4 validacion de titulos el registro no tiene advertencias");
						}
					} else if(conciliacionCarteraVO.getConcilTipoInversion() == null && conciliacionCarteraVO.getTipoInversion()  != null && (conciliacionCarteraVO.getTipoInversion().equalsIgnoreCase("")||conciliacionCarteraVO.getTipoInversion().equalsIgnoreCase("D"))){
						LOGGER.info("if 6 registros inconmpletos general " + conciliacionCarteraVO.toString());
						tieneError = true;
						tieneErrorGeneral = true;
					}else if(
							conciliacionCarteraVO.getTipoInversion() != null && conciliacionCarteraVO.getTipoInversion().equalsIgnoreCase("D")
						 && conciliacionCarteraVO.getConcilTipoInversion() != null && conciliacionCarteraVO.getConcilTipoInversion().equalsIgnoreCase("D")
						 && ((conciliacionCarteraVO.getTitulosTotal() != null && conciliacionCarteraVO.getTitulosTotal()!= 0D  ) 
						|| (conciliacionCarteraVO.getConcilTitulos() != null && conciliacionCarteraVO.getConcilTitulos() != 0D ))) {
						LOGGER.debug("else  7 registros completos para valdiacion de titulos");
						if(Math.abs(conciliacionCarteraVO.getTitulosTotal().doubleValue()-conciliacionCarteraVO.getConcilTitulos().doubleValue())>1){
							//si los valores de los titulos tienen una diferencia mayor a 1
							LOGGER.info("if 7.1 validacion de diferencia en numero de titulos mayor a 1  -" + conciliacionCarteraVO.toString());
							tieneError = true;
							tieneErrorGeneral = true;
						}else {
							LOGGER.debug("else  7.2 validacion de titulos el registro no tiene advertencias");
						}
						
						
					}else {
						LOGGER.debug("else  8 general el registro no tiene advertencias");
					}
					
					if(esCustodioInteracional) { 
						LOGGER.debug(" se cambia estilo de operaciones custodio internacional");
						conciliacionCarteraVO.setBackGroundColor(HSSFColor.HSSFColorPredefined.SEA_GREEN.getIndex());
						conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.YELLOW.getIndex());
						conciliacionCarteraVO.setObservacion("Sin diferencia custodio Internacional");
					}else if(tieneError  ||(conciliacionCarteraVO.getObservacion()!= null && conciliacionCarteraVO.getObservacion().equalsIgnoreCase("DIFERENCIA"))) {
						LOGGER.debug("entra si tiene error, cambiar de color ");
						conciliacionCarteraVO.setBackGroundColor(HSSFColor.HSSFColorPredefined.YELLOW.getIndex());
						conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.RED.getIndex());
						mapaParametros.put(conciliacionCarteraVO.getFondo()+"_"+nueroConciliacion, "ERROR");
						conciliacionCarteraVO.setObservacion("DIFERENCIA");
						LOGGER.info(
					    " ---------------> Registro con diferencia [ concil:" + nueroConciliacion
						+", fondo:" + conciliacionCarteraVO.getFondo()
						+", emisora:" + conciliacionCarteraVO.getEmisora()
						+", serie:"+ conciliacionCarteraVO.getSerie()
						+", TipoInversion:"+ conciliacionCarteraVO.getTipoInversion()
						+", tipovalor:"+ conciliacionCarteraVO.getTipoValor()
						+", titulostotal:"+ conciliacionCarteraVO.getTitulosTotal()
						
						+", concilfondo:"+ conciliacionCarteraVO.getConcilFondo()
						+", emisora:" + conciliacionCarteraVO.getConcilEmisora()
						+", concilserie:"+ conciliacionCarteraVO.getConcilSerie()
						+", conciltipoinversion:"+ conciliacionCarteraVO.getConcilTipoInversion()
						+", conciltipovalor:"+ conciliacionCarteraVO.getConcilTipoValor()
						+", conciltitulos:"+ conciliacionCarteraVO.getConcilTitulos() + "]" );
						
						LOGGER.debug("cambia de color" +conciliacionCarteraVO.toString() + " conciliacionCarteraVO.getTitulos() = " + conciliacionCarteraVO.getTitulos() + " conciliacionCarteraVO.getConcilTitulos() = " + conciliacionCarteraVO.getConcilTitulos() + " ---------------> tieneError = " + tieneError);
					}else if (conciliacionCarteraVO.getPapCompras()!= null && conciliacionCarteraVO.getPapCompras()>0D && ((conciliacionCarteraVO.getTipoInversion()!= null && !conciliacionCarteraVO.getTipoInversion().equalsIgnoreCase("R"))||(conciliacionCarteraVO.getConcilTipoInversion()!= null && !conciliacionCarteraVO.getConcilTipoInversion().equalsIgnoreCase("R")))) {
						conciliacionCarteraVO.setBackGroundColor(HSSFColor.HSSFColorPredefined.SEA_GREEN.getIndex());
						conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.YELLOW.getIndex());
					} else if(conciliacionCarteraVO.getPapVentas()!= null && conciliacionCarteraVO.getPapVentas()>0D&& ((conciliacionCarteraVO.getTipoInversion()!= null && !conciliacionCarteraVO.getTipoInversion().equalsIgnoreCase("R"))||(conciliacionCarteraVO.getConcilTipoInversion()!= null && !conciliacionCarteraVO.getConcilTipoInversion().equalsIgnoreCase("R")))) {
						conciliacionCarteraVO.setBackGroundColor(HSSFColor.HSSFColorPredefined.BLUE.getIndex());
						conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.YELLOW.getIndex());
					}
					
					LOGGER.debug("   ---------------> mapaParametros = " + mapaParametros);
					LOGGER.debug("   ---------------> tieneErrorGeneral = " + tieneErrorGeneral + " nueroConciliacion = " + nueroConciliacion);
				}
				LOGGER.info("============================================ ");
				LOGGER.info(
					    "MAPA PARCIAL {}",
					    mapaParametros
					);
				LOGGER.info("============================================ ");
			}
		}catch(Exception e) {
			LOGGER.error("Error: al verificar datos:" + e.getMessage());
			e.printStackTrace();
		}

		return tieneErrorGeneral; 
	}


	private BitacoraConciliacionValoresVO guardarBitacora(Date fechaTe, String usuario, String ruta, String nombreArchivo, Boolean generoError, String comentario){
		BitacoraConciliacionValoresVO bitacoraConciliacionValoresVO = new BitacoraConciliacionValoresVO();
		bitacoraConciliacionValoresVO.setEstatus("GENERADO");
		bitacoraConciliacionValoresVO.setFecha(fechaTe);
		bitacoraConciliacionValoresVO.setFechaEjeucion(new Date());
		bitacoraConciliacionValoresVO.setUsuario(usuario);
		bitacoraConciliacionValoresVO.setRutaDocumento(ruta + nombreArchivo);
		bitacoraConciliacionValoresVO.setGeneroError(generoError);
		bitacoraConciliacionValoresVO.setComentario(comentario);

		bitacoraConciliacionValoresService.guardar(bitacoraConciliacionValoresVO);

		return bitacoraConciliacionValoresVO;
	}

	private void enviarEmail(String nombreArchivo, Map<String, String> mapaParametros,
			Boolean enviarEmailSoporte,
			List<ConciliacionCarteraVO> concil1, List<ConciliacionCarteraVO> concil2, List<ConciliacionCarteraVO> concil3, List<ConciliacionCarteraVO> concil4, 
			Date fechaTe, Date fechaTeMenosUno, 
			List<ConciliacionCarteraVO> carteraCovafTeMenosUnoDesagrupado_1, List<ConciliacionCarteraVO> derechosCustodioTe_1, List<ConciliacionCarteraVO> movimieCovafTeMenosUno_1, List<ConciliacionCarteraVO> movimientosPlataformTeDesagrupado_1, List<ConciliacionCarteraVO> carteraCovafTe_1,
			List<ConciliacionCarteraVO> carteraCovafTe_2, List<ConciliacionCarteraVO> movimieCovafTeDesAgrupado_2, List<ConciliacionCarteraVO> positionCovafTeMasUno_2, 
			List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3, List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3,
			List<ConciliacionCarteraVO> movimieCovafTeMenosUno_4, List<ConciliacionCarteraVO> movimientosCustodioTe_4, List<Portafolio> portafolios
			){




		conciliacionEmailService.setData(EmailService.CONCILIACION_VALORES, mapaParametros, null, null, nombreArchivo, 
				concil1, concil2, concil3, concil4, 
				fechaTe, fechaTeMenosUno,
				carteraCovafTeMenosUnoDesagrupado_1, derechosCustodioTe_1, movimieCovafTeMenosUno_1, movimientosPlataformTeDesagrupado_1, carteraCovafTe_1,
				carteraCovafTe_2, movimieCovafTeDesAgrupado_2, positionCovafTeMasUno_2, 
				carteraLiquidadaCustodioTe_3, carteraLiquidadaCovafTe_3,
				movimieCovafTeMenosUno_4, movimientosCustodioTe_4);

		conciliacionEmailService.setName("DropboxService");
		conciliacionEmailService.setPortafolios(portafolios);

		Thread thread = new Thread(conciliacionEmailService, "EmailService");
		thread.start();		

	}

	private List<ConciliacionCarteraVO> getConciliacionUno(List<ConciliacionCarteraVO> carteraCovafTeMenosUno_1, List<ConciliacionCarteraVO> derechosCustodioTe_1, List<ConciliacionCarteraVO> movimieCovafTeMenosUno_1, 
			List<ConciliacionCarteraVO> movimientosPlataformTe_1, List<ConciliacionCarteraVO> carteraCovafTe_1, 
			ConciliacionComparator comparador) {
		boolean nohayInfo1 = carteraCovafTeMenosUno_1.isEmpty() ? true : false;
		boolean nohayInfo4 = carteraCovafTe_1.isEmpty() ? true : false;

		List<ConciliacionCarteraVO> listaConciliacionCarte = carteraCovafTeMenosUno_1;

		listaConciliacionCarte = this.getConciliacion(listaConciliacionCarte, movimientosPlataformTe_1, "pap");

		Collections.sort(listaConciliacionCarte, comparador);
		
		listaConciliacionCarte = this.getConciliacionCovafDerechos(listaConciliacionCarte, movimieCovafTeMenosUno_1, "covaf");

		Collections.sort(listaConciliacionCarte, comparador);

		listaConciliacionCarte = this.getConciliacionCovafDerechos(listaConciliacionCarte, derechosCustodioTe_1, "derechos");

		Collections.sort(listaConciliacionCarte, comparador);


		if(nohayInfo1)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "CARTERA COVAF TE -1", HSSFColor.HSSFColorPredefined.RED.getIndex()));

		if(nohayInfo4)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "CARTERA COVAF TE", HSSFColor.HSSFColorPredefined.RED.getIndex()));

		listaConciliacionCarte = this.comparar3(listaConciliacionCarte, carteraCovafTe_1);

		LOGGER.info("termine conciliacion ");

		return listaConciliacionCarte;
	}

	private List<ConciliacionCarteraVO> getConciliacionDos(List<ConciliacionCarteraVO> carteraCovafTe, List<ConciliacionCarteraVO> movimieCovafTe, 
			List<ConciliacionCarteraVO> positionCovafTe, ConciliacionComparator comparador) {
		boolean nohayInfo1 = carteraCovafTe.isEmpty() ? true : false;
		boolean nohayInfo3 = positionCovafTe.isEmpty() ? true : false;

		List<ConciliacionCarteraVO> listaConciliacionCarte = this.getConciliacion(carteraCovafTe, movimieCovafTe, "covaf");

		Collections.sort(listaConciliacionCarte, comparador);

		if(nohayInfo1)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "CARTERA COVAF TE", HSSFColor.HSSFColorPredefined.RED.getIndex()));
		if(nohayInfo3)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "MOVIMIENTOS POSITION TE",HSSFColor.HSSFColorPredefined.RED.getIndex()));

		listaConciliacionCarte = this.comparar3(listaConciliacionCarte, positionCovafTe);


		LOGGER.info("termine conciliacion 2");

		return listaConciliacionCarte;
	}

	private List<ConciliacionCarteraVO> getConciliacionTres(List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3, List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3,
			ConciliacionComparator comparador) {
		boolean nohayInfo1 = carteraLiquidadaCustodioTe_3.isEmpty() ? true : false;
		boolean nohayInfo2 = carteraLiquidadaCovafTe_3.isEmpty() ? true : false;

		List<ConciliacionCarteraVO> listaConciliacionCarte = new ArrayList<ConciliacionCarteraVO>();

		if(nohayInfo1)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "CARTERA LIQUIDADA CUSTODIO TE -1", HSSFColor.HSSFColorPredefined.RED.getIndex()));
		if(nohayInfo2)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "CARTERA LIQUIDADA COVAF TE", HSSFColor.HSSFColorPredefined.RED.getIndex()));

		//if(nohayInfo1 || nohayInfo2 )
		listaConciliacionCarte = this.comparar3(carteraLiquidadaCustodioTe_3, carteraLiquidadaCovafTe_3);

		LOGGER.info("termine");

		return listaConciliacionCarte;
	}

	private List<ConciliacionCarteraVO> getConciliacionCuatro(List<ConciliacionCarteraVO> movimieCovafTeMenosUno_4, 
			List<ConciliacionCarteraVO> movimientosCustodioTe_4, ConciliacionComparator comparador) {
		boolean nohayInfo1 = movimieCovafTeMenosUno_4.isEmpty() ? true : false;
		boolean nohayInfo2 = movimientosCustodioTe_4.isEmpty() ? true : false;

		List<ConciliacionCarteraVO> listaConciliacionCarte = null;

		listaConciliacionCarte = this.comparar(movimieCovafTeMenosUno_4, movimientosCustodioTe_4);

		if(nohayInfo1)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "MOVIMIENTOS COVAF TE -1", HSSFColor.HSSFColorPredefined.RED.getIndex()));
		if(nohayInfo2)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "MOVIMIENTOS CUSTODIO TE", HSSFColor.HSSFColorPredefined.RED.getIndex()));

		LOGGER.info("termine");

		return listaConciliacionCarte;
	}

	private List<ConciliacionCarteraVO> getConciliacion(List<ConciliacionCarteraVO> listaCarteraBaseVO, List<ConciliacionCarteraVO> listaCarteraDiferenciaVO, String destino) {
		List<ConciliacionCarteraVO> listaConciliacionResultado = new ArrayList<ConciliacionCarteraVO>();

		int indiceBase = 0;
		int indiceDife = 0;

		ConciliacionCarteraVO carteraBaseVO = null;
		ConciliacionCarteraVO movimieDifeVO = null;

		do{
			boolean agregar = false;
			carteraBaseVO = indiceBase < listaCarteraBaseVO.size() ? listaCarteraBaseVO.get(indiceBase) : null;
			movimieDifeVO = indiceDife < listaCarteraDiferenciaVO.size() ? listaCarteraDiferenciaVO.get(indiceDife) : null;

			ConciliacionCarteraVO  conciliacionCarteraVO = null;

			if(carteraBaseVO == null &&  movimieDifeVO == null){
				LOGGER.debug("carteraBaseVO = " + carteraBaseVO + " movimieDifeVO = "  + movimieDifeVO );
			}else if(carteraBaseVO == null &&  movimieDifeVO != null){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, movimieDifeVO, HSSFColor.HSSFColorPredefined.RED.getIndex() );

				LOGGER.debug("agregar = " + agregar + " " + listaCarteraBaseVO.size() + " carteraBaseVO == "  + carteraBaseVO + " movimieDifeVO == " + movimieDifeVO );

				if(indiceDife <= listaCarteraDiferenciaVO.size()  ){
					indiceDife++;
				}
			}else if(carteraBaseVO != null && movimieDifeVO == null){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, carteraBaseVO, HSSFColor.HSSFColorPredefined.RED.getIndex() );

				agregar = true;

				LOGGER.debug("agregar = " + agregar + " " + listaCarteraBaseVO.size() + " carteraBaseVO == "  + carteraBaseVO + " movimieDifeVO == " + movimieDifeVO);

				if(indiceBase <= listaCarteraBaseVO.size()  ){
					indiceBase++;
				}

			}else if(carteraBaseVO != null && carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) < 0){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, carteraBaseVO, HSSFColor.HSSFColorPredefined.RED.getIndex() );

				agregar = true;

				LOGGER.debug("agregar = " + agregar + " menor = "  + carteraBaseVO + " = " + movimieDifeVO);

				if(indiceBase <= listaCarteraBaseVO.size()  ){
					indiceBase++;
				}
			}else if(carteraBaseVO != null && carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) == 0){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, carteraBaseVO, HSSFColor.HSSFColorPredefined.BLACK.getIndex() );
				agregar = true;
				if(movimieDifeVO.getOperacion().equalsIgnoreCase("Venta")){

					conciliacionCarteraVO.setPapVentas(movimieDifeVO.getTitulos());
					conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.BLUE.getIndex());
					conciliacionCarteraVO.setObservacion("Venta");

					conciliacionCarteraVO.setTitulosTotal(carteraBaseVO.getTitulos() - movimieDifeVO.getTitulos());
					LOGGER.debug(" pap venta igual = "  + conciliacionCarteraVO );

				} else if(movimieDifeVO.getOperacion().equalsIgnoreCase("Compra")){

					conciliacionCarteraVO.setPapCompras(movimieDifeVO.getTitulos());
					conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.GREEN.getIndex());
					conciliacionCarteraVO.setObservacion("Compra");
					conciliacionCarteraVO.setTitulosTotal(carteraBaseVO.getTitulos() + movimieDifeVO.getTitulos());
					LOGGER.debug(" pap compra igual = "  + conciliacionCarteraVO );

				}

				LOGGER.debug("agregar = " + agregar + " igual = "  + carteraBaseVO + " = " + movimieDifeVO);

				if(indiceBase <= listaCarteraBaseVO.size() ){
					indiceBase++;
				}					
				if(indiceDife <= listaCarteraDiferenciaVO.size() ){
					indiceDife++;
				}
			} else if(carteraBaseVO != null &&  carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) > 0 ){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, movimieDifeVO, HSSFColor.HSSFColorPredefined.BLACK.getIndex() ); 

				if(movimieDifeVO.getOperacion().equalsIgnoreCase("Venta")){
					if(destino.equalsIgnoreCase("covaf")){
						LOGGER.debug(listaCarteraBaseVO.size() + " mayor = "  + carteraBaseVO + " no es posible que se realice una venta de algo que no existe " );
					}else if(destino.equalsIgnoreCase("pap")){ 
						LOGGER.debug(listaCarteraBaseVO.size() + " mayor = "  + carteraBaseVO + " no es posible que se realice una venta de algo que no existe" );
					}
					agregar = true;
				} else if(movimieDifeVO.getOperacion().equalsIgnoreCase("Compra")){
					if(destino.equalsIgnoreCase("covaf")){
						LOGGER.debug(" covaf compra mayor = "  + conciliacionCarteraVO );
						conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.GREEN.getIndex());
						conciliacionCarteraVO.setObservacion("Compra");
					}else if(destino.equalsIgnoreCase("pap")){

						conciliacionCarteraVO.setPapCompras(movimieDifeVO.getTitulos());
						conciliacionCarteraVO.setTitulosTotal( movimieDifeVO.getTitulos());
						conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.GREEN.getIndex());
						conciliacionCarteraVO.setTitulos(0D);
						conciliacionCarteraVO.setObservacion("Compra");

						LOGGER.debug(" pap compra mayor = "  + conciliacionCarteraVO );
					}
					agregar = true;
				}

				LOGGER.debug("agregar = " + agregar + " mayor = "  + carteraBaseVO + " = " + movimieDifeVO);

				if(indiceDife <= listaCarteraDiferenciaVO.size() ){
					indiceDife++;
				}				
			}		

			if(conciliacionCarteraVO != null && agregar)
				listaConciliacionResultado.add(conciliacionCarteraVO);

		}while(carteraBaseVO != null || movimieDifeVO != null);		

		return listaConciliacionResultado;
	}

	private List<ConciliacionCarteraVO> getConciliacionCovafDerechos(List<ConciliacionCarteraVO> listaCarteraBaseVO, List<ConciliacionCarteraVO> listaCarteraDiferenciaVO, String destino) {
	
		int indiceBase = 0;
		int indiceDife = 0;

		ConciliacionCarteraVO carteraBaseVO = null;
		ConciliacionCarteraVO movimieDifeVO = null;

		do{
			boolean agregar = false;
			carteraBaseVO = indiceBase < listaCarteraBaseVO.size() ? listaCarteraBaseVO.get(indiceBase) : null;
			movimieDifeVO = indiceDife < listaCarteraDiferenciaVO.size() ? listaCarteraDiferenciaVO.get(indiceDife) : null;

			if(carteraBaseVO == null &&  movimieDifeVO == null){
				LOGGER.debug("carteraBaseVO = " + carteraBaseVO + " movimieDifeVO = "  + movimieDifeVO );
			}else if(carteraBaseVO == null &&  movimieDifeVO != null){
				LOGGER.debug("agregar = " + agregar + " " + listaCarteraBaseVO.size() + " carteraBaseVO == "  + carteraBaseVO + " movimieDifeVO == " + movimieDifeVO );
				if(indiceDife <= listaCarteraDiferenciaVO.size()  ){
					indiceDife++;
				}
			}else if(carteraBaseVO != null && movimieDifeVO == null){
				LOGGER.debug("agregar = " + agregar + " " + listaCarteraBaseVO.size() + " carteraBaseVO == "  + carteraBaseVO + " movimieDifeVO == " + movimieDifeVO);
				if(indiceBase <= listaCarteraBaseVO.size()  ){
					indiceBase++;
				}
			}else if(carteraBaseVO != null && carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) < 0){
				LOGGER.debug("agregar = " + agregar + " menor = "  + carteraBaseVO + " = " + movimieDifeVO);
				if(indiceBase <= listaCarteraBaseVO.size()  ){
					indiceBase++;
				}
			}else if(carteraBaseVO != null && carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) == 0){
				if(movimieDifeVO.getOperacion().equalsIgnoreCase("MovimientoCovaf")){
					carteraBaseVO.setDescripcionMovimentoCovaf(movimieDifeVO.getTipoMovimiento());
					carteraBaseVO.setColor(HSSFColor.HSSFColorPredefined.BLUE.getIndex());
					if(carteraBaseVO.getObservacion() == null || carteraBaseVO.getObservacion().equals("") )
						carteraBaseVO.setObservacion(movimieDifeVO.getTipoMovimiento());
					LOGGER.debug(" movimiento covaf igual = "  + carteraBaseVO );

				}else if(movimieDifeVO.getOperacion().equalsIgnoreCase("Derecho")){

					carteraBaseVO.setDescripcionDerecho(movimieDifeVO.getTipoMovimiento());
					carteraBaseVO.setColor(HSSFColor.HSSFColorPredefined.GREEN.getIndex());
					if(carteraBaseVO.getObservacion() == null || carteraBaseVO.getObservacion().equals("") )
						carteraBaseVO.setObservacion(movimieDifeVO.getTipoMovimiento());
					LOGGER.debug(" derecho custodio igual = "  + carteraBaseVO );
				}
				
				LOGGER.debug("agregar = " + agregar + " igual = "  + carteraBaseVO + " = " + movimieDifeVO);

				if(indiceBase <= listaCarteraBaseVO.size() ){
					indiceBase++;
				}					
				if(indiceDife <= listaCarteraDiferenciaVO.size() ){
					indiceDife++;
				}
			} else if(carteraBaseVO != null &&  carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) > 0 ){
				LOGGER.info("agregar = " + agregar + " mayor = "  + carteraBaseVO + " = " + movimieDifeVO);
				if(indiceDife <= listaCarteraDiferenciaVO.size() ){
					indiceDife++;
				}				
			}

		}while(carteraBaseVO != null || movimieDifeVO != null);		

		return listaCarteraBaseVO;
	}

	private List<ConciliacionCarteraVO> comparar(List<ConciliacionCarteraVO> listaCarteraBaseVO, List<ConciliacionCarteraVO> listaCarteraDiferenciaVO) {
		List<ConciliacionCarteraVO> listaConciliacionResultado = new ArrayList<ConciliacionCarteraVO>();

		int indiceBase = 0;
		int indiceDife = 0;
		int k = 0;

		ConciliacionCarteraVO carteraBaseVO = null;
		ConciliacionCarteraVO movimieDifeVO = null;

		do{

			carteraBaseVO = indiceBase < listaCarteraBaseVO.size() ? listaCarteraBaseVO.get(indiceBase) : null;
			movimieDifeVO = indiceDife < listaCarteraDiferenciaVO.size() ? listaCarteraDiferenciaVO.get(indiceDife) : null;

			ConciliacionCarteraVO  conciliacionCarteraVO = null;
			k++;

			if(carteraBaseVO == null &&  movimieDifeVO == null){
				LOGGER.debug("1 comparar carteraBaseVO = " + carteraBaseVO + " movimieDifeVO = "  + movimieDifeVO );
			}else if(carteraBaseVO == null &&  movimieDifeVO != null){
				LOGGER.debug("2 comparar entra si cartera es nulo y mov distinto de nulo");
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosDifeCartera(conciliacionCarteraVO, movimieDifeVO, HSSFColor.HSSFColorPredefined.RED.getIndex());

				if(indiceDife <= listaCarteraDiferenciaVO.size()  ){
					indiceDife++;
				}
			}else if(carteraBaseVO != null && movimieDifeVO == null){
				LOGGER.debug("3 comparar");
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, carteraBaseVO, HSSFColor.HSSFColorPredefined.RED.getIndex() );

				if(indiceBase <= listaCarteraBaseVO.size()  ){
					indiceBase++;
				}
			} else if(carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) < 0){
				LOGGER.debug("4 comparar");
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, carteraBaseVO, HSSFColor.HSSFColorPredefined.RED.getIndex() );
				//if(conciliacionCarteraVO.getObservacion() != null && this.aplicacionDerechos(conciliacionCarteraVO.getObservacion()))
				//	conciliacionCarteraVO.setConcilTitulos(conciliacionCarteraVO.getTitulos());

				LOGGER.debug("k = " + k + " menor = "  + carteraBaseVO + " = " + movimieDifeVO);

				if(indiceBase <= listaCarteraBaseVO.size()  ){
					indiceBase++;
				}
			}else if(carteraBaseVO != null && carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) == 0){
				LOGGER.info("5 comparar");
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, carteraBaseVO, HSSFColor.HSSFColorPredefined.BLACK.getIndex() );
				this.actualizaDatosDifeCartera(conciliacionCarteraVO, movimieDifeVO, HSSFColor.HSSFColorPredefined.BLACK.getIndex());

				LOGGER.debug("k = " + k + " igual = "  + carteraBaseVO + " = " + movimieDifeVO);

				if(carteraBaseVO.getColor() != movimieDifeVO.getColor()  ){
					LOGGER.info("6 comparar");
					if(HSSFColor.HSSFColorPredefined.BLACK.getIndex() != carteraBaseVO.getColor()  ){
						LOGGER.info("7 comparar");
						conciliacionCarteraVO.setColor(carteraBaseVO.getColor());
					}else if(HSSFColor.HSSFColorPredefined.BLACK.getIndex() != movimieDifeVO.getColor()  ){
						conciliacionCarteraVO.setColor(movimieDifeVO.getColor());
						LOGGER.info("8 comparar");
					}
				}
				if(indiceBase <= listaCarteraBaseVO.size() ){
					indiceBase++;
				}					
				if(indiceDife <= listaCarteraDiferenciaVO.size() ){
					indiceDife++;
				}
			} else if(carteraBaseVO != null &&  carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) > 0 ){
				LOGGER.info("9 comparar");
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosDifeCartera(conciliacionCarteraVO, movimieDifeVO, HSSFColor.HSSFColorPredefined.RED.getIndex());

				LOGGER.debug("k = " + k + " mayor = "  + carteraBaseVO + " > " + movimieDifeVO);

				if(indiceDife <= listaCarteraDiferenciaVO.size() ){
					indiceDife++;
				}				
			}		

			if(conciliacionCarteraVO != null)
				listaConciliacionResultado.add(conciliacionCarteraVO);

		}while(carteraBaseVO != null || movimieDifeVO != null);		

		return listaConciliacionResultado;
	}

	public static void main(String args[]) {

		ConciliacionCarteraServiceImpl c = new ConciliacionCarteraServiceImpl();
		List<ConciliacionCarteraVO>  listaCustodio = new ArrayList<ConciliacionCarteraVO>();
		ConciliacionCarteraVO  custodio = new ConciliacionCarteraVO();
		listaCustodio.add(custodio);
		List<ConciliacionCarteraVO>  listaCovaf = new ArrayList<ConciliacionCarteraVO>();
		ConciliacionCarteraVO  covaf = new ConciliacionCarteraVO();
		listaCovaf.add(covaf);

		c.comparar3(listaCustodio, listaCovaf);
	}

	public List<ConciliacionCarteraVO> comparar3(List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3, List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3) {
		List<ConciliacionCarteraVO> listaConciliacionResultado = new ArrayList<ConciliacionCarteraVO>();


		int indiceBase = 0;
		int indiceDife = 0;
		int k = 0;

		ConciliacionCarteraVO carteraBaseVO = null;
		ConciliacionCarteraVO movimieDifeVO = null;

		do{

			carteraBaseVO = indiceBase < carteraLiquidadaCustodioTe_3.size() ? carteraLiquidadaCustodioTe_3.get(indiceBase) : null;
			movimieDifeVO = indiceDife < carteraLiquidadaCovafTe_3.size() ? carteraLiquidadaCovafTe_3.get(indiceDife) : null;

			ConciliacionCarteraVO  conciliacionCarteraVO = null;
			k++;
			LOGGER.debug("------------ITERACION[" + k + "]");
			if(carteraBaseVO == null &&  movimieDifeVO == null) {

				LOGGER.debug("Vacios o ya no hay registros " );
			}else if(carteraBaseVO == null &&  movimieDifeVO != null){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosDifeCartera(conciliacionCarteraVO, movimieDifeVO, HSSFColor.HSSFColorPredefined.RED.getIndex() );

				LOGGER.debug("k = " + k   + carteraBaseVO + " = " + movimieDifeVO);

				if(indiceDife < carteraLiquidadaCovafTe_3.size()  ){
					indiceDife++;
				}
			}else if(carteraBaseVO != null && movimieDifeVO == null){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, carteraBaseVO, HSSFColor.HSSFColorPredefined.RED.getIndex() );

				LOGGER.debug("k = " + k   + carteraBaseVO + " = " + movimieDifeVO);

				if(indiceBase < carteraLiquidadaCustodioTe_3.size()  ){
					indiceBase++;
				}
			} else if(carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) < 0){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, carteraBaseVO, HSSFColor.HSSFColorPredefined.RED.getIndex() );

				LOGGER.debug("k = " + k + " menor = "  + carteraBaseVO + " = " + movimieDifeVO);

				if(indiceBase < carteraLiquidadaCustodioTe_3.size()  ){
					indiceBase++;
				}
			}else if(carteraBaseVO != null && carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) == 0){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, carteraBaseVO, HSSFColor.HSSFColorPredefined.BLACK.getIndex() );
				this.actualizaDatosDifeCartera(conciliacionCarteraVO, movimieDifeVO, HSSFColor.HSSFColorPredefined.BLACK.getIndex() );

				LOGGER.debug("k = " + k + " igual = "  + carteraBaseVO + " = " + movimieDifeVO);
				LOGGER.debug("indiceBase = " + indiceBase + " indiceDife = " + indiceDife);

				if(indiceBase < carteraLiquidadaCustodioTe_3.size() ){
					indiceBase++;
				}					
				if(indiceDife < carteraLiquidadaCovafTe_3.size() ){
					indiceDife++;
				}
				LOGGER.debug("indiceBase = " + indiceBase + " indiceDife = " + indiceDife);
			} else if(carteraBaseVO != null &&  carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) > 0 ){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosDifeCartera(conciliacionCarteraVO, movimieDifeVO, HSSFColor.HSSFColorPredefined.RED.getIndex() );

				LOGGER.debug("k = " + k + " mayor = "  + carteraBaseVO + " > " + movimieDifeVO);

				if(indiceDife < carteraLiquidadaCovafTe_3.size() ){
					indiceDife++;
				}				
			}		

			if(conciliacionCarteraVO != null)
				listaConciliacionResultado.add(conciliacionCarteraVO);

		}while(carteraBaseVO != null && movimieDifeVO != null);		


		return listaConciliacionResultado;
	}

	private void actualizaDatosBaseCartera(ConciliacionCarteraVO conciliacionCarteraVO, ConciliacionCarteraVO carteraBaseVO, short color){

		conciliacionCarteraVO.setFondo(carteraBaseVO.getFondo());
		conciliacionCarteraVO.setTipoInversion(carteraBaseVO.getTipoInversion());
		conciliacionCarteraVO.setTipoValor(carteraBaseVO.getTipoValor());
		conciliacionCarteraVO.setEmisora(carteraBaseVO.getEmisora());
		conciliacionCarteraVO.setSerie(carteraBaseVO.getSerie());
		conciliacionCarteraVO.setTitulos(carteraBaseVO.getTitulos());
		conciliacionCarteraVO.setTitulosTotal(carteraBaseVO.getTitulosTotal()!= null ? carteraBaseVO.getTitulosTotal() : carteraBaseVO.getTitulos() );
		conciliacionCarteraVO.setPapCompras(carteraBaseVO.getPapCompras());
		conciliacionCarteraVO.setPapVentas(carteraBaseVO.getPapVentas());
		conciliacionCarteraVO.setDescripcionMovimentoCovaf(carteraBaseVO.getDescripcionMovimentoCovaf());
		conciliacionCarteraVO.setDescripcionDerecho(carteraBaseVO.getDescripcionDerecho());

		conciliacionCarteraVO.setObservacion(carteraBaseVO.getObservacion());
		if (carteraBaseVO.getColor()!= HSSFColor.HSSFColorPredefined.BLACK.getIndex()) {
			conciliacionCarteraVO.setColor(carteraBaseVO.getColor());
		}else {
			conciliacionCarteraVO.setColor(color);
		}
		

	}

	private void actualizaDatosDifeCartera(ConciliacionCarteraVO conciliacionCarteraVO, ConciliacionCarteraVO movimieDifeVO, short color){

		conciliacionCarteraVO.setConcilTitulos( movimieDifeVO.getTitulos());
		conciliacionCarteraVO.setConcilFondo(movimieDifeVO.getFondo());
		conciliacionCarteraVO.setConcilTipoInversion(movimieDifeVO.getTipoInversion());
		conciliacionCarteraVO.setConcilTipoValor(movimieDifeVO.getTipoValor());
		conciliacionCarteraVO.setConcilEmisora(movimieDifeVO.getEmisora());
		conciliacionCarteraVO.setConcilSerie(movimieDifeVO.getSerie());
		
		if (movimieDifeVO.getColor()!= HSSFColor.HSSFColorPredefined.BLACK.getIndex()) {
			conciliacionCarteraVO.setColor(movimieDifeVO.getColor());
		}else {
			conciliacionCarteraVO.setColor(color);
		}

	}


	public BitacoraConciliacionValoresVO guardar(BitacoraConciliacionValoresVO bitacoraConciliacionValoresVO){

		bitacoraConciliacionValoresService.guardar(bitacoraConciliacionValoresVO);

		return bitacoraConciliacionValoresVO;
	}

	public byte[] obtenArchivoConciliacionCartera(Date fechaTe) throws Exception {
		LOGGER.info(" fecha: " + fechaTe );
		File myFile = null;
		try{

			//solo para obtener el nombre del archivo 
			SimpleDateFormat sdfYYYY = new SimpleDateFormat("yyyy");
			SimpleDateFormat sdfMM = new SimpleDateFormat("MM");
			SimpleDateFormat sdfDD = new SimpleDateFormat("dd");
			String nombreArchivo = loadProperties.getProperty("rutas", "rutaConciliacion").replace("@@yyyy@@", sdfYYYY.format(fechaTe)).replace("@@mm@@", sdfMM.format(fechaTe)).replace("@@dd@@", sdfDD.format(fechaTe));

			LOGGER.info("ruta = " + nombreArchivo);
			myFile = new File(nombreArchivo);

			LOGGER.info("Termino.------------------");
		}catch(Exception e){
			LOGGER.error(e.getMessage());
		}

		return Files.readAllBytes(myFile.toPath());
	}
	
	private List<ConciliacionCarteraVO> getListaDerechos(List<ConciliacionCarteraVO> listaCarteraBaseVO, List<ConciliacionCarteraVO> listaCarteraDiferenciaVO){

		List<ConciliacionCarteraVO> nuevaListaCarteraDiferenciaVO = new ArrayList<ConciliacionCarteraVO>();
		for(ConciliacionCarteraVO diferenciaCarteraVO:listaCarteraDiferenciaVO){
				for(ConciliacionCarteraVO baseCarteraVO:listaCarteraBaseVO){
					if(baseCarteraVO.equalsDerechos(diferenciaCarteraVO)){
						diferenciaCarteraVO.setTipoValor(baseCarteraVO.getTipoValor());
						diferenciaCarteraVO.setTipoInversion(baseCarteraVO.getTipoInversion());
						LOGGER.debug("******entro equals");
						LOGGER.debug("******diferenciaCartera =  " + diferenciaCarteraVO  );
						LOGGER.debug("******baseCarteraVO =  " + baseCarteraVO  );
					}else {
						LOGGER.debug("******diferenciaCartera =  " + diferenciaCarteraVO  );
						LOGGER.debug("******baseCarteraVO =  " + baseCarteraVO  );
					}
				}
			nuevaListaCarteraDiferenciaVO.add(diferenciaCarteraVO);
		}

		return nuevaListaCarteraDiferenciaVO;
	}

}
