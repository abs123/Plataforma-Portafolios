package com.pro.pap.mercados.dao.impl;

import java.util.Date;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.AgendaSemanalDAO;
import com.pro.pap.mercados.dao.AgendaSemanalJPA;
import com.pro.pap.mercados.entity.AgendaSemanal;

@Repository
public class AgendaSemanalDaoImpl implements AgendaSemanalDAO {
	
	@Autowired
	private AgendaSemanalJPA agendaSemanalJPA;
	
	@Override
	public AgendaSemanal guardar(AgendaSemanal agendaSemanal){
		return agendaSemanalJPA.save(agendaSemanal);
	}
	
	@Override
	public List<AgendaSemanal> buscarPorFecha(Date fechaABuscar){
		return agendaSemanalJPA.buscarPorFecha(fechaABuscar);
	}
	

}
