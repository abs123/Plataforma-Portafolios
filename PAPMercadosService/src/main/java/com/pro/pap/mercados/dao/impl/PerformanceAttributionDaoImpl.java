package com.pro.pap.mercados.dao.impl;

import java.text.SimpleDateFormat;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.PerformanceAttributionDAO;
import com.pro.pap.mercados.dao.PerformanceAttributionJPA;
import com.pro.pap.mercados.entity.PerformanceAttribution;

@Repository
public class PerformanceAttributionDaoImpl implements PerformanceAttributionDAO {
	
	@Autowired
	private PerformanceAttributionJPA performanceAttributionJPA;
	
	SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
	
	@Override
	public void save(PerformanceAttribution performanceAttribution){
		performanceAttributionJPA.save(performanceAttribution);
	}
	@Override
	public void truncate(java.util.Date fecha){
		try{
	    	performanceAttributionJPA.truncate(formatter.format(fecha));
		}catch(Exception e){
			
		}
	}
	@Override
	public List<PerformanceAttribution> getAllByDate(java.util.Date fecha){
		     return performanceAttributionJPA.getAllByDate(formatter.format(fecha));    
	}
	
	



}
