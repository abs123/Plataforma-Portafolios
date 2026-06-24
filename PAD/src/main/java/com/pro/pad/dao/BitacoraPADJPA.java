package com.pro.pad.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pad.entity.BitacoraPAD;

@Repository
public interface BitacoraPADJPA extends JpaRepository <BitacoraPAD,Integer> {

}
