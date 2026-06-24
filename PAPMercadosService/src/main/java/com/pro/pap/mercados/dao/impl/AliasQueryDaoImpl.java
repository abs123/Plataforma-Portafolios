package com.pro.pap.mercados.dao.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.AliasQueryDao;
import com.pro.pap.mercados.dao.AliasQueryJpa;
import com.pro.pap.mercados.entity.AliasQuery;

@Repository
public class AliasQueryDaoImpl implements AliasQueryDao{

	@Autowired
	AliasQueryJpa aliasQueryJpa;
	
	@Override
	public AliasQuery findByAlias(String alias) {
		return aliasQueryJpa.findByAlias(alias);
	}

}
