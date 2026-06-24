package com.pro.pap.mercados.dao;

import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.pro.pap.mercados.entity.MejorEjecucion;
import com.pro.pap.mercados.entity.MejorEjecucionPK;

public interface MejorEjecucionJPA extends JpaRepository<MejorEjecucion,MejorEjecucionPK> {
	
	 @Query(value="select * from mejor_ejecucion where fecha_operacion = ?1 ",nativeQuery=true)
	 public List<MejorEjecucion> getByFechaOperacion(String fechaOperacion);
	 
	 
	 @Query(value="select * from mejor_ejecucion where id_portafolio_movimiento = ?1 ",nativeQuery=true)
	 public MejorEjecucion getByidPortafolioMovimiento(Integer idPortafolioMovimiento);
	 
	 @Modifying
	 @Transactional
	 @Query(value="delete  from mejor_ejecucion where fecha_operacion = ?1 ",nativeQuery=true)
	 public void eliminarByFechaOperacion(String fechaOperacion);

}
