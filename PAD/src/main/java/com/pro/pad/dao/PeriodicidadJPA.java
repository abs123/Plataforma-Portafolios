package com.pro.pad.dao;


import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pad.entity.Periodicidad;

@Repository
public interface PeriodicidadJPA extends JpaRepository <Periodicidad,Integer> {

}
