package com.pro.calculadoras.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.calculadoras.dao.MovimientosCovafDAO;
import com.pro.calculadoras.entity.MovimientosCovaf;
import com.pro.calculadoras.service.MovimientosCovafService;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;


@Service
public class MovimientosCovafServiceImpl implements MovimientosCovafService {

	@Autowired
	MovimientosCovafDAO movimientosCovafDAO;
	
	@Override
	public List<ConciliacionCarteraVO> getMovimientosByFechaArchivo(Date fechaArchivo){
		List<ConciliacionCarteraVO> listaConciliacionCarteraVO = new ArrayList<ConciliacionCarteraVO>();
		
		List<MovimientosCovaf> listaMovimientosCovaf = movimientosCovafDAO.getMovimientosByFechaArchivo(fechaArchivo);
		
		if(listaMovimientosCovaf != null && listaMovimientosCovaf.size() > 0){
			
			for(MovimientosCovaf movimientosCovaf :listaMovimientosCovaf){
				ConciliacionCarteraVO conciliacionCarteraVO = new ConciliacionCarteraVO();
				conciliacionCarteraVO.setEmisora(movimientosCovaf.getEmisora());
				conciliacionCarteraVO.setFechaArchivo(movimientosCovaf.getFechaArchivo());
				conciliacionCarteraVO.setFechaLiquidacion(movimientosCovaf.getFechaLiquidacion());
				conciliacionCarteraVO.setFondo(movimientosCovaf.getFondo());
				conciliacionCarteraVO.setSerie(movimientosCovaf.getSerie());
				conciliacionCarteraVO.setTipoInversion(movimientosCovaf.getTipoInversion());
				conciliacionCarteraVO.setTipoValor(movimientosCovaf.getTipoValor());
				conciliacionCarteraVO.setTitulos(movimientosCovaf.getTitulos());
				conciliacionCarteraVO.setTipoMovimiento(movimientosCovaf.getTipoMovimiento());
				conciliacionCarteraVO.setOperacion(movimientosCovaf.getOperacion());

				listaConciliacionCarteraVO.add(conciliacionCarteraVO);
			}

		}
		
		return listaConciliacionCarteraVO;
	}
	
	@Override
	public List<ConciliacionCarteraVO> getMovimientosAgrupadoByFechaArchivo(Date fechaArchivo){
		List<ConciliacionCarteraVO> listaConciliacionCarteraVO = new ArrayList<ConciliacionCarteraVO>();
		
		List<MovimientosCovaf> listaMovimientosCovaf = movimientosCovafDAO.getMovimientosAgrupadoByFechaArchivo(fechaArchivo);
		
		if(listaMovimientosCovaf != null && listaMovimientosCovaf.size() > 0){
			
			for(MovimientosCovaf movimientosCovaf :listaMovimientosCovaf){
				ConciliacionCarteraVO conciliacionCarteraVO = new ConciliacionCarteraVO();
				conciliacionCarteraVO.setEmisora(movimientosCovaf.getEmisora());
				conciliacionCarteraVO.setFechaArchivo(movimientosCovaf.getFechaArchivo());
				conciliacionCarteraVO.setFechaLiquidacion(movimientosCovaf.getFechaLiquidacion());
				conciliacionCarteraVO.setFondo(movimientosCovaf.getFondo());
				conciliacionCarteraVO.setSerie(movimientosCovaf.getSerie());
				conciliacionCarteraVO.setTipoInversion(movimientosCovaf.getTipoInversion());
				conciliacionCarteraVO.setTipoValor(movimientosCovaf.getTipoValor());
				conciliacionCarteraVO.setTitulos(movimientosCovaf.getTitulos());
				conciliacionCarteraVO.setTipoMovimiento(movimientosCovaf.getTipoMovimiento());
				conciliacionCarteraVO.setOperacion(movimientosCovaf.getOperacion());

				listaConciliacionCarteraVO.add(conciliacionCarteraVO);
			}

		}
		
		return listaConciliacionCarteraVO;
	}

	
	@Override
	public List<ConciliacionCarteraVO> getMovimientosSinTvByFechaArchivo(Date fechaArchivo){
		List<ConciliacionCarteraVO> listaConciliacionCarteraVO = new ArrayList<ConciliacionCarteraVO>();
		
		List<MovimientosCovaf> listaMovimientosCovaf = movimientosCovafDAO.getMovimientosSinTvByFechaArchivo(fechaArchivo);
		
		if(listaMovimientosCovaf != null && listaMovimientosCovaf.size() > 0){
			
			for(MovimientosCovaf movimientosCovaf :listaMovimientosCovaf){
				ConciliacionCarteraVO conciliacionCarteraVO = new ConciliacionCarteraVO();
				conciliacionCarteraVO.setEmisora(movimientosCovaf.getEmisora());
				conciliacionCarteraVO.setFechaArchivo(movimientosCovaf.getFechaArchivo());
				conciliacionCarteraVO.setFechaLiquidacion(movimientosCovaf.getFechaLiquidacion());
				conciliacionCarteraVO.setFondo(movimientosCovaf.getFondo());
				conciliacionCarteraVO.setSerie(movimientosCovaf.getSerie());
				conciliacionCarteraVO.setTipoInversion(movimientosCovaf.getTipoInversion());
				conciliacionCarteraVO.setTipoValor(movimientosCovaf.getTipoValor());
				conciliacionCarteraVO.setTitulos(movimientosCovaf.getTitulos());
				conciliacionCarteraVO.setTipoMovimiento(movimientosCovaf.getTipoMovimiento());
				conciliacionCarteraVO.setOperacion(movimientosCovaf.getOperacion());

				listaConciliacionCarteraVO.add(conciliacionCarteraVO);
			}

		}
		
		return listaConciliacionCarteraVO;
	}

	
	@Override
	public List<ConciliacionCarteraVO> getMovimientosSinTvDesAgrupadosByFechaArchivo(Date fechaArchivo){
		List<ConciliacionCarteraVO> listaConciliacionCarteraVO = new ArrayList<ConciliacionCarteraVO>();
		
		List<MovimientosCovaf> listaMovimientosCovaf = movimientosCovafDAO.getMovimientosSinTvDesAgrupadosByFechaArchivo(fechaArchivo);
		
		if(listaMovimientosCovaf != null && listaMovimientosCovaf.size() > 0){
			
			for(MovimientosCovaf movimientosCovaf :listaMovimientosCovaf){
				ConciliacionCarteraVO conciliacionCarteraVO = new ConciliacionCarteraVO();
				conciliacionCarteraVO.setEmisora(movimientosCovaf.getEmisora());
				conciliacionCarteraVO.setFechaArchivo(movimientosCovaf.getFechaArchivo());
				conciliacionCarteraVO.setFechaLiquidacion(movimientosCovaf.getFechaLiquidacion());
				conciliacionCarteraVO.setFondo(movimientosCovaf.getFondo());
				conciliacionCarteraVO.setSerie(movimientosCovaf.getSerie());
				conciliacionCarteraVO.setTipoInversion(movimientosCovaf.getTipoInversion());
				conciliacionCarteraVO.setTipoValor(movimientosCovaf.getTipoValor());
				conciliacionCarteraVO.setTitulos(movimientosCovaf.getTitulos());
				conciliacionCarteraVO.setTipoMovimiento(movimientosCovaf.getTipoMovimiento());
				conciliacionCarteraVO.setOperacion(movimientosCovaf.getOperacion());

				listaConciliacionCarteraVO.add(conciliacionCarteraVO);
			}

		}
		
		return listaConciliacionCarteraVO;
	}



}
