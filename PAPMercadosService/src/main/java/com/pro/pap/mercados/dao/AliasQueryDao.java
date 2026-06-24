package com.pro.pap.mercados.dao;

import com.pro.pap.mercados.entity.AliasQuery;

public interface AliasQueryDao {
	
	public AliasQuery findByAlias(String alias);
	
}
