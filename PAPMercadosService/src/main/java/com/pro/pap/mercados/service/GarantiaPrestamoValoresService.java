package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.GarantiaPrestamoValores;
import com.pro.pap.mercados.entity.PrestamoValores;

public interface GarantiaPrestamoValoresService {

	GarantiaPrestamoValores findById(Long id);
	
	List<GarantiaPrestamoValores> findAllVigentes();
	
	List<GarantiaPrestamoValores> findAll();
	
	List<GarantiaPrestamoValores> save(List<GarantiaPrestamoValores> garantias);

	void deleteAllTemp();
	
	List<GarantiaPrestamoValores> findAllVigentesAndStatus(boolean vigente, String status);
	
	List<GarantiaPrestamoValores> findAllByStatus(String status);

	List<PrestamoValores> findGrarantiasWithPrestamoParent(String status);
	
	void confirmGarantias();
	
	List<GarantiaPrestamoValores> findAllEnvioCovafGarantiaPrestamoValores(Date fechaOperacion) throws Exception;
	
}
