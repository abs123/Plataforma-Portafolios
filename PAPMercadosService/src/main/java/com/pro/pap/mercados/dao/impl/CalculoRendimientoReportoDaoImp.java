package com.pro.pap.mercados.dao.impl;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.CalculoRendimientoReportoDAO;
import com.pro.pap.mercados.dao.CalculoRendimientoReportoJPA;
import com.pro.pap.mercados.entity.CalculoRendimientoReporto;

@Repository
public class CalculoRendimientoReportoDaoImp implements CalculoRendimientoReportoDAO {
	
	@Autowired
	private  CalculoRendimientoReportoJPA  calculoRendimientoReportoJPA;

	@Override
	public void guardar(CalculoRendimientoReporto calculoRendimientoReporto) {
		calculoRendimientoReportoJPA.save(calculoRendimientoReporto);

	}

	@Override
	public void truncate(String fecha) {
		calculoRendimientoReportoJPA.truncate(fecha);

	}

	@Override
	public List<CalculoRendimientoReporto> getAll(String fecha) {
		
		return calculoRendimientoReportoJPA.getAllByDate(fecha);
	}

}
