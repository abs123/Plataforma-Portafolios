package com.pro.calculadoras.dao;
 
import java.util.List; 
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.entity.VectorAnalitico24H;
  

@Repository
public interface VectorAnalitico24HDao {


	public List<VectorAnalitico24H> findListVectorAnalitico(String fechaArchivoIni, String fechaArchivoFin, String tipoValor, String moneda_emision, String Fitch);

	
}
