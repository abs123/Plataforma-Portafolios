package com.pro.calculadoras.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.entity.VectorAnalitico24HPip;
import com.pro.calculadoras.entity.VectorAnalitico24HPipId;

@Repository
public interface VectorAnalitico24HPipDao extends JpaRepository<VectorAnalitico24HPip, VectorAnalitico24HPipId>{
	
	public VectorAnalitico24HPip findByFechaArchivoAndTvAndEmisoraAndSerie(Date fechaArchivo, String tv, String emisora, String serie);
	
	@Query(value = "SELECT TV FROM BASEBANCARIA WHERE TV <> '' AND TV IS NOT NULL UNION " +
		"SELECT TV FROM BASECORPORATIVOS WHERE TV <> '' AND TV IS NOT NULL UNION " +
		"SELECT TV FROM BASEEUROBONOS WHERE TV <> '' AND TV IS NOT NULL ORDER BY TV ASC", nativeQuery = true)
	public List<String> findListTipoValor();
	
	@Query(value = "select emisora from BaseBancaria where tv = ?1 union " +
		"select emisora from BaseCorporativos where tv = ?1 union " +
		"select emisora from BaseEurobonos where tv = ?1 order by emisora asc", nativeQuery = true)
	public List<String> findListEmisora(String tipoValor);
	
	@Query(value = "select serie from BaseBancaria where tv = ?1 and emisora = ?2 union " +
			"select serie from BaseCorporativos where tv = ?1 and emisora = ?2 union " +
			"select serie from BaseEurobonos where tv = ?1 and emisora = ?2 order by serie asc", nativeQuery = true)
	public List<String> findListSerie(String tipoValor, String emisora);
	
	@Query(value = "SELECT * FROM VECTORANALITICO24H_PIP WHERE FECHA_ARCHIVO BETWEEN ?1 AND ?2 AND TV = ?3 AND EMISORA = ?4 AND SERIE=?5 ORDER BY FECHA_ARCHIVO ASC", nativeQuery = true)
	public List<VectorAnalitico24HPip> findListVectorAnalitico24HPip(Date fechaArchivoIni, Date fechaArchivoFin, String tipoValor, String emisora, String serie);

}
