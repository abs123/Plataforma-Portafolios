package com.pro.pap.mercados.service;

import java.util.Date;
import java.util.Map;

import com.pro.pap.mercados.vo.BitacoraConciliacionBancariaVO;

public interface BitacoraConciliacionBancariaService {
	 BitacoraConciliacionBancariaVO guardar(BitacoraConciliacionBancariaVO bitacoraConciliacionBancariaVO);
	 BitacoraConciliacionBancariaVO getById(Date fechaArchivo);
	Map<String, Object> getByRango(Map<String, Object> filtro);

}
