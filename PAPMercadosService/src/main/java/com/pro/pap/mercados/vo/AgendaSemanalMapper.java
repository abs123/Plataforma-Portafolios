package com.pro.pap.mercados.vo;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class AgendaSemanalMapper {
	
	@JsonProperty("pagina0")
	private List<AgendasemanalVO> agendaSemanalVO;

	public List<AgendasemanalVO> getAgendaSemanalVO() {
		return agendaSemanalVO;
	}

	public void setAgendaSemanalVO(List<AgendasemanalVO> agendaSemanalVO) {
		this.agendaSemanalVO = agendaSemanalVO;
	}
	
	

}
