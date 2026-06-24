package com.pro.pap.mercados.service;

import com.pro.pap.mercados.entity.ArchivoCrims;

public interface ArchivoCrimsService {
	
	ArchivoCrims findByClaveTipoOperacion(String claveTipoOperacion);
	
	ArchivoCrims save(ArchivoCrims archivoCrims);
	
}
