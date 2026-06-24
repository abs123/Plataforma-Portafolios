package com.pro.paneldeusuarios.dao;


import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pro.paneldeusuarios.entity.Usuario;


@Repository
public interface UsuarioJPA extends JpaRepository<Usuario, Integer>{

	public Usuario usuario(String userName);
	public Usuario findByIdProspecto(Integer idProspecto);
	@Query(value="select * from usuario where usuario = ?1",nativeQuery=true)
	public Usuario buscarPorNombreDeUsuario(String nombre);
	
	@Query(value="SELECT * FROM usuario WHERE id_usuario =?1",nativeQuery=true)
	public Usuario buscarUsuarioPorId(int id);
	
	@Query(value=""
			+ "select * from usuario where DATEADD(dd, DATEDIFF(dd,0,fecha_alta), 0) = "
			+ "DATEADD(dd, DATEDIFF(dd,0,GETDATE()), 0)",nativeQuery=true)
	public List<Usuario> buscarUsuariosCreadosHoy();
	
	@Query(value=""
			+ "SELECT usuario.*, "
			+ "       (SELECT Count(*) "
			+ "        FROM   usuario_tramite "
			+ "         inner join tramite t on t.id_tramite = usuario_tramite.id_tramite "
			+ "        WHERE  usuario_tramite.id_usuario = usuario.id_usuario  and t.activo = 1  "
			+ "               AND usuario_tramite.activo = 1) AS tramites "
			+ "FROM   usuario "
			+ "       INNER JOIN usuario_rol ur "
			+ "               ON ur.id_usuario = usuario.id_usuario "
			+ "WHERE  ur.id_rol = ?1 "
			+ "       AND estatus = 1",nativeQuery=true)
	List<Object[]> buscarTodosPorRol(Integer rol);
	
	public Usuario  findByIdUsuario(Integer idUsuario);
	
	
}
