package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.ClasificacionDAO;
import com.pro.pap.mercados.entity.Clasificacion;
import com.pro.pap.mercados.service.ClasificacionService;
import com.pro.pap.mercados.vo.ClasificacionVO;

@Service
@Transactional
public class ClasificacionServiceImpl extends BaseServiceImpl<ClasificacionVO>  
implements ClasificacionService  {

	public ClasificacionServiceImpl() {
		super(ClasificacionVO.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@Autowired
	private ClasificacionDAO clasificacionDAO;


	protected ClasificacionDAO getBaseDAO() {
		return this.clasificacionDAO;
	}

	public List<ClasificacionVO> buscarTodos() {
		List<ClasificacionVO> listaVO = null;
		List<Clasificacion> lista = null;
		lista = clasificacionDAO.buscarTodos();
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<ClasificacionVO>();
			for(Clasificacion asientoCovaf:lista){
				ClasificacionVO clasificacionVO = new ClasificacionVO();
				clasificacionVO.setDescripcion(asientoCovaf.getDescripcion());
				clasificacionVO.setIdClasificacion(asientoCovaf.getIdClasificacion());
				clasificacionVO.setClasificacionCovaf(asientoCovaf.getClasificacionCovaf());
				listaVO.add(clasificacionVO);
			}
		}
		return listaVO;
	}

	public List<ClasificacionVO> buscar(Map<String, Object> parametros) {
		List<ClasificacionVO> listaVO = null;
		List<Clasificacion> lista = null;
		lista = clasificacionDAO.buscar(parametros);
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<ClasificacionVO>();
			for(Clasificacion asientoCovaf:lista){
				ClasificacionVO clasificacionVO = new ClasificacionVO();
				clasificacionVO.setDescripcion(asientoCovaf.getDescripcion());
				clasificacionVO.setIdClasificacion(asientoCovaf.getIdClasificacion());
				clasificacionVO.setClasificacionCovaf(asientoCovaf.getClasificacionCovaf());
				listaVO.add(clasificacionVO);
			}
		}
		return listaVO;
	}

	public int contar(Map<String, Object> parametros) {
		int resultado = clasificacionDAO.contar(parametros);
		return resultado;
	}

}
