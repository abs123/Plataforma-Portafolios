package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.PortafolioMovimiento;

public interface PortafolioMovimientoJPA extends JpaRepository<PortafolioMovimiento, Long>{
	
	
	PortafolioMovimiento findByFechaOperacionAndIdCRIMS(Date fechaOperacion, Long IdCRIMS);
	PortafolioMovimiento findByFechaOperacionAndReferencia(Date fechaOperacion, String referencia);
	PortafolioMovimiento findByFolioCustodio(String folioCustodio);
	
	List<PortafolioMovimiento> findByFechaOperacionAndTipoMovimientoAndSubtipoInAndModuloAndStatusIn(Date fechaOperacion, String tipoMovimiento, List<String> subtipo, Integer modulo, List<String> status);
	
	PortafolioMovimiento findByIdCRIMS(Long idCRIMS);
	
	//Funciona order by  cvePortafolio, tipoMovimiento, tipoValor, emisora, serie
	public List<PortafolioMovimiento> findByFechaOperacionAndModuloAndStatusNotInOrderByIdAscTipoMovimientoAscTipoValorAscEmisoraAscSerieAsc (Date fechaOperacion, Integer modulo,List<String> status);	
	
	List<PortafolioMovimiento> findByFechaOperacion (Date fechaOperacion);	
	
	
	public List<PortafolioMovimiento> findByFechaOperacionAndModuloAndStatusInAndTipoMovimientoAndSubtipoNotNull(Date fechaOperacion, Integer modulo, String[] status, String tipoMovimiento);

	public List<PortafolioMovimiento> findByFechaOperacionAndModuloAndTipoMovimientoAndSubtipoInAndStatusNotInOrderByCvePortafolioAscTipoMovimientoAscTipoValorAscEmisoraAscSerieAsc(Date fechaOperacion, Integer modulo, String tipoMovimiento, String[] subTipo,List<String> status);
	
	PortafolioMovimiento findByReferencia(String referencia);


}
