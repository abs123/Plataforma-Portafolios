package com.pro.pap;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.mercados.service.util.SpringContextUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class switchCustodio
 */
@WebServlet("/cambiaPortafolio")
public class cambiaPortafolio extends HttpServlet {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(cambiaPortafolio.class);
	private static final long serialVersionUID = 1L;

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Connection conn=null;

        String referer = request.getHeader("referer");
		HttpSession session = request.getSession();
		int idPort = 0;
        
		try {
			idPort = Integer.parseInt( request.getParameter("selectFunc"));
			LOGGER.info("", idPort);
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
		    PreparedStatement psUpdate = conn.prepareStatement("select * from portafolioUsuarioPermission where userid = ? and portafolioid = ?");
		    psUpdate.setInt(1, (Integer)session.getAttribute("AttrUserId") );
		    psUpdate.setInt(2, idPort );
		    ResultSet rs = psUpdate.executeQuery(); 
            
            if (rs.next()){

    			session.setAttribute("AttrGroupId", idPort);            	
            }   
            rs.close();
            psUpdate.close();

            
		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			try{

				idPort = (Integer)session.getAttribute("AttrGroupId");
    			session.setAttribute("AttrGroupId", idPort);   
    			
	            if(referer.contains("operaciones_dia.jsp")){
	            	referer = referer.replace("operaciones_dia.jsp", "operaciones_dia");
	            }
	            response.sendRedirect(referer);
	            
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}
			
		}
		
	}

}
