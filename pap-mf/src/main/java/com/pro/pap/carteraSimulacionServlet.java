package com.pro.pap;

import java.sql.Connection;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dhtmlx.connector.DBType;
import com.dhtmlx.connector.GridConnector;
import com.dhtmlx.connector.ThreadSafeConnectorServlet;
import com.pro.pap.mercados.service.util.SpringContextUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;


/**
 * Servlet implementation class movimientosServlet
 */
@WebServlet("/carteraSimulacionServlet")
public class carteraSimulacionServlet extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(carteraSimulacionServlet.class);
	private static final long serialVersionUID = 1L;

	protected void configure (HttpServletRequest req, HttpServletResponse res){
		Connection conn=null;
		try {			
			HttpSession session = req.getSession();
			String portafolio = (String)session.getAttribute("Portafolio");
			String query = "select Id,Portafolio,Fecha,TipoValor,Emisora,Serie,TipoInversion,Titulos,ValorRazonable from cartera24h where fecha = (select fechasistema from papparametrossistema where sistema = 'PAP')";
			LOGGER.info(query);
			
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		

			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			
			c.servlet(req, res);	        
	        c.render_complex_sql(query, "Id", "Portafolio,Fecha,TipoValor,Emisora,Serie,TipoInversion,Titulos,ValorRazonable");
	        
		}catch (Exception e){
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
