package com.pro.pap.repositories.conta;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.beans.conta.SapConfirmacionDTO;

@Repository("sapConfirmacionRepository")
public interface SapConfirmacionRepository extends JpaRepository<SapConfirmacionDTO, Long>{
	
	public List<SapConfirmacionDTO> findByBudat(String budat);
	
	public void deleteByBudat(String budat);
}
