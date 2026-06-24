package com.pro.pap.mf.config;

import javax.servlet.ServletConfig;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;

import org.springframework.web.context.support.SpringBeanAutowiringSupport;

public abstract class AbstractHttpServlet extends HttpServlet {

	/**
	 * 
	 */
	private static final long serialVersionUID = -6908900550780927364L;

	public void init(ServletConfig config) {
		try {
			super.init(config);
			SpringBeanAutowiringSupport.processInjectionBasedOnServletContext(this,  config.getServletContext());
		} catch (ServletException e) {
			e.printStackTrace();
		}
	}
	
}
