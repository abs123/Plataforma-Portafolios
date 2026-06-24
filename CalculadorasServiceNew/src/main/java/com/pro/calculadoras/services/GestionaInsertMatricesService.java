package com.pro.calculadoras.services;

import java.util.concurrent.Callable;

import com.pro.base.vo.ArchivoVO;


public interface GestionaInsertMatricesService extends Callable<Boolean> {
	
	void init(String[][] datos, ArchivoVO archivoVO);

}
