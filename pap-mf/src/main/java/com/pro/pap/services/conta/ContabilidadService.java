package com.pro.pap.services.conta;

import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.pap.beans.conta.ContaFile;
import com.pro.pap.dao.conta.ContabilidadDao;

public class ContabilidadService {
	
	public String getTopContaFiles(int top) throws Exception{
		List<ContaFile> list = ContabilidadDao.getTopContaFiles(top);
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(list);
	}
	
}
