package com.pro.base.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.constantes.Constantes;
import com.pro.base.dao.CatalogoPantallaBitacoraDAO;
import com.pro.base.dto.CatalogoPantallaBitacoraVO;
import com.pro.base.entity.CatalogoPantallaBitacora;
import com.pro.base.service.CatalogoPantallaBitacoraService;

@Service
public class CatalogoPantallaBitacoraServiceImpl implements CatalogoPantallaBitacoraService {
	
	@Autowired
	private CatalogoPantallaBitacoraDAO catPantallaBitacoraDAO;

	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(CatalogoPantallaBitacoraServiceImpl.class);


	@Override
	public  CatalogoPantallaBitacora  ObtieneIdPantalla(String url) {
		 
		return   ObtieneIdPantalla(url);
	}

	@Override
	public List<CatalogoPantallaBitacoraVO> obtenerListaPantalla(Integer activos) {
		List<CatalogoPantallaBitacoraVO>  listaCatPantallaBitacoraVO = new ArrayList<>(); 
		logger.info("entro");
		try {
			
			List<CatalogoPantallaBitacora> listaCatPantallaBitacora = catPantallaBitacoraDAO.buscarListaPantallasModulo(activos);
			
			logger.info("resultado " + listaCatPantallaBitacora.size());

			for (CatalogoPantallaBitacora registro : listaCatPantallaBitacora) {
				CatalogoPantallaBitacoraVO registroVO = new CatalogoPantallaBitacoraVO();
				logger.info("registro: " + registro);
				if (registro.getActivo() == Constantes.EstatusActivo ) {
					BeanUtils.copyProperties(registro, registroVO);
					logger.info("registroVO: " + registroVO);
					listaCatPantallaBitacoraVO.add(registroVO);
				}
			}
			
			
			logger.info("resultado " + listaCatPantallaBitacoraVO.size());
			
		}catch(Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
			listaCatPantallaBitacoraVO = null; 
		}
		
		return listaCatPantallaBitacoraVO;
	}
	
	@Override
	public List<CatalogoPantallaBitacoraVO> obtenerListaModulo(Integer activos) {
		List<CatalogoPantallaBitacoraVO>  listaCatPantallaBitacoraVO = new ArrayList<>(); 
		logger.info("entro");
		try {
			
			List<CatalogoPantallaBitacora> listaCatPantallaBitacora = catPantallaBitacoraDAO.buscarListaModulo(activos);
			
			logger.info("resultado " + listaCatPantallaBitacora.size());

			for (CatalogoPantallaBitacora registro : listaCatPantallaBitacora) {
				CatalogoPantallaBitacoraVO registroVO = new CatalogoPantallaBitacoraVO();
				
				if (registro.getActivo() == Constantes.EstatusActivo ) {
					BeanUtils.copyProperties(registro, registroVO);
					listaCatPantallaBitacoraVO.add(registroVO);
				}
			}
			
			
			logger.info("resultado " + listaCatPantallaBitacoraVO.size());
			
		}catch(Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
			listaCatPantallaBitacoraVO = null; 
		}
		
		return listaCatPantallaBitacoraVO;
	}


}
