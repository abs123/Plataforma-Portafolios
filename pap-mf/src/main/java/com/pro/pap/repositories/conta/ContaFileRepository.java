package com.pro.pap.repositories.conta;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.beans.conta.ContaFile;

@Repository("contaFileRepository")
public interface ContaFileRepository extends JpaRepository<ContaFile, Long> {
	
	public ContaFile findByDateFileAndClavePortafolio(Date date, String clavePortafolio);
}
