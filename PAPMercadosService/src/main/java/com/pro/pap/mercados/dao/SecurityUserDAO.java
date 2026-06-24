package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.pro.pap.mercados.entity.SecurityUser;

public interface SecurityUserDAO extends BaseDAO<SecurityUser> {

	public SecurityUser buscarByUsuarioSistema(String usuarioSistema);
	public SecurityUser buscarByIdUsuarioSistema(Integer idUsuarioSistema);
	public List<SecurityUser> buscarTodos();
	public List<SecurityUser> buscarTodosByNombre();
	public void updateFailAttempts(String username);
	public void resetFileAttempts(String username);
	public void updateLocket(Date temporizador,String username);
	public Integer userCount (String username);
	public void ultimoAcceso(Date date,String username);
	public SecurityUser obtenerNombreRol(String usuarioSistema);
}
