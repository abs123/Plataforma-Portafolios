package com.pro.pap.mercados.dao;

import java.sql.ResultSet;
import java.util.Date;
import java.util.List;

import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.PortafolioMovimiento;
@Repository
public interface EnvioCustodioDAO {
	public List<PortafolioMovimiento> getEnvioCustodio(String id);

	
	public PortafolioMovimiento getEnvioCustodio1(String id);


	public boolean esChequeraEnDolares(String string);


	public Boolean confirmaCustodio(String id);


	boolean updateCustodio(String status, String Refecerencia, String id);


	void insertar(String carta, String string);



	List<PortafolioMovimiento> getEnvioCustodioTodos();


	List<PortafolioMovimiento> getEnvioCustodioTodosFV(Date fechaVenciminto);


	List<PortafolioMovimiento> getEnvioCustodioFV(String idPortafolio, Date FechaVencimineto);


	List<PortafolioMovimiento> getEnvioCustodioTodosFO(Date fechaOperacion);


	List<PortafolioMovimiento> getEnvioCustodioFO(String idPortafolio, Date fechaOperacion);


	List<PortafolioMovimiento> getEnvioCustodioTodosFL(Date fechaLiq);


	List<PortafolioMovimiento> getEnvioCustodioFL(String idPortafolio, Date fechaLiq);

}
