package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.PrestamoValores;

@Repository
public interface PrestamoValoresRepository extends JpaRepository<PrestamoValores, Long>{
	
	public PrestamoValores findByIdCrims(Long idCrims);
	
	public List<PrestamoValores> findByFechaOperacionAndStatusNotIn(Date fechaOperacion,List<String> status);
	
	public List<PrestamoValores> findByIdIn(List<Long> ids);

	
	public List<PrestamoValores> findByIdCrimsIn(List<Long> listIdCrims);

	public List<PrestamoValores> findByFechaOperacion(Date fechaOperacion);
	
}
