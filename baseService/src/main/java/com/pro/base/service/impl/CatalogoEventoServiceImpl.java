package com.pro.base.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.constantes.Constantes;
import com.pro.base.dao.CatalogoEventoJPA;
import com.pro.base.entity.CatalogoEventoBitacora;
import com.pro.base.service.CatalogoEventoService;
import com.pro.base.vo.CatalogoEventoVO;

@Service
public class CatalogoEventoServiceImpl implements CatalogoEventoService{

 
	
	@Autowired
	private CatalogoEventoJPA catalogoEventoJPA; 
	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(CatalogoEventoServiceImpl.class);

	@Override
	public List<CatalogoEventoVO> obtenerListaFuenteDatos(Integer activos) {
		List<CatalogoEventoVO>  listaCatalogoEventoVO = null; 
		logger.info("entro");
		try {
			
			List<CatalogoEventoBitacora> listaCatalogoEvento = catalogoEventoJPA.findAllByActivo(activos);
			listaCatalogoEventoVO = new ArrayList<>();
			
			logger.info("resultado " + listaCatalogoEvento.size());
			
			for (CatalogoEventoBitacora registro : listaCatalogoEvento) {
				CatalogoEventoVO registroVO = new CatalogoEventoVO();
				if (registro.getActivo() == Constantes.EstatusActivo ) {
					BeanUtils.copyProperties(registro, registroVO);
					registroVO.setIdEvento(registro.getId());
					

					listaCatalogoEventoVO.add(registroVO);
				}
			}
			logger.info("resultado " + listaCatalogoEventoVO.size());
			
			
		}catch(Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
			listaCatalogoEventoVO = null; 
		}
		
		return listaCatalogoEventoVO;
	}

	@Override
	public CatalogoEventoVO guardar(CatalogoEventoVO catalogoEventoVO) {
		
		CatalogoEventoVO resultadoVO =  new CatalogoEventoVO (); 
		CatalogoEventoBitacora resultado =  new CatalogoEventoBitacora (); 
		
		try {
		logger.info("guardar ");
		BeanUtils.copyProperties(catalogoEventoVO, resultado);
		resultado.setId(45);
		
		
		BeanUtils.copyProperties(resultado, resultadoVO);
		resultadoVO.setIdEvento(resultado.getId());
		
		}catch(Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
			resultadoVO = null; 
		}
		
		return resultadoVO;
	}

	
}
