package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.ModificacionPortafolioDAO;
import com.pro.pap.mercados.dao.PortafolioMovimientoDAO;
import com.pro.pap.mercados.dao.SecurityUserDAO;
import com.pro.pap.mercados.entity.ModificacionPortafolio;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.entity.SecurityUser;
import com.pro.pap.mercados.service.ModMovimientosPortafolioService;
import com.pro.pap.mercados.vo.ModificacionPortafolioVO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

@Service
public class ModMovimientosPortafolioServiceImpl implements ModMovimientosPortafolioService {

	@Autowired
	ModificacionPortafolioDAO modificacionPortafolioDAO;

	@Autowired
	private SecurityUserDAO securityUserDAO;

	@Autowired
	PortafolioMovimientoDAO portafolioMovimientoDAO;



	@Override
	public List<ModificacionPortafolioVO> getProtafolioMovimientosByFechaOperacionAndStatus(Date fechaOperacion, String status, String usuario) {
		List<ModificacionPortafolio> result = modificacionPortafolioDAO.getModificacionPortafolioByFechaOperacionAndUsuario(fechaOperacion, usuario);
		List<ModificacionPortafolioVO> resultData = null;

		if(result != null && !result.isEmpty()){
			resultData = new ArrayList<ModificacionPortafolioVO>();
			for(ModificacionPortafolio movimiento: result){
				resultData.add(new ModificacionPortafolioVO(movimiento));
			}
		}

		return resultData;

	}

	@Override
	public ModificacionPortafolioVO saveModificacionPortafolio(Date fechaSolicitud, Long portafolioMovId, String userName){

		ModificacionPortafolio datoModificar = new ModificacionPortafolio();

		if(portafolioMovId != null)
			datoModificar.setPortafolioMovimiento(portafolioMovimientoDAO.getMovimientosById(portafolioMovId));
		else
			return null;
		if(userName != null)
			datoModificar.setUsuarioSolicitante(securityUserDAO.buscarByUsuarioSistema(userName));
		else 
			return null;
		if(fechaSolicitud != null)
			datoModificar.setFechaSolicitud(fechaSolicitud);
		else 
			return null;

		datoModificar.setMonto(datoModificar.getPortafolioMovimiento().getMonto());
		datoModificar.setPrecioLimpio(datoModificar.getPortafolioMovimiento().getPrecioLimpio());
		return new ModificacionPortafolioVO(modificacionPortafolioDAO.save(datoModificar));

	}

	@Override
	public ModificacionPortafolioVO saveModificacionPortafolio(Date fechaSolicitud, Double montoSolicitud, Double precioLimpioSolicitud, Long portafolioMovId, String userName){

		ModificacionPortafolio datoModificar = new ModificacionPortafolio();

		if(portafolioMovId != null)
			datoModificar.setPortafolioMovimiento(portafolioMovimientoDAO.getMovimientosById(portafolioMovId));
		else
			return null;
		if(userName != null)
			datoModificar.setUsuarioSolicitante(securityUserDAO.buscarByUsuarioSistema(userName));
		else 
			return null;

		return new ModificacionPortafolioVO(modificacionPortafolioDAO.save(datoModificar));

	}

	@Override
	public ModificacionPortafolioVO realizaModificacionMovimiento(ModificacionPortafolioVO movimiento, Date fechaModidficacion, String status, String userName){
		if(movimiento != null && movimiento.getIdModificacion() != null && movimiento.getPortafolioMovimiento() != null ){
			ModificacionPortafolio datoModificar = new ModificacionPortafolio();
			datoModificar.setIdModificacion(movimiento.getIdModificacion());
			datoModificar.setFechaSolicitud(movimiento.getFechaSolicitud());
			datoModificar.setMonto(movimiento.getMontoSolicitud());
			datoModificar.setPrecioLimpio(movimiento.getPrecioLimpioSolicitud());
			datoModificar.setUsuarioSolicitante(securityUserDAO.buscarByUsuarioSistema(movimiento.getUsuarioSolicitante().getUsername()));
			datoModificar.setFechaModificacion(fechaModidficacion);
			datoModificar.setMonto(movimiento.getMontoModificacion());
			datoModificar.setPrecioLimpio(movimiento.getPrecioLimpioModificacion());
			datoModificar.setUsuarioModificacion(securityUserDAO.buscarByUsuarioSistema(userName));

			//			modificacionPortafolioDAO.save(datoModificar);

			datoModificar.setPortafolioMovimiento(portafolioMovimientoDAO.getMovimientosById(movimiento.getPortafolioMovimiento().getId()));
			datoModificar.getPortafolioMovimiento().setMonto(movimiento.getMontoModificacion());
			datoModificar.getPortafolioMovimiento().setPrecioLimpio(movimiento.getPrecioLimpioModificacion());
			datoModificar.getPortafolioMovimiento().setStatus(status);

			portafolioMovimientoDAO.actualizaMonto(movimiento.getPortafolioMovimiento().getId(), movimiento.getMontoModificacion(), movimiento.getPrecioLimpioModificacion(), status);
			return new ModificacionPortafolioVO(modificacionPortafolioDAO.save(datoModificar));
		}else return null;		
	}

