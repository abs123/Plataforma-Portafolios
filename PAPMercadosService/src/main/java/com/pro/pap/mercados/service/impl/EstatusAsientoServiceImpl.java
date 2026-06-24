package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.EstatusAsientoDAO;
import com.pro.pap.mercados.entity.EstatusAsiento;
import com.pro.pap.mercados.service.EstatusAsientoService;
import com.pro.pap.mercados.vo.EstatusAsientoVO;

@Service
@Transactional
public class EstatusAsientoServiceImpl extends BaseServiceImpl<EstatusAsientoVO>  
implements EstatusAsientoService  {

	public EstatusAsientoServiceImpl() {
		super(EstatusAsientoVO.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@Autowired
	private EstatusAsientoDAO estatusAsientoDAO;


	protected EstatusAsientoDAO getBaseDAO() {
		return this.estatusAsientoDAO;
	}

	public List<EstatusAsientoVO> buscarTodos() {
		List<EstatusAsientoVO> listaVO = null;
		List<EstatusAsiento> lista = null;
		lista = estatusAsientoDAO.buscarTodos();
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<EstatusAsientoVO>();
			for(EstatusAsiento asientoCovaf:lista){
				EstatusAsientoVO estatusAsientoVO = new EstatusAsientoVO();
				estatusAsientoVO.setDescripcion(asientoCovaf.getDescripcion());
				estatusAsientoVO.setIdEstatusAsiento(asientoCovaf.getIdEstatusAsiento());
				listaVO.add(estatusAsientoVO);
			}
		}
		return listaVO;
	}

	public List<EstatusAsientoVO> buscar(Map<String, Object> parametros) {
		List<EstatusAsientoVO> listaVO = null;
		List<EstatusAsiento> lista = null;
		lista = estatusAsientoDAO.buscar(parametros);
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<EstatusAsientoVO>();
			for(EstatusAsiento asientoCovaf:lista){
				EstatusAsientoVO estatusAsientoVO = new EstatusAsientoVO();
				estatusAsientoVO.setDescripcion(asientoCovaf.getDescripcion());
				estatusAsientoVO.setIdEstatusAsiento(asientoCovaf.getIdEstatusAsiento());
				listaVO.add(estatusAsientoVO);
			}
		}
		return listaVO;
	}

	public int contar(Map<String, Object> parametros) {
		int resultado = estatusAsientoDAO.contar(parametros);
		return resultado;
	}

}
