package com.pro.calculadoras.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.calculadoras.dao.CarteraLiquidadaCovafDAO;
import com.pro.calculadoras.entity.CarteraLiquidadaCovaf;
import com.pro.calculadoras.service.CarteraLiquidadaCovafService;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;


@Service
public class CarteraLiquidadaCovafServiceImpl implements CarteraLiquidadaCovafService {

	@Autowired
	CarteraLiquidadaCovafDAO carteraLiquidadaCovafDAO;
	

	@Override
	public List<ConciliacionCarteraVO> getCarteraByFechaArchivo(Date fechaArchivo){
		List<ConciliacionCarteraVO> listaConciliacionCarteraVO = new ArrayList<ConciliacionCarteraVO>();
		
		List<CarteraLiquidadaCovaf> lisataPositionCovaf = carteraLiquidadaCovafDAO.getMovimientosByFechaArchivo(fechaArchivo);
		
		if(lisataPositionCovaf != null && lisataPositionCovaf.size() > 0){
			
			for(CarteraLiquidadaCovaf carteraLiquidadaCustodio :lisataPositionCovaf){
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


	@Override
	public Boolean existenMasDeDosMovimientosByFechaArchivo(Date fechaArchivo){
		
		Boolean existenMasDeDos = carteraLiquidadaCovafDAO.existenMasDeDosMovimientosByFechaArchivo(fechaArchivo);
		
		return existenMasDeDos;
	}
}
