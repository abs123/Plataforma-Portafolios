package com.pro.pap.mercados.service.impl;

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
import com.pro.pap.mercados.service.ConciliacionCovafEmailService;
import com.pro.pap.mercados.service.ConciliacionCovafService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.service.util.ConciliacionComparator;
import com.pro.pap.mercados.vo.BitacoraConciliacionValoresVO;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

@Service
@Transactional
public class ConciliacionCovafServiceImpl extends BaseServiceImpl<ConciliacionCarteraVO>  
implements ConciliacionCovafService  {

	private final Logger LOGGER = LoggerFactory.getLogger(ConciliacionCovafServiceImpl.class);
	private final String NO_HAY_INFORMACION = "NO HAY INFORMACIÓN";

	public ConciliacionCovafServiceImpl() {
		super(ConciliacionCarteraVO.class);
	}

	@Autowired
	private ConciliacionCarteraDAO conciliacionCarteraDAO;

	@Autowired
	private MovimientosCovafService movimientosCovafService;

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
	private ConciliacionCovafEmailService conciliacionCovafEmailService;
	
	@Autowired
	private PapParametrosSistemaService papParametrosSistemaService;

	@Autowired
	private LoadProperties loadProperties;

	@Autowired
	private MovimientosCustodioService movimientosCustodioService;
	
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
	public BitacoraConciliacionValoresVO generarConciliacionCovaf(String usuarioEjecuta, Date fechaTe, String usuario, String comentario,
			List<ConciliacionCarteraVO> movimietosPositionTeso_4, List<ConciliacionCarteraVO> movimientosPAI_4) throws Exception {
		SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyy-MM-dd", new Locale("es","MX"));

		LOGGER.info("entra a generar 0");
		
		
		StringBuffer sb = new StringBuffer();
		Boolean enviarEmailSoporte = false;
		Long startTime = new Date().getTime();
		Long endTime = new Date().getTime();
		Date fechaTeMenosUno = papParametrosSistemaService.getFechaHabilAnterior(fechaTe);
		ConciliacionComparator comparador = new ConciliacionComparator();
		Boolean concilUnoTieneError = new Boolean(false), concilDosTieneError = new Boolean(false), concilTreTieneError = new Boolean(false), concilCuaTieneError = new Boolean(false);

		//conciliacion uno
		List<ConciliacionCarteraVO> carteraCovafTeMenosUno_1 = carteraCovafService.getCartera24ByFechaArchivo(fechaTeMenosUno);
		Collections.sort(carteraCovafTeMenosUno_1, comparador);

		List<ConciliacionCarteraVO> carteraCovafTeMenosUnoDesagrupado_1 = carteraCovafService.getCartera24DesagrupadoByFechaArchivo(fechaTeMenosUno);
		Collections.sort(carteraCovafTeMenosUnoDesagrupado_1, comparador);
		if(carteraCovafTeMenosUnoDesagrupado_1.isEmpty())
			carteraCovafTeMenosUnoDesagrupado_1.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "CARTERA COVAF TE -1", HSSFColor.HSSFColorPredefined.RED.getIndex() ));
		
		List<ConciliacionCarteraVO> derechosCustodioTe_1 = movimientosCustodioService.getMovimientosByFechaArchivo(fechaTe);
		Collections.sort(derechosCustodioTe_1, comparador);
		
		List<ConciliacionCarteraVO> movimieCovafTeMenosUno_1 = movimientosCovafService.getMovimientosAgrupadoByFechaArchivo(fechaTeMenosUno);
		Collections.sort(movimieCovafTeMenosUno_1, comparador);
		List<ConciliacionCarteraVO> movimientosPlataformTe_1 = movimientosPlataformaService.findMovimientosByFechaOperacion(fechaTe);
		Collections.sort(movimientosPlataformTe_1, comparador);

		List<ConciliacionCarteraVO> movimientosPlataformTeDesagrupado_1 = movimientosPlataformaService.findDesAgrupadosByFechaOperacion(fechaTe);
		Collections.sort(movimientosPlataformTeDesagrupado_1, comparador);
		if(movimientosPlataformTeDesagrupado_1.isEmpty())
			movimientosPlataformTeDesagrupado_1.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "MOVIMIENTOS PLATAFORMA TE", HSSFColor.HSSFColorPredefined.RED.getIndex()));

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
		Collections.sort(movimietosPositionTeso_4, comparador);

		Collections.sort(movimientosPAI_4, comparador);

		List<ConciliacionCarteraVO> concil1 = this.getConciliacionUno(carteraCovafTeMenosUno_1, derechosCustodioTe_1, movimieCovafTeMenosUno_1, movimientosPlataformTe_1, carteraCovafTe_1, comparador);

		List<ConciliacionCarteraVO> concil2 = this.getConciliacionDos(carteraCovafTe_2, movimieCovafTe_2, positionCovafTe_2, comparador);

		List<ConciliacionCarteraVO> concil3 = this.getConciliacionTres(carteraLiquidadaCustodioTe_3, carteraLiquidadaCovafTe_3, comparador);

		List<ConciliacionCarteraVO> concil4 = this.getConciliacionCuatro(movimietosPositionTeso_4, movimientosPAI_4, comparador);

		concilUnoTieneError = this.verificarDatos(concil1, "concil1") || carteraCovafService.existenMasDeDosMovimientosByFechaArchivo(fechaTe);
		concilDosTieneError = this.verificarDatos(concil2, "concil2");
		concilTreTieneError = this.verificarDatos(concil3, "concil3");
		concilCuaTieneError = this.verificarDatos(concil4, "concil4");

		SimpleDateFormat sdfYYYY = new SimpleDateFormat("yyyy");
		SimpleDateFormat sdfMM = new SimpleDateFormat("MM");
		SimpleDateFormat sdfDD = new SimpleDateFormat("dd");

		LOGGER.info("entra a generar 6");
		String nombreArchivo = loadProperties.getProperty("dropbox", "drbx.conciliacion.covaf.nombre").replace("@@yyyy@@", sdfYYYY.format(fechaTe)).replace("@@mm@@", sdfMM.format(fechaTe)).replace("@@dd@@", sdfDD.format(fechaTe));

		if(concilUnoTieneError || concilDosTieneError || concilTreTieneError || concilCuaTieneError){
			sb.append(" Se genera conciliación de manera INCORRECTA, con fecha: " + formatoFecha.format(fechaTe) );

			LOGGER.info(sb.toString());
		}else{
			sb.append(" Se genera conciliación de manera CORRECTA, con fecha: " + formatoFecha.format(fechaTe) );
			LOGGER.info(sb.toString());
		}

		endTime = new Date().getTime();

		this.enviarEmail(usuarioEjecuta, nombreArchivo, concilUnoTieneError, concilDosTieneError, concilTreTieneError, concilCuaTieneError, enviarEmailSoporte,
				concil1, concil2, concil3, concil4, 
				fechaTe, fechaTeMenosUno,
				carteraCovafTeMenosUnoDesagrupado_1, derechosCustodioTe_1, movimieCovafTeMenosUno_1, movimientosPlataformTeDesagrupado_1, carteraCovafTe_1,
				carteraCovafTe_2, movimieCovafTeDesAgrupado_2, positionCovafTe_2, 
				carteraLiquidadaCustodioTe_3, carteraLiquidadaCovafTe_3,
				movimietosPositionTeso_4, movimientosPAI_4);

		endTime = new Date().getTime();

		if(((endTime - startTime ) < 9000)){
			LOGGER.info(" Esperando ..................................................................................................................................." + (9000 - (endTime - startTime )) );
			try{
				Thread.sleep(9000 - (endTime - startTime ));
			}catch(InterruptedException ie){

			}
		}

		LOGGER.info("  temina ------------------------------------->  = " + (endTime - startTime )/1000 + " segundos ");
		return null;
	}


	private List<ConciliacionCarteraVO>  eliminarDuplicados(List<ConciliacionCarteraVO> movimientos){
		List<ConciliacionCarteraVO> movimientosNew = new ArrayList<ConciliacionCarteraVO>();
		Set<ConciliacionCarteraVO> movimientosNewTemp = new TreeSet<ConciliacionCarteraVO>();

		if(movimientos != null && movimientos.size()>0)
			for(ConciliacionCarteraVO  conciliacionCarteraVO:movimientos){

				if(!movimientosNewTemp.add(conciliacionCarteraVO)){
					ConciliacionCarteraVO conciliacionCarteraVOTemp = movimientosNew.get(movimientosNew.size()-1);
					if(conciliacionCarteraVO.getOperacion().equalsIgnoreCase("Venta")){
						movimientosNew.remove(movimientosNew.size()-1);
						movimientosNew.add(conciliacionCarteraVO);
					}else if(conciliacionCarteraVOTemp.getOperacion().equalsIgnoreCase("Venta")){
						LOGGER.info(" ------------------------------------->   ya se agrego  ");
					}
				}else{
					movimientosNew.add(conciliacionCarteraVO);
				}
			}

		return movimientosNew;
	}
	private Boolean verificarDatos(List<ConciliacionCarteraVO> concil, String nueroConciliacion){
		Boolean tieneError = false;
		if(concil != null && !concil.isEmpty()){
			if(concil.get(0).getFondo() != null && concil.get(0).getFondo().equalsIgnoreCase(NO_HAY_INFORMACION)){
				tieneError = true;
			}else{
				for(ConciliacionCarteraVO conciliacionCarteraVO:concil){

					if(conciliacionCarteraVO.getTipoInversion() == null){
						if(conciliacionCarteraVO.getConcilEmisora() != null && conciliacionCarteraVO.getConcilEmisora().equals("BACOMER")){
							conciliacionCarteraVO.setBackGroundColor(HSSFColor.HSSFColorPredefined.SEA_GREEN.getIndex());
							conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.YELLOW.getIndex());
						}
					}else if(conciliacionCarteraVO.getTipoInversion().equals("")){
						if(conciliacionCarteraVO.getEmisora() != null ){
							if( conciliacionCarteraVO.getEmisora().equals("ABNGOA")|| conciliacionCarteraVO.getEmisora().equals("UNIFIN")){
								conciliacionCarteraVO.setBackGroundColor(HSSFColor.HSSFColorPredefined.SEA_GREEN.getIndex());
								conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.YELLOW.getIndex());
							}else{
								if(this.verificarTitulos(conciliacionCarteraVO) && !tieneError)
									tieneError = true;
							}
						}
					}else if(conciliacionCarteraVO.getTipoInversion() != null && conciliacionCarteraVO.getTipoInversion().equalsIgnoreCase("D")){
						if(this.verificarTitulos(conciliacionCarteraVO) && !tieneError)
							tieneError = true;
					}

				}
			}
		}
		LOGGER.info("   ---------------> tieneError = " + tieneError + " nueroConciliacion = " + nueroConciliacion);

		return tieneError;
	}

	private Boolean verificarTitulos(ConciliacionCarteraVO conciliacionCarteraVO){
		Boolean tieneError = false;

		if(conciliacionCarteraVO.getTitulosTotal() == null || conciliacionCarteraVO.getConcilTitulos() == null){
			if(!(conciliacionCarteraVO.getEmisora() != null && conciliacionCarteraVO.getTitulosTotal() == 0 )){
				LOGGER.info(conciliacionCarteraVO.toString());

				tieneError = true;
				conciliacionCarteraVO.setBackGroundColor(HSSFColor.HSSFColorPredefined.YELLOW.getIndex());
				conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.RED.getIndex());
				conciliacionCarteraVO.setObservacion("DIFERENCIA");
				LOGGER.debug(conciliacionCarteraVO.toString() + " conciliacionCarteraVO.getTitulos() = " + conciliacionCarteraVO.getTitulos() + " conciliacionCarteraVO.getConcilTitulos() = " + conciliacionCarteraVO.getConcilTitulos() + " ---------------> tieneError = " + tieneError);

			}
		}else if(conciliacionCarteraVO.getTitulosTotal().doubleValue() != conciliacionCarteraVO.getConcilTitulos().doubleValue()){

			Double valor = conciliacionCarteraVO.getTitulosTotal().doubleValue() - conciliacionCarteraVO.getConcilTitulos().doubleValue();
			valor = Math.abs(valor);
			if(valor > 1){
				tieneError = true;
				conciliacionCarteraVO.setBackGroundColor(HSSFColor.HSSFColorPredefined.YELLOW.getIndex());
				conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.RED.getIndex());
				conciliacionCarteraVO.setObservacion("DIFERENCIA");
				LOGGER.debug(conciliacionCarteraVO.toString() + " conciliacionCarteraVO.getTitulos() = " + conciliacionCarteraVO.getTitulos() + " conciliacionCarteraVO.getConcilTitulos() = " + conciliacionCarteraVO.getConcilTitulos() + " ---------------> tieneError = " + tieneError);
			}
		}
		return tieneError;
	}

	private void enviarEmail(String usuarioEjecuta, String nombreArchivo, 
			Boolean concilUnoTieneError, Boolean concilDosTieneError, Boolean concilTresTieneError, Boolean concilCuatroTieneError, Boolean enviarEmailSoporte,
			List<ConciliacionCarteraVO> concil1, List<ConciliacionCarteraVO> concil2, List<ConciliacionCarteraVO> concil3, List<ConciliacionCarteraVO> concil4, 
			Date fechaTe, Date fechaTeMenosUno, 
			List<ConciliacionCarteraVO> carteraCovafTeMenosUnoDesagrupado_1, List<ConciliacionCarteraVO> derechosCustodioTe_1, List<ConciliacionCarteraVO> movimieCovafTeMenosUno_1, List<ConciliacionCarteraVO> movimientosPlataformTeDesagrupado_1, List<ConciliacionCarteraVO> carteraCovafTe_1,
			List<ConciliacionCarteraVO> carteraCovafTe_2, List<ConciliacionCarteraVO> movimieCovafTeDesAgrupado_2, List<ConciliacionCarteraVO> positionCovafTeMasUno_2, 
			List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3, List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3,
			List<ConciliacionCarteraVO> movimietosPositionTeso_4, List<ConciliacionCarteraVO> movimientosPAI_4
			){
		SimpleDateFormat sdfYYYYMMDD = new SimpleDateFormat("yyyy-MM-dd");
		Map<String, String> mapaParametros = new HashMap<String , String>();
		mapaParametros.put("fecha", sdfYYYYMMDD.format(fechaTe));
		mapaParametros.put("nombreArchivo", nombreArchivo);
		mapaParametros.put("ejecuta", usuarioEjecuta);
		mapaParametros.put("concilUnoTieneError", !concilUnoTieneError ? "OK" : "ERROR");
		mapaParametros.put("concilDosTieneError", !concilDosTieneError ? "OK" : "ERROR");
		mapaParametros.put("concilTresTieneError", !concilTresTieneError ? "OK" : "ERROR");
		mapaParametros.put("concilCuatroTieneError", !concilCuatroTieneError ? "OK" : "ERROR");
		String cuentaSoporte = null;


		if(concilUnoTieneError || concilDosTieneError || concilTresTieneError || concilCuatroTieneError){
			mapaParametros.put("concilConError", "erronea");
		}else{
			mapaParametros.put("concilConError", "correcta");
		}

		conciliacionCovafEmailService.setData(EmailService.CONCILIACION_COVAF, mapaParametros, cuentaSoporte, null, nombreArchivo, 
				concil1, concil2, concil3, concil4, 
				fechaTe, fechaTeMenosUno,
				carteraCovafTeMenosUnoDesagrupado_1, derechosCustodioTe_1, movimieCovafTeMenosUno_1, movimientosPlataformTeDesagrupado_1, carteraCovafTe_1,
				carteraCovafTe_2, movimieCovafTeDesAgrupado_2, positionCovafTeMasUno_2, 
				carteraLiquidadaCustodioTe_3, carteraLiquidadaCovafTe_3,
				movimietosPositionTeso_4, movimientosPAI_4);

		conciliacionCovafEmailService.setName("ConciliacionCovafEmailService");

		Thread thread = new Thread(conciliacionCovafEmailService, "ConciliacionCovafEmailService");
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

		listaConciliacionCarte = this.getConciliacionCovafDerechos(carteraCovafTeMenosUno_1, movimieCovafTeMenosUno_1, "covaf");

		Collections.sort(listaConciliacionCarte, comparador);


		listaConciliacionCarte = this.getConciliacionCovafDerechos(listaConciliacionCarte, derechosCustodioTe_1, "derechos");

		Collections.sort(listaConciliacionCarte, comparador);

		listaConciliacionCarte = this.comparar(listaConciliacionCarte, carteraCovafTe_1);

		if(nohayInfo1)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "CARTERA COVAF TE -1", HSSFColor.HSSFColorPredefined.RED.getIndex()));

		if(nohayInfo4)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "CARTERA COVAF TE", HSSFColor.HSSFColorPredefined.RED.getIndex()));

		LOGGER.info("termine");

		return listaConciliacionCarte;
	}

	private List<ConciliacionCarteraVO> getConciliacionDos(List<ConciliacionCarteraVO> carteraCovafTe, List<ConciliacionCarteraVO> movimieCovafTe, 
			List<ConciliacionCarteraVO> positionCovafTe, ConciliacionComparator comparador) {
		boolean nohayInfo1 = carteraCovafTe.isEmpty() ? true : false;
		boolean nohayInfo3 = positionCovafTe.isEmpty() ? true : false;

		List<ConciliacionCarteraVO> listaConciliacionCarte = null;

		listaConciliacionCarte = this.getConciliacion(carteraCovafTe, movimieCovafTe, "covaf");

		Collections.sort(listaConciliacionCarte, comparador);

		listaConciliacionCarte = this.comparar(listaConciliacionCarte, positionCovafTe);

		if(nohayInfo1)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "CARTERA COVAF TE", HSSFColor.HSSFColorPredefined.RED.getIndex()));
		if(nohayInfo3)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "MOVIMIENTOS POSITION TE", HSSFColor.HSSFColorPredefined.RED.getIndex()));

		LOGGER.info("termine");

		return listaConciliacionCarte;
	}

	private List<ConciliacionCarteraVO> getConciliacionTres(List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3, List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3,
			ConciliacionComparator comparador) {
		boolean nohayInfo1 = carteraLiquidadaCustodioTe_3.isEmpty() ? true : false;
		boolean nohayInfo2 = carteraLiquidadaCovafTe_3.isEmpty() ? true : false;

		List<ConciliacionCarteraVO> listaConciliacionCarte = null;

		listaConciliacionCarte = this.comparar(carteraLiquidadaCustodioTe_3, carteraLiquidadaCovafTe_3);

		if(nohayInfo1)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "CARTERA LIQUIDADA CUSTODIO TE -1", HSSFColor.HSSFColorPredefined.RED.getIndex()));
		if(nohayInfo2)
			listaConciliacionCarte.add(0, new ConciliacionCarteraVO(NO_HAY_INFORMACION, "CARTERA LIQUIDADA COVAF TE", HSSFColor.HSSFColorPredefined.RED.getIndex()));


		LOGGER.info("termine");

		return listaConciliacionCarte;
	}

	private List<ConciliacionCarteraVO> getConciliacionCuatro(List<ConciliacionCarteraVO> movimietosPositionTeso_4, 
			List<ConciliacionCarteraVO> movimientosPAI_4, ConciliacionComparator comparador) {

		List<ConciliacionCarteraVO> listaConciliacionCarte = null;

		listaConciliacionCarte = this.comparar(movimietosPositionTeso_4, movimientosPAI_4);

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
						conciliacionCarteraVO.setObservacion("Compra");
					}else if(destino.equalsIgnoreCase("pap")){

						conciliacionCarteraVO.setPapCompras(movimieDifeVO.getTitulos());
						conciliacionCarteraVO.setTitulosTotal( movimieDifeVO.getTitulos());
						conciliacionCarteraVO.setTitulos(0D);

						conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.GREEN.getIndex());
						conciliacionCarteraVO.setTitulos(0D);
						conciliacionCarteraVO.setObservacion("Compra");

						LOGGER.debug(" pap compra mayor = "  + conciliacionCarteraVO );
					}
					agregar = true;
				}

				LOGGER.info("agregar = " + agregar + " mayor = "  + carteraBaseVO + " = " + movimieDifeVO);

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
		conciliacionCarteraVO.setColor(color);

	}

	private void actualizaDatosDifeCartera(ConciliacionCarteraVO conciliacionCarteraVO, ConciliacionCarteraVO movimieDifeVO, short color){

		conciliacionCarteraVO.setConcilTitulos( movimieDifeVO.getTitulos());
		conciliacionCarteraVO.setConcilFondo(movimieDifeVO.getFondo());
		conciliacionCarteraVO.setConcilTipoInversion(movimieDifeVO.getTipoInversion());
		conciliacionCarteraVO.setConcilTipoValor(movimieDifeVO.getTipoValor());
		conciliacionCarteraVO.setConcilEmisora(movimieDifeVO.getEmisora());
		conciliacionCarteraVO.setConcilSerie(movimieDifeVO.getSerie());
		conciliacionCarteraVO.setColor(color);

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
				LOGGER.debug("carteraBaseVO = " + carteraBaseVO + " movimieDifeVO = "  + movimieDifeVO );
			}else if(carteraBaseVO == null &&  movimieDifeVO != null){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosDifeCartera(conciliacionCarteraVO, movimieDifeVO, true);

				if(indiceDife <= listaCarteraDiferenciaVO.size()  ){
					indiceDife++;
				}
			}else if(carteraBaseVO != null && movimieDifeVO == null){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, carteraBaseVO, true);

				if(indiceBase <= listaCarteraBaseVO.size()  ){
					indiceBase++;
				}
			} else if(carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) < 0){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, carteraBaseVO, true);
