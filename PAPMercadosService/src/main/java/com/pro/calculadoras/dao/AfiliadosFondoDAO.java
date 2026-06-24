package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;

import com.pro.calculadoras.entity.AfiliadosFondo;
import com.pro.pap.mercados.dao.BaseDAO;

public interface AfiliadosFondoDAO extends BaseDAO<AfiliadosFondo> {
	
	void guardar(AfiliadosFondo afiliadosFondo);
	
	List<AfiliadosFondo> buscaByFechaArchivo(Date fechaArchivo);
	
	AfiliadosFondo buscaByFechaArrchivoAndFondo(Date fecha, String fondo);	
}
