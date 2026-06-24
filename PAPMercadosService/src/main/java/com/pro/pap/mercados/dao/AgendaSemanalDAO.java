package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.AgendaSemanal;

public interface AgendaSemanalDAO {

	AgendaSemanal guardar(AgendaSemanal agendaSemanal);

	List<AgendaSemanal> buscarPorFecha(Date fechaABuscar);

}
