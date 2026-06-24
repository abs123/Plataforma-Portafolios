package com.pro.calculadoras.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;
import com.pro.calculadoras.entity.Cartera24H;
import com.pro.calculadoras.service.Cartera24HService;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;


@Service("Cartera24HServiceIm")
public class Cartera24HServiceImpl implements Cartera24HService {

	@Autowired
	com.pro.calculadoras.dao.Cartera24HDAO cartera24HDAO;
	
	@Override
	public Double getCostoTotalAquisicion(Date fecha, String cartera) {
		Double resultado = new Double(0);

		resultado = cartera24HDAO.getCostoTotalAdquisicion(fecha, cartera);

		return resultado;
	}

	@Override
	public List<ConciliacionCarteraVO> getCartera24ByFechaArchivo(Date fechaArchivo){
		List<ConciliacionCarteraVO> listaConciliacionCarteraVO = new ArrayList<ConciliacionCarteraVO>();
		
		List<Cartera24H> lisataCartera24H = cartera24HDAO.getCartera24ByFechaArchivo(fechaArchivo);
		
		if(lisataCartera24H != null && lisataCartera24H.size() > 0){
			
			for(Cartera24H cartera24H :lisataCartera24H){
				ConciliacionCarteraVO conciliacionCarteraVO = new ConciliacionCarteraVO();
				conciliacionCarteraVO.setCosto(cartera24H.getCosto());
				conciliacionCarteraVO.setEmisora(cartera24H.getEmisora());
				conciliacionCarteraVO.setFechaArchivo(cartera24H.getFechaArchivo());
				conciliacionCarteraVO.setFechaLiquidacion(cartera24H.getFechaLiquidacion());
				conciliacionCarteraVO.setFondo(cartera24H.getFondo());
				conciliacionCarteraVO.setSerie(cartera24H.getSerie());
				conciliacionCarteraVO.setTipoInversion(cartera24H.getTipoInversion());
				conciliacionCarteraVO.setTipoValor(cartera24H.getTipoValor());
				conciliacionCarteraVO.setTitulos(cartera24H.getTitulos());

				listaConciliacionCarteraVO.add(conciliacionCarteraVO);
			}

		}
		
		return listaConciliacionCarteraVO;
	}

	@Override
	public List<ConciliacionCarteraVO> getCartera24DesagrupadoByFechaArchivo(Date fechaArchivo){
		List<ConciliacionCarteraVO> listaConciliacionCarteraVO = new ArrayList<ConciliacionCarteraVO>();
		
		List<Cartera24H> lisataCartera24H = cartera24HDAO.getCartera24DesagrupadoByFechaArchivo(fechaArchivo);
		
		if(lisataCartera24H != null && lisataCartera24H.size() > 0){
			
			for(Cartera24H cartera24H :lisataCartera24H){
				ConciliacionCarteraVO conciliacionCarteraVO = new ConciliacionCarteraVO();
				conciliacionCarteraVO.setCosto(cartera24H.getCosto());
				conciliacionCarteraVO.setEmisora(cartera24H.getEmisora());
				conciliacionCarteraVO.setFechaArchivo(cartera24H.getFechaArchivo());
				conciliacionCarteraVO.setFechaLiquidacion(cartera24H.getFechaLiquidacion());
				conciliacionCarteraVO.setFondo(cartera24H.getFondo());
				conciliacionCarteraVO.setSerie(cartera24H.getSerie());
				conciliacionCarteraVO.setTipoInversion(cartera24H.getTipoInversion());
				conciliacionCarteraVO.setTipoValor(cartera24H.getTipoValor());
				conciliacionCarteraVO.setTitulos(cartera24H.getTitulos());

				listaConciliacionCarteraVO.add(conciliacionCarteraVO);
			}

		}
		
		return listaConciliacionCarteraVO;
	}

	@Override
	public Boolean existenMasDeDosMovimientosByFechaArchivo(Date fechaArchivo){
		
		Boolean existenMasDeDos = cartera24HDAO.existenMasDeDosMovimientosByFechaArchivo(fechaArchivo);
		
		return existenMasDeDos;
	}
}
