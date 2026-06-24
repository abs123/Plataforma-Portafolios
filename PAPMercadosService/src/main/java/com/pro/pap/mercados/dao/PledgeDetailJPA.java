package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.PledgeDetail;
 
@Repository
public interface PledgeDetailJPA extends JpaRepository<PledgeDetail, Integer>{

	
	
}
