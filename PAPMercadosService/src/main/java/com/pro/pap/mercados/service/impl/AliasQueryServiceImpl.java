package com.pro.pap.mercados.service.impl;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.AliasQueryDao;
import com.pro.pap.mercados.entity.AliasQuery;
import com.pro.pap.mercados.service.AliasQueryService;

@Service
public class AliasQueryServiceImpl implements AliasQueryService{
	
	@Autowired
	AliasQueryDao aliasQueryDao;

	@Override
	public AliasQuery findByAlias(String alias) {
		return aliasQueryDao.findByAlias(alias);
	}
	
}
