package com.pro.pap.mercados.service;

import java.util.List;

import com.pro.pap.mercados.vo.SecurityUserVO;

public interface SecurityUserService extends BaseService<SecurityUserVO> {

	public SecurityUserVO buscarByIdUsuarioSistema(Integer idUsuarioSistema);
	public SecurityUserVO buscarByUsuarioSistema(String usuarioSistema);
	public List<SecurityUserVO> buscarTodos();
	public List<SecurityUserVO> buscarTodosByNombre();
	public SecurityUserVO obtenerNombreRol(String usuarioSistema);

}
