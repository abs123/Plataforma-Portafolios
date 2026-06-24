package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.CalculoRendimientoReporto;

public interface CalculoRendimientoReportoDAO {
	
	public void guardar(CalculoRendimientoReporto calculoRendimientoReporto);
	public List<CalculoRendimientoReporto> getAll(String fecha);
	void truncate(String fecha);

}
