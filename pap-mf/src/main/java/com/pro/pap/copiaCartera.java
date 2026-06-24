package com.pro.pap;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;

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
@WebServlet("/copiaCartera")
public class copiaCartera extends HttpServlet {

	private static final Logger LOGGER = LoggerFactory.getLogger(copiaCartera.class);
	private static final long serialVersionUID = 1L;
	
    /**
     * @see HttpServlet#HttpServlet()
     */
    public copiaCartera() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		Connection conn=null;
		try {
			
			HttpSession session = request.getSession();
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
		    PreparedStatement psUpdate = conn.prepareStatement("delete from carteraSimulacion");
            psUpdate.execute();
            psUpdate.close();
            PreparedStatement ps = conn.prepareStatement("insert into carteraSimulacion select tipoinversion,tipovalor,emisora,serie,titulos,costo,interesacumulado,preciosucio,valorrazonable,resultadoporvaluacion,prima,fecha,portafolio from cartera24h where fecha = (select fechaSistema from papparametrossistema where sistema = 'PAP')");
            ps.execute();
            ps.close();
			
            response.sendRedirect("./carteraSimulacion.jsp");
		}catch(Exception e){
			LOGGER.error("", e);
		}
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
