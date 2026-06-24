package com.pro.paneldeusuarios.dao;

import java.util.Date;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.pro.paneldeusuarios.entity.SecurityUsers;


public interface SecurityUsersJPA extends JpaRepository<SecurityUsers, Integer>{

	public SecurityUsers username(String usuarioSistema);
	public SecurityUsers id(Integer idUsuarioSistema);
	
	@Transactional
	@Modifying
	@Query(value="UPDATE SecurityUser SET IntentosFallidos = IntentosFallidos + 1 WHERE Username = ?1",nativeQuery=true)
	void updateFailAttempts(String username);
	
	@Transactional
	@Modifying
	@Query(value="UPDATE SecurityUser SET IntentosFallidos = 0  WHERE username = ?1",nativeQuery=true)
	void resetFailAttempts(String username);
	
	@Transactional
	@Modifying
	@Query(value="UPDATE SecurityUser SET  TemporizadorBloqueo = ?1 WHERE username = ?2",nativeQuery=true)
	void updateLocket(Date temporizador,String username);
	
	@Transactional
	@Modifying
	@Query(value="UPDATE SecurityUser SET fecha_ultimo_acceso = ?1 WHERE username = ?2",nativeQuery=true)
	void ultimoAcceso(Date ultimoAcceso ,String username);
	

	@Query(value="SELECT count(*) FROM SecurityUser WHERE username = ?1",nativeQuery=true)
	public Integer userCount (String username);
	
}
