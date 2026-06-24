package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.CatalogoEstatusMejorEjecucionJPA;
import com.pro.pap.mercados.dao.MonitoreoOrdenesDAO;
import com.pro.pap.mercados.dao.PortafolioMovimientoDAO;
import com.pro.pap.mercados.entity.BitacoraOperaciones;
import com.pro.pap.mercados.entity.CatalogoEstatusMejorEjecucion;
import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.MonitoreoOrdenesService;
import com.pro.pap.mercados.vo.BitacoraOperacionesVO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;
@Service
public class MonitoreoOrdenesServiceImpl implements MonitoreoOrdenesService {

	@Autowired
	MonitoreoOrdenesDAO monitoreoOrdenesDAO;

	@Autowired
	CatalogoEstatusMejorEjecucionJPA catalagoEstatusMejorEjecucionJPA;




	private static final Logger LOGGER = LoggerFactory.getLogger(BitacoraOperacionesServiceImpl.class);


	/**
	 * OBTENER LISTA DE ORDENES 
	 */
	public List<BitacoraOperacionesVO> obtenerMonitoreoOrdenes() {
		List<BitacoraOperacionesVO> listaVO = new ArrayList<BitacoraOperacionesVO>();
		LOGGER.info("***entro service consultar lista de ordenes---> ");

		try {
			List <CatalogoEstatusMejorEjecucion> listaEstatus = catalagoEstatusMejorEjecucionJPA.findAll();
			LOGGER.info ("tamanio de la lista estatus:[ " + listaEstatus.size() + "]");
			for(CatalogoEstatusMejorEjecucion estatus : listaEstatus) {
				
				List<BitacoraOperaciones> lista = monitoreoOrdenesDAO.obtenerMonitoreoOrdenes(estatus.getId());
				
				if(lista != null && lista.size() > 0){
					LOGGER.info("******En estatus:[ " + estatus.getDescripcion()+ "]" + "[ tamanio: " + lista.size() + "]");
					for(BitacoraOperaciones ordenes: lista){
						BitacoraOperacionesVO listaOrdenesVO = new BitacoraOperacionesVO(); 
						BeanUtils.copyProperties(ordenes, listaOrdenesVO);
						listaVO.add(listaOrdenesVO);
					
						
					}
				}else {
					LOGGER.info("lista vacia");
				}
			}

		} catch (Exception e) {

			e.printStackTrace();
		}
        
		return listaVO;


	}


	







}
