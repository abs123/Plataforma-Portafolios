package com.pro.pap.mercados.dao.impl;

import java.text.SimpleDateFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.MejorEjecucionDAO;
import com.pro.pap.mercados.dao.MejorEjecucionJPA;
import com.pro.pap.mercados.entity.MejorEjecucion;

@Repository
public class MejorEjecucionDAOImpl implements MejorEjecucionDAO {

	@Autowired
	private MejorEjecucionJPA mejorEjecucionJPA;

	SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd");

	@Override
	public MejorEjecucion guardar(MejorEjecucion mejorEjecucion) {
		return mejorEjecucionJPA.save(mejorEjecucion);
	}
	
	@Override
	public boolean borrarPorFecha(MejorEjecucion mejorEjecucion){
		
		String fechaOperacion = format.format(mejorEjecucion.getMejorEjecucionPK().getFechaOperacion());
		try{
			mejorEjecucionJPA.eliminarByFechaOperacion(fechaOperacion);
			return true;
		}catch(Exception e){
			return false;
		}
	}
	
	@Override
	public MejorEjecucion getByIdPortafolioMovimiento(Integer idPortafolioMovimiento){
		return mejorEjecucionJPA.getByidPortafolioMovimiento(idPortafolioMovimiento);
		
	}

	@Override
	public List<MejorEjecucion> getByFechaOperacion(MejorEjecucion mejorEjecucion) {

		String fechaOperacion = format.format(mejorEjecucion.getMejorEjecucionPK().getFechaOperacion());

		return mejorEjecucionJPA.getByFechaOperacion(fechaOperacion);

	}

}
