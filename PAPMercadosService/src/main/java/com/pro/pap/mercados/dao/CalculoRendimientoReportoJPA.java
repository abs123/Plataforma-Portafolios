package com.pro.pap.mercados.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.pro.pap.mercados.entity.CalculoRendimientoReporto;


public interface CalculoRendimientoReportoJPA extends JpaRepository<CalculoRendimientoReporto,Long> {
	@Transactional
	@Modifying
	@Query(value="delete from calculo_rendimiento_reporto where fecha = ?1",nativeQuery=true)
	public void truncate(String fecha);
	@Query(value=" select * from calculo_rendimiento_reporto where fecha = ?1",nativeQuery=true)
	public List<CalculoRendimientoReporto> getAllByDate(String fecha);

}
