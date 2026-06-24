package com.pro.pap.repositories.conta;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.beans.conta.RespuestaSap;

@Repository
public interface RespuestaSapRepository extends JpaRepository<RespuestaSap, Long>{
	
	public List<RespuestaSap> findByXblnrD(String xblnrD);
	
	public List<RespuestaSap> findByXblnrDIn(List<String> xblnrs);
	
}
