package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.AliasQuery;

public interface AliasQueryJpa extends JpaRepository<AliasQuery, Integer>{
	
	public AliasQuery findByAlias(String alias); 
}
