package com.pro.pap.mercados.dao;

import java.util.Date;

import org.springframework.data.jpa.repository.JpaRepository;

import com.pro.pap.mercados.entity.BitacoraConciliacionBancaria;

public interface BitacoraConciliacionBancariaJPA extends JpaRepository<BitacoraConciliacionBancaria,Date> {

}
