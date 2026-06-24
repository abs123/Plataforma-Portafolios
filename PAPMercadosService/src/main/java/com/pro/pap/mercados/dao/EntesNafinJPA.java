package com.pro.pap.mercados.dao;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.pro.pap.mercados.entity.CatalogoEntesNafin;

public interface EntesNafinJPA  extends JpaRepository<CatalogoEntesNafin, Integer> {
	//CatalogoEntesNafin findByClaveArchivo(Integer id);
	
	public List<CatalogoEntesNafin> findAll();

	public List<CatalogoEntesNafin> findByClave(Integer clave);

	public List<CatalogoEntesNafin> findBynumero(String numero);

	public List<CatalogoEntesNafin> findByPatron(String patron);

	public CatalogoEntesNafin findByClaveAndNumeroAndNombreAndPatronAndSerie(Integer clave,String numero,String nombre,String patron,String serie);

	public List<CatalogoEntesNafin> findByClaveAndNombre(Integer clave, String nombre);
	
	



}
