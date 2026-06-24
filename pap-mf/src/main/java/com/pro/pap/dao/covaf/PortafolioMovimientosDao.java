package com.pro.pap.dao.covaf;

import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.PortafolioMovimiento;
@Repository
public interface PortafolioMovimientosDao {

	List<PortafolioMovimiento> getAllPortafolioMovimientosMod3() throws Exception;

	List<PortafolioMovimiento> getAllPortafolioMovimientosMod1() throws Exception;

	List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosMod7() throws Exception;

	List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosAimMod8() throws Exception;

	List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosAimMod20() throws Exception;

	List<PortafolioMovimiento> getAllPortafolioMovimientosModEfect(Map<String, Double> mapaPrecios) throws Exception;

	List<PortafolioMovimiento>getAllPrestamoValores(Date fechaSistema) throws Exception;

	List<PortafolioMovimiento> getAllGarantiaPrestamoValores(Date fechaSistema) throws Exception;

}
