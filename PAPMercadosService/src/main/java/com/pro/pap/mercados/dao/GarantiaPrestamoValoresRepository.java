package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.GarantiaPrestamoValores;

@Repository
public interface GarantiaPrestamoValoresRepository extends JpaRepository<GarantiaPrestamoValores, Long>{
	
	public List<GarantiaPrestamoValores> findByStatusAndIdCrimsPrestamoValores(String status, Long idCrimsPrestamoValores);
	
	public List<GarantiaPrestamoValores> findByVigente(boolean vigente);
	
	public List<GarantiaPrestamoValores> findByVigenteAndStatus(boolean vigente, String status);
	
	public void deleteByStatus(String status);
	
	public List<GarantiaPrestamoValores> findByStatus(String status);

	public List<GarantiaPrestamoValores> findByVigenteAndStatusAndFechaAltaBetween(boolean vigente, String status, Date fechaIni, Date fechaFin);
	
	public List<GarantiaPrestamoValores> findByVigenteAndFechaBajaBetween(boolean vigente, Date fechaIni, Date fechaFin);
	
	@Query(value = "select distinct id_crims_prestamo_valores from garantias_prestamo_valores where status=?1", nativeQuery = true)
	public List<Object> findDistinctIdCrimsPrestamoValoresByStatus(String status);
	
}
