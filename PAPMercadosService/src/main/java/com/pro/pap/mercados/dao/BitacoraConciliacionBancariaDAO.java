package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;
import java.util.Map;

import com.pro.pap.mercados.entity.BitacoraConciliacionBancaria;

public interface BitacoraConciliacionBancariaDAO {

	BitacoraConciliacionBancaria guardar(BitacoraConciliacionBancaria bitacoraConciliacionBancaria);

	BitacoraConciliacionBancaria getById(Date date);

	Map<String, Object> getByRango(Map<String, Object> filtro);

}
