package com.pro.paneldeusuarios.service;



import java.util.List;

import com.pro.paneldeusuarios.vo.RolVO;



public interface RolService extends BaseService<RolVO> {

	List<RolVO> findAll();

	List<RolVO> findAllActivos() throws Exception;

	RolVO buscarRolPorIdConMenusSeleccionados(Integer id);

	List<String> obtenerRolesPorUsuario(String username);

	List<String> obtenerListaCorreoRevisor(String rol);

	String getCorreoByRol(String rol);

	List<RolVO> obtenerIdRolesPorUsuario(int idUsuario);	
	
}
