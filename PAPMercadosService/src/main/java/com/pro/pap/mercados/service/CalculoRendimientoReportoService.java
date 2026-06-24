package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.vo.CalculoRendimientoReportoVO;

public interface CalculoRendimientoReportoService {

	List<CalculoRendimientoReportoVO> getAll(Date fecha);

	void truncate(Date fecha);

	void guardar(CalculoRendimientoReportoVO calculoRendimientoReportoVO);

}
