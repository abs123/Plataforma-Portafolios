package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;

import com.pro.pap.mercados.entity.ModificacionPortafolio;
import com.pro.pap.mercados.entity.SecurityUser;


public interface ModificacionPortafolioJpa extends JpaRepository<ModificacionPortafolio, Long> {

	public ModificacionPortafolio findByIdModificacion(Long idModificacion);
	
	@Query(value = "SELECT m FROM ModificacionPortafolio m WHERE m.portafolioMovimiento.fechaOperacion = ?1 and m.usuarioSolicitante.username != ?2 and m.portafolioMovimiento.status = 'MODIFICADA'")
	public List<ModificacionPortafolio> getModificacionPortafolioByFechaOperacionAndUsuario(Date fecha, String usuario);
	
	@Transactional
	@Modifying(clearAutomatically = true)
	@Query(value = "UPDATE ModificacionPortafolio m SET m.fechaModificacion = ?1 , m.monto = ?2 , m.precioLimpio = ?3 , m.usuarioModificacion = ?4   WHERE m.idModificacion = ?5 ")
	public void updatePortafolio(Date fechaModificacion, Double monto, Double precioLimpio, SecurityUser usuarioMod, Long id);
	
}
