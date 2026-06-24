package com.pro.base.dao;



 
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.pro.base.entity.CatalogoPantallaBitacora;

@Repository
public interface CatalogoPantallaBitacoraJPA extends JpaRepository<CatalogoPantallaBitacora, Integer>{	 

	public List<CatalogoPantallaBitacora> findAllByActivo(Integer activo);
	
	public CatalogoPantallaBitacora findByUrlPantallaIgnoreCaseContaining(String url_pantalla);

}
	