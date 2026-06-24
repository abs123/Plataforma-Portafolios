package com.pro.pap.mercados.service.impl;

import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Service;

import com.pro.email.serviceimpl.EmailServiceIml;
import com.pro.pap.mercados.service.ConciliacionCovafEmailService;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

@Service
@Qualifier(value="conciliacionCovafEmailServiceIml")
@Scope("prototype")
public class ConciliacionCovafEmailServiceIml extends EmailServiceIml implements  ConciliacionCovafEmailService {

	private final static Logger LOGGER = LoggerFactory.getLogger(ConciliacionCovafEmailServiceIml.class);

	List<ConciliacionCarteraVO> concil1;
	List<ConciliacionCarteraVO> concil2; 
	List<ConciliacionCarteraVO> concil3;
	List<ConciliacionCarteraVO> concil4;
	Date fechaTe;
	Date fechaTeMenosUno;
	List<ConciliacionCarteraVO> carteraCovafTeMenosUnoDesagrupado_1;
	List<ConciliacionCarteraVO> derechosCustodioTe_1;
	List<ConciliacionCarteraVO> movimieCovafTeMenosUno_1;
	List<ConciliacionCarteraVO> movimientosPlataformTeDesagrupado_1;
	List<ConciliacionCarteraVO> carteraCovafTe_1;
	List<ConciliacionCarteraVO> carteraCovafTe_2;
	List<ConciliacionCarteraVO> movimieCovafTeDesAgrupado_2; 
	List<ConciliacionCarteraVO> positionCovafTe_2;
	List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3;
	List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3;
	List<ConciliacionCarteraVO> movimietosPositionTeso_4; 
	List<ConciliacionCarteraVO> movimientosPAI_4;


	@Override
	public void setData(Integer idEvento, Map<String, String> mapaParametros, String to, String cc, String nombreAdjunto,
			List<ConciliacionCarteraVO> concil1, List<ConciliacionCarteraVO> concil2, List<ConciliacionCarteraVO> concil3, List<ConciliacionCarteraVO> concil4, 
			Date fechaTe, Date fechaTeMenosUno, 
			List<ConciliacionCarteraVO> carteraCovafTeMenosUnoDesagrupado_1, List<ConciliacionCarteraVO> derechosCustodioTe_1, List<ConciliacionCarteraVO> movimieCovafTeMenosUno_1, List<ConciliacionCarteraVO> movimientosPlataformTeDesagrupado_1, List<ConciliacionCarteraVO> carteraCovafTe_1,
			List<ConciliacionCarteraVO> carteraCovafTe_2, List<ConciliacionCarteraVO> movimieCovafTeDesAgrupado_2, List<ConciliacionCarteraVO> positionCovafTe_2, 
			List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3, List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3,
			List<ConciliacionCarteraVO> movimietosPositionTeso_4, List<ConciliacionCarteraVO> movimientosPAI_4){
		this.idEvento = idEvento;
		this.mapaParametros = mapaParametros;
		this.to = to;
		this.cc = cc;
		this.nombreAdjunto = nombreAdjunto;

		this.concil1 = concil1;
		this.concil2 = concil2; 
		this.concil3 = concil3; 
		this.concil4 = concil4; 
		this.fechaTe = fechaTe; 
		this.fechaTeMenosUno = fechaTeMenosUno; 
		this.carteraCovafTeMenosUnoDesagrupado_1 = carteraCovafTeMenosUnoDesagrupado_1; 
		this.derechosCustodioTe_1 = derechosCustodioTe_1;
		this.movimieCovafTeMenosUno_1 = movimieCovafTeMenosUno_1; 
		this.movimientosPlataformTeDesagrupado_1 = movimientosPlataformTeDesagrupado_1; 
		this.carteraCovafTe_1 = carteraCovafTe_1; 
		this.carteraCovafTe_2 = carteraCovafTe_2; 
		this.movimieCovafTeDesAgrupado_2 = movimieCovafTeDesAgrupado_2; 
		this.positionCovafTe_2 = positionCovafTe_2; 
		this.carteraLiquidadaCustodioTe_3 = carteraLiquidadaCustodioTe_3; 
		this.carteraLiquidadaCovafTe_3 = carteraLiquidadaCovafTe_3; 
		this.movimietosPositionTeso_4 = movimietosPositionTeso_4; 
		this.movimientosPAI_4 = movimientosPAI_4;  
	}

	@Override
	public void run() {
		LOGGER.info(Thread.currentThread().getName());
			ConciliacionCovafToExcelImpl conciliacionCovafToExcelImpl = new ConciliacionCovafToExcelImpl();
			try {
				adjunto = conciliacionCovafToExcelImpl.crearConciliacion(concil1, concil2, concil3, concil4, fechaTe, fechaTeMenosUno,
						carteraCovafTeMenosUnoDesagrupado_1, derechosCustodioTe_1, movimieCovafTeMenosUno_1, movimientosPlataformTeDesagrupado_1, carteraCovafTe_1,
						carteraCovafTe_2, movimieCovafTeDesAgrupado_2, positionCovafTe_2, 
						carteraLiquidadaCustodioTe_3, carteraLiquidadaCovafTe_3,
						movimietosPositionTeso_4, movimientosPAI_4,
						mapaParametros);
				
				String ruta  = ""; //loadProperties.getProperty("dropbox", "drbx.conciliacion.covaf.ruta") + nombreAdjunto;
				
				
				File temp =   new  File(ruta);
				if(!temp.exists()){
					FileUtils.writeByteArrayToFile(temp, adjunto);
				}else{
					temp.delete();
					FileUtils.writeByteArrayToFile(temp, adjunto);
				}
				
				super.setData(idEvento, mapaParametros, to, cc, adjunto, nombreAdjunto);
				super.run();
			} catch (Exception e) {
				e.printStackTrace();
			}

	}
	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

}
