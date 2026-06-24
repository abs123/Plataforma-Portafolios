package com.pro.pap.mercados.dao.impl;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.FilesToCopyDAO;
import com.pro.pap.mercados.dao.FilesToCopyJPA;
import com.pro.pap.mercados.entity.FilesToCopy;


@Repository
public class FilesToCopyDAOImpl implements FilesToCopyDAO {
	private final static Logger LOGGER = LoggerFactory.getLogger(FilesToCopyDAOImpl.class);
	
	@Autowired
	FilesToCopyJPA filesToCopyJPA;
	
	@Override
	public FilesToCopy buscaPorId(Integer id) {
		return filesToCopyJPA.findOne(id);
	}
	
	@Override
	public FilesToCopy buscaPorClave(String clave) {
		return filesToCopyJPA.findByClave(clave);
	}
	@Override
	public  FilesToCopy findBySrcFile(String srcFile, String idProcess) { 
		LOGGER.info("JPA");
		return filesToCopyJPA.findBySrcFileAndIdProcess(srcFile, idProcess);
		
	}

	
}
