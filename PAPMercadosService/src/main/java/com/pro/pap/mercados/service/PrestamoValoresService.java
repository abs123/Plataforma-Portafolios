package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.PrestamoValores;

public interface PrestamoValoresService {

	PrestamoValores findById(Long id);
	
	PrestamoValores findByIdCrims(Long idCrims);
	
	PrestamoValores save(PrestamoValores prestamoValores);

	void delete(PrestamoValores prestamoValores);
	
	List<PrestamoValores> findByFechaOperacion(Date fechaOperacion);
	
	List<PrestamoValores> updateStatus(List<Long> ids, String status);

	List<PrestamoValores> findByFechaOperacionAndStatus(Date fechaOperacion, String status);

	byte[] createCustodioFile(String idsStr);
	
	List<PrestamoValores> findAllEnvioCovafPrestamoValores(Date fechaOperacion);
	
}
