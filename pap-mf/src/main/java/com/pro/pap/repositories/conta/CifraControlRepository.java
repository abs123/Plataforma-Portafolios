package com.pro.pap.repositories.conta;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.beans.conta.CifraControlDTO;

@Repository("cifraControlRepository")
public interface CifraControlRepository extends JpaRepository<CifraControlDTO, Long>{
	
	public List<CifraControlDTO> findByFechaContableAndSourceAndClaveSap(String fechaContable, String source, String claveSap);
	
	public void deleteByFechaContableAndSourceAndClaveSap(String fechaContable, String source, String claveSap);
	
}
