package com.pro.paneldeusuarios.service;

import java.io.IOException;
import java.util.List;

import com.pro.paneldeusuarios.vo.SecurityUsersVO;
import com.pro.paneldeusuarios.vo.UsuarioVO;


public interface SecurityUserService extends BaseService<SecurityUsersVO> {

	public SecurityUsersVO buscarByIdUsuarioSistema(Integer idUsuarioSistema);
	public SecurityUsersVO buscarByUsuarioSistema(String usuarioSistema);
	public List<SecurityUsersVO> buscarTodos(UsuarioVO usuarioVO);
	public List<SecurityUsersVO> buscarTodosByNombre();
	int contar(UsuarioVO usuarioVO);
	public void generarNuevoPassword(UsuarioVO usuarioVO);
	public void desactivarUsuario(UsuarioVO usuarioVO);
	public void desbloquePorIntentos(UsuarioVO usuarioVO);
	public void cambiarPassword(UsuarioVO usuarioVO);
	public void activarUsuario(UsuarioVO usuarioVO);
	public void guardar(UsuarioVO usuarioVO);
	public void actualizar(UsuarioVO usuarioVO);
	byte[] generarReporteUsuarios() throws IOException;
	void generarNuevoPasswordByUsuarioSistema(UsuarioVO usuarioVO);

}