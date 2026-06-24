package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.entity.VectorAnaliticoMDValmer;
import com.pro.calculadoras.entity.VectorAnaliticoMDValmerId;

@Repository
public interface VectorAnaliticoMDValmerDao extends JpaRepository<VectorAnaliticoMDValmer, VectorAnaliticoMDValmerId>{
	
	public VectorAnaliticoMDValmer findByFechaArchivoAndTvAndEmisoraAndSerie(Date fechaArchivo, String tv, String emisora, String serie);
	
	@Query(value = "SELECT DISTINCT TV FROM VECTORANALITICOMD WHERE FECHA_ARCHIVO = ?1 ORDER BY TV ASC", nativeQuery = true)
	public List<String> findListTipoValor(Date fechaArchivo);
	
	@Query(value = "SELECT DISTINCT EMISORA FROM VECTORANALITICOMD WHERE FECHA_ARCHIVO = ?1 AND TV = ?2 ORDER BY EMISORA ASC", nativeQuery = true)
	public List<String> findListEmisora(Date fechaArchivo, String tipoValor);
	
	@Query(value = "SELECT DISTINCT SERIE FROM VECTORANALITICOMD WHERE FECHA_ARCHIVO = ?1 AND TV = ?2 AND EMISORA = ?3 ORDER BY SERIE ASC", nativeQuery = true)
	public List<String> findListSerie(Date fechaArchivo, String tipoValor, String emisora);
	
	@Query(value = "SELECT * FROM VECTORANALITICOMD WHERE FECHA_ARCHIVO BETWEEN ?1 AND ?2 AND TV = ?3 AND EMISORA = ?4 AND SERIE=?5 ORDER BY FECHA_ARCHIVO ASC", nativeQuery = true)
	public List<VectorAnaliticoMDValmer> findListVectorAnaliticoMDValmer(Date fechaArchivoIni, Date fechaArchivoFin, String tipoValor, String emisora, String serie);

}
