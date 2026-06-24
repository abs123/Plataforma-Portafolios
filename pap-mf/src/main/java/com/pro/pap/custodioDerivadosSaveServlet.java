package com.pro.pap;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Enumeration;
import java.util.Vector;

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

@WebServlet("/custodioDerivadosSaveServlet")
public class custodioDerivadosSaveServlet extends HttpServlet{

	private final static Logger LOGGER = LoggerFactory.getLogger(custodioDerivadosSaveServlet.class);
	private static final long serialVersionUID = 1L;
	
	 /**
     * @see HttpServlet#HttpServlet()
     */
    public custodioDerivadosSaveServlet() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Connection conn=null;
		
		try{
			
		HttpSession session = request.getSession();
		String user = (String)session.getAttribute("AttrUserName");
		
		LOGGER.info("Empiezo");
		Enumeration attributeNames = request.getParameterNames();
		int i = 0;
        
        DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	    conn = ds.getConnection();       		
	    Vector <String> filesToSend = new Vector();
	    
	    String sqlgetSelected = "select Id from PortafolioMovimientoDerivados where chk = 1";
	    PreparedStatement psgetSelected = conn.prepareStatement(sqlgetSelected);
	    ResultSet rsgetSelected = psgetSelected.executeQuery();
	    
	    while(rsgetSelected.next()){
	    	String sqlUpdate = "update PortafolioMovimientoDerivados set status = 'CUSTODIO', chk = 0 where Id = ?";
	    	PreparedStatement psUpdate = conn.prepareStatement(sqlUpdate);
	    	psUpdate.setInt(1, rsgetSelected.getInt("Id"));
	    	psUpdate.execute();
	    	psUpdate.close();
	    	logger.log(conn, "ConfOP", "Se confirma la orden con id =" + ""+rsgetSelected.getString("Id")+" Usuario: " + user+ " | Session: "+session.getId()+" | IP:" + request.getRemoteAddr(), (String)session.getAttribute("AttrUserName"), "OK");
	    	i++;
	    }
	    session.setAttribute("msgD", i + " movimientos fueron confirmados.");

		response.sendRedirect("./envioCustodioDerivados.jsp");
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

}
