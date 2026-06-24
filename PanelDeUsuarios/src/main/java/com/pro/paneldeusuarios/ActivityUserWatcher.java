package com.pro.paneldeusuarios;




import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;



@SuppressWarnings("deprecation")
public class ActivityUserWatcher extends HandlerInterceptorAdapter {

	Logger LOGGER = LoggerFactory.getLogger(ActivityUserWatcher.class);
	
	
	//before the actual handler will be executed
	public boolean preHandle(HttpServletRequest request,
		HttpServletResponse response, Object handler)
	    throws Exception {
	    
		Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

		final String uri = request.getScheme() + "://" +   // "http" + "://
	             request.getServerName() +       // "myhost"
	             ":" +                           // ":"
	             request.getServerPort() +       // "8080"
	             request.getRequestURI(); //+       // "/people"
	            /* "?" +                           // "?"
	             request.getQueryString();       // "lastname=Fox&age=30"
*/		
		
		if( authentication != null && !(authentication instanceof AnonymousAuthenticationToken) ){
			
			UserDetails userDetails =  (UserDetails) authentication.getPrincipal();
			final String usuario  = userDetails.getUsername();
			
			
			
//			Thread hilo = new Thread(new Runnable(){
//
//				@Override
//				public void run() {
					
///*					SecurityUsersVO securityUser = securityUserService.buscarByUsuarioSistema(usuario);
//					BitacoraUsuarioUrlVO bitacoraUsuarioUrlVO = new  BitacoraUsuarioUrlVO();
//					bitacoraUsuarioUrlVO.setIdUsuario(securityUser.getId());
//					bitacoraUsuarioUrlVO.setUrl(uri);
//					
//					bitacoraUsuarioUrlService.guardar(bitacoraUsuarioUrlVO);*/
//				}});
//			
//			hilo.run();
			
			LOGGER.debug(" Usuario : "+usuario+"  -> "+uri);
			
		}
		
		
		LOGGER.debug( uri);
		
        
	    boolean continuar = true;
	    
		
		
		return continuar;
	}

	//after the handler is executed
	public void postHandle(
		HttpServletRequest request, HttpServletResponse response,
		Object handler, ModelAndView modelAndView)
		throws Exception {

		
	}
	


}
