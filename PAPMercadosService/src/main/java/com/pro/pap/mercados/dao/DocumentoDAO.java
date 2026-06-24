package com.pro.pap.mercados.dao;

import java.util.List;

import com.pro.pap.mercados.entity.Documento;

public interface DocumentoDAO {

	Documento guardarDocumeto(Documento documento);

	List<Documento> getDocumentoByIdMejorEjecucion(Integer idMejorEjecucion);

}
