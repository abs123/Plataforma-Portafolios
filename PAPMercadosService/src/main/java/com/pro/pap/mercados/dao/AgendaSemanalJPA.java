package com.pro.pap.mercados.dao;


import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.AgendaSemanal;
import com.pro.pap.mercados.entity.AgendaSemanalPK;


@Repository
public interface AgendaSemanalJPA extends JpaRepository<AgendaSemanal, AgendaSemanalPK> {
	@Query(value=" select * from agenda_semanal where fecha_carga = ?1",nativeQuery=true)
	public List<AgendaSemanal> buscarPorFecha(Date fecha);

}
