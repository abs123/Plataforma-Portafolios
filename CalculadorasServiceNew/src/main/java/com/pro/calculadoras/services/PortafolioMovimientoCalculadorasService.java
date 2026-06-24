package com.pro.calculadoras.services;


import java.util.Date;
import java.util.List;

import com.pro.calculadoras.vo.PortafolioMovimientoCalculadorasVO;

public interface PortafolioMovimientoCalculadorasService {

	void saveListaMovimientoCalculadorasVO(List<PortafolioMovimientoCalculadorasVO> listaPortafolioMovimientoCalculadorasVO , Integer ctArchCve);

	void borrarPortafolioMovimientoCalculadoraXFechaOperacion(Date fecha,Integer ctArchCve)throws Exception;

}
