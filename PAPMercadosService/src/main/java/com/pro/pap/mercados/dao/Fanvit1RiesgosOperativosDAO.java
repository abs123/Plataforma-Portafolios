package com.pro.pap.mercados.dao;

import java.util.List;
import java.util.Map;

import com.pro.pap.mercados.entity.Fanvit1RiesgosOperativos;

public interface Fanvit1RiesgosOperativosDAO {

	List<Fanvit1RiesgosOperativos> buscar(Map<String, Object> parametros);

	int contar(Map<String, Object> parametros);

	Fanvit1RiesgosOperativos guardar(Fanvit1RiesgosOperativos fanvit1RiesgosOperativos);





	List<Fanvit1RiesgosOperativos> getByRangoFecha(String fecha1, String fecha2);

}