//				if(conciliacionCarteraVO.getObservacion() != null && this.aplicacionDerechos(conciliacionCarteraVO.getObservacion()))
//					conciliacionCarteraVO.setConcilTitulos(conciliacionCarteraVO.getTitulos());

				LOGGER.debug("k = " + k + " menor = "  + carteraBaseVO + " = " + movimieDifeVO);

				if(indiceBase <= listaCarteraBaseVO.size()  ){
					indiceBase++;
				}
			}else if(carteraBaseVO != null && carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) == 0){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosBaseCartera(conciliacionCarteraVO, carteraBaseVO, false);
				this.actualizaDatosDifeCartera(conciliacionCarteraVO, movimieDifeVO, false);

				LOGGER.debug("k = " + k + " igual = "  + carteraBaseVO + " = " + movimieDifeVO);

				if(carteraBaseVO.getColor() != movimieDifeVO.getColor()  ){
					if(HSSFColor.HSSFColorPredefined.BLACK.getIndex() != carteraBaseVO.getColor()  ){
						conciliacionCarteraVO.setColor(carteraBaseVO.getColor());
					}else if(HSSFColor.HSSFColorPredefined.BLACK.getIndex() != movimieDifeVO.getColor()  ){
						conciliacionCarteraVO.setColor(movimieDifeVO.getColor());
					}
				}
				if(indiceBase <= listaCarteraBaseVO.size() ){
					indiceBase++;
				}					
				if(indiceDife <= listaCarteraDiferenciaVO.size() ){
					indiceDife++;
				}
			} else if(carteraBaseVO != null &&  carteraBaseVO.toString().compareTo(movimieDifeVO.toString()) > 0 ){
				conciliacionCarteraVO = new ConciliacionCarteraVO();
				this.actualizaDatosDifeCartera(conciliacionCarteraVO, movimieDifeVO, true);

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

	private void actualizaDatosBaseCartera(ConciliacionCarteraVO conciliacionCarteraVO, ConciliacionCarteraVO carteraBaseVO, boolean cambiarColor){

		conciliacionCarteraVO.setFondo(carteraBaseVO.getFondo());
		conciliacionCarteraVO.setTipoInversion(carteraBaseVO.getTipoInversion());
		conciliacionCarteraVO.setTipoValor(carteraBaseVO.getTipoValor());
		conciliacionCarteraVO.setEmisora(carteraBaseVO.getEmisora());
		conciliacionCarteraVO.setSerie(carteraBaseVO.getSerie());
		conciliacionCarteraVO.setTitulos(carteraBaseVO.getTitulos());

		conciliacionCarteraVO.setPapCompras(carteraBaseVO.getPapCompras());
		conciliacionCarteraVO.setPapVentas(carteraBaseVO.getPapVentas());
		conciliacionCarteraVO.setDescripcionMovimentoCovaf(carteraBaseVO.getDescripcionMovimentoCovaf());
		conciliacionCarteraVO.setDescripcionDerecho(carteraBaseVO.getDescripcionDerecho());

		conciliacionCarteraVO.setObservacion(carteraBaseVO.getObservacion());

		if(cambiarColor && HSSFColor.HSSFColorPredefined.BLACK.getIndex() == carteraBaseVO.getColor() ){
			conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.RED.getIndex());
		}else{
			conciliacionCarteraVO.setColor(carteraBaseVO.getColor());
		}

		if(carteraBaseVO.getTitulosTotal() != null)
			conciliacionCarteraVO.setTitulosTotal(carteraBaseVO.getTitulosTotal());
		else
			conciliacionCarteraVO.setTitulosTotal(carteraBaseVO.getTitulos());

	}

	private void actualizaDatosDifeCartera(ConciliacionCarteraVO conciliacionCarteraVO, ConciliacionCarteraVO movimieDifeVO, boolean cambiarColor){

		conciliacionCarteraVO.setConcilTitulos( movimieDifeVO.getTitulos());
		conciliacionCarteraVO.setConcilFondo(movimieDifeVO.getFondo());
		conciliacionCarteraVO.setConcilTipoInversion(movimieDifeVO.getTipoInversion());
		conciliacionCarteraVO.setConcilTipoValor(movimieDifeVO.getTipoValor());
		conciliacionCarteraVO.setConcilEmisora(movimieDifeVO.getEmisora());
		conciliacionCarteraVO.setConcilSerie(movimieDifeVO.getSerie());

		if(cambiarColor && HSSFColor.HSSFColorPredefined.BLACK.getIndex() == movimieDifeVO.getColor()  ){
			conciliacionCarteraVO.setColor(HSSFColor.HSSFColorPredefined.RED.getIndex());
		}else{
			conciliacionCarteraVO.setColor(movimieDifeVO.getColor());
		}

	}
	
	private List<ConciliacionCarteraVO> getListaDerechos(List<ConciliacionCarteraVO> listaCarteraBaseVO, List<ConciliacionCarteraVO> listaCarteraDiferenciaVO){

		List<ConciliacionCarteraVO> nuevaListaCarteraDiferenciaVO = new ArrayList<ConciliacionCarteraVO>();
		for(ConciliacionCarteraVO diferenciaCarteraVO:listaCarteraDiferenciaVO){
				for(ConciliacionCarteraVO baseCarteraVO:listaCarteraBaseVO){
					if(baseCarteraVO.equalsDerechos(diferenciaCarteraVO)){
						diferenciaCarteraVO.setTipoValor(baseCarteraVO.getTipoValor());
						diferenciaCarteraVO.setTipoInversion(baseCarteraVO.getTipoInversion());
					}
				}
			nuevaListaCarteraDiferenciaVO.add(diferenciaCarteraVO);
		}

		return nuevaListaCarteraDiferenciaVO;
	}
}
