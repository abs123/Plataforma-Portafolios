package com.pro.pap.mercados.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.pro.pap.mercados.entity.Fanvit1RiesgosOperativos;

public interface Fanvit1RiesgosOperativosJPA extends JpaRepository<Fanvit1RiesgosOperativos,Integer> {
	
	@Query(value=" select * from fanvit1_riesgos_operativos where fecha BETWEEN  ?1 and ?2 order by fecha desc",nativeQuery=true)
	public List<Fanvit1RiesgosOperativos> getByRangoFecha(String fecha1,String fecha2);

}
