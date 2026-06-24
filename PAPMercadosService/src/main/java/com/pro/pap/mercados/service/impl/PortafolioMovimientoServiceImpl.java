package com.pro.pap.mercados.service.impl;

import java.math.BigInteger;
import java.net.URL;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.LoadProperties;
import com.pro.base.dto.BitacoraActividadVO;
import com.pro.base.entity.BitacoraActividadDetalle;
import com.pro.base.service.BitacoraActividadDetalleService;
import com.pro.base.service.BitacoraActividadService;
import com.pro.base.utils.StrSQLQuery;
import com.pro.pap.mercados.dao.PortafolioMovimientoDAO;
import com.pro.pap.mercados.dao.PortafolioMovimientoJPA;
import com.pro.pap.mercados.dao.util.UtilEncode;
import com.pro.pap.mercados.entity.PortafolioContrapartes;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.ModMovimientosPortafolioService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PortafolioContrapartesService;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.service.ws.operaciones.altav2.interfaces.CargaOperaciones;
import com.pro.pap.mercados.service.ws.operaciones.altav2.interfaces.CargaOperacionesPortType;
import com.pro.pap.mercados.service.ws.operaciones.autorizacion.servicios.interfaces.AutorizacionOperaciones;
import com.pro.pap.mercados.service.ws.operaciones.autorizacion.servicios.interfaces.AutorizacionOperacionesPortType;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

@Service("portafolioMovimientoService")
@Transactional
public class PortafolioMovimientoServiceImpl implements PortafolioMovimientoService{

	private static final Logger LOGGER = LoggerFactory.getLogger(PortafolioMovimientoServiceImpl.class);

	@Autowired
	private PortafolioMovimientoDAO portafolioMovimientoDAO;

	@Autowired
	private PortafolioMovimientoJPA portafolioMovimientoJPA;

	@Autowired
	private PapParametrosSistemaService papParametrosSistemaService;

	@Autowired
	private PortafolioContrapartesService portafolioContrapartesService;

	@Autowired
	private LoadProperties loadProperties;
	
	@Autowired
	private HeaderToken headerToken;
	
	@Autowired
	private ModMovimientosPortafolioService modMovimientosPortafolioService;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadService;
	
	@Autowired
	private BitacoraActividadDetalleService bitacoraActividadDetalleService;
	

	@Override
	public Boolean actualizaEstatus(Long id, String status, String folioCustodio, String cajonOrigen, String cajonDestino, String contraparte, String tipoOperacionCustodio) {
		return portafolioMovimientoDAO.actualizaEstatus(id, status, folioCustodio, cajonOrigen, cajonDestino, contraparte, tipoOperacionCustodio);
	}

	@Override
	@Transactional
	public PortafolioMovimiento saveMovimiento(PortafolioMovimiento port) {
		portafolioMovimientoDAO.guardarMovimiento(port);
		return port;
	}
	@Override
	public void saveListaMovimientoVO(List<PortafolioMovimientoVO> listaPortafolioMovimientoVO) {
		if(listaPortafolioMovimientoVO!= null && !listaPortafolioMovimientoVO.isEmpty()) {
			for(PortafolioMovimientoVO portafolioMovimientoVO: listaPortafolioMovimientoVO) {
				PortafolioMovimiento  portafolioMovimiento = new PortafolioMovimiento(); 
				BeanUtils.copyProperties(portafolioMovimientoVO, portafolioMovimiento);
				if (portafolioMovimiento.getIdOrdenCrims() == null || portafolioMovimiento.getIdOrdenCrims() == 0 ) {
					LOGGER.warn("!!!!!!IdOrdenCrims nulo o cero para tv-emisora-serie:" + portafolioMovimiento.getTipoValor() + "-" + portafolioMovimiento.getEmisora() + "-" + portafolioMovimiento.getSerie() + " idCrims:" +  portafolioMovimiento.getIdCRIMS());
				}
				
				portafolioMovimientoDAO.guardarMovimiento(portafolioMovimiento);
			}
		}
	}

	@Override
	public void saveMovimientoVO(PortafolioMovimientoVO portafolioMovimientoVO) {
		if(portafolioMovimientoVO!= null ) {
			PortafolioMovimiento  portafolioMovimiento = new PortafolioMovimiento(); 
			BeanUtils.copyProperties(portafolioMovimientoVO, portafolioMovimiento);
			portafolioMovimientoDAO.guardarMovimiento(portafolioMovimiento);
		}
	}

	@Override
	public void deleteListaMovimientoVO(List<PortafolioMovimientoVO> listaPortafolioMovimientoVO) {
		if(listaPortafolioMovimientoVO!= null && !listaPortafolioMovimientoVO.isEmpty()) {
			for(PortafolioMovimientoVO portafolioMovimientoVO: listaPortafolioMovimientoVO) {
				PortafolioMovimiento  portafolioMovimiento = new PortafolioMovimiento(); 
				BeanUtils.copyProperties(portafolioMovimientoVO, portafolioMovimiento);
				
				PortafolioMovimiento portafolioMovientoExistente =  portafolioMovimientoDAO.findByIdCRIMS(portafolioMovimiento.getIdCRIMS());
				if(portafolioMovientoExistente!= null && (portafolioMovientoExistente.getStatus().equals("CONTRAPARTE") ||portafolioMovientoExistente.getStatus().equals("CONFIRMADA") )) {
					LOGGER.info("Registro de crims con Estatus 'cancelado' se borra de portafolioMovimiento" + portafolioMovimiento.getIdCRIMS());
					
					portafolioMovimiento.setId(portafolioMovientoExistente.getId());
					
					modMovimientosPortafolioService.respaldarOperacionCanceladaCrims(portafolioMovimiento);
					
					LOGGER.info("Se inserta registro en modificacionPortafolio con estatus elimnado: " + portafolioMovimiento.getIdCRIMS());
					portafolioMovimientoDAO.borrarMovimiento(portafolioMovimiento);
					
				}else{
					LOGGER.info("****** Registro de crims con flujo posterior a EnvioCustodio, no es posible Borrar o Eliminar.  idCrims: " + portafolioMovimiento.getIdCRIMS());
				}
			}
		}
	}

	@Override
	public void deleteMovimientoVO(PortafolioMovimientoVO portafolioMovimientoVO) {
		if(portafolioMovimientoVO!= null ) {
			PortafolioMovimiento  portafolioMovimiento = new PortafolioMovimiento(); 
			BeanUtils.copyProperties(portafolioMovimientoVO, portafolioMovimiento);
			portafolioMovimientoDAO.borrarMovimiento(portafolioMovimiento);
		}
	}

