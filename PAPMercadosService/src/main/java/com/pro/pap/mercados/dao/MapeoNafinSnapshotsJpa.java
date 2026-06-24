package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.MapeoNafinSnapshots;

@Repository
public interface MapeoNafinSnapshotsJpa extends JpaRepository<MapeoNafinSnapshots,Long>{

	public List<MapeoNafinSnapshots> findByFechaMapeo(Date fechaMapeo);
	
}
