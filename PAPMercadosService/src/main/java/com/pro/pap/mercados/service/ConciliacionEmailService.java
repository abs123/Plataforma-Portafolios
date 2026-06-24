package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

public interface ConciliacionEmailService  extends Runnable{

	void sendEmailByEventoCorreo(Integer idEvento, Map<String, String> mapaParametros, String to, String cc);

	void setData(Integer idEvento, Map<String, String> mapaParametros, String to, String cc);

	void sendEmailByEventoCorreo(Integer idEvento, Map<String, String> mapaParametros, String to, String cc, byte[] adjunto, String nombreAdjunto);

	public void setName(String name);
	
	public void setPortafolios (List<Portafolio> portafolios);
	

	void setData(Integer idEvento, Map<String, String> mapaParametros, String to, String cc, String nombreAdjunto,
			List<ConciliacionCarteraVO> concil1, List<ConciliacionCarteraVO> concil2,
			List<ConciliacionCarteraVO> concil3, List<ConciliacionCarteraVO> concil4, 
			Date fechaTe, Date fechaTeMenosUno,
			List<ConciliacionCarteraVO> carteraCovafTeMenosUnoDesagrupado_1, List<ConciliacionCarteraVO> derechosCustodioTe_1, List<ConciliacionCarteraVO> movimieCovafTeMenosUno_1, List<ConciliacionCarteraVO> movimientosPlataformTeDesagrupado_1, List<ConciliacionCarteraVO> carteraCovafTe_1,
			List<ConciliacionCarteraVO> carteraCovafTe_2, List<ConciliacionCarteraVO> movimieCovafTeDesAgrupado_2, List<ConciliacionCarteraVO> positionCovafTeMasUno_2, 
			List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_4, List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_4,
			List<ConciliacionCarteraVO> movimieCovafTeMenosUno_3, List<ConciliacionCarteraVO> movimientosCustodioTe_3
			);
	
}
