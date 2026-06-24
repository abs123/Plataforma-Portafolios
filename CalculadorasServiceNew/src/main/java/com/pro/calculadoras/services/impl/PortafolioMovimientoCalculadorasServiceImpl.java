package com.pro.calculadoras.services.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pro.calculadoras.dao.PortafolioMovimientoCalculadorasJPA;
import com.pro.calculadoras.model.PortafolioMovimientoCalculadoras;
import com.pro.calculadoras.services.PortafolioMovimientoCalculadorasService;
import com.pro.calculadoras.vo.PortafolioMovimientoCalculadorasVO;

@Service
public class PortafolioMovimientoCalculadorasServiceImpl implements PortafolioMovimientoCalculadorasService{

	private static final Logger LOGGER = LoggerFactory.getLogger(PortafolioMovimientoCalculadorasServiceImpl.class);

	@Autowired
	private PortafolioMovimientoCalculadorasJPA portafolioMovimientoCalculadorasJPA;
	

	@Override
	public void saveListaMovimientoCalculadorasVO(List<PortafolioMovimientoCalculadorasVO> listaPortafolioMovimientoCalculadorasVO, Integer ctArchCve) {
		List<PortafolioMovimientoCalculadoras> listaPortafolioMovimientoCalculadoras = new ArrayList<>(); 
		LOGGER.info("idArchivo " + ctArchCve + " entra al metodo de guardar lista  "  + listaPortafolioMovimientoCalculadoras.size());
		
		if(listaPortafolioMovimientoCalculadorasVO!= null && !listaPortafolioMovimientoCalculadorasVO.isEmpty()) {
			for(PortafolioMovimientoCalculadorasVO portafolioMovimientoCalculadorasVO: listaPortafolioMovimientoCalculadorasVO) {
				PortafolioMovimientoCalculadoras  portafolioMovimientoCalculadoras = new PortafolioMovimientoCalculadoras(); 
				BeanUtils.copyProperties(portafolioMovimientoCalculadorasVO, portafolioMovimientoCalculadoras);
				listaPortafolioMovimientoCalculadoras.add(portafolioMovimientoCalculadoras);
			}
			portafolioMovimientoCalculadorasJPA.saveAll(listaPortafolioMovimientoCalculadoras);
			LOGGER.info("----------------Copia terminada con exito!!!!----------------------------");
		}else {
			LOGGER.warn("Se recibe lista vacia o nula.");
		}
	}
	

	@Override
	@Transactional
	public void borrarPortafolioMovimientoCalculadoraXFechaOperacion(Date fecha, Integer ctArchCve)throws Exception {
		LOGGER.info("idArchivo " + ctArchCve + " entra a borrar en la tabla de portafolio movimiento con fecha operacion "  + fecha );
		if(fecha!= null ) {
			
			portafolioMovimientoCalculadorasJPA.deleteAllByFechaOperacion(fecha);
				LOGGER.info("----------------Borrado de informacion PortafolioMovimiento Calculadoras  terminada con exito!!!!----------------------------");
			
		}else {
			LOGGER.warn("Se recibe fecha nula.");
			throw new Exception ("Error al copiar la informacion "); 
		}
	}
}
