package com.pro.calculadoras.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.calculadoras.dao.PositionCovafDAO;
import com.pro.calculadoras.entity.PositionCovaf;
import com.pro.calculadoras.service.PositionCovafService;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;


@Service
public class PositionCovafServiceImpl implements PositionCovafService {

	@Autowired
	PositionCovafDAO positionCovafDAO;
	

	@Override
	public List<ConciliacionCarteraVO> getPositionCovafByFechaArchivo(Date fechaArchivo){
		List<ConciliacionCarteraVO> listaConciliacionCarteraVO = new ArrayList<ConciliacionCarteraVO>();
		
		List<PositionCovaf> lisataPositionCovaf = positionCovafDAO.getMovimientosByFechaArchivo(fechaArchivo);
		
		if(lisataPositionCovaf != null && lisataPositionCovaf.size() > 0){
			
			for(PositionCovaf positionCovaf :lisataPositionCovaf){
				ConciliacionCarteraVO conciliacionCarteraVO = new ConciliacionCarteraVO();
				conciliacionCarteraVO.setCosto(positionCovaf.getCosto());
				conciliacionCarteraVO.setEmisora(positionCovaf.getEmisora());
				conciliacionCarteraVO.setFechaArchivo(positionCovaf.getFechaArchivo());
				conciliacionCarteraVO.setFondo(positionCovaf.getFondo());
				conciliacionCarteraVO.setSerie(positionCovaf.getSerie());
				conciliacionCarteraVO.setTipoInversion(positionCovaf.getTipoInversion());
				conciliacionCarteraVO.setTipoValor(positionCovaf.getTipoValor());
				conciliacionCarteraVO.setTitulos(positionCovaf.getTitulos());

				conciliacionCarteraVO.setConcilFondo(positionCovaf.getFondo());
				conciliacionCarteraVO.setConcilTipoInversion(positionCovaf.getTipoInversion());
				conciliacionCarteraVO.setConcilTipoValor(positionCovaf.getTipoValor());
				conciliacionCarteraVO.setConcilEmisora(positionCovaf.getEmisora());
				conciliacionCarteraVO.setConcilSerie(positionCovaf.getSerie());
				
				listaConciliacionCarteraVO.add(conciliacionCarteraVO);
			}

		}
		
		return listaConciliacionCarteraVO;
	}

}
