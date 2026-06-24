package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.pro.email.service.EmailService;
import com.pro.pap.mercados.dao.ArchivosMejorEjecucionJPA;
import com.pro.pap.mercados.dao.BitacoraOperacionesDAO;
import com.pro.pap.mercados.dao.BitacoraOperacionesJPA;
import com.pro.pap.mercados.dao.ComentariosMejorEjecucionJPA;
import com.pro.pap.mercados.dao.FindAllOrdenesDAO;
import com.pro.pap.mercados.dao.PortafolioMovimientoDAO;
import com.pro.pap.mercados.dao.impl.ConstantesMejorEjecucion;
import com.pro.pap.mercados.entity.ArchivoMejorEjecucion;
import com.pro.pap.mercados.entity.BitacoraOperaciones;
import com.pro.pap.mercados.entity.ComentariosMejorEjecucion;
import com.pro.pap.mercados.service.BitacoraOperacionesService;
import com.pro.pap.mercados.service.FindAllOrdenesService;
import com.pro.pap.mercados.vo.ArchivoMejorEjecucionVO;
import com.pro.pap.mercados.vo.BitacoraOperacionesVO;
import com.pro.pap.mercados.vo.ComentariosMejorEjecucionVO;

@Service
public class FindAllOrdenesServiceImpl implements FindAllOrdenesService {
	
	@Autowired
	PortafolioMovimientoDAO portafolioMovimientoDAO;
	
	@Autowired
	ArchivosMejorEjecucionJPA archivosMejorEjecucionJPA;
	
	@Autowired
	ComentariosMejorEjecucionJPA comentariosMejorEjecucionJPA;
	
	@Autowired
	BitacoraOperacionesDAO bitacoraOperacionesDAO;
	
	@Autowired
	BitacoraOperacionesService bitacoraOperacionesService;
	
	@Autowired
	FindAllOrdenesDAO findAllOrdenesDAO;
	
	@Autowired
	BitacoraOperacionesJPA bitacoraOperacionesJPA;
	
	@Autowired
	@Qualifier(value="emailService")
	EmailService emailService;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(FindAllOrdenesServiceImpl.class);
	
	public List<BitacoraOperacionesVO> findAllOrdenes(BitacoraOperacionesVO objBitacoraOperacionesVO) {
		List<BitacoraOperacionesVO> listaVO = null; 
		LOGGER.info("entro service consultar lista de ordenes estatus: " + objBitacoraOperacionesVO.getIdEstatus());

		try {
			
			BitacoraOperaciones objBitacoraOperaciones = new BitacoraOperaciones(); 
			BeanUtils.copyProperties(objBitacoraOperacionesVO, objBitacoraOperaciones);
	
			List<BitacoraOperaciones> lista = findAllOrdenesDAO.findAllOrdenes(objBitacoraOperaciones);
			
			LOGGER.info("Tamaño lista: " +  lista.size());
			if(lista != null && lista.size() > 0){
				listaVO = new ArrayList<BitacoraOperacionesVO>();
				for(BitacoraOperaciones ordenes: lista){
					BitacoraOperacionesVO listaOrdenesVO = new BitacoraOperacionesVO(); 
					BeanUtils.copyProperties(ordenes, listaOrdenesVO);
					listaVO.add(listaOrdenesVO);
				}
			}	
			LOGGER.debug("listaOrdenesVO: " + listaVO.toString() );

		} catch (Exception e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
		}
		return listaVO;
	}
	
	@Override
	public List<ArchivoMejorEjecucionVO> obtenerListaArchivosMejorEjecucion(Long idOrdenCrims) {

		LOGGER.info("se encontro orden idOrdenCrims: " +  idOrdenCrims);
		List<ArchivoMejorEjecucionVO> listaArchivosVO  = null;
		List<ArchivoMejorEjecucion> listaArchivos  =  archivosMejorEjecucionJPA.findByIdOrdenCrims(idOrdenCrims);
		
		if (listaArchivos != null) {
			LOGGER.info("se encontro lista de archivos para el idOrdenCrims: " +  idOrdenCrims);
			
			listaArchivosVO  = new ArrayList<>();
			for (ArchivoMejorEjecucion archivoMejorEjecucion : listaArchivos) {
				ArchivoMejorEjecucionVO archivoMejorEjecucionVO  = new ArchivoMejorEjecucionVO();
				BeanUtils.copyProperties(archivoMejorEjecucion, archivoMejorEjecucionVO);
				listaArchivosVO.add(archivoMejorEjecucionVO);
			}
		}
		
		return listaArchivosVO;
	}
	
	
	@Override
	public List<ComentariosMejorEjecucionVO> obtenerListaComentarioMejorEjecucion(Long idOrdenCrims) {

		LOGGER.info("se encontro orden id portafolioMovimiento: " +  idOrdenCrims);
		List<ComentariosMejorEjecucionVO> listaComentariosVO  = null;
		List<ComentariosMejorEjecucion> listaComentarios  =  comentariosMejorEjecucionJPA.findByIdOrdenCrims(idOrdenCrims);
		
		if (listaComentarios != null) {
			LOGGER.info("se encontro lista de archivos para el idPortafolioMovimiento: " +  idOrdenCrims);
			
			listaComentariosVO  = new ArrayList<>();
			for (ComentariosMejorEjecucion comentariosMejorEjecucion : listaComentarios) {
				ComentariosMejorEjecucionVO comentariosMejorEjecucionVO  = new ComentariosMejorEjecucionVO();
				BeanUtils.copyProperties(comentariosMejorEjecucion, comentariosMejorEjecucionVO);
				listaComentariosVO.add(comentariosMejorEjecucionVO);
			}
		}
		
		return listaComentariosVO;
	}
	
	
	
	
	public Boolean habilitarOrden (List<BitacoraOperacionesVO> lstBitacoraVO,String usuario) {
		Boolean actualizo = false;
		
		LOGGER.info("habilitar orden en prorroga: " + lstBitacoraVO.size() );
		
		try{
			if(lstBitacoraVO!= null && !lstBitacoraVO.isEmpty()) {
				for(BitacoraOperacionesVO bitacoraOperacionesVO:  lstBitacoraVO) {
				LOGGER.info("actualizar idOrdenCrims " + bitacoraOperacionesVO.getIdOrdenCrims() + " esta el checked: " +  bitacoraOperacionesVO.getCheked() );
				LOGGER.info("correo a enviar notificacion: " + bitacoraOperacionesVO.getCorreo() );
				if(bitacoraOperacionesVO.getIdOrdenCrims() != null && bitacoraOperacionesVO.getCheked()) {
						
						Map<String, String> params = new HashMap<String , String>();
						params.put("IdOrdenCrims" ,bitacoraOperacionesVO.getIdOrdenCrims().toString() );
						params.put("horas",bitacoraOperacionesVO.getTiempoOrden());
						params.put("to",bitacoraOperacionesVO.getCorreo());
						
						emailService.sendEmailByEventoCorreo(31, params,bitacoraOperacionesVO.getCorreo(), null);

						BitacoraOperacionesVO bi = new BitacoraOperacionesVO();
					
						bi.setId(null);
						bi.setIdOrdenCrims(bitacoraOperacionesVO.getIdOrdenCrims());
						bi.setIdEstatus((byte)3);
						bi.setFechaEvento(new Date());
						bi.setIdEvento(ConstantesMejorEjecucion.SE_HABILITA_ORDEN_PRORROGA);
						bi.setUsuario(usuario);
						bitacoraOperacionesService.insertaBitacoraMejorEjecucion(bi);

						actualizo = true;
					}
				}
			}
			
		}catch(Exception e) {
            LOGGER.error(e.getMessage());
            e.printStackTrace();
        }
		return actualizo;
		
	}
	
	
	
