package com.pro.pap.services.conta;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.beans.conta.RespuestaSap;
import com.pro.pap.repositories.conta.RespuestaSapRepository;

@Service
public class RespuestaSapService {
	
	@Autowired
	private RespuestaSapRepository respuestaSapRepository;
	
	public List<RespuestaSap> getRespuestaSap4Xblnr(String xblnr){
		return respuestaSapRepository.findByXblnrD(xblnr);
	}
	
	public List<RespuestaSap> getRespuestaSap4RespuestasSap(List<String> xblnrs){
		return respuestaSapRepository.findByXblnrDIn(xblnrs);
	}
	
}