	@Override
	public Long contar(Map<String, Object> mapaDatos){

		return portafolioMovimientoDAO.contar(mapaDatos);
	}

	public void deletePortafolioMovimiento(Long id) {
		portafolioMovimientoJPA.delete(id);
	}

	
	
	public PortafolioMovimiento obtenerMovimientos(String referencia) {
		return portafolioMovimientoJPA.findByReferencia(referencia);
		
	}
	
	
	
	
	


	
	@Override
	public List<PortafolioMovimiento> findAllEnvioCovafEfectivo(Date fechaOperacion) {
		List<String> status = new ArrayList<>();
		status.add("CONTRAPARTE");
		status.add("CANCELADA");
		return portafolioMovimientoJPA.findByFechaOperacionAndModuloAndTipoMovimientoAndSubtipoInAndStatusNotInOrderByCvePortafolioAscTipoMovimientoAscTipoValorAscEmisoraAscSerieAsc(fechaOperacion, 1001, "FTC",
		new String[]{"INOUTFIN","INOUTTESO"},status);

	}

	
	@Override
	public List<PortafolioMovimiento> findAllEnvioCovafModulo1(Date fechaOperacion) {
		
		List<String> status = new ArrayList<>();
		status.add("CONTRAPARTE");
		status.add("CANCELADA");
		LOGGER.info("lista" + status.toString());
		return portafolioMovimientoJPA.findByFechaOperacionAndModuloAndStatusNotInOrderByIdAscTipoMovimientoAscTipoValorAscEmisoraAscSerieAsc(fechaOperacion, 1,status);
		
		
	}
	
	
	@Override
	public List<PortafolioMovimiento> findAllEnvioCovafModulo3(Date fechaOperacion) {
		List<String> status = new ArrayList<>();
		status.add("CONTRAPARTE");
		status.add("CANCELADA");
		LOGGER.info("lista" + status.toString());	
		//bitacoraActividadesService.insertaBitacoraActividadDespues(12, "PortafolioMovimiento",null);
		return portafolioMovimientoJPA.findByFechaOperacionAndModuloAndStatusNotInOrderByIdAscTipoMovimientoAscTipoValorAscEmisoraAscSerieAsc(fechaOperacion,3,status);
		
	}

	@Override
	public List<PortafolioMovimientoVO> findByFechaOperacion(Date fechaOperacion){
		List<PortafolioMovimientoVO> movimientos= null;
		List<PortafolioMovimiento> listaPortafolioMovimiento = portafolioMovimientoDAO.getMovimientosByFechaOperacion(fechaOperacion);

		if(listaPortafolioMovimiento != null && listaPortafolioMovimiento.size() > 0){
			movimientos = new ArrayList<PortafolioMovimientoVO>();
			for(PortafolioMovimiento movimiento: listaPortafolioMovimiento){
				PortafolioMovimientoVO porta = new PortafolioMovimientoVO();
				BeanUtils.copyProperties(movimiento, porta);
				movimientos.add(porta);
			}
		}		
		return movimientos;
	}

	@Override
	public  List<PortafolioMovimientoVO> findByFechaOperacionAndFondo(Date fechaOperacion,String fondo){

		List<PortafolioMovimientoVO> movimientos= null;
		List<PortafolioMovimiento> listaPortafolioMovimiento = portafolioMovimientoDAO.getMovimientosByFechaOperacionAndFondo(fechaOperacion,fondo);

		if(listaPortafolioMovimiento != null && listaPortafolioMovimiento.size() > 0){
			movimientos = new ArrayList<PortafolioMovimientoVO>();
			for(PortafolioMovimiento movimiento: listaPortafolioMovimiento){
				PortafolioMovimientoVO porta = new PortafolioMovimientoVO();
				BeanUtils.copyProperties(movimiento, porta);
				movimientos.add(porta);
			}
		}		
		return movimientos;


	}

	@Override
	public PortafolioMovimiento findByFechaOperacionAndIdCRIMS(Date fechaOperacion, Long idCRIMS){
		return portafolioMovimientoDAO.findByFechaOperacionAndIdCRIMS(fechaOperacion, idCRIMS);
	}

	@Override
	public PortafolioMovimiento findByFechaOperacionAndReferencia(Date fechaOperacion, String referencia){
		return portafolioMovimientoDAO.findByFechaOperacionAndReferencia(fechaOperacion, referencia);
	}


	@Override
	public List<PortafolioMovimientoVO> findByFechaOperacionAndStatusAndUsuario(Date fechaOperacion, String status, String usuario){
		List<PortafolioMovimientoVO> movimientos= null;
		List<PortafolioMovimiento> listaPortafolioMovimiento = portafolioMovimientoDAO.getMovimientosByFechaOperacionAndStatus(fechaOperacion, status, usuario);

		if(listaPortafolioMovimiento != null && listaPortafolioMovimiento.size() > 0){
			movimientos = new ArrayList<PortafolioMovimientoVO>();
			for(PortafolioMovimiento movimiento: listaPortafolioMovimiento){
				PortafolioMovimientoVO porta = new PortafolioMovimientoVO();
				BeanUtils.copyProperties(movimiento, porta);
				movimientos.add(porta);
			}
		}		
		return movimientos;
	}

	@Override
	public List<PortafolioMovimientoVO> findByFechaOperacionAndTipoMovimientoAndSubtipoInAndModuloAndStatusIn(Date fechaOperacion, String tipoMovimiento, List<String> subtipo, Integer modulo, List<String> status) {
		List<PortafolioMovimientoVO> listaVO = new ArrayList<PortafolioMovimientoVO>();
		List<PortafolioMovimiento> lista = portafolioMovimientoDAO.findByFechaOperacionAndTipoMovimientoAndSubtipoInAndModuloAndStatusIn(fechaOperacion, tipoMovimiento, subtipo, modulo, status);
		LOGGER.info("Lista movimientos de efectivo: " + lista.size());
		if(lista != null && lista.size() > 0){

			for(PortafolioMovimiento portafolioMovimiento: lista){
				PortafolioMovimientoVO porta = new PortafolioMovimientoVO(); 
				BeanUtils.copyProperties(portafolioMovimiento, porta);
				porta.setIdEncode(UtilEncode.encode(portafolioMovimiento.getId().toString()));
				listaVO.add(porta);
			}
		}

		return listaVO;
	}

