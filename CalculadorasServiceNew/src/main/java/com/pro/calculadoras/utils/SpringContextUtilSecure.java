package com.pro.calculadoras.utils;

import org.springframework.beans.BeansException;
import org.springframework.context.ApplicationContext;
import org.springframework.context.ApplicationContextAware;
import org.springframework.stereotype.Component;

@Component
public class SpringContextUtilSecure implements ApplicationContextAware{
	
	private static ApplicationContext context;

	public void setApplicationContext(ApplicationContext context) throws BeansException {
		SpringContextUtilSecure.context = context;
	}
	
	public static ApplicationContext getApplicationContext(){
		return context;
	}

}
