package com.pro.pap.mf.config;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.authentication.AuthenticationProvider;
import org.springframework.security.config.annotation.authentication.builders.AuthenticationManagerBuilder;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.config.annotation.web.configuration.EnableWebSecurity;
import org.springframework.security.config.annotation.web.configuration.WebSecurityConfigurerAdapter;

@Configuration
@EnableWebSecurity
public class SecurityConfig extends WebSecurityConfigurerAdapter {

	@Autowired
	@Qualifier("authenticationProvider")
	AuthenticationProvider authenticationProvider;
 

	@Autowired
	public void configureGlobal(AuthenticationManagerBuilder auth) throws Exception {
		auth.authenticationProvider(authenticationProvider);
	}
	
	 
	@Override
	protected void configure(HttpSecurity http) throws Exception {
		http.csrf().disable();
		http.headers().frameOptions().sameOrigin();
		
		http.authorizeRequests()
		.antMatchers("/js/accordionmenu.js").authenticated()
		.antMatchers("/cambiaPortafolio").authenticated()
		.antMatchers("/css/**").permitAll()
		.antMatchers("/js/**").permitAll()
		.antMatchers("/resources/**").permitAll()
		.antMatchers("/olvidoPassword").permitAll()
		.antMatchers("/panelDeUsuarios/generarNuevoPassword/**").permitAll()
		.antMatchers("/logoutServlet").permitAll()
		.antMatchers("/images/**").permitAll()
		.antMatchers("/**")
			.authenticated().and().formLogin()
			.loginPage("/login").permitAll()
				.usernameParameter("username")
				.passwordParameter("password")
				.and().logout()
				.logoutSuccessUrl("/login?logout");
				
				 
	}
	 

	
}