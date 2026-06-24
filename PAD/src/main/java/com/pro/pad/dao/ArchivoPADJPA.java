package com.pro.pad.dao;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pad.entity.ArchivoPAD;

@Repository
public interface ArchivoPADJPA extends JpaRepository <ArchivoPAD,Integer> {
	public ArchivoPAD findByAcronimoAndActivo (String acronimo , Integer activo);
}
