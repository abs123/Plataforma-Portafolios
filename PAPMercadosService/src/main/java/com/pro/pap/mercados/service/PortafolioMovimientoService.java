package com.pro.pap.mercados.service;


import java.util.Date;
import java.util.List;
import java.util.Map;


import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

public interface PortafolioMovimientoService {
	
	PortafolioMovimiento saveMovimiento(PortafolioMovimiento port);
	
	Long contar(Map<String, Object> parametros);
	
	String creaCadenaEfectivoCustodio(Boolean origenChequera, Boolean destinoChequera, Date fechaSistema, String referencia,
			Date fechaConcertacion, Date fechaLiquidacion, String idContraparteCustodio, Double monto, String moneda,
			String beneficiario, String cuentaOrigen, String cuentaDestino, String chequeraOrigen,
			String chequeraDestino, String comentarios, PortafolioMovimiento portafolioMovimiento);
	
	public void deletePortafolioMovimiento(Long id);
	
	
	
	List<PortafolioMovimiento> findAllEnvioCovafEfectivo(Date fechaOperacion);

	List<PortafolioMovimiento> findAllEnvioCovafModulo1(Date fechaOperacion);
	
	List<PortafolioMovimiento> findAllEnvioCovafModulo3(Date fechaOperacion);
	
	List<PortafolioMovimientoVO> findByFechaOperacion(Date fechaOperacion);
	
	List<PortafolioMovimientoVO> findByFechaOperacionAndFondo(Date fechaOperacion, String fondo);

	PortafolioMovimiento findByFechaOperacionAndIdCRIMS(Date fechaOperacion, Long idCRIMS);

	PortafolioMovimiento findByFechaOperacionAndReferencia(Date fechaOperacion, String referencia);	
	
	List<PortafolioMovimientoVO> findByFechaOperacionAndStatusAndUsuario(Date fechaOperacion, String status, String usuario);

	List<PortafolioMovimientoVO> findByFechaOperacionAndTipoMovimientoAndSubtipoInAndModuloAndStatusIn(Date fechaOperacion,
			String tipoMovimiento, List<String> subTipo, Integer modulo, List<String> status);

	List<PortafolioMovimientoVO> findByFiltro(Map<String, Object> parametros);

	PortafolioMovimiento findByFolioCustodio(String folioCustodio);
	
	PortafolioMovimiento findById(Long id);

	PortafolioMovimiento findByIdCrims(Long idCRIMS);

	List<ConciliacionCarteraVO> findDesAgrupadosByFechaOperacion(Date fechaOperacion);

	List<ConciliacionCarteraVO> findMovimientosByFechaOperacion(Date fechaOperacion);

	PortafolioMovimiento creaOperacionEfectivoV2(PortafolioMovimiento portafolioMovimiento, String usuarioCustodio);

	void autorizarCancelarOperacion(PortafolioMovimientoVO movimientoVO, String usuarioCustodio);

	PortafolioMovimientoVO findVOById(Long id);
	
	PortafolioMovimiento creaOperacionValoresV2(PortafolioMovimiento portafolioMovimiento, String cadenaCustodio, String usuarioCustodio);

	Boolean actualizaEstatus(Long id, String status, String folioCustodio, String cajonOrigen, String cajonDestino,
			String contraparte, String tipoOperacionCustodio);

	String creaCadenaValoresCustodio(String rutaSalida, String rutaTemplate, String tipoOperacion, String tv,
			String emisora, String serie, Date fechaVencimiento, String moneda, Double titulos, Double monto,
			Date fechaconcertacion, Date fechaLiquidacion, Double precioLimpio, Double precioSucio, String contraparte,
			Double tasa, Double montoNeto, Double comision, Double impuesto, Double montoTotal, String beneficiario,
			String cuenta, String orden, String custodio, String ctaCustodio, int difdias,
			PortafolioMovimiento portafolioMovimiento);

	void saveListaMovimientoVO(List<PortafolioMovimientoVO> listaPortafolioMovimientoVO);

	void saveMovimientoVO(PortafolioMovimientoVO portafolioMovimientoVO);
	
	void deleteListaMovimientoVO(List<PortafolioMovimientoVO> listaPortafolioMovimientoVO);

	void deleteMovimientoVO(PortafolioMovimientoVO portafolioMovimientoVO);
	
	Boolean existePortafolioMovimientoIdCrims(Long idCrims);

	List<PortafolioMovimientoVO> obtenerListaMovimientos(String cvePortafolio);
	
	int actualizarMovimientos (List<PortafolioMovimientoVO> listaPortafolioMovimientoVO);
	
	List<PortafolioMovimientoVO> obtenerBlotter(String cvePortafolio);
	List<PortafolioMovimientoVO> obtenerBlotterFV(String cvePortafolio,Date fechaOperacion);

	List<PortafolioMovimientoVO> obtenerBlotterFL(String cvePortafolio, Date fechaLiquidacion);

	List<PortafolioMovimientoVO> obtenerListaMovimientosFO(String cvePortafolio, Date fechaOperacion);

	List<PortafolioMovimientoVO> obtenerListaMovimientosFL(String cvePortafolio, Date fechaLiq);

	List<PortafolioMovimientoVO> obtenerListaMovimientosFV(String cvePortafolio, Date fechaVencimiento);

	List<PortafolioMovimientoVO> obtenerBlotterFO(String cvePortafolio, Date fechaOperacion);

	PortafolioMovimiento obtenerMovimientos(String referencia);

	List<PortafolioMovimiento> buscarStatus(Date fechaOperacion,Integer modulo,String status);

	PortafolioMovimiento obtenerPortafolioMovimientoAgrupado (Long idOperacionCrims)throws Exception;
	
	List<PortafolioMovimientoVO> obtenerListaPortafolioMovimientoXfecha (Date fechaOperacion, Integer ctArchCve ); 


}
