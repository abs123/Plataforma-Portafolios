package com.pro.pap.mercados.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.pro.pap.mercados.entity.PerformanceAttribution;

public interface PerformanceAttributionJPA extends JpaRepository<PerformanceAttribution,Long> {
	
	@Transactional
	@Modifying
	@Query(value="delete from performance_attribution where fecha = ?1",nativeQuery=true)
	public void truncate(String fecha);
	@Query(value=" select * from performance_attribution where fecha = ?1",nativeQuery=true)
	public List<PerformanceAttribution> getAllByDate(String fecha);

}
