package com.pro.pap.mercados.dao;

import java.sql.SQLException;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.MatrizIndicador;
import com.pro.pap.mercados.entity.TasasDiezAnios;
import com.pro.pap.mercados.entity.TipoDeCambio;


public interface ConsultaInicioDAO {

	List<TasasDiezAnios> getTasasDiezAnios() throws SQLException;



	List<TipoDeCambio> getTipoDeCambio() throws SQLException;



	List<MatrizIndicador> getResumenInicio() ;

}
