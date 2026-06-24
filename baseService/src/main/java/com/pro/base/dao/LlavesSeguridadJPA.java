package com.pro.base.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.entity.LlaveSeguridad;

@Repository
public interface LlavesSeguridadJPA extends JpaRepository<LlaveSeguridad, Integer> {
	public List<LlaveSeguridad> findAll();

	public LlaveSeguridad findByLlave(String llave);
 
}
