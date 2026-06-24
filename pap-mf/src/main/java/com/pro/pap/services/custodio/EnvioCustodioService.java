package com.pro.pap.services.custodio;

import java.io.IOException;
import java.sql.SQLException;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Service;

import com.pro.pap.mercados.vo.PortafolioMovimientoVO;


@Service
public interface  EnvioCustodioService {
	
	
	 public List<PortafolioMovimientoVO >obtenerMovimiento(String id);

	public List<PortafolioMovimientoVO> confirmaCustodio(List<PortafolioMovimientoVO> datos, String usuarioCustodio) throws IOException, SQLException;

	public List<PortafolioMovimientoVO> obtenerMovimientoFV(String idPortafolio, Date fechaVencimiento);
	
	public List<PortafolioMovimientoVO> obtenerMovimientoFO(String idPortafolio, Date fechaOperacion);
	
	public List<PortafolioMovimientoVO> obtenerMovimientoFL(String idPortafolio, Date fechaLiq);
	

}