	@Transactional
	@Override
	public void confirmarOperacion(PortafolioMovimientoVO movimientoVO){

		PortafolioMovimiento portafolioMovimiento = portafolioMovimientoDAO.getMovimientosById(movimientoVO.getId());
		if(portafolioMovimiento != null){

			ModificacionPortafolio datoModificar = new ModificacionPortafolio();
			datoModificar.setEstatus(movimientoVO.getOperacion());
			datoModificar.setPortafolioMovimiento(portafolioMovimiento);
			datoModificar.setFechaSolicitud(new Date());
			datoModificar.setUsuarioSolicitante(new SecurityUser(movimientoVO.getIdUsuarioSolicitante()));
			datoModificar.setFechaModificacion(null);
			datoModificar.setUsuarioModificacion(null);


			datoModificar.setClasificacionInstrumento(portafolioMovimiento.getClasificacionInstrumento());
			datoModificar.setComision(portafolioMovimiento.getComision());
			datoModificar.setContraparte(portafolioMovimiento.getContraparte());
			datoModificar.setCvePortafolio(portafolioMovimiento.getCvePortafolio());
			datoModificar.setEmisora(portafolioMovimiento.getEmisora());
			datoModificar.setFechaLiquidacion(portafolioMovimiento.getFechaLiquidacion());
			datoModificar.setFechaOperacion(portafolioMovimiento.getFechaOperacion());
			datoModificar.setFechaVencimiento(portafolioMovimiento.getFechaVencimiento());
			datoModificar.setIdCRIMS(portafolioMovimiento.getIdCRIMS());
			datoModificar.setImpuesto(portafolioMovimiento.getImpuesto());
			datoModificar.setMatutinoVespertino(portafolioMovimiento.getMatutinoVespertino());
			datoModificar.setModulo(portafolioMovimiento.getModulo());
			datoModificar.setMonto(portafolioMovimiento.getMonto());
			datoModificar.setMonedaInstrumento(portafolioMovimiento.getMonedaInstrumento());
			datoModificar.setMonedaOperacion(portafolioMovimiento.getMonedaOperacion());
			datoModificar.setMontoSucio(portafolioMovimiento.getMontoSucio());
			datoModificar.setPrecioLimpio(portafolioMovimiento.getPrecioLimpio());
			datoModificar.setPrecioSucio(portafolioMovimiento.getPrecioSucio());
			datoModificar.setSerie(portafolioMovimiento.getSerie());
			datoModificar.setStatus(portafolioMovimiento.getStatus());
			datoModificar.setSubtipo(portafolioMovimiento.getSubtipo());
			datoModificar.setTasa(portafolioMovimiento.getTasa());
			datoModificar.setTasaCupon(portafolioMovimiento.getTasaCupon());
			datoModificar.setTipoCambio(portafolioMovimiento.getTipoCambio());
			datoModificar.setTipoLiquidacion(portafolioMovimiento.getTipoLiquidacion());
			datoModificar.setTipoMovimiento(portafolioMovimiento.getTipoMovimiento());
			datoModificar.setTipoValor(portafolioMovimiento.getTipoValor());
			datoModificar.setTitulos(portafolioMovimiento.getTitulos());
			datoModificar.setUrlCartaConfirmacion(portafolioMovimiento.getUrlCartaConfirmacion());
			datoModificar.setUsuario(portafolioMovimiento.getUsuario());

			modificacionPortafolioDAO.save(datoModificar);

			portafolioMovimiento.setStatus(movimientoVO.getOperacion());
			portafolioMovimientoDAO.guardarMovimiento(portafolioMovimiento);
		}

	}
	
