package com.pro.paneldeusuarios.service;


import java.util.List;
import java.util.Map;

import com.pro.paneldeusuarios.vo.UsuarioVO;



public interface UsuarioService  {

	public List<UsuarioVO> buscarTodos();
	int contar(UsuarioVO usuarioVO);
	void recuperarPassword(UsuarioVO usuarioVO);
	void cambiarPassword(UsuarioVO usuarioVO);
	void activarUsuario(UsuarioVO usuarioVO);
	void desactivarUsuario(UsuarioVO usuarioVO);
	void generarNuevoPassword(UsuarioVO usuarioVO);
	public void desbloquePorIntentos(UsuarioVO usuarioVO);
	List<UsuarioVO> buscar(UsuarioVO usuarioVO, Boolean conRoles);
	UsuarioVO buscarPorIdUsuarioSistema(String usuarioSistema, Boolean conRoles);
	void guardar(UsuarioVO usuarioVO, boolean prospecto);
	public UsuarioVO buscarUsuarioPorId(int id);
	UsuarioVO obtener();
	public List<UsuarioVO> usuariosCreadosHoy();
	List<UsuarioVO> buscarTodosPorRol(Integer idRol);
	List<UsuarioVO> buscar(Map<String, Object> parametros);
	void guardar(UsuarioVO usuarioVO);
	void actualizar(UsuarioVO usuarioVO);
	String buscarUsuarioCustodioXUsuarioSistema (String usuarioSistema);
	

}
