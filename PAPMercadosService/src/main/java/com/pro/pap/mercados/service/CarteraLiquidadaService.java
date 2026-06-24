package com.pro.pap.mercados.service;

import java.util.Date;

import com.pro.pap.mercados.vo.CarteraLiquidadaVO;

public interface CarteraLiquidadaService extends BaseService<CarteraLiquidadaVO> {
	
	void guardar(CarteraLiquidadaVO cartera);
	
	CarteraLiquidadaVO buscarPorFechaCartera(Date fecha);

	CarteraLiquidadaVO buscarPorFechaCarteraAndBolsa(Date fechaCartera, String bolsa);

}