	public List<BitacoraOperacionesVO> obtenerOrdenesFechaLiquidacion(Date fechaLiquidacion,Byte idEstatus) {
		List<BitacoraOperacionesVO> listaOrdenes = null;
		
		Boolean existeProrroga = false;
		LOGGER.info("Entro service:"   + fechaLiquidacion);
		try {
			List<BitacoraOperaciones> listaFL = null;

			listaFL = findAllOrdenesDAO.obtenerFechaLiquidacion(fechaLiquidacion,idEstatus);


			LOGGER.info("Tamaño: " + listaFL.size());

			if (listaFL != null && listaFL.size()> 0) {
				listaOrdenes = new ArrayList<BitacoraOperacionesVO>();

				for (BitacoraOperaciones bitacoraOperaciones : listaFL) {
					LOGGER.info("tamaño lista:" + bitacoraOperaciones.toString());
					BitacoraOperacionesVO bitacoraOperacionesVO = new BitacoraOperacionesVO();
					BeanUtils.copyProperties(bitacoraOperaciones, bitacoraOperacionesVO);
					
					//Agregar los comentarios
					List<ComentariosMejorEjecucionVO> listaComentarioVO = this.obtenerListaComentarioMejorEjecucion(bitacoraOperacionesVO.getIdOrdenCrims());
					if (listaComentarioVO != null) {
						bitacoraOperacionesVO.setListaComentariosMejorEjecucionVO(listaComentarioVO);
					}
					
					//Agregar los archivos 
					List<ArchivoMejorEjecucionVO> listaArchivosVO  =  this.obtenerListaArchivosMejorEjecucion(bitacoraOperacionesVO.getIdOrdenCrims());
				
					if (listaArchivosVO != null) {
						bitacoraOperacionesVO.setListarchivoMejorEjecucionVO(listaArchivosVO);
					}
					
					//Validar log 
					List<BitacoraOperacionesVO> listaLogVO = this.obtenerLog(bitacoraOperacionesVO.getIdOrdenCrims());
					if(listaLogVO != null) {
						bitacoraOperacionesVO.setListaLogVO (listaLogVO);
						
					}
					
					existeProrroga = bitacoraOperacionesService.validarSolicitudProrroga(bitacoraOperacionesVO.getIdOrdenCrims());
					
					if (existeProrroga == true) {
						bitacoraOperacionesVO.setExisteProrroga(true);
					}
					else {
						bitacoraOperacionesVO.setExisteProrroga(false);
					}
					
					
					listaOrdenes.add(bitacoraOperacionesVO);
				}
			}
			

		} catch (Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
		}

		return listaOrdenes;

	}
	

	public List <BitacoraOperacionesVO> obtenerLog(Long idOrdenCrims) {
		List <BitacoraOperacionesVO> ordenVO = null;
		LOGGER.info("entro a consultar el log de la orden: " + idOrdenCrims);
		List<BitacoraOperaciones> lista = findAllOrdenesDAO.obtenerLogBitacora(idOrdenCrims);
		

		if (lista != null) {
			ordenVO = new ArrayList<BitacoraOperacionesVO> ();
			
			for(BitacoraOperaciones bi : lista) {
				BitacoraOperacionesVO bitacoraOperacionesVO = new BitacoraOperacionesVO();	
				BeanUtils.copyProperties(bi, bitacoraOperacionesVO);
				ordenVO.add(bitacoraOperacionesVO);
			}
			
		}
		return ordenVO;

	}
	
	
	
	
	
	
	
}