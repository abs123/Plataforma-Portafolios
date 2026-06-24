package com.pro.pap.mercados.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.InstrumentoPledIns;
import com.pro.pap.mercados.entity.InstrumentoPledge;
@Repository
public interface InstrumentosJPA extends JpaRepository<InstrumentoPledIns, Integer> {

}
