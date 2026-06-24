package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.AsientoBitacoraDAO;
import com.pro.pap.mercados.dao.AsientosInstitutoReglasDAO;
import com.pro.pap.mercados.entity.AsientosInstitutoReglas;
import com.pro.pap.mercados.service.AsientosInstitutoReglasService;
import com.pro.pap.mercados.vo.AsientosInstitutoReglasVO;

@Service
@Transactional
public class AsientosInstitutoReglasServiceImpl extends BaseServiceImpl<AsientosInstitutoReglasVO>  
implements AsientosInstitutoReglasService  {

	public AsientosInstitutoReglasServiceImpl() {
		super(AsientosInstitutoReglasVO.class);
	}

	@Autowired
	private AsientosInstitutoReglasDAO asientosInstitutoReglasDAO;

	@Autowired
	AsientoBitacoraDAO asientoBitacoraDAO;

	protected AsientosInstitutoReglasDAO getBaseDAO() {
		return this.asientosInstitutoReglasDAO;
	}

	public List<AsientosInstitutoReglasVO> buscar(Map<String, Object> parametros) {
		List<AsientosInstitutoReglasVO> listaVO = null;
		List<AsientosInstitutoReglas> lista = null;
		lista = asientosInstitutoReglasDAO.buscar(parametros);
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<AsientosInstitutoReglasVO>();
			for(AsientosInstitutoReglas asientosInstitutoReglas:lista){
				AsientosInstitutoReglasVO asientosInstitutoReglasVO = new AsientosInstitutoReglasVO();
				asientosInstitutoReglasVO.setCargoAbono(asientosInstitutoReglas.getCargoAbono());
				asientosInstitutoReglasVO.setDescripcion(asientosInstitutoReglas.getDescripcion());
				asientosInstitutoReglasVO.setFechaAlta(asientosInstitutoReglas.getFechaAlta());
				asientosInstitutoReglasVO.setFechaActualizacion(asientosInstitutoReglas.getFechaActualizacion());
				asientosInstitutoReglasVO.setId(asientosInstitutoReglas.getId());
				asientosInstitutoReglasVO.setMayor(asientosInstitutoReglas.getMayor());
				asientosInstitutoReglasVO.setMayorF(asientosInstitutoReglas.getMayorF());
				asientosInstitutoReglasVO.setMvto(asientosInstitutoReglas.getMvto());
				asientosInstitutoReglasVO.setN2(asientosInstitutoReglas.getN2());
				asientosInstitutoReglasVO.setN3(asientosInstitutoReglas.getN3());
				asientosInstitutoReglasVO.setN4(asientosInstitutoReglas.getN4());
				asientosInstitutoReglasVO.setN5(asientosInstitutoReglas.getN5());
				asientosInstitutoReglasVO.setN6(asientosInstitutoReglas.getN6());
				asientosInstitutoReglasVO.setOpcnF(asientosInstitutoReglas.getOpcnF());
				asientosInstitutoReglasVO.setPoliza(asientosInstitutoReglas.getPoliza());
				asientosInstitutoReglasVO.setRegla(asientosInstitutoReglas.getRegla());
				asientosInstitutoReglasVO.setS1(asientosInstitutoReglas.getS1());
				asientosInstitutoReglasVO.setS2(asientosInstitutoReglas.getS2());
				asientosInstitutoReglasVO.setS3(asientosInstitutoReglas.getS3());
				asientosInstitutoReglasVO.setS4(asientosInstitutoReglas.getS4());
				asientosInstitutoReglasVO.setSts(asientosInstitutoReglas.getSts());
				asientosInstitutoReglasVO.setTipoValor(asientosInstitutoReglas.getTipoValor());
				asientosInstitutoReglasVO.setClavePortafolio(asientosInstitutoReglas.getClavePortafolio());
				
				listaVO.add(asientosInstitutoReglasVO);
			}
		}
		return listaVO;
	}

	public List<AsientosInstitutoReglasVO> buscarAll() {
		List<AsientosInstitutoReglasVO> listaVO = null;
		List<AsientosInstitutoReglas> lista = null;
		lista = asientosInstitutoReglasDAO.buscarAll();
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<AsientosInstitutoReglasVO>();
			for(AsientosInstitutoReglas asientosInstitutoReglas:lista){
				AsientosInstitutoReglasVO asientosInstitutoReglasVO = new AsientosInstitutoReglasVO();
				asientosInstitutoReglasVO.setCargoAbono(asientosInstitutoReglas.getCargoAbono());
				asientosInstitutoReglasVO.setDescripcion(asientosInstitutoReglas.getDescripcion());
				asientosInstitutoReglasVO.setFechaAlta(asientosInstitutoReglas.getFechaAlta());
				asientosInstitutoReglasVO.setFechaActualizacion(asientosInstitutoReglas.getFechaActualizacion());
				asientosInstitutoReglasVO.setId(asientosInstitutoReglas.getId());
				asientosInstitutoReglasVO.setMayor(asientosInstitutoReglas.getMayor());
				asientosInstitutoReglasVO.setMayorF(asientosInstitutoReglas.getMayorF());
				asientosInstitutoReglasVO.setMvto(asientosInstitutoReglas.getMvto());
				asientosInstitutoReglasVO.setN2(asientosInstitutoReglas.getN2());
				asientosInstitutoReglasVO.setN3(asientosInstitutoReglas.getN3());
				asientosInstitutoReglasVO.setN4(asientosInstitutoReglas.getN4());
				asientosInstitutoReglasVO.setN5(asientosInstitutoReglas.getN5());
				asientosInstitutoReglasVO.setN6(asientosInstitutoReglas.getN6());
				asientosInstitutoReglasVO.setOpcnF(asientosInstitutoReglas.getOpcnF());
				asientosInstitutoReglasVO.setPoliza(asientosInstitutoReglas.getPoliza());
				asientosInstitutoReglasVO.setRegla(asientosInstitutoReglas.getRegla());
				asientosInstitutoReglasVO.setS1(asientosInstitutoReglas.getS1());
				asientosInstitutoReglasVO.setS2(asientosInstitutoReglas.getS2());
				asientosInstitutoReglasVO.setS3(asientosInstitutoReglas.getS3());
				asientosInstitutoReglasVO.setS4(asientosInstitutoReglas.getS4());
				asientosInstitutoReglasVO.setSts(asientosInstitutoReglas.getSts());
				asientosInstitutoReglasVO.setTipoValor(asientosInstitutoReglas.getTipoValor());
				asientosInstitutoReglasVO.setClavePortafolio(asientosInstitutoReglas.getClavePortafolio());
				
				listaVO.add(asientosInstitutoReglasVO);
			}
		}
		return listaVO;
	}


	public int contar(Map<String, Object> parametros) {
		int resultado = asientosInstitutoReglasDAO.contar(parametros);
		return resultado;
	}

}
