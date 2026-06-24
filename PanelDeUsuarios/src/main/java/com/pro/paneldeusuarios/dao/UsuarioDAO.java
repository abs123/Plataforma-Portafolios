package com.pro.paneldeusuarios.dao;


import java.util.List;
import java.util.Map;

import com.pro.paneldeusuarios.entity.Usuario;


public interface UsuarioDAO  {

	public Usuario buscarByIdUsuarioSistema(String usuarioSistema);
	public List<Usuario> buscarTodos();
	public Usuario buscarByIdProspecto(Integer id);
	public Usuario buscarUsuarioPorId(int id);
	public Usuario guardarUsuario();
	public List<Usuario> buscarUsuariosCreadosHoy();
	List<Usuario> buscarTodosPorRol(Integer rol);
	public void actualizar(Usuario usuario);
	public int contar(Map<String, Object> mapeaParametros);
	public void guardar(Usuario usuario);
	public List<Usuario> buscar(Map<String, Object> mapeaParametros);
	
}
