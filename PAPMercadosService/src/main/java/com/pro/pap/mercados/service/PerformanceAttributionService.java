package com.pro.pap.mercados.service;

import java.io.FileNotFoundException;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Workbook;

import com.pro.pap.mercados.vo.PerformanceAttributionVO;

public interface PerformanceAttributionService {

	void save(PerformanceAttributionVO performanceAttribution);

	void truncate(java.util.Date fecha);

	List<PerformanceAttributionVO> getAllByDate(java.util.Date fecha);

	void calcular(Date fecha, String fondo);

	Workbook exportarAexcel(Date fecha);



	Map<String, Object> init(Date fecha, String fondo, boolean reproceso);

}
