package com.pro.pad.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.service.BitacoraActividadService;
import com.pro.pad.constants.ConstantesPAD;
import com.pro.pad.dao.PeriodicidadDAO;
import com.pro.pad.dao.PeriodicidadJPA;
import com.pro.pad.entity.Periodicidad;
import com.pro.pad.service.PeriodicidadService;
import com.pro.pad.vo.PeriodicidadVO;

@Service
public class PeriodicidadServiceImpl implements PeriodicidadService {

	@Autowired
	private PeriodicidadJPA periodicidadJPA;

	@Autowired
	private PeriodicidadDAO periodicidadDAO;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;

	private static final Logger logger = (Logger) LoggerFactory.getLogger(PeriodicidadServiceImpl.class);

	public void guardar(PeriodicidadVO periodicidadVO) {
		Periodicidad periodicidad = new Periodicidad() ;
		periodicidadVO.setActivo(ConstantesPAD.EstatusActivo);
		BeanUtils.copyProperties(periodicidadVO, periodicidad);
		periodicidadJPA.save(periodicidad);
		
	

	}

	public void eliminar(PeriodicidadVO periodicidadVO) {
		List<PeriodicidadVO> periodicidad = new ArrayList<PeriodicidadVO>();
		if (periodicidadVO != null && periodicidadVO.getIdPeriodicidad() != 0) {
			periodicidadDAO.eliminarXId( ConstantesPAD.EstatusInactivo,periodicidadVO.getIdPeriodicidad());
			//TODO: EIBISA - Elimina periodo
			bitacoraActividadesService.insertaBitacoraActividadDespues(9, "cat_periodicidad","DELETE");
		}

	}

	public List<PeriodicidadVO> obtenerPeriodicidad() {
		logger.info("entro");
		List<PeriodicidadVO> listadoVO = new ArrayList<PeriodicidadVO>();
		List<Periodicidad> listado= periodicidadJPA.findAll();
		logger.info("resultado " + listado.size());

		for (Periodicidad registro : listado) {
			PeriodicidadVO registroVO = new PeriodicidadVO();
			if (registro.getActivo() == ConstantesPAD.EstatusActivo ) {
				BeanUtils.copyProperties(registro, registroVO);
				registroVO.setValor(registroVO.getValor().replaceAll(";", ",")); 
				registroVO.setValor(registroVO.getValor().replaceAll("1", "Lun")); 
				registroVO.setValor(registroVO.getValor().replaceAll("2", "Mar")); 
				registroVO.setValor(registroVO.getValor().replaceAll("3", "Mier")); 
				registroVO.setValor(registroVO.getValor().replaceAll("4", "Jue")); 
				registroVO.setValor(registroVO.getValor().replaceAll("5", "Vier")); 
				registroVO.setValor(registroVO.getValor().replaceAll("6", "Sab")); 
				registroVO.setValor(registroVO.getValor().replaceAll("7", "Dom")); 
				registroVO.setValor(registroVO.getValor().replaceAll("8", "Fin de mes")); 
				registroVO.setValor(registroVO.getValor().substring(0, registroVO.getValor().length()-1));
				listadoVO.add(registroVO);
				
			}
			 
		}
		logger.info("resultado " + listadoVO.size());
		return listadoVO;
	}
}
