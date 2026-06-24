package com.pro.pap.mercados.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.ArchivoCrimsRepository;
import com.pro.pap.mercados.entity.ArchivoCrims;
import com.pro.pap.mercados.service.ArchivoCrimsService;

@Service
public class ArchivoCrimsServiceImpl implements ArchivoCrimsService {

	@Autowired
	ArchivoCrimsRepository archivoCrimsRepository;
	
	@Override
	public ArchivoCrims findByClaveTipoOperacion(String claveTipoOperacion) {
		return archivoCrimsRepository.findByClaveTipoOperacion(claveTipoOperacion);
	}

	@Override
	public ArchivoCrims save(ArchivoCrims archivoCrims) {
		return archivoCrimsRepository.save(archivoCrims);
	}

}
