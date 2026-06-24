package com.pro.pap.mercados.service.impl;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.calculadoras.service.VectorAnalitico24HService;
import com.pro.calculadoras.service.impl.VectorAnalitico24HServiceImpl;
import com.pro.calculadoras.vo.VectorAnalitico24HVO;
import com.pro.pap.mercados.service.GraficasTazasService;

@Service
public class GraficasTazasServiceImpl implements GraficasTazasService {

	private static final Logger logger = LoggerFactory.getLogger(VectorAnalitico24HServiceImpl.class);

	@Autowired
	VectorAnalitico24HService vectorAnalitico24HService;
 

	private static Logger LOGGER = LoggerFactory.getLogger(GraficasTazasServiceImpl.class);

	@Override
	public Map<String, Object> getGraficasTazas(String tasa, String moneda, String fechaini, String fechafin,
			String calificacion) throws ParseException {
		Map<String, Object> mapaParametros = new HashMap<String, Object>();
		LOGGER.info("metodo graf");

		logger.info("tasa-->" + tasa + "moneda-->" + moneda + "calificacion-->" + calificacion + "fechaini-->"
				+ fechaini + "fechafin-->" + fechafin);

		List<Object> tasasDatos = obtenerDatos(tasa, moneda, fechaini, fechafin, calificacion);
		mapaParametros.put("tasasDatos", (tasasDatos != null) ? (Object) tasasDatos : null);

		return mapaParametros;
	}

	public List<Object> obtenerDatos(String tasa, String moneda, String fechaini, String fechafin,
			String calificacion) {
 
	 

		Map<String, Object> mapaParametros = null;
		List<Object> lista = new ArrayList<Object>();
 

		mapaParametros = new HashMap<String, Object>();
		 
 

		List<VectorAnalitico24HVO> list24H = vectorAnalitico24HService.getListVectorAnalitico(tasa, moneda, fechaini,
				fechafin, calificacion);

		for (VectorAnalitico24HVO elem : list24H) {

			mapaParametros = new HashMap<String, Object>();

			mapaParametros.put("fecha", elem.getFechaArchivo().getTime());
			mapaParametros.put("semana", "fecha : " + elem.getFechaArchivo().getTime());
			mapaParametros.put("sobretasaProm", elem.getSobretasaProm());

			mapaParametros.put("sobretasaMax", elem.getSobretasaMax());

			mapaParametros.put("sobretasaMin", elem.getSobretasaMin());
			lista.add(mapaParametros);
		}

		return lista;

	}

}