	@Override
	public List<PortafolioMovimientoVO> findByFiltro(Map<String, Object> mapaDatos){
		List<PortafolioMovimientoVO> movimientos= null;
		List<PortafolioMovimiento> listaPortafolioMovimiento = portafolioMovimientoDAO.getMovimientosByFiltro(mapaDatos);

		if(listaPortafolioMovimiento != null && listaPortafolioMovimiento.size() > 0){
			movimientos = new ArrayList<PortafolioMovimientoVO>();
			for(PortafolioMovimiento movimiento: listaPortafolioMovimiento){
				PortafolioMovimientoVO porta = new PortafolioMovimientoVO();
				BeanUtils.copyProperties(movimiento, porta);
				movimientos.add(porta);
			}
		}		
		return movimientos;
	}

	@Override
	public PortafolioMovimiento findByFolioCustodio(String folioCustodio){
		return portafolioMovimientoDAO.findByFolioCustodio(folioCustodio);
	}


	@Override
	public PortafolioMovimientoVO findVOById(Long id) {
		PortafolioMovimientoVO porta = null;
		PortafolioMovimiento movimiento = portafolioMovimientoDAO.getMovimientosById(id);

		if(movimiento != null){
			porta = new PortafolioMovimientoVO();
			BeanUtils.copyProperties(movimiento, porta);
		}

		return porta;
	}

	@Override
	public PortafolioMovimiento findById(Long id) {
		PortafolioMovimiento movimiento = portafolioMovimientoDAO.getMovimientosById(id);
		return movimiento;
	}

	@Override
	public PortafolioMovimiento findByIdCrims(Long idCRIMS) {
		PortafolioMovimiento portafolioMovimiento = portafolioMovimientoDAO.findByIdCRIMS(idCRIMS);
		return portafolioMovimiento;
	}

	@Override
	public List<ConciliacionCarteraVO> findDesAgrupadosByFechaOperacion(Date fechaOperacion){
		List<ConciliacionCarteraVO> listaConciliacionCarteraVO = new ArrayList<ConciliacionCarteraVO>();

		List<PortafolioMovimiento> listaPortafolioMovimiento = portafolioMovimientoDAO.getMovimientosDesAgrupadosByFechaOperacion(fechaOperacion);

		if(listaPortafolioMovimiento != null && listaPortafolioMovimiento.size() > 0){

			for(PortafolioMovimiento portafolioMovimiento :listaPortafolioMovimiento){
				ConciliacionCarteraVO conciliacionCarteraVO = new ConciliacionCarteraVO();
				conciliacionCarteraVO.setEmisora(portafolioMovimiento.getEmisora());
				conciliacionCarteraVO.setFechaArchivo(portafolioMovimiento.getFechaOperacion());
				conciliacionCarteraVO.setFechaLiquidacion(portafolioMovimiento.getFechaLiquidacion());
				conciliacionCarteraVO.setFondo(portafolioMovimiento.getCvePortafolio());
				conciliacionCarteraVO.setSerie(portafolioMovimiento.getSerie());
				conciliacionCarteraVO.setTipoValor(portafolioMovimiento.getTipoValor());
				conciliacionCarteraVO.setOperacion(portafolioMovimiento.getOperacion());
				conciliacionCarteraVO.setTipoInversion(portafolioMovimiento.getTipoMovimiento());
				conciliacionCarteraVO.setTitulos(portafolioMovimiento.getTitulos());

				listaConciliacionCarteraVO.add(conciliacionCarteraVO);
			}

		}

		return listaConciliacionCarteraVO;
	}

	@Override
	public List<ConciliacionCarteraVO> findMovimientosByFechaOperacion(Date fechaOperacion){
		List<ConciliacionCarteraVO> listaConciliacionCarteraVO = new ArrayList<ConciliacionCarteraVO>();

		List<PortafolioMovimiento> listaPortafolioMovimiento = portafolioMovimientoDAO.getMovimientosByFechaOperacion(fechaOperacion);

		if(listaPortafolioMovimiento != null && listaPortafolioMovimiento.size() > 0){

			for(PortafolioMovimiento portafolioMovimiento :listaPortafolioMovimiento){
				ConciliacionCarteraVO conciliacionCarteraVO = new ConciliacionCarteraVO();
				conciliacionCarteraVO.setEmisora(portafolioMovimiento.getEmisora());
				conciliacionCarteraVO.setFechaArchivo(portafolioMovimiento.getFechaOperacion());
				conciliacionCarteraVO.setFechaLiquidacion(portafolioMovimiento.getFechaLiquidacion());
				conciliacionCarteraVO.setFondo(portafolioMovimiento.getCvePortafolio());
				conciliacionCarteraVO.setSerie(portafolioMovimiento.getSerie());
				conciliacionCarteraVO.setTipoValor(portafolioMovimiento.getTipoValor());
				conciliacionCarteraVO.setOperacion(portafolioMovimiento.getOperacion());
				conciliacionCarteraVO.setTipoInversion(portafolioMovimiento.getTipoMovimiento());
				conciliacionCarteraVO.setTitulos(portafolioMovimiento.getTitulos());

				listaConciliacionCarteraVO.add(conciliacionCarteraVO);
			}

		}

		return listaConciliacionCarteraVO;
	}

