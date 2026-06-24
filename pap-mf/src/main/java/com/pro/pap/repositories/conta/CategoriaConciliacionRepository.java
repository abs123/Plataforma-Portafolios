package com.pro.pap.repositories.conta;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.vo.CategoriaConciliacion;

@Repository("categoriaConciliacionRepository")
public interface CategoriaConciliacionRepository extends JpaRepository<CategoriaConciliacion, Integer> {
	
}
