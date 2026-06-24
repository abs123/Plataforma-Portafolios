package com.pro.calculadoras.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.calculadoras.entity.Cartera24H;

@Repository
public interface Cartera24HJPA extends JpaRepository<Cartera24H, Integer>{
	
}
