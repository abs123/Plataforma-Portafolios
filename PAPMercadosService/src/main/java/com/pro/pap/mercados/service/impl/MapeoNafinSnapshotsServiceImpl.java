package com.pro.pap.mercados.service.impl;

import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.MapeoNafinSnapshotsJpa;
import com.pro.pap.mercados.entity.MapeoNafinSnapshots;
import com.pro.pap.mercados.service.MapeoNafinSnapshotsService;

@Service
public class MapeoNafinSnapshotsServiceImpl implements MapeoNafinSnapshotsService {
	
	@Autowired
	MapeoNafinSnapshotsJpa mapeoNafinSnapshotsJpa;
	
	@Override
	public List<MapeoNafinSnapshots> findByFechaMapeo(Date fechaMapeo){
		return mapeoNafinSnapshotsJpa.findByFechaMapeo(fechaMapeo);
	}
	
	@Transactional
	@Override
	public List<MapeoNafinSnapshots> save(List<MapeoNafinSnapshots> snapshots){
		return mapeoNafinSnapshotsJpa.save(snapshots);
	}
	
}
