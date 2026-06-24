package pro.pt.sec;


import java.io.IOException;
import java.sql.Connection;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.logger;
import com.pro.pap.mercados.service.util.SpringContextUtil;

import javax.servlet.DispatcherType;
import javax.servlet.Filter;
import javax.servlet.FilterChain;
import javax.servlet.FilterConfig;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.annotation.WebFilter;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

/**
 * Servlet Filter implementation class AuthenticationFilter
 **/
@WebFilter(dispatcherTypes = {
		DispatcherType.REQUEST, 
		DispatcherType.FORWARD, 
		DispatcherType.ERROR
}
, urlPatterns = { "/*" })

public class AuthenticationFilter implements Filter {

	private final static Logger LOGGER = LoggerFactory.getLogger(AuthenticationFilter.class);
	 
 

	/**
	 * Default constructor. 
	 */
	public AuthenticationFilter() {
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see Filter#destroy()
	 */
	public void destroy() {
		// TODO Auto-generated method stub
	}

	/**
	 * @see Filter#doFilter(ServletRequest, ServletResponse, FilterChain)
	 */



	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
		HttpServletRequest req = (HttpServletRequest) request;
		Connection conn = null;
		String uri = req.getRequestURI().toLowerCase();
		//con este metodo escribes en la consola del catalina
		//        this.context.log("Requested Resource::"+uri);

		HttpSession session = req.getSession(false);
		//LOGGER.info(uri);
		//&& !(uri.endsWith("login.jsp") || uri.endsWith("LoginServlet"))

		if (session!=null && uri.endsWith(".jsp")){
			try{

				DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
				conn = ds.getConnection();       		
				String username = (String)session.getAttribute("AttrUserName");
				if (username == null){username = "";}
				logger.log(conn,"Acceso","Se accedió al objeto " + uri + " | Usuario: " + username+ " | Session: "+session.getId()+" | IP:" + request.getRemoteAddr(),username,"OK");
			 
			}catch(Exception e){
				LOGGER.error("", e);
			}finally{
				try{
					if(conn!=null){
						conn.close();
					}
				}catch(Exception e){
					LOGGER.error("", e);
				}
			}
			
			 
		}

		/*
        if (uri.startsWith("/pap/js/")||uri.endsWith("/verificarpoliza.jsp") || uri.endsWith("/pap/verificarpolizaservlet")|| uri.endsWith("/cambioContrasena.jsp") ||  uri.endsWith("/ipassword.jsp") || uri.endsWith("/pap/ipservlet")|| uri.endsWith("/login.jsp")||uri.endsWith(".png")||uri.endsWith(".pdf") ||uri.endsWith(".gif") ||uri.endsWith(".jpg")||uri.endsWith(".ico")||uri.endsWith(".css")||uri.endsWith(".map")||uri.endsWith(".js")||uri.endsWith(".ttf")||uri.endsWith(".woff") || uri.endsWith("/pap/loginuser") || uri.endsWith("/pap/loginfail.jsp")||uri.endsWith("/pap/error.jsp")||uri.endsWith("/pap/sinpermiso.jsp")|| uri.endsWith("/pap/logoutservlet")){//pendiente - listar los elementos publicos de la webapp para especificar mas esta lista.
        	 LOGGER.info("-- --");
        	 chain.doFilter(request, response);

         }else {
	        if(session == null ){
	            this.context.log("Unauthorized access request, null session");
	            LOGGER.info("Non Authorized");
	            res.sendRedirect("./login.jsp");
	        }else{
	        	boolean isLogged = false;
	        	if ((Boolean)session.getAttribute("AttrLoggedIn") != null){
	        		isLogged = (Boolean)session.getAttribute("AttrLoggedIn");
	        	}
	        	PermissionStore permSt = null;
	        	if ((PermissionStore)session.getAttribute("AttrPermissions") != null){
	        		permSt = (PermissionStore)session.getAttribute("AttrPermissions");
	        	}else{
	        		permSt = new PermissionStore();
	        	}
	        	Permission perm = permSt.getPermission(uri);
	        	if (isLogged && perm != null ){
	                // pass the request along the filter chain
	            	LOGGER.info("Authorized" + isLogged);
	            	chain.doFilter(request, response);
	        	}else{
	                LOGGER.info("Non Authorized");
	                res.sendRedirect("./sinpermiso.jsp");
	        	}

	        }
         }*/
		chain.doFilter(request, response);

	}

	/**
	 * @see Filter#init(FilterConfig)
	 */
	public void init(FilterConfig fConfig) throws ServletException {
	
		LOGGER.info("AuthenticationFilter initialized");
	}

}
