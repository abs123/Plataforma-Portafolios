package com.pro.pap.mercados.service.impl;


import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.base.service.BitacoraActividadService;
import com.pro.base.utils.StrSQLQuery;
import com.pro.pap.mercados.dao.SecurityUserDAO;
import com.pro.pap.mercados.entity.SecurityUser;
import com.pro.pap.mercados.service.SecurityUserService;
import com.pro.pap.mercados.vo.SecurityUserVO;

@Repository
public class SecurityUserServiceImpl extends BaseServiceImpl<SecurityUserVO>  
implements SecurityUserService  {
 @Autowired
 BitacoraActividadService  bitActividadesService;
	public SecurityUserServiceImpl() {
		super(SecurityUserVO.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@Autowired
	private SecurityUserDAO securityUserDAO;


	protected SecurityUserDAO getBaseDAO() {
		return this.securityUserDAO;
	}

	public List<SecurityUserVO> buscarTodos() {
		List<SecurityUserVO> listaVO = null;
		List<SecurityUser> lista = null;

		lista = securityUserDAO.buscarTodos();
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<SecurityUserVO>();
			for(SecurityUser securityUser:lista){
				SecurityUserVO securityUserVO = new SecurityUserVO();
				securityUserVO.setEsNueva(securityUser.getEsNueva());
				securityUserVO.setFechaAlta(securityUser.getFechaAlta());
				securityUserVO.setFechaBaja(securityUser.getFechaBaja());
				securityUserVO.setFechaCambioPwd(securityUser.getFechaCambioPwd());
				securityUserVO.setFechaUltimoAcceso(securityUser.getFechaUltimoAcceso());
				securityUserVO.setHashedPassword(securityUser.getHashedPassword());
				securityUserVO.setId(securityUser.getId());
				securityUserVO.setIdAgrupacion(securityUser.getIdAgrupacion());
				securityUserVO.setIdPoliza(securityUser.getIdPoliza());
				securityUserVO.setIdRole(securityUser.getIdRole());
				securityUserVO.setIntentosFallidos(securityUser.getIntentosFallidos());
				securityUserVO.setIterations(securityUser.getIterations());
				securityUserVO.setSalt(securityUser.getSalt());
				securityUserVO.setStatus(securityUser.getStatus());
				securityUserVO.setTemporizadorBloqueo(securityUser.getTemporizadorBloqueo());
				securityUserVO.setUsername(securityUser.getUsername());
				securityUserVO.setVigencia(securityUser.getVigencia());
				listaVO.add(securityUserVO);
			}
			
		}
		return listaVO;
	}

	public List<SecurityUserVO> buscarTodosByNombre() {
		List<SecurityUserVO> listaVO = null;
		List<SecurityUser> lista = null;

		lista = securityUserDAO.buscarTodosByNombre();
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<SecurityUserVO>();
			for(SecurityUser securityUser:lista){
				SecurityUserVO securityUserVO = new SecurityUserVO();

				securityUserVO.setUsername(securityUser.getUsername());

				listaVO.add(securityUserVO);
			}
			
		}
		return listaVO;
	}


	public SecurityUserVO buscarByIdUsuarioSistema(Integer idUsuarioSistema){

		SecurityUserVO securityUserVO = null;
		SecurityUser securityUser = null;

		securityUser = securityUserDAO.buscarByIdUsuarioSistema(idUsuarioSistema);
		if(securityUser != null  ){
			securityUserVO = new SecurityUserVO();
			securityUserVO.setEsNueva(securityUser.getEsNueva());
			securityUserVO.setFechaAlta(securityUser.getFechaAlta());
			securityUserVO.setFechaBaja(securityUser.getFechaBaja());
			securityUserVO.setFechaCambioPwd(securityUser.getFechaCambioPwd());
			securityUserVO.setFechaUltimoAcceso(securityUser.getFechaUltimoAcceso());
			securityUserVO.setHashedPassword(securityUser.getHashedPassword());
			securityUserVO.setId(securityUser.getId());
			securityUserVO.setIdAgrupacion(securityUser.getIdAgrupacion());
			securityUserVO.setIdPoliza(securityUser.getIdPoliza());
			securityUserVO.setIdRole(securityUser.getIdRole());
			securityUserVO.setIntentosFallidos(securityUser.getIntentosFallidos());
			securityUserVO.setIterations(securityUser.getIterations());
			securityUserVO.setSalt(securityUser.getSalt());
			securityUserVO.setStatus(securityUser.getStatus());
			securityUserVO.setTemporizadorBloqueo(securityUser.getTemporizadorBloqueo());
			securityUserVO.setUsername(securityUser.getUsername());
			securityUserVO.setVigencia(securityUser.getVigencia());
			
		}
		return securityUserVO;

	}


	public List<SecurityUserVO> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public SecurityUserVO buscarByUsuarioSistema(String usuarioSistema) {
		SecurityUserVO securityUserVO = null;
		SecurityUser securityUser = null;

		securityUser = securityUserDAO.buscarByUsuarioSistema(usuarioSistema);
		if(securityUser != null  ){
			securityUserVO = new SecurityUserVO();
			securityUserVO.setEsNueva(securityUser.getEsNueva());
			securityUserVO.setFechaAlta(securityUser.getFechaAlta());
			securityUserVO.setFechaBaja(securityUser.getFechaBaja());
			securityUserVO.setFechaCambioPwd(securityUser.getFechaCambioPwd());
			securityUserVO.setFechaUltimoAcceso(securityUser.getFechaUltimoAcceso());
			securityUserVO.setHashedPassword(securityUser.getHashedPassword());
			securityUserVO.setId(securityUser.getId());
			securityUserVO.setIdAgrupacion(securityUser.getIdAgrupacion());
			securityUserVO.setIdPoliza(securityUser.getIdPoliza());
			securityUserVO.setIdRole(securityUser.getIdRole());
			securityUserVO.setIntentosFallidos(securityUser.getIntentosFallidos());
			securityUserVO.setIterations(securityUser.getIterations());
			securityUserVO.setSalt(securityUser.getSalt());
			securityUserVO.setStatus(securityUser.getStatus());
			securityUserVO.setTemporizadorBloqueo(securityUser.getTemporizadorBloqueo());
			securityUserVO.setUsername(securityUser.getUsername());
			securityUserVO.setVigencia(securityUser.getVigencia());
			
		}
		return securityUserVO;
	}
	
	
	@Override
	public SecurityUserVO obtenerNombreRol(String usuarioSistema) {
		SecurityUserVO securityUserVO = null;
		SecurityUser securityUser = null;

		securityUser = securityUserDAO.obtenerNombreRol(usuarioSistema);
		if(securityUser != null  ){
			securityUserVO = new SecurityUserVO();
				securityUserVO.setId(securityUser.getId());
				securityUserVO.setNombreRol(securityUser.getNombreRol());
				//TODO IEBISA BitacoraActividades
				bitActividadesService.insertaBitacoraActividadDespues(35,"SecurityUser",StrSQLQuery.QUERY_USER_ROL);
			
		}
		return securityUserVO;
	}


}
