package com.pro.calculadoras.service;

import java.util.List;
import java.util.Map;

import com.pro.calculadoras.entity.VectorAnalitico24HValmer;
import com.pro.calculadoras.entity.VectorAnaliticoMDPip;
import com.pro.calculadoras.entity.VectorAnaliticoMDValmer;
import com.pro.calculadoras.entity.VectorAnalitico24HPip;

public interface PipService {

	public List<VectorAnalitico24HPip> getListUnAnioVectorAnalitico24HPip(String fecha, String tipoValor, String emisora, String serie);

	public List<VectorAnalitico24HValmer> getListUnAnioVectorAnalitico24HValmer(String fecha, String tipoValor, String emisora, String serie);

	public Map<String, Object> getDataTablePipVsValmer(String fecha, String tipoValor, String emisora, String serie);

	public List<VectorAnaliticoMDPip> getListUnAnioVectorAnaliticoMDPip(String fecha, String tipoValor, String emisora, String serie);

	public List<VectorAnaliticoMDValmer> getListUnAnioVectorAnaliticoMDValmer(String fecha, String tipoValor, String emisora, String serie);

	public List<String> getListTipoValor(String emisora, String serie);

	public List<String> getListEmisora(String tv, String serie);
	
	public List<String> getListSerie(String tv, String emisora);
	
}
