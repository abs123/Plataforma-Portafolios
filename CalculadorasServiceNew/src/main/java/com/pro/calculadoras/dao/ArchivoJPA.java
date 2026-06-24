package com.pro.calculadoras.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.model.Archivo;



@Repository
public interface ArchivoJPA extends JpaRepository<Archivo, Integer> {
	
	Archivo findByClaveArchivo(Integer id);
	Archivo findByArchivoPadre(String padre);
	
}


