package com.pro.base.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.base.entity.CatalogoEventoBitacora;

@Repository
public interface CatalogoEventoJPA extends JpaRepository<CatalogoEventoBitacora,Integer> {
	
	public  CatalogoEventoBitacora findById(int idEvento);
	
	public List<CatalogoEventoBitacora> findAllByActivo(Integer activo);
	
	public  CatalogoEventoBitacora findByAcronimo(String acronimo);
}
