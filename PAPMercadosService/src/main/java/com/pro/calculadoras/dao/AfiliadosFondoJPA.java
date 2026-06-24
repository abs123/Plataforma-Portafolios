package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.calculadoras.entity.AfiliadosFondo;

public interface AfiliadosFondoJPA extends JpaRepository<AfiliadosFondo, Integer> {
	
	AfiliadosFondo findByFechaArchivoAndFondo(Date fechaArchivo, String Fondo);
	
	List<AfiliadosFondo> findByFechaArchivo(Date fechaArchivo);

}
