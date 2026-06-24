package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;

import com.pro.calculadoras.entity.VectorAnalitico24HIns;

public interface ConsultaInstrumentosDAO {

	List<VectorAnalitico24HIns> buscaAllInstrumentos();

	List<VectorAnalitico24HIns> buscaAllEmisoras(String tv);
	
	List<VectorAnalitico24HIns> buscaAllSeries(String tv, String emisora);

	List<String> buscaListTipoValor();
	
	List<String> buscaListEmisora(String tv);
	
	List<String> buscaListSerie(String tv, String emisora);
	
	Date buscaFechaVencimiento(String tv, String emisora, String serie);
 
	int titulosCartera24H(String tv, String emisora, String serie);

}
