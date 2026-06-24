package com.pro.base.service.impl;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.constantes.Constantes;
import com.pro.base.dao.FuenteDatosDAO;
import com.pro.base.dao.FuenteDatosJPA;
import com.pro.base.entity.FuenteDatos;
import com.pro.base.service.BitacoraActividadService;
import com.pro.base.service.FuenteDatosService;
import com.pro.base.vo.FuenteDatosVO;

@Service
public class FuenteDatosServiceImpl implements FuenteDatosService{

	@Autowired
	private FuenteDatosJPA fuenteDatosJPA;

	@Autowired 
	private FuenteDatosDAO fuenteDatosDAO;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;

	private static final Logger logger = (Logger) LoggerFactory.getLogger(FuenteDatosServiceImpl.class);


	public void guardar(FuenteDatosVO fuenteDatosVO) {
		if (fuenteDatosVO != null) {
			if (fuenteDatosVO.getIdFuenteDatos() == null) {
				bitacoraActividadesService.insertaBitacoraActividadDespues(10, "fuente_datos", "INSERT");
			}else {
				bitacoraActividadesService.insertaBitacoraActividadDespues(11, "fuente_datos", "UPDATE");
			}
			
			FuenteDatos fuenteDatos = new FuenteDatos() ;
			BeanUtils.copyProperties(fuenteDatosVO, fuenteDatos);
			fuenteDatosJPA.save(fuenteDatos);
			logger.info("idFuenteDatos:" + fuenteDatos.getIdFuenteDatos().toString());
			fuenteDatos.setIdFuenteDatos(fuenteDatos.getIdFuenteDatos());
		}



	}

	/**
	 * METODO ELIMINAR
	 */
	public void eliminar(FuenteDatosVO fuenteDatosVO) {
		if (fuenteDatosVO != null && fuenteDatosVO.getIdFuenteDatos() != BigInteger.ZERO) {
			fuenteDatosDAO.eliminarXId(Constantes.EstatusInactivo, fuenteDatosVO.getIdFuenteDatos());
		}




	}

	public FuenteDatosVO obtenerFuenteDatos(BigInteger idFuenteDatos) {
		logger.debug("entro");
		FuenteDatos registro= fuenteDatosJPA.findByIdFuenteDatos(idFuenteDatos);
		FuenteDatosVO registroVO = new FuenteDatosVO();
		BeanUtils.copyProperties(registro, registroVO);
		logger.info("respuesta: " + registro);
		return registroVO;
	}
	
	public FuenteDatosVO obtenerFuenteDatosxProveedor(String proveedor) {
		logger.info("entra a obtener los datos de conexion en la tabla de fuente_datos de el proveedor " + proveedor );
		FuenteDatos registro= fuenteDatosJPA.findByProveedor(proveedor);
		FuenteDatosVO registroVO = new FuenteDatosVO();
		BeanUtils.copyProperties(registro, registroVO);
		return registroVO;
	}

	public List<FuenteDatosVO> obtenerListaFuenteDatos() {
		logger.info("entro");
		List<FuenteDatosVO> listadoVO = new ArrayList<FuenteDatosVO>();
		List<FuenteDatos> listado= fuenteDatosJPA.findAll();
		logger.info("resultado " + listado.size());
		
		for (FuenteDatos registro : listado) {
			FuenteDatosVO registroVO = new FuenteDatosVO();
			if (registro.getActivo() == Constantes.EstatusActivo ) {
				BeanUtils.copyProperties(registro, registroVO);
				listadoVO.add(registroVO);
			}
		}
		logger.info("resultado " + listadoVO.size());
		

		return listadoVO;
	}
	
	public List<FuenteDatosVO> obtenerListaFuenteDatosXStatus(Integer status) {
		logger.info("entro con status: " + status);
		List<FuenteDatosVO> listadoVO = new ArrayList<FuenteDatosVO>();
		List<FuenteDatos> listado= fuenteDatosJPA.findAllByActivo(status);
		logger.info("resultado " + listado.size());
		
		for (FuenteDatos registro : listado) {
			FuenteDatosVO registroVO = new FuenteDatosVO();
			if (registro.getActivo() == Constantes.EstatusActivo ) {
				BeanUtils.copyProperties(registro, registroVO);
				listadoVO.add(registroVO);
			}
		}
		logger.info("resultado " + listadoVO.size());
		

		return listadoVO;
	}


}
