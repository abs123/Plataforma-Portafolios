package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.AsientoCovaf;

public interface ConciliacionCarteraJPA extends JpaRepository<AsientoCovaf, Integer>{
	
}
