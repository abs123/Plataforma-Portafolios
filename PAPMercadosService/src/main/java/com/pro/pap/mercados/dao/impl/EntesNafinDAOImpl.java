package com.pro.pap.mercados.dao.impl;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import com.pro.pap.mercados.dao.EntesNafinDAO;
import com.pro.pap.mercados.dao.EntesNafinJPA;
import com.pro.pap.mercados.entity.CatalogoEntesNafin;
import com.pro.pap.mercados.entity.MapeoCuentasCovafNafin;

@Repository
public class EntesNafinDAOImpl implements EntesNafinDAO {

	@Autowired
	EntesNafinJPA entesNafinJPA;

	@Override
	public List<CatalogoEntesNafin> getcatalogoEntesNafin() {
	
			return entesNafinJPA.findAll();
		
	}
	
	@Override
	public List<CatalogoEntesNafin> obtenerCatalogoEntesNafinCargo(Integer clave) {
	
			return entesNafinJPA.findByClave(clave);
		
	}
	
	@Override
	public List<CatalogoEntesNafin> obtenerCatalogoEntesNafinByPatron(String patron) {
	
			return entesNafinJPA.findByPatron(patron);
		
	}
	
	
	@Override
	public List<CatalogoEntesNafin> obtenerCatalogoEntesNafinByNumero(String numero) {
	
			return entesNafinJPA.findBynumero(numero);
		
	}

	@Override
	public List<CatalogoEntesNafin> obtenerCatalogoEntesNafinAbono(Integer clave) {
		// TODO Auto-generated method stub
		return entesNafinJPA.findByClave(clave);
	}
	
	
	@Override
	public CatalogoEntesNafin obtenerCatalogoAbono(Integer clave, String numero, String nombre, String patron,
			String serie) {
		// TODO Auto-generated method stub
		CatalogoEntesNafin catalogoEntesNafin = entesNafinJPA.findByClaveAndNumeroAndNombreAndPatronAndSerie(clave,
				numero, nombre, patron, serie);
		return catalogoEntesNafin;
	}
	
	
	
	

}
