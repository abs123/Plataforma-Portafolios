package com.pro.pap.mercados.service;

import java.util.List;

import com.pro.pap.mercados.vo.AsientosInstitutoReglasVO;

public interface AsientosInstitutoReglasService extends BaseService<AsientosInstitutoReglasVO> {

	List<AsientosInstitutoReglasVO> buscarAll();
	
}
