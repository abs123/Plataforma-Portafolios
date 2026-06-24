package com.pro.calculadoras.services;

import com.pro.base.vo.ArchivoVO;

public interface InsertaMatricesService extends Runnable{

	void init(String[][] datos, ArchivoVO archivoVO);
	
}
