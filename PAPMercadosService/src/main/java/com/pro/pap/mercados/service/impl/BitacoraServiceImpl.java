package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.BitacoraDAO;
import com.pro.pap.mercados.entity.Bitacora;
import com.pro.pap.mercados.service.BitacoraService;
import com.pro.pap.mercados.vo.BitacoraVO;

@Service
@Transactional
public class BitacoraServiceImpl extends BaseServiceImpl<BitacoraVO>  
implements BitacoraService  {

	public BitacoraServiceImpl() {
		super(BitacoraVO.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@Autowired
	private BitacoraDAO bitacoraDAO;


	protected BitacoraDAO getBaseDAO() {
		return this.bitacoraDAO;
	}

	public List<BitacoraVO> buscarTodos() {
		List<BitacoraVO> listaVO = null;
		List<Bitacora> lista = null;

		lista = bitacoraDAO.buscarTodos();
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<BitacoraVO>();
			int i = 0;
			for(Bitacora bitacora:lista){
				BitacoraVO bitacoraVO = new BitacoraVO();
				bitacoraVO.setDescEvento(bitacora.getDescEvento());
				bitacoraVO.setFecha(bitacora.getFecha());
				bitacoraVO.setId(bitacora.getId());
				bitacoraVO.setNivel(bitacora.getNivel());
				bitacoraVO.setTipoEvento(bitacora.getTipoEvento());
				bitacoraVO.setUsuario(bitacora.getUsuario());
				listaVO.add(bitacoraVO);
				i++;
				if(i>100)
					break;
			}
		}
		return listaVO;
	}

	public List<BitacoraVO> buscar(Map<String, Object> parametros) {
		List<BitacoraVO> listaVO = null;
		List<Bitacora> lista = null;
		lista = bitacoraDAO.buscar(parametros);
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<BitacoraVO>();
			for(Bitacora bitacora:lista){
				BitacoraVO bitacoraVO = new BitacoraVO();
				bitacoraVO.setDescEvento(bitacora.getDescEvento());
				bitacoraVO.setFecha(bitacora.getFecha());
				bitacoraVO.setId(bitacora.getId());
				bitacoraVO.setNivel(bitacora.getNivel());
				bitacoraVO.setTipoEvento(bitacora.getTipoEvento());
				bitacoraVO.setUsuario(bitacora.getUsuario());
				listaVO.add(bitacoraVO);
			}
		}
		return listaVO;
	}


	public BitacoraVO buscarByIdUsuarioSistema(String usuarioSistema){
		return null;
	}

	public int contar(Map<String, Object> parametros) {
		int resultado = bitacoraDAO.contar(parametros);
		return resultado;
	}

	@Override
	public List<BitacoraVO> getEventos() {
		List<BitacoraVO> listaVO = null;
		List<Bitacora> lista = null;
		lista = bitacoraDAO.getEventos();
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<BitacoraVO>();
			for(Bitacora bitacora:lista){
				BitacoraVO bitacoraVO = new BitacoraVO();
				bitacoraVO.setDescEvento(bitacora.getDescEvento());
				bitacoraVO.setFecha(bitacora.getFecha());
				bitacoraVO.setId(bitacora.getId());
				bitacoraVO.setNivel(bitacora.getNivel());
				bitacoraVO.setTipoEvento(bitacora.getTipoEvento());
				bitacoraVO.setUsuario(bitacora.getUsuario());
				listaVO.add(bitacoraVO);
			}
		}
		return listaVO;
	}


}
