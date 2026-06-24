
package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;


public interface ConciliacionCartera{
	
	public byte[] crearConciliacion( 
			List<ConciliacionCarteraVO> concil1, List<ConciliacionCarteraVO> concil2, List<ConciliacionCarteraVO> concil3, List<ConciliacionCarteraVO> concil4, 
			Date fechaTe, Date fechaTeMenosUno,
			List<ConciliacionCarteraVO> carteraCovafTeMenosUnoDesagrupado_1, List<ConciliacionCarteraVO> derechosCustodioTe_1, List<ConciliacionCarteraVO> movimieCovafTeMenosUno_1, List<ConciliacionCarteraVO> movimientosPlataformTeDesagrupado_1, List<ConciliacionCarteraVO> carteraCovafTe_1,
			List<ConciliacionCarteraVO> carteraCovafTe_2, List<ConciliacionCarteraVO> movimieCovafTeMenosUno_2, List<ConciliacionCarteraVO> positionCovafTeMasUno_2, 
			List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3, List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3,			
			List<ConciliacionCarteraVO> movimieCovafTeMenosUno_4, List<ConciliacionCarteraVO> movimientosCustodioTe_4,
			Map<String, String> mapaParametros, List<Portafolio> portafolios) throws Exception;

}
