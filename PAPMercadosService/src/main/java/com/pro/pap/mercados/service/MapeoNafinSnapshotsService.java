package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.MapeoNafinSnapshots;

public interface MapeoNafinSnapshotsService {

	List<MapeoNafinSnapshots> findByFechaMapeo(Date fechaMapeo);

	List<MapeoNafinSnapshots> save(List<MapeoNafinSnapshots> snapshots);

	

}
