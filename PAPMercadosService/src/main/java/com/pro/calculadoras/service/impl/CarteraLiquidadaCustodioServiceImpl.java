package com.pro.calculadoras.service.impl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.calculadoras.dao.CarteraLiquidadaCustodioDAO;
import com.pro.calculadoras.entity.CarteraLiquidadaCustodio;
import com.pro.calculadoras.service.CarteraLiquidadaCustodioService;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;


@Service
public class CarteraLiquidadaCustodioServiceImpl implements CarteraLiquidadaCustodioService {

	@Autowired
	CarteraLiquidadaCustodioDAO carteraLiquidadaCustodioDAO;
	
	private final Logger LOGGER = LoggerFactory.getLogger(CarteraLiquidadaCustodioServiceImpl.class);
	

	@Override
	public List<ConciliacionCarteraVO> getCarteraByFechaArchivo(Date fechaArchivo){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		
		List<ConciliacionCarteraVO> listaConciliacionCarteraVO = new ArrayList<ConciliacionCarteraVO>();
		List<CarteraLiquidadaCustodio> lisataPositionCovaf = null;
		
		try {
			if (fechaArchivo.before(sdf.parse("2021-12-15"))) {
				LOGGER.info("fecha anterior al cambio de 1ISP 2021-12-15: " + fechaArchivo);
				lisataPositionCovaf = carteraLiquidadaCustodioDAO.getMovimientosByFechaArchivo(fechaArchivo);
			}else {
				LOGGER.info("fecha posterior al cambio de 1ISP 2021-12-15: " + fechaArchivo);
				lisataPositionCovaf = carteraLiquidadaCustodioDAO.getMovimientosByFechaArchivoposteriorCambio1ISP(fechaArchivo);	
			}
		} catch (ParseException e) {
			e.toString();
			e.printStackTrace();
		}
		
		if(lisataPositionCovaf != null && lisataPositionCovaf.size() > 0){
			
			for(CarteraLiquidadaCustodio carteraLiquidadaCustodio :lisataPositionCovaf){
				ConciliacionCarteraVO conciliacionCarteraVO = new ConciliacionCarteraVO();
				conciliacionCarteraVO.setCosto(carteraLiquidadaCustodio.getCosto());
				conciliacionCarteraVO.setEmisora(carteraLiquidadaCustodio.getEmisora());
				conciliacionCarteraVO.setFechaArchivo(carteraLiquidadaCustodio.getFechaArchivo());
				conciliacionCarteraVO.setFondo(carteraLiquidadaCustodio.getFondo());
				conciliacionCarteraVO.setSerie(carteraLiquidadaCustodio.getSerie());
				conciliacionCarteraVO.setTipoInversion(carteraLiquidadaCustodio.getTipoInversion());
				conciliacionCarteraVO.setTipoValor(carteraLiquidadaCustodio.getTipoValor());
				conciliacionCarteraVO.setTitulos(carteraLiquidadaCustodio.getTitulos());
				
				listaConciliacionCarteraVO.add(conciliacionCarteraVO);
			}

		}
		
		return listaConciliacionCarteraVO;
	}

}
