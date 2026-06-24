package com.pro.calculadoras.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.calculadoras.dao.MovimientosCustodioDAO;
import com.pro.calculadoras.entity.MovimientosCustodio;
import com.pro.calculadoras.service.MovimientosCustodioService;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;


@Service
public class MovimientosCustodioServiceImpl implements MovimientosCustodioService {

	@Autowired
	MovimientosCustodioDAO movimientosCustodioDAO;


	
	@Override
	public List<ConciliacionCarteraVO> getMovimientosByFechaArchivo(Date fechaArchivo){
		List<ConciliacionCarteraVO> listaConciliacionCarteraVO = new ArrayList<ConciliacionCarteraVO>();
		
		List<MovimientosCustodio> listaMovimientosCustodio = movimientosCustodioDAO.getMovimientosByFechaArchivo(fechaArchivo);
		
		if(listaMovimientosCustodio != null && listaMovimientosCustodio.size() > 0){
			
			for(MovimientosCustodio movimientosCustodio :listaMovimientosCustodio){
				ConciliacionCarteraVO conciliacionCarteraVO = new ConciliacionCarteraVO();
				conciliacionCarteraVO.setEmisora(movimientosCustodio.getEmisora());
				conciliacionCarteraVO.setFechaArchivo(movimientosCustodio.getFechaArchivo());
				conciliacionCarteraVO.setFechaLiquidacion(movimientosCustodio.getFechaLiquidacion());
				conciliacionCarteraVO.setFondo(movimientosCustodio.getFondo());
				conciliacionCarteraVO.setSerie(movimientosCustodio.getSerie());
				conciliacionCarteraVO.setTipoInversion(movimientosCustodio.getTipoInversion());
				conciliacionCarteraVO.setTipoValor(movimientosCustodio.getTipoValor());
				conciliacionCarteraVO.setTitulos(movimientosCustodio.getTitulos());
				conciliacionCarteraVO.setTipoMovimiento(movimientosCustodio.getTipoMovimiento());
				conciliacionCarteraVO.setOperacion(movimientosCustodio.getOperacion());

				listaConciliacionCarteraVO.add(conciliacionCarteraVO);
			}

		}
		
		return listaConciliacionCarteraVO;
	}



}
