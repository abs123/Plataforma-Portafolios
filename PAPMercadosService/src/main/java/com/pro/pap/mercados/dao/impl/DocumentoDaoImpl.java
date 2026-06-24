package com.pro.pap.mercados.dao.impl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.DocumentoDAO;
import com.pro.pap.mercados.dao.DocumentoJPA;
import com.pro.pap.mercados.entity.Documento;

@Repository
public class DocumentoDaoImpl implements DocumentoDAO {
	
	@Autowired
	private DocumentoJPA documentoJPA; 

	@Override
    public Documento guardarDocumeto(Documento documento){
     	   return documentoJPA.save(documento);
    }
    
    @Override
    public List<Documento> getDocumentoByIdMejorEjecucion(Integer idMejorEjecucion){
    	
    	return documentoJPA.getDocumentoByIdMejorejecucion(idMejorEjecucion);
    	
    }
	
}
