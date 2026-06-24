package com.pro.pap.repositories.conta;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.beans.conta.SapConfirmacionLogDTO;

@Repository("sapConfirmacionLogRepository")
public interface SapConfirmacionLogRepository extends JpaRepository<SapConfirmacionLogDTO, Long>{
	
	public SapConfirmacionLogDTO findFirstByBudatOrderByNumRefDesc(String budat);
	
}
