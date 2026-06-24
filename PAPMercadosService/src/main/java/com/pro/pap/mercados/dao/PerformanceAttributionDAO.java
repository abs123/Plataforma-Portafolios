package com.pro.pap.mercados.dao;

import java.util.Date;
import java.util.List;

import com.pro.pap.mercados.entity.PerformanceAttribution;

public interface PerformanceAttributionDAO {

	void save(PerformanceAttribution performanceAttribution);

	void truncate(Date fecha);

	List<PerformanceAttribution> getAllByDate(Date fecha);

}
