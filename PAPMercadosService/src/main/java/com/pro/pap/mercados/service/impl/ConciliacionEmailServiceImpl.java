package com.pro.pap.mercados.service.impl;

import java.io.File;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.commons.io.FileUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.pro.email.serviceimpl.EmailServiceIml;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.ConciliacionCartera;
import com.pro.pap.mercados.service.ConciliacionEmailService;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

@Service
@Qualifier(value="conciliacionEmailServiceIml")
public class ConciliacionEmailServiceImpl extends EmailServiceIml implements  ConciliacionEmailService {

	private final static Logger LOGGER = LoggerFactory.getLogger(ConciliacionEmailServiceImpl.class);
	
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
	List<ConciliacionCarteraVO> movimieCovafTeMenosUno_4;
	List<ConciliacionCarteraVO> movimientosCustodioTe_4;
	List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3; 
	List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3;
	List<Portafolio> portafolios;

	@Autowired
	private ConciliacionCartera conciliacionCartera;

	@Override
	public void setData(Integer idEvento, Map<String, String> mapaParametros, String to, String cc, String nombreAdjunto,
			List<ConciliacionCarteraVO> concil1, List<ConciliacionCarteraVO> concil2, List<ConciliacionCarteraVO> concil3, List<ConciliacionCarteraVO> concil4, 
			Date fechaTe, Date fechaTeMenosUno, 
			List<ConciliacionCarteraVO> carteraCovafTeMenosUnoDesagrupado_1, List<ConciliacionCarteraVO> derechosCustodioTe_1, List<ConciliacionCarteraVO> movimieCovafTeMenosUno_1, List<ConciliacionCarteraVO> movimientosPlataformTeDesagrupado_1, List<ConciliacionCarteraVO> carteraCovafTe_1,
			List<ConciliacionCarteraVO> carteraCovafTe_2, List<ConciliacionCarteraVO> movimieCovafTeDesAgrupado_2, List<ConciliacionCarteraVO> positionCovafTe_2, 
			List<ConciliacionCarteraVO> movimieCovafTeMenosUno_4, List<ConciliacionCarteraVO> movimientosCustodioTe_4,
			List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3, List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3){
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
		this.movimieCovafTeMenosUno_4 = movimieCovafTeMenosUno_4; 
		this.movimientosCustodioTe_4 = movimientosCustodioTe_4; 
	}

	@Override
	public void run() {
		LOGGER.info(Thread.currentThread().getName());
			try {
				
				adjunto = conciliacionCartera.crearConciliacion(concil1, concil2, concil3, concil4, fechaTe, fechaTeMenosUno,
						carteraCovafTeMenosUnoDesagrupado_1, derechosCustodioTe_1, movimieCovafTeMenosUno_1, movimientosPlataformTeDesagrupado_1, carteraCovafTe_1,
						carteraCovafTe_2, movimieCovafTeDesAgrupado_2, positionCovafTe_2, 
						carteraLiquidadaCustodioTe_3, carteraLiquidadaCovafTe_3,
						movimieCovafTeMenosUno_4, movimientosCustodioTe_4,
						mapaParametros, portafolios);
				
				if(adjunto!= null) {
					try {
						LOGGER.info("se genera archivo para subir a repo la conciliacion");
						String ruta  =  System.getProperty("java.io.tmpdir"); 
						if(ruta != null && !ruta.substring(ruta.length()-1).equalsIgnoreCase(File.separator)) {
							ruta += File.separator; 
						}
						
						LOGGER.info("RutaLocal: " + ruta + nombreAdjunto);
						File archivoTemporal  =  new File(ruta + nombreAdjunto);
						FileUtils.writeByteArrayToFile(archivoTemporal, adjunto);
						LOGGER.info("Se genero archivo temporal de conciliacion" );
					}catch(Exception e) {
						LOGGER.error("Error al generar archivo local de conciliacion a partir de mapa de bits");
						LOGGER.error(e.toString());
						e.getStackTrace();
					}
				}else {
					LOGGER.info("no existen datos para generar conciliacion local");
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

	public void setPortafolios(List<Portafolio> portafolios) {
		this.portafolios = portafolios;
	}
	
	

}
