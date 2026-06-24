package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.ModificacionPortafolio;

public interface ModificacionPortafolioDAO  extends BaseDAO<ModificacionPortafolio>{

	List<ModificacionPortafolio> getModificacionPortafolioByFechaOperacionAndUsuario(Date fechaOperacion, String usuario);
	
	ModificacionPortafolio save(ModificacionPortafolio movimiento);
	
	void update(ModificacionPortafolio movimiento);

	ModificacionPortafolio getModificacionPortafolioById(Long idModificacion);
}
