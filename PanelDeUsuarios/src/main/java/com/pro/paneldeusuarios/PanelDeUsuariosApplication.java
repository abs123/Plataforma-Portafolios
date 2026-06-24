package com.pro.paneldeusuarios;


import org.springframework.context.annotation.Configuration;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurerAdapter;


@Configuration
@EnableWebMvc
public class PanelDeUsuariosApplication  extends WebMvcConfigurerAdapter {
	
	
	@Override
	public void addInterceptors(InterceptorRegistry registry) {
	    registry.addInterceptor(new ActivityUserWatcher());
	}
	
//	@Bean
//	public FilterRegistrationBean myFilterBean() {
//	  final FilterRegistrationBean filterRegBean = new FilterRegistrationBean();
//	  filterRegBean.setFilter(new AuthenticationFilter());
//	  filterRegBean.addUrlPatterns("/*");
//	  filterRegBean.setEnabled(Boolean.TRUE);
//	  filterRegBean.setName("Meu Filter");
//	  filterRegBean.setAsyncSupported(Boolean.TRUE);
//	  return filterRegBean;
//	}
	
}