package com.pro.pap.mercados.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.pro.pap.mercados.entity.Documento;

public interface DocumentoJPA extends JpaRepository<Documento,Integer> {
	
	@Query(value="select * from documento where id_mejor_ejecucion = ?1",nativeQuery=true)
	public List<Documento> getDocumentoByIdMejorejecucion(Integer idMejorejecucion);

}