	@Transactional
	@Override
	public void actualizarOperacion(PortafolioMovimientoVO movimientoVO){

		PortafolioMovimiento portafolioMovimiento = portafolioMovimientoDAO.getMovimientosById(movimientoVO.getId());
		if(portafolioMovimiento != null){
			ModificacionPortafolio datoModificar = modificacionPortafolioDAO.getModificacionPortafolioById(movimientoVO.getIdModificacion());

			if(movimientoVO.getOperacion().equals("MODIFICAR")){

				if(datoModificar.getStatus().equals("CONTRAPARTE"))
					portafolioMovimiento.setStatus("CONFIRMADA");
				else
					portafolioMovimiento.setStatus(datoModificar.getStatus());

				portafolioMovimiento.setMonto(movimientoVO.getMonto());
				portafolioMovimiento.setPrecioLimpio(movimientoVO.getPrecioLimpio());
				portafolioMovimientoDAO.guardarMovimiento(portafolioMovimiento);

				datoModificar.setFechaModificacion(new Date());
				datoModificar.setUsuarioModificacion(new SecurityUser(movimientoVO.getIdUsuarioModifica()));
				datoModificar.setEstatus("MODIFICADA");
				modificacionPortafolioDAO.save(datoModificar);

			}else if(movimientoVO.getOperacion().equals("ELIMINAR")){
				portafolioMovimientoDAO.borrarMovimiento(portafolioMovimiento);

				datoModificar.setFechaModificacion(new Date());
				datoModificar.setUsuarioModificacion(new SecurityUser(movimientoVO.getIdUsuarioModifica()));
				datoModificar.setEstatus("ELIMINADA");
				modificacionPortafolioDAO.save(datoModificar);
			}else if(movimientoVO.getOperacion().equals("CANCELAR")){

				datoModificar.setFechaModificacion(new Date());
				datoModificar.setUsuarioModificacion(new SecurityUser(movimientoVO.getIdUsuarioModifica()));
				datoModificar.setEstatus("CANCELADA");

				portafolioMovimiento.setStatus(datoModificar.getStatus());
				portafolioMovimientoDAO.guardarMovimiento(portafolioMovimiento);
			}


		}

	}
	

	@Transactional
	@Override
	public void respaldarOperacionCanceladaCrims(PortafolioMovimiento portafolioMovimiento){

		if(portafolioMovimiento != null){

			ModificacionPortafolio datoModificar = new ModificacionPortafolio();
			BeanUtils.copyProperties(portafolioMovimiento, datoModificar);
			datoModificar.setPortafolioMovimiento(portafolioMovimiento);
			datoModificar.setFechaSolicitud(new Date());
			datoModificar.setUsuarioSolicitante(null);
			datoModificar.setFechaModificacion(null);
			datoModificar.setUsuarioModificacion(null);
			datoModificar.setEstatus("ELIMINADA");
			datoModificar.setStatus("ELIMINADA");
/*
			

			datoModificar.setClasificacionInstrumento(portafolioMovimiento.getClasificacionInstrumento());
			datoModificar.setComision(portafolioMovimiento.getComision());
			datoModificar.setContraparte(portafolioMovimiento.getContraparte());
			datoModificar.setCvePortafolio(portafolioMovimiento.getCvePortafolio());
			datoModificar.setEmisora(portafolioMovimiento.getEmisora());
			datoModificar.setFechaLiquidacion(portafolioMovimiento.getFechaLiquidacion());
			datoModificar.setFechaOperacion(portafolioMovimiento.getFechaOperacion());
			datoModificar.setFechaVencimiento(portafolioMovimiento.getFechaVencimiento());
			datoModificar.setIdCRIMS(portafolioMovimiento.getIdCRIMS());
			datoModificar.setImpuesto(portafolioMovimiento.getImpuesto());
			datoModificar.setMatutinoVespertino(portafolioMovimiento.getMatutinoVespertino());
			datoModificar.setModulo(portafolioMovimiento.getModulo());
			datoModificar.setMonto(portafolioMovimiento.getMonto());
			datoModificar.setMonedaInstrumento(portafolioMovimiento.getMonedaInstrumento());
			datoModificar.setMonedaOperacion(portafolioMovimiento.getMonedaOperacion());
			datoModificar.setMontoSucio(portafolioMovimiento.getMontoSucio());
			datoModificar.setPrecioLimpio(portafolioMovimiento.getPrecioLimpio());
			datoModificar.setPrecioSucio(portafolioMovimiento.getPrecioSucio());
			datoModificar.setSerie(portafolioMovimiento.getSerie());
			datoModificar.setStatus(portafolioMovimiento.getStatus());
			datoModificar.setSubtipo(portafolioMovimiento.getSubtipo());
			datoModificar.setTasa(portafolioMovimiento.getTasa());
			datoModificar.setTasaCupon(portafolioMovimiento.getTasaCupon());
			datoModificar.setTipoCambio(portafolioMovimiento.getTipoCambio());
			datoModificar.setTipoLiquidacion(portafolioMovimiento.getTipoLiquidacion());
			datoModificar.setTipoMovimiento(portafolioMovimiento.getTipoMovimiento());
			datoModificar.setTipoValor(portafolioMovimiento.getTipoValor());
			datoModificar.setTitulos(portafolioMovimiento.getTitulos());
			datoModificar.setUrlCartaConfirmacion(portafolioMovimiento.getUrlCartaConfirmacion());
			datoModificar.setUsuario(portafolioMovimiento.getUsuario());
*/
			modificacionPortafolioDAO.save(datoModificar);
		}

	}
}
