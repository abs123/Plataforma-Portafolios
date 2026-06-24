package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.base.LoadProperties;
import com.pro.pap.mercados.dao.TipoCambioDAO;
import com.pro.pap.mercados.entity.TipoCambio;
import com.pro.pap.mercados.service.TipoCambioService;
import com.pro.pap.mercados.vo.TipoCambioVO;

@Repository
public class TipoCambioServiceImpl extends BaseServiceImpl<TipoCambioVO>  
implements TipoCambioService  {


	@Autowired
	private LoadProperties loadProperties;
	
	public TipoCambioServiceImpl() {
		super(TipoCambioVO.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@Autowired
	private TipoCambioDAO tipoCambioDAO;


	protected TipoCambioDAO getBaseDAO() {
		return this.tipoCambioDAO;
	}


	@Override
	public List<TipoCambioVO> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}

	public void guardar(TipoCambioVO tipoCambioVO) {

		if(tipoCambioVO != null){
			TipoCambio tipoCambio = new TipoCambio();
			tipoCambio.setFecha(tipoCambioVO.getFecha());
			tipoCambio.setFechaTipoCambio(tipoCambioVO.getFechaTipoCambio());
			tipoCambio.setIdTipoCambio(tipoCambioVO.getIdTipoCambio());
			tipoCambio.setMoneda(tipoCambioVO.getMoneda());
			tipoCambio.setIdUsuario(tipoCambioVO.getIdUsuario());
			tipoCambio.setValor(tipoCambioVO.getValor());
			tipoCambioDAO.guardar(tipoCambio);
		}
	}
	
	@Override
	public TipoCambioVO buscaPorFechaTipoCambioYDivisa(Date fechaTipoCambio, String divisa) {
		TipoCambioVO  tipoCambioVO = null;
		TipoCambio  resultTipoCambio = tipoCambioDAO.buscarByFechaTipoCambioAndMoneda(fechaTipoCambio, divisa);

		if(resultTipoCambio != null){			
			tipoCambioVO = new TipoCambioVO();
			tipoCambioVO.setFecha(resultTipoCambio.getFecha());
			tipoCambioVO.setFechaTipoCambio(resultTipoCambio.getFechaTipoCambio());
			tipoCambioVO.setIdTipoCambio(resultTipoCambio.getIdTipoCambio());
			tipoCambioVO.setIdUsuario(resultTipoCambio.getIdUsuario());
			tipoCambioVO.setMoneda(resultTipoCambio.getMoneda());
			tipoCambioVO.setValor(resultTipoCambio.getValor());			
		}		
		return tipoCambioVO;
	}
	
	
	@Override
	public List<TipoCambioVO> buscaPorFecha(Date fecha) {
		List<TipoCambioVO> tipoCambio = new ArrayList<TipoCambioVO>();
		String[] divisas = loadProperties.getProperty("tipocambio","tipocambio.divisas").split(",");
		
		for(int x=0; x<divisas.length; x++){
			TipoCambioVO elemento = this.buscaPorFechaTipoCambioYDivisa(fecha,divisas[x]);
			if(elemento == null)
				elemento = new TipoCambioVO(fecha, divisas[x]);
			tipoCambio.add(elemento);			
		}
		return tipoCambio;
	}

}