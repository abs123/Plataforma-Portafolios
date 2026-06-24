package com.pro.base.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pro.base.entity.LogEventos;
@Repository
public interface LogEventosJPA  extends JpaRepository<LogEventos, Long>{
	
	 @Query(value = "SELECT TOP 1 * FROM log WHERE usuario = :userName ORDER BY fecha DESC", nativeQuery = true)
	    public LogEventos findByIdUser(@Param("userName") String userName);

}