	@Override
	public String creaCadenaEfectivoCustodio(Boolean esChequeraOrigen, Boolean esChequeraDestino,
			Date fechaSistema, String referencia, Date fechaConcertacion, Date fechaLiquidacion, 
			String idContraparteCustodio, Double monto, String moneda, 
			String beneficiario,
			String cuentaOrigen, String cuentaDestino, String chequeraOrigen, String chequeraDestino, 
			String comentarios, PortafolioMovimiento portafolioMovimiento) {

		String operacion = null;
		try {

			NumberFormat layoutFormatter = NumberFormat.getNumberInstance(new Locale("US"));
			layoutFormatter.setGroupingUsed(false);
			SimpleDateFormat dateFormatterCust = new SimpleDateFormat("ddMMyy");
			layoutFormatter.setMaximumFractionDigits(2);

			if(esChequeraOrigen && !esChequeraDestino){
				operacion = "{1A:F01:210:" + dateFormatterCust.format(fechaSistema) + ":" + referencia + "}"
						+"{2A:A::" + cuentaOrigen + ":"+ cuentaDestino + "::" + dateFormatterCust.format(fechaConcertacion) 
						+ ":" + dateFormatterCust.format(fechaLiquidacion) + ":" + idContraparteCustodio + "}"
						+"{4A:" + layoutFormatter.format(monto) + ":" + moneda + "::"+ chequeraOrigen +":"+ beneficiario + "}"
						+"{5A:" + comentarios + "}";
				portafolioMovimiento.setContratoOrigen("0");
				portafolioMovimiento.setContratoDestino(cuentaDestino);
				portafolioMovimiento.setCuentaOrigen("0"); 
				portafolioMovimiento.setCuentaDestino(cuentaDestino);
				portafolioMovimiento.setChequeraOrigen(chequeraOrigen); 
				portafolioMovimiento.setChequeraDestino(""); 
				portafolioMovimiento.setBeneficiario(beneficiario); 
				portafolioMovimiento.setTipoOperacionCustodio("AEFE");
			}else if(!esChequeraOrigen && esChequeraDestino){
				operacion = "{1A:F01:202:" + dateFormatterCust.format(fechaSistema) + ":" + referencia + "}"
						+"{2A:A::" + cuentaOrigen + ":::" + dateFormatterCust.format(fechaConcertacion) 
						+ ":" + dateFormatterCust.format(fechaLiquidacion) + ":" + idContraparteCustodio + "}"
						+"{4A:" + layoutFormatter.format(monto) + ":" + moneda + "::"+ chequeraDestino +":" + beneficiario +"}"
						+"{5A:" + comentarios + "}";
				portafolioMovimiento.setContratoOrigen(cuentaOrigen);
				portafolioMovimiento.setContratoDestino("0");
				portafolioMovimiento.setCuentaOrigen(cuentaOrigen); 
				portafolioMovimiento.setCuentaDestino("0");
				portafolioMovimiento.setChequeraOrigen(""); 
				portafolioMovimiento.setChequeraDestino(chequeraDestino); 
				portafolioMovimiento.setBeneficiario(beneficiario); 
				portafolioMovimiento.setTipoOperacionCustodio("CEFE");
			}else if(!esChequeraOrigen && !esChequeraDestino){
				operacion = "{1A:F01:204:" + dateFormatterCust.format(fechaSistema) + ":" + referencia + "}"
						+"{2A:A::" + cuentaOrigen + ":"+ cuentaDestino + "::" + dateFormatterCust.format(fechaConcertacion) 
						+ ":" + dateFormatterCust.format(fechaLiquidacion) + ":" + idContraparteCustodio + "}"
						+"{4A:" + layoutFormatter.format(monto) + ":" + moneda + ":::}"
						+"{5A:" + comentarios + "}";
				portafolioMovimiento.setContratoOrigen(cuentaOrigen);
				portafolioMovimiento.setContratoDestino(cuentaDestino);
				portafolioMovimiento.setCuentaOrigen(cuentaOrigen); 
				portafolioMovimiento.setCuentaDestino(cuentaDestino);
				portafolioMovimiento.setChequeraOrigen(""); 
				portafolioMovimiento.setChequeraDestino(""); 
				portafolioMovimiento.setBeneficiario(beneficiario); 
				portafolioMovimiento.setTipoOperacionCustodio("CEFEIN");
			}
			LOGGER.info(operacion);

			//			portafolioMovimiento.cuentaOrigen = $scope.cuentaOrigen.cuenta;
			//			portafolioMovimiento.cuentaDestino = $scope.cuentaDestino.cuenta;
			//			portafolioMovimiento.chequeraDestino = $scope.chequeraDestino.chequera;
			//			portafolioMovimiento.chequeraOrigen = $scope.chequeraOrigen.chequera; 
			//			portafolioMovimiento.beneficiario = $scope.chequeraOrigen.beneficiario; 

		} catch (Exception e) {
			LOGGER.error("Error", e);
		} 
		return operacion;
	}

	@Override
	public String creaCadenaValoresCustodio(String rutaSalida, String rutaTemplate, String tipoOperacion, String tv, String emisora, String serie,
			Date fechaVencimiento, String moneda, Double titulos, Double monto, Date fechaconcertacion,
			Date fechaLiquidacion, Double precioLimpio, Double precioSucio, String contraparte, Double tasa,
			Double montoNeto, Double comision, Double impuesto, Double montoTotal, String beneficiario, String cuenta,
			String orden, String custodio, String ctaCustodio, int difdias, PortafolioMovimiento portafolioMovimiento) {

		String operacion = null;
		try {
			NumberFormat priceFormatter = NumberFormat.getNumberInstance(new Locale("US"));
			NumberFormat layoutFormatter = NumberFormat.getNumberInstance(new Locale("US"));
			layoutFormatter.setGroupingUsed(false);

			SimpleDateFormat dateFormatterCust = new SimpleDateFormat("ddMMyy");
			priceFormatter.setMaximumFractionDigits(8);
			layoutFormatter.setMaximumFractionDigits(2);

			if (tipoOperacion.compareTo("CR") == 0) { //REPORTO
				operacion = "{1A:F01:541:" + dateFormatterCust.format(fechaconcertacion) + ":" + orden + "}{2A:A::"
						+ ctaCustodio + ":::" + dateFormatterCust.format(fechaconcertacion) + ":"
						+ dateFormatterCust.format(fechaLiquidacion) + ":" + custodio + "}{3A:" + tv + ":" + emisora
						+ ":" + serie + ":::" + layoutFormatter.format(titulos) + ":}{3CM:"
						+ layoutFormatter.format(tasa) + ":" + difdias + ":"
						+ dateFormatterCust.format(fechaVencimiento) + "::}{4A:"
						+ layoutFormatter.format(montoTotal) + ":MXP:::}";
				portafolioMovimiento.setTipoOperacionCustodio("RVPPL");
			} else  if (tipoOperacion.compareTo("CD") == 0) { // COMPRA
				operacion = "{1A:F01:541:" + dateFormatterCust.format(fechaconcertacion) + ":" + orden + "}{2A:A::"
						+ ctaCustodio + ":::" + dateFormatterCust.format(fechaconcertacion) + ":"
						+ dateFormatterCust.format(fechaLiquidacion) + ":" + custodio + "}{3A:" + tv + ":"
						+ emisora + ":" + serie + ":::" + layoutFormatter.format(titulos) + ":}{4A:"
						+ layoutFormatter.format(montoTotal) + ":MXP:::}";
				portafolioMovimiento.setTipoOperacionCustodio("RVP");
			}else if (tipoOperacion.compareTo("VD") == 0) { // VENTA
				operacion =  "{1A:F01:543:" + dateFormatterCust.format(fechaconcertacion) + ":" + orden + "}{2A:A::"
						+ ctaCustodio + ":::" + dateFormatterCust.format(fechaconcertacion) + ":"
						+ dateFormatterCust.format(fechaLiquidacion) + ":" + custodio + "}{3A:" + tv + ":"
						+ emisora + ":" + serie + ":::" + layoutFormatter.format(titulos) + ":}{4A:"
						+ layoutFormatter.format(montoTotal) + ":MXP:::}";
				portafolioMovimiento.setTipoOperacionCustodio("DVP");
			}

		} catch (Exception e) {
			LOGGER.error("", e);
		} 
		return operacion;
	}


