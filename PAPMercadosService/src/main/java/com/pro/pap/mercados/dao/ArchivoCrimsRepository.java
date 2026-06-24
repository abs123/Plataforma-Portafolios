package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.ArchivoCrims;

@Repository
public interface ArchivoCrimsRepository extends JpaRepository<ArchivoCrims, Long> {
	
	public ArchivoCrims findByClaveTipoOperacion(String claveTipoOperacion);
	
}
