package com.pro.pap.mercados.dao;

import com.pro.pap.mercados.entity.FilesToCopy;

public interface FilesToCopyDAO {

	FilesToCopy buscaPorId(Integer id);

	FilesToCopy findBySrcFile(String srcFile, String idProcess);

	FilesToCopy buscaPorClave(String clave);

}
