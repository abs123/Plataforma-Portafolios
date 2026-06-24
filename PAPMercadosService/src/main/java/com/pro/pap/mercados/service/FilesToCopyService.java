package com.pro.pap.mercados.service;

import com.pro.pap.mercados.vo.FilesToCopyVO;

public interface FilesToCopyService {

	FilesToCopyVO s(Integer id);
	
	FilesToCopyVO findBySrcFile(String srcFile, String idProcess);

	FilesToCopyVO buscarPorClave(String idDocumento);


}
