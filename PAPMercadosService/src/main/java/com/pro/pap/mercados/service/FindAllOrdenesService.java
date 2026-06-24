package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.BitacoraOperaciones;
import com.pro.pap.mercados.vo.ArchivoMejorEjecucionVO;
import com.pro.pap.mercados.vo.BitacoraOperacionesVO;
import com.pro.pap.mercados.vo.ComentariosMejorEjecucionVO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

public interface FindAllOrdenesService {

	List<BitacoraOperacionesVO> findAllOrdenes(BitacoraOperacionesVO objBitacoraOperacionesVO);

	List<ComentariosMejorEjecucionVO> obtenerListaComentarioMejorEjecucion(Long idOrdenCrims);

	List<ArchivoMejorEjecucionVO> obtenerListaArchivosMejorEjecucion(Long idOrdenCrims);

	List<BitacoraOperacionesVO> obtenerOrdenesFechaLiquidacion(Date fechaLiquidacion,Byte idEstatus);

	Boolean habilitarOrden(List<BitacoraOperacionesVO> lstBitacoraVO,String usuario);

	List<BitacoraOperacionesVO> obtenerLog(Long idOrdenCrims);



	
	

}
