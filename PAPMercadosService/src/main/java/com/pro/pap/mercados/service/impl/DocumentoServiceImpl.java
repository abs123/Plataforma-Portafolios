package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.DocumentoDAO;
import com.pro.pap.mercados.entity.Documento;
import com.pro.pap.mercados.service.DocumentoService;
import com.pro.pap.mercados.vo.DocumentoVO;

@Service
public class DocumentoServiceImpl implements DocumentoService{

	@Autowired
	private DocumentoDAO documentoDAO;
	
	@Override
	public DocumentoVO guardarDocumento(DocumentoVO documento){
		 Documento doc = new Documento();
		 BeanUtils.copyProperties(documento, doc);
		 
		 documento.setIdDocumento(documentoDAO.guardarDocumeto(doc).getIdDocumento());
		 
		 return documento;
		 
	}
	
	@Override
	public Set<DocumentoVO> getDocumentoByIdMejorEjecucion(Integer idMejorEjecucion){
		
		  Set<DocumentoVO> listDocVO = new HashSet<DocumentoVO>();
		  
		  List<Documento> listDocumento  = documentoDAO.getDocumentoByIdMejorEjecucion(idMejorEjecucion);
		  
		  for(Documento obj0 : listDocumento){
			  DocumentoVO dcVO = new DocumentoVO();
			  BeanUtils.copyProperties(obj0, dcVO);
			  listDocVO.add(dcVO);
			  
		  }
		   
		  return listDocVO;
	}
}
