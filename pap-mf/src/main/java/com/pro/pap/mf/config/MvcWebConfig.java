package com.pro.pap.mf.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Import;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.multipart.commons.CommonsMultipartResolver;
import org.springframework.web.servlet.ViewResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;
import org.springframework.web.servlet.view.InternalResourceViewResolver;
import org.springframework.web.servlet.view.JstlView;

@Configuration
@EnableWebMvc
@Import({PersistencePapConfig.class,PersistencePaiConfig.class,SecurityConfig.class})
@EnableScheduling
@ComponentScan(basePackages = {	"com.pro.pap.mf.config", "com.pro.pap.ctrls", 
								"com.pro.pap.services", "com.pro.pap.mercados","com.pro.pap.dao.covaf","com.pro.base",
								"com.pro.pap.mercados.util",
								"pro.pt.web","com.pro.pap.security","com.pro.mejorEjecucion","com.pro.pad","com.pro.pad.schedules","com.pro.pad.utils", "mx.org.infonavit","com.sap.document","com.pro.email","com.pro.reporte","com.pro.paneldeusuarios" })
public class MvcWebConfig extends WebMvcConfigurerAdapter{
	
	@Bean
	public ViewResolver viewResolver() {
		InternalResourceViewResolver viewResolver = new InternalResourceViewResolver();
		viewResolver.setViewClass(JstlView.class);
		viewResolver.setPrefix("/WEB-INF/jsp/");
		viewResolver.setSuffix(".jsp");
		viewResolver.setOrder(1);
		return viewResolver;
	}
	
	@Bean
	public CommonsMultipartResolver multipartResolver(){
		CommonsMultipartResolver multipartResolver = new CommonsMultipartResolver();
		multipartResolver.setMaxUploadSize(200000000);
		return multipartResolver;
	}
	
	@Bean
	public ThreadPoolTaskExecutor taskExecutor() {
		ThreadPoolTaskExecutor pool = new ThreadPoolTaskExecutor();
		pool.setCorePoolSize(5);
		pool.setMaxPoolSize(10);
		pool.setWaitForTasksToCompleteOnShutdown(true);
		return pool;
	}
	
	@Override
	public void addResourceHandlers(ResourceHandlerRegistry registry) {
		registry.addResourceHandler("/js/**").addResourceLocations("/js/");
		registry.addResourceHandler("/pdf/**").addResourceLocations("/pdf/");
		registry.addResourceHandler("/js-ctrls/**").addResourceLocations("/js-ctrls/");
		registry.addResourceHandler("/js-directivas/**").addResourceLocations("/js-directivas/");
		registry.addResourceHandler("/images/**").addResourceLocations("/images/");
		registry.addResourceHandler("/cartas/**").addResourceLocations("/cartas/");
		registry.addResourceHandler("/conta/**").addResourceLocations("/conta/");
		registry.addResourceHandler("/css/**").addResourceLocations("/css/");
		registry.addResourceHandler("/estilos/**").addResourceLocations("/estilos/");
		registry.addResourceHandler("/codebase/**").addResourceLocations("/codebase/");
		registry.addResourceHandler("/links/**").addResourceLocations("/links/");
		registry.addResourceHandler("/templates/**").addResourceLocations("/templates/");
		registry.addResourceHandler("/fonts/**").addResourceLocations("/fonts/");
		registry.addResourceHandler("/resources/**").addResourceLocations("/resources/");
	}

	
}
