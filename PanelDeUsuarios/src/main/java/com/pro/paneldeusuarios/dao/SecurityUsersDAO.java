package com.pro.paneldeusuarios.dao;

import java.util.Date;
import java.util.List;

import com.pro.paneldeusuarios.entity.SecurityUsers;




public interface SecurityUsersDAO extends BaseDAO<SecurityUsers> {

	public SecurityUsers buscarByUsuarioSistema(String usuarioSistema);
	public SecurityUsers buscarByIdUsuarioSistema(Integer idUsuarioSistema);
	public List<SecurityUsers> buscarTodos();
	public List<SecurityUsers> buscarTodosByNombre();
	public void updateFailAttempts(String username);
	public void resetFileAttempts(String username);
	public void updateLocket(Date temporizador,String username);
	public Integer userCount (String username);
	public void ultimoAcceso(Date date,String username);
	public SecurityUsers actualizar(SecurityUsers securityUsers);

}
