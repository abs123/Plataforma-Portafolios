package com.pro.pap.services.covaf;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Service;

import com.pro.pap.mercados.entity.PortafolioMovimiento;



public interface PortafolioMovimientosService {

	public String createCovafFiles(String filename) throws Exception;

	public List<PortafolioMovimiento> getMovimientosCovaf() throws Exception;

	public void uploadCovafFiles2Sftp(String filename) throws Exception;

	public void uploadAscii2Riesgos(String filename);

	public void downloadPreConFile2Local(Date fecha) throws Exception;

	public Map<String, Double> obtenerPrecioContable(Date fecha) throws Exception;

	public void createLocalDirectories(String... dirs) throws Exception;

	void actualizarTitulos(Map<String, Double> mapaPrecios) throws Exception;

	void actualizarTitulosCompletarEfectivo(Map<String, Double> mapaPrecios, PortafolioMovimiento portafolioMovimiento)
			throws Exception;
}