	@Override
	public PortafolioMovimiento creaOperacionEfectivoV2(PortafolioMovimiento portafolioMovimiento,
			String usuarioCustodio) {
		try {

			Date fechaSistema = new Date(papParametrosSistemaService.getFechaSistema().getTime());
			portafolioMovimiento.setFechaOperacion(fechaSistema);
			portafolioMovimiento.setTipoValor("51");
			portafolioMovimiento.setEmisora(portafolioMovimiento.getCvePortafolio());
			portafolioMovimiento.setSerie("A");
			portafolioMovimiento.setRespuesta("OKB");

			String cadenaCustodio = this.creaCadenaEfectivoCustodio(portafolioMovimiento.getEsChequeraOrigen(),
					portafolioMovimiento.getEsChequeraDestino(), portafolioMovimiento.getFechaOperacion(),
					portafolioMovimiento.getReferencia(), portafolioMovimiento.getFechaOperacion(),
					portafolioMovimiento.getFechaVencimiento(), portafolioMovimiento.getContraparte(),
					Math.abs(portafolioMovimiento.getMonto()), portafolioMovimiento.getMoneda(),
					portafolioMovimiento.getBeneficiario(), portafolioMovimiento.getCuentaOrigen(),
					portafolioMovimiento.getCuentaDestino(), portafolioMovimiento.getChequeraOrigen(),
					portafolioMovimiento.getChequeraDestino(), portafolioMovimiento.getComentarios(),
					portafolioMovimiento);
			LOGGER.info(cadenaCustodio);
			String flagCustodio = loadProperties.getProperty("custodio_v2", "custodio.send");
			LOGGER.info("bandera de envio custodio valor: " + flagCustodio);
			if (flagCustodio != null && flagCustodio.equals("true")) {
				LOGGER.info("entro en envio custodio");
				if (cadenaCustodio != null) {
					CargaOperacionesPortType operacionesPortType = new CargaOperaciones(
							new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.captura.efectivo.v2")))
									.getCargaOperacionesHttpPort();

					headerToken.setToken(operacionesPortType,
							Boolean.parseBoolean(loadProperties.getProperty("custodio_v2",
									"custodio.enviar.header.captura.efectivo.v2")),
							usuarioCustodio, cadenaCustodio, usuarioCustodio);

					String respuesta = operacionesPortType.cargaOperacion(cadenaCustodio, usuarioCustodio);
					LOGGER.info(respuesta);
					String[] respuestas = respuesta.split("\\|");

					if (respuestas.length == 4) {
						PortafolioContrapartes portafolioContrapartes = portafolioContrapartesService
								.findByIdCustodioAndCvePortafolio(portafolioMovimiento.getContraparte(),
										portafolioMovimiento.getCvePortafolio());

						portafolioMovimiento.setContraparte(portafolioContrapartes.getIdCrims());

						if (portafolioMovimiento.getTipoOperacionCustodio() != null) {
							portafolioMovimiento.setTipoMovimiento(loadProperties.getProperty("tipomovimiento",
									portafolioMovimiento.getTipoOperacionCustodio()));

							if (portafolioMovimiento.getTipoOperacionCustodio().equals("CEFE"))
								portafolioMovimiento.setMonto(Math.abs(portafolioMovimiento.getMonto()) * -1);
						}

						portafolioMovimiento.setFolioCustodio(respuestas[3]);
						this.saveMovimiento(portafolioMovimiento);
						portafolioMovimiento.setRespuesta("OK");
					}
				}
				//TODO IEBISA01 BitacoraActividades
				bitacoraActividadService.insertaBitacoraActividadDespues(36, "PortafolioMovimiento", "custodio.enviar.header.captura.efectivo.v2");
			}

			else {
				LOGGER.info(" la bandera esta apagada ");
			


				if (portafolioMovimiento.getTipoOperacionCustodio() != null) {
					portafolioMovimiento.setTipoMovimiento(loadProperties.getProperty("tipomovimiento",
							portafolioMovimiento.getTipoOperacionCustodio()));

					if (portafolioMovimiento.getTipoOperacionCustodio().equals("CEFE"))
						portafolioMovimiento.setMonto(Math.abs(portafolioMovimiento.getMonto()) * -1);
				}

				this.saveMovimiento(portafolioMovimiento);
			}

			//// ##################
		} catch (Exception e) {
			portafolioMovimiento.setRespuesta(" Error, favor de verificar " + e.getMessage());
			e.printStackTrace();
			LOGGER.info("" + e);
		}

		return portafolioMovimiento;
	}


	@Override
	public PortafolioMovimiento creaOperacionValoresV2(PortafolioMovimiento portafolioMovimiento, String cadenaCustodio,String usuarioCustodio ){
		try {

			Date fechaSistema  = new Date(papParametrosSistemaService.getFechaSistema().getTime());	
			portafolioMovimiento.setFechaOperacion(fechaSistema);

			portafolioMovimiento.setRespuesta("OKB");

			LOGGER.info(cadenaCustodio);
			if(cadenaCustodio != null){
				CargaOperacionesPortType operacionesPortType = new CargaOperaciones(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.captura.valores.v2")) )
						.getCargaOperacionesHttpPort();

				headerToken.setToken(operacionesPortType, 
						Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.captura.valores.v2")),
						usuarioCustodio,
						cadenaCustodio, 
						usuarioCustodio);

				String respuesta = operacionesPortType.cargaOperacion(cadenaCustodio, usuarioCustodio);
				LOGGER.info(respuesta);
				portafolioMovimiento.setRespuestaCustodio(respuesta);
				String[] respuestas = respuesta.split("\\|");

				if(respuestas.length == 4){					
					portafolioMovimiento.setReferencia(respuestas[1]);
					portafolioMovimiento.setFolioCustodio(respuestas[3]);
					this.saveMovimiento(portafolioMovimiento);
					portafolioMovimiento.setRespuesta("OK");
				}
				//TODO IEBISA BitacoraActividades
			//	bitacoraActividadesService.insertaBitacoraActividadDespues(36, "PortafolioMovimiento", "custodio.enviar.header.captura.efectivo.v2");
			}
		} catch (Exception e){
			portafolioMovimiento.setRespuestaCustodio(" Error, favor de verificar " + e.getMessage());
			e.printStackTrace();
			LOGGER.info(portafolioMovimiento.getRespuestaCustodio());
			LOGGER.error("Error en custodio ", e);
		}

		return portafolioMovimiento;
	}



	@Transactional
	@Override
	public void autorizarCancelarOperacion(PortafolioMovimientoVO movimientoVO,String usuarioCustodio){
		LOGGER.info("ENTRO");
		String respuesta = "ERROR";

		PortafolioMovimiento portafolioMovimiento = portafolioMovimientoDAO.getMovimientosById(movimientoVO.getId());
		if(portafolioMovimiento != null){
			try {    

				respuesta = "";
				String cajon = "";
				String tipoOpCustodio = movimientoVO.getTipoOperacionCustodio() != null ? movimientoVO.getTipoOperacionCustodio() : "";

				if(tipoOpCustodio.equalsIgnoreCase("RVP")
						|| tipoOpCustodio.equalsIgnoreCase("RVPPL")
						|| tipoOpCustodio.equalsIgnoreCase("RFOP")){
					cajon = movimientoVO.getCajonOrigen();
				}else if(tipoOpCustodio.equalsIgnoreCase("DVP")
						|| tipoOpCustodio.equalsIgnoreCase("DFOP")){
					cajon = movimientoVO.getCajonDestino();
				}

				LOGGER.info(movimientoVO.getTipoOperacionCustodio());
				LOGGER.info(movimientoVO.getOperacion());

				String flagCustodio = loadProperties.getProperty("custodio_v2","custodio.send");
				LOGGER.info("bandera de envio custodio valor: " + flagCustodio);
				if(flagCustodio!=null && flagCustodio.equals("true")){
					LOGGER.info("entro envio custodio" );
					AutorizacionOperacionesPortType autorizacionOperacionesPortType = new AutorizacionOperaciones(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.autorizacion.operacion")) )
							.getAutorizacionOperacionesHttpPort();
					headerToken.setToken(autorizacionOperacionesPortType, 
							Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.autorizacion")),
							usuarioCustodio,
							movimientoVO.getFolioCustodio(), 
							usuarioCustodio, 
							movimientoVO.getOperacion(), 
							cajon );

					respuesta = autorizacionOperacionesPortType.getAutorizaOperacion(movimientoVO.getFolioCustodio(),usuarioCustodio, 
							movimientoVO.getOperacion(), cajon);
					movimientoVO.setRespuesta(respuesta);
				}else {
					LOGGER.info(" la bandera esta apagada ");
					movimientoVO.setRespuesta("SUCCESS");
					respuesta = "SUCCESS";
				}


				if(respuesta.contains("SUCCESS")){
					if(movimientoVO.getOperacion().equalsIgnoreCase("ENVIAR"))
						portafolioMovimiento.setStatus("PENDIENTE");
					else
						portafolioMovimiento.setStatus("CANCELADA");

					portafolioMovimiento.setCajonOrigen(movimientoVO.getCajonOrigen());
					portafolioMovimiento.setCajonDestino(movimientoVO.getCajonDestino());
					portafolioMovimientoDAO.guardarMovimiento(portafolioMovimiento);
					movimientoVO.setRespuesta("OK");
				}else if(respuesta.contains("ERROR")){
					//respuesta = respuesta.split("\\|")[2];
					movimientoVO.setRespuesta(respuesta);
				}
			} catch (Exception e) {
				respuesta = e.getMessage();
				movimientoVO.setRespuesta(respuesta);
				e.printStackTrace();
			}
		}
		return;
	}

	@Override
	public Boolean existePortafolioMovimientoIdCrims(Long idCrims) {
		return portafolioMovimientoDAO.existePortafolioMovimientoIdCrims(idCrims);
	}

	public List<PortafolioMovimientoVO> obtenerListaMovimientos(String  cvePortafolio) {
		List<PortafolioMovimientoVO> listaMovimientosVO = null;
		LOGGER.info("Entro service:" +  cvePortafolio);
		try {
			List<PortafolioMovimiento> listaObtenerMovimientos = null;
			if (cvePortafolio.equalsIgnoreCase("Todos")) {
				listaObtenerMovimientos = portafolioMovimientoDAO.obtenerListaTodosMovimientos();
			}else {
				listaObtenerMovimientos = portafolioMovimientoDAO.obtenerListaMovimientos(cvePortafolio);
			}

			LOGGER.info("Entro: " + listaObtenerMovimientos.size());

			if (listaObtenerMovimientos != null) {
				listaMovimientosVO = new ArrayList<PortafolioMovimientoVO>();

				for (PortafolioMovimiento portafolioMovimiento : listaObtenerMovimientos) {
					portafolioMovimiento.setCheked(false);
					LOGGER.info("tamaño lista:" + portafolioMovimiento.toString());
					PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
					BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
					listaMovimientosVO.add(portafolioMovimientoVO);
				}
				
			//	bitacoraActividadesService.insertaBitacoraActividadDespues(38, "portafolio movimiento", "confirma");
			}

		} catch (Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
		}

		return listaMovimientosVO;

	}
	
	
	

	public List<PortafolioMovimientoVO> obtenerListaMovimientosFO(String  cvePortafolio,Date fechaOperacion) {
		List<PortafolioMovimientoVO> listaMovimientosVO = null;
		LOGGER.info("Entro service:" +  cvePortafolio);
		try {
			List<PortafolioMovimiento> listaObtenerMovimientos = null;
			if (cvePortafolio.equalsIgnoreCase("Todos")) {
				listaObtenerMovimientos = portafolioMovimientoDAO.obtenerListaTodosMovimientosFO(fechaOperacion);
			}else {
				listaObtenerMovimientos = portafolioMovimientoDAO.obtenerListaMovimientosFO(cvePortafolio,fechaOperacion);
			}

			LOGGER.info("Entro: " + listaObtenerMovimientos.size());

			if (listaObtenerMovimientos != null) {
				listaMovimientosVO = new ArrayList<PortafolioMovimientoVO>();

				for (PortafolioMovimiento portafolioMovimiento : listaObtenerMovimientos) {
					portafolioMovimiento.setCheked(false);
					LOGGER.info("tamaño lista:" + portafolioMovimiento.toString());
					PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
					BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
					listaMovimientosVO.add(portafolioMovimientoVO);
				}
			}

		} catch (Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
		}

		return listaMovimientosVO;

	}

	public List<PortafolioMovimientoVO> obtenerListaMovimientosFV(String  cvePortafolio,Date fechaVencimiento) {
		List<PortafolioMovimientoVO> listaMovimientosVO = null;
		LOGGER.info("Entro service:" +  cvePortafolio);
		try {
			List<PortafolioMovimiento> listaObtenerMovimientos = null;
			if (cvePortafolio.equalsIgnoreCase("Todos")) {
				listaObtenerMovimientos = portafolioMovimientoDAO.obtenerListaTodosMovimientosFV(fechaVencimiento);
			}else {
				listaObtenerMovimientos = portafolioMovimientoDAO.obtenerListaMovimientosFV(cvePortafolio,fechaVencimiento);
			}

			LOGGER.info("Entro: " + listaObtenerMovimientos.size());

			if (listaObtenerMovimientos != null) {
				listaMovimientosVO = new ArrayList<PortafolioMovimientoVO>();

				for (PortafolioMovimiento portafolioMovimiento : listaObtenerMovimientos) {
					portafolioMovimiento.setCheked(false);
					LOGGER.info("tamaño lista:" + portafolioMovimiento.toString());
					PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
					BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
					listaMovimientosVO.add(portafolioMovimientoVO);
				}
				bitacoraActividadService.insertaBitacoraActividadDespues(38, "portafolio movimiento", "confirma");
			}

		} catch (Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
		}

		return listaMovimientosVO;

	}
	

	public List<PortafolioMovimientoVO> obtenerListaMovimientosFL(String  cvePortafolio,Date fechaLiq) {
		List<PortafolioMovimientoVO> listaMovimientosVO = null;
		LOGGER.info("Entro service:" +  cvePortafolio);
		try {
			List<PortafolioMovimiento> listaObtenerMovimientos = null;
			if (cvePortafolio.equalsIgnoreCase("Todos")) {
				listaObtenerMovimientos = portafolioMovimientoDAO.obtenerListaTodosMovimientosFL(fechaLiq);
			}else {
				listaObtenerMovimientos = portafolioMovimientoDAO.obtenerListaMovimientosFL(cvePortafolio,fechaLiq);
			}

			LOGGER.info("Entro: " + listaObtenerMovimientos.size());

			if (listaObtenerMovimientos != null) {
				listaMovimientosVO = new ArrayList<PortafolioMovimientoVO>();

				for (PortafolioMovimiento portafolioMovimiento : listaObtenerMovimientos) {
					portafolioMovimiento.setCheked(false);
					LOGGER.info("tamaño lista:" + portafolioMovimiento.toString());
					PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
					BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
					listaMovimientosVO.add(portafolioMovimientoVO);
				}
			}

		} catch (Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
		}

		return listaMovimientosVO;

	}
	
	
	

	public int actualizarMovimientos (List<PortafolioMovimientoVO> listaPortafolioMovimientoVO) {
		LOGGER.info("Entro --> " + listaPortafolioMovimientoVO.size());
		int respuesta = 0;
		for (PortafolioMovimientoVO portafolioMovimientoVO: listaPortafolioMovimientoVO) {
			try {
				if(portafolioMovimientoVO.getCheked()) {
					LOGGER.info(portafolioMovimientoVO.getId() +" fue seleccionado y cambia a CONFIRMADA: "+portafolioMovimientoVO.getCheked());
					PortafolioMovimiento portafolioMovimientoOrigen  = portafolioMovimientoJPA.findOne(portafolioMovimientoVO.getId());
					LOGGER.info("estatus anterior:" +  portafolioMovimientoOrigen.getStatus());
					portafolioMovimientoDAO.actualizaEstatusXId(portafolioMovimientoVO.getId(), "CONFIRMADA");
					respuesta ++;
					

					//TODO: EIBISA - Implementa Bitacora de actividades -Consulta
					BitacoraActividadVO bitacoraActividadVO= bitacoraActividadService.insertaBitacoraActividadDespues(11, "PortafolioMovimiento","UPDATE");

					if(bitacoraActividadVO!= null && bitacoraActividadVO.getIdBitacora()!= null) {
						
						PortafolioMovimiento portafolioMovimientoDestino  = portafolioMovimientoJPA.findOne(portafolioMovimientoVO.getId());
						portafolioMovimientoDestino.setStatus("CONFIRMADA");
						BitacoraActividadDetalle  bitacoraActividadDetalle = new BitacoraActividadDetalle(); 
						bitacoraActividadDetalle.setIdBitacora(bitacoraActividadVO.getIdBitacora());
						bitacoraActividadDetalle.setFechaRegistro(new Date());
						bitacoraActividadDetalle.setEstadoAnterior(bitacoraActividadService.getEntityState(portafolioMovimientoOrigen));
						bitacoraActividadDetalle.setEstadoPosterior(bitacoraActividadService.getEntityState(portafolioMovimientoDestino));
						bitacoraActividadDetalle.setTipoOperacion("UPDATE");
						bitacoraActividadDetalle.setNombreEntidad("PortafolioMovimiento");
						bitacoraActividadDetalle.setIdRegistroModificado(BigInteger.valueOf(portafolioMovimientoVO.getId()));
						LOGGER.info("objetoDetalle a insertar: " + bitacoraActividadDetalle); 
						bitacoraActividadDetalleService.saveLog(bitacoraActividadDetalle);
					}

				}
			}catch(Exception e) {
				LOGGER.error(e.getMessage());
				e.printStackTrace();
			}

			
		}
		return respuesta;
	}


	public List<PortafolioMovimientoVO> obtenerBlotter(String  cvePortafolio) {
		List<PortafolioMovimientoVO> listaBlotterVO = null;
		LOGGER.info("Entro service:" +  cvePortafolio);
		try {
			List<PortafolioMovimiento> listaObtenerBlotter = null;

			listaObtenerBlotter = portafolioMovimientoDAO.obtenerListaBlotter(cvePortafolio);


			LOGGER.info("Entro: " + listaObtenerBlotter.size());

			if (listaObtenerBlotter != null) {
				listaBlotterVO = new ArrayList<PortafolioMovimientoVO>();

				for (PortafolioMovimiento portafolioMovimiento : listaObtenerBlotter) {
					LOGGER.info("tamaño lista:" + portafolioMovimiento.toString());
					PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
					BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
					listaBlotterVO.add(portafolioMovimientoVO);
				}
				
			 
			}

		} catch (Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
		}

		return listaBlotterVO;

	}
	
	
	public List<PortafolioMovimientoVO> obtenerBlotterFV(String  cvePortafolio,Date fechaVencimiento) {
		List<PortafolioMovimientoVO> listaBlotterVO = null;
		LOGGER.info("Entro service:" +  cvePortafolio + "fechaOperacion:"  + fechaVencimiento);
		try {
			List<PortafolioMovimiento> listaObtenerBlotter = null;

			listaObtenerBlotter = portafolioMovimientoDAO.obtenerListaBlotterFV(cvePortafolio, fechaVencimiento);


			LOGGER.info("Entro: " + listaObtenerBlotter.size());

			if (listaObtenerBlotter != null) {
				listaBlotterVO = new ArrayList<PortafolioMovimientoVO>();

				for (PortafolioMovimiento portafolioMovimiento : listaObtenerBlotter) {
					LOGGER.info("tamaño lista:" + portafolioMovimiento.toString());
					PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
					BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
					listaBlotterVO.add(portafolioMovimientoVO);
				}
			}

		} catch (Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
		}

		return listaBlotterVO;

	}
	
	
	
	public List<PortafolioMovimientoVO> obtenerBlotterFL(String  cvePortafolio,Date fechaLiquidacion) {
		List<PortafolioMovimientoVO> listaBlotterVO = null;
		LOGGER.info("Entro service:" +  cvePortafolio + "fechaLiquidacion:"  + fechaLiquidacion);
		try {
			List<PortafolioMovimiento> listaObtenerBlotter = null;

			listaObtenerBlotter = portafolioMovimientoDAO.obtenerListaBlotterFL(cvePortafolio, fechaLiquidacion);


			LOGGER.info("Entro: " + listaObtenerBlotter.size());

			if (listaObtenerBlotter != null) {
				listaBlotterVO = new ArrayList<PortafolioMovimientoVO>();

				for (PortafolioMovimiento portafolioMovimiento : listaObtenerBlotter) {
					LOGGER.info("tamaño lista:" + portafolioMovimiento.toString());
					PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
					BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
					listaBlotterVO.add(portafolioMovimientoVO);
				}
			}

		} catch (Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
		}

		return listaBlotterVO;

	}
	
	
	public List<PortafolioMovimientoVO> obtenerBlotterFO(String  cvePortafolio,Date fechaOperacion) {
		List<PortafolioMovimientoVO> listaBlotterVO = null;
		LOGGER.info("Entro service:" +  cvePortafolio + "fechaOperacion:"  + fechaOperacion);
		try {
			List<PortafolioMovimiento> listaObtenerBlotter = null;

			listaObtenerBlotter = portafolioMovimientoDAO.obtenerListaBlotterFO(cvePortafolio, fechaOperacion);


			LOGGER.info("Entro: " + listaObtenerBlotter.size());

			if (listaObtenerBlotter != null) {
				listaBlotterVO = new ArrayList<PortafolioMovimientoVO>();

				for (PortafolioMovimiento portafolioMovimiento : listaObtenerBlotter) {
					LOGGER.info("tamaño lista:" + portafolioMovimiento.toString());
					PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
					BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
					listaBlotterVO.add(portafolioMovimientoVO);
				}
			}

		} catch (Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
		}

		return listaBlotterVO;

	}
	
	
	
	@Override
	public List<PortafolioMovimiento> buscarStatus(Date fechaOperacion,Integer modulo,String status){
		LOGGER.info("entroDAO: " + fechaOperacion + modulo+status);
		//List<PortafolioMovimientoVO> movimientos= null;
		List<PortafolioMovimiento> listaPortafolioMovimiento = portafolioMovimientoDAO.buscarStatus(fechaOperacion,modulo,status);

				
		return listaPortafolioMovimiento;
	}

	@Override
	public PortafolioMovimiento obtenerPortafolioMovimientoAgrupado(Long idOperacionCrims) throws Exception {
		LOGGER.info("entro idOperacionCrims: " + idOperacionCrims);
		PortafolioMovimiento resultado =  null; 
		try {
			resultado = portafolioMovimientoDAO.obtenerPortafolioMovimientoAgrupado(idOperacionCrims);
		}catch(Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
			throw e;
		}
		return resultado;
	}

	@Override
	public List<PortafolioMovimientoVO> obtenerListaPortafolioMovimientoXfecha(Date fechaOperacion, Integer ctArchCve ) {
		LOGGER.info("idArchivo " + ctArchCve + " entra a obtener la lista de portafolio movimientos con fecha " + fechaOperacion );
		List<PortafolioMovimientoVO> lstPortafolioMovimientoVO  = null; 
		List<PortafolioMovimiento> lstPortafolioMovimiento  = null; 
		try {
			lstPortafolioMovimiento = portafolioMovimientoJPA.findByFechaOperacion(fechaOperacion);
			LOGGER.info("Tamaño de la lista " +  lstPortafolioMovimiento.size());

			if (lstPortafolioMovimiento != null) {
				lstPortafolioMovimientoVO = new ArrayList<PortafolioMovimientoVO>();

				for (PortafolioMovimiento portafolioMovimiento : lstPortafolioMovimiento) {
					LOGGER.debug("lista:" + portafolioMovimiento.toString());
					PortafolioMovimientoVO portafolioMovimientoVO = new PortafolioMovimientoVO();
					BeanUtils.copyProperties(portafolioMovimiento, portafolioMovimientoVO);
					portafolioMovimientoVO.setId(0L);
					lstPortafolioMovimientoVO.add(portafolioMovimientoVO);
				}
			}
		}catch(Exception e) {
			LOGGER.info("Error: " + e.getMessage());
			e.printStackTrace();
		}
		return lstPortafolioMovimientoVO;
	}
}
