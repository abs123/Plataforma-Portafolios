package com.pro.pap.mercados.service;

import java.util.List;
import java.util.Set;

import com.pro.pap.mercados.vo.DocumentoVO;

public interface DocumentoService {

	DocumentoVO guardarDocumento(DocumentoVO documento);

	Set<DocumentoVO> getDocumentoByIdMejorEjecucion(Integer idMejorEjecucion);

}
