package com.pro.pap.mercados.service;

import java.io.FileNotFoundException;
import java.util.List;
import java.util.Map;

import com.pro.pap.mercados.vo.Fanvit1RiesgosOperativosVO;

public interface Fanvit1RiesgosOperativosService {

	List<Fanvit1RiesgosOperativosVO> buscar(Map<String, Object> parametros);

	Integer contar(Map<String, Object> parametros);

	Fanvit1RiesgosOperativosVO guardar(Fanvit1RiesgosOperativosVO fanvit1RiesgosOperativosVO);



	byte[] generarExcel(List<Fanvit1RiesgosOperativosVO> listFibras) throws FileNotFoundException;

	List<Fanvit1RiesgosOperativosVO> getByRangoFecha(String fecha1, String fecha2);

}
