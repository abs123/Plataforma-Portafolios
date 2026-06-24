package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.EstatusClasificacionDAO;
import com.pro.pap.mercados.entity.EstatusClasificacion;
import com.pro.pap.mercados.service.EstatusClasificacionService;
import com.pro.pap.mercados.vo.EstatusClasificacionVO;

@Service
@Transactional
public class EstatusClasificacionServiceImpl extends BaseServiceImpl<EstatusClasificacionVO>  
implements EstatusClasificacionService  {

	public EstatusClasificacionServiceImpl() {
		super(EstatusClasificacionVO.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@Autowired
	private EstatusClasificacionDAO estatusClasificacionDAO;


	protected EstatusClasificacionDAO getBaseDAO() {
		return this.estatusClasificacionDAO;
	}

	public List<EstatusClasificacionVO> buscarTodos() {
		List<EstatusClasificacionVO> listaVO = null;
		List<EstatusClasificacion> lista = null;
		lista = estatusClasificacionDAO.buscarTodos();
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<EstatusClasificacionVO>();
			for(EstatusClasificacion asientoCovaf:lista){
				EstatusClasificacionVO estatusClasificacionVO = new EstatusClasificacionVO();
				estatusClasificacionVO.setDescripcion(asientoCovaf.getDescripcion());
				estatusClasificacionVO.setIdEstatusClasificacion(asientoCovaf.getIdEstatusClasificacion());
				listaVO.add(estatusClasificacionVO);
			}
		}
		return listaVO;
	}

	public List<EstatusClasificacionVO> buscar(Map<String, Object> parametros) {
		List<EstatusClasificacionVO> listaVO = null;
		List<EstatusClasificacion> lista = null;
		lista = estatusClasificacionDAO.buscar(parametros);
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<EstatusClasificacionVO>();
			for(EstatusClasificacion asientoCovaf:lista){
				EstatusClasificacionVO estatusClasificacionVO = new EstatusClasificacionVO();
				estatusClasificacionVO.setDescripcion(asientoCovaf.getDescripcion());
				estatusClasificacionVO.setIdEstatusClasificacion(asientoCovaf.getIdEstatusClasificacion());
				listaVO.add(estatusClasificacionVO);
			}
		}
		return listaVO;
	}

	public int contar(Map<String, Object> parametros) {
		int resultado = estatusClasificacionDAO.contar(parametros);
		return resultado;
	}

}
