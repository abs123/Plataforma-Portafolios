package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.pro.pap.mercados.entity.BitacoraOperaciones;
import com.pro.pap.mercados.entity.PortafolioMovimiento;

public interface PortafolioMovimientoDAO {

	List<PortafolioMovimiento> getMovimientosByFechaOperacion(Date fechaOperacion);
	
	List<PortafolioMovimiento> getMovimientosByFechaOperacionAndStatus(Date fechaOperacion, String status, String usuario);
	
	PortafolioMovimiento getMovimientosById(Long id);
	
	Boolean actualizaMonto(Long id, Double monto, Double precioLimpio, String status);

	List<PortafolioMovimiento> getMovimientosDesAgrupadosByFechaOperacion(Date fechaOperacion);

	List<PortafolioMovimiento> getMovimientosByFiltro(Map<String, Object> parametros);

	Long contar(Map<String, Object> parametros);

	void guardarMovimiento(PortafolioMovimiento portafolioMovimiento);

	void borrarMovimiento(PortafolioMovimiento portafolioMovimiento);

	List<PortafolioMovimiento> getMovimientosByFechaOperacionAndFondo(Date fechaOperacion, String fondo);

	PortafolioMovimiento findByFechaOperacionAndIdCRIMS(Date fechaOperacion, Long idCRIMS);

	PortafolioMovimiento findByFechaOperacionAndReferencia(Date fechaOperacion, String referencia);

	PortafolioMovimiento findByFolioCustodio(String folioCustodio);

	List<PortafolioMovimiento> findByFechaOperacionAndTipoMovimientoAndSubtipoInAndModuloAndStatusIn(Date fechaOperacion,
			String tipoMovimiento, List<String> subtipo, Integer modulo, List<String> status);

	Boolean actualizaEstatus(Long id, String status, String folioCustodio, String cajonOrigen, String cajonDestino,
			String contraparte, String tipoOperacionCustodio);
	
	public Boolean actualizaURLXId(Long id, String urlcartaconfirmacion);
	
	public Boolean actualizaEstatusXId(Long id, String estatus) ;
	
	public PortafolioMovimiento obtenerPortafolioMovimientoXId(Long id);

	PortafolioMovimiento findByIdCRIMS(Long idCRIMS);
	
	Boolean existePortafolioMovimientoIdCrims(Long idCRIMS);

	List<PortafolioMovimiento> obtenerListaMovimientos(String cvePortafolio);
	
	public List<PortafolioMovimiento> obtenerListaTodosMovimientos() ;
	
	List<PortafolioMovimiento> obtenerListaBlotter(String cvePortafolio);

	List<PortafolioMovimiento> obtenerListaBlotterFV(String cvePortafolio,Date fechaOperacion);

	List<PortafolioMovimiento> obtenerListaBlotterFL(String cvePortafolio,Date fechaLiquidacion);


	List<PortafolioMovimiento> obtenerListaTodosMovimientosFO(Date fechaOperacion);

	List<PortafolioMovimiento> obtenerListaMovimientosFO(String cvePortafolio, Date fechaOperacion);

	List<PortafolioMovimiento> obtenerListaTodosMovimientosFL(Date fechaLiq);

	List<PortafolioMovimiento> obtenerListaMovimientosFL(String cvePortafolio, Date fechaLiq);

	List<PortafolioMovimiento> obtenerListaTodosMovimientosFV(Date fechaVencimiento);

	List<PortafolioMovimiento> obtenerListaMovimientosFV(String cvePortafolio, Date fechaVencimiento);

	List<PortafolioMovimiento> obtenerListaBlotterFO(String cvePortafolio, Date fechaOperacion);


	List<PortafolioMovimiento> findAll();

	void updateCustodio(String status,String folioCustodio,Long id);

	List<PortafolioMovimiento> getAllPortafolioMovimientosMod3() throws Exception;

	List<PortafolioMovimiento> getAllPortafolioMovimientosMod1() throws Exception;

	List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosMod7() throws Exception;

	List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosAimMod8() throws Exception;

	List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosAimMod20() throws Exception;

	List<PortafolioMovimiento> getAllPortafolioMovimientosModEfect() throws Exception;

	List<PortafolioMovimiento>getAllPrestamoValores(Date fechaSistema) throws Exception;

	List<PortafolioMovimiento> getAllGarantiaPrestamoValores(Date fechaSistema) throws Exception;

	List<PortafolioMovimiento> actualizarTitulos(Map<String, Double> mapaPrecios) throws Exception;

	List<PortafolioMovimiento> buscarStatus(Date fechaOperacion,Integer modulo,String status);

	void actualizarTitulosCompletarEfectivo(Map<String, Double> mapaPrecios, PortafolioMovimiento portafolioMovimiento)
			throws Exception;

	PortafolioMovimiento obtenerPortafolioMovimientoAgrupado (Long idOperacionCrims)throws Exception;
	
}
