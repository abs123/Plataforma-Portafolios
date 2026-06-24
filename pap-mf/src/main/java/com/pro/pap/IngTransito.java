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

@WebServlet("/IngTransito")
public class IngTransito extends ThreadSafeConnectorServlet {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(IngTransito.class);
	private static final long serialVersionUID = 1L;
       
	protected void configure (HttpServletRequest req, HttpServletResponse res){
		Connection conn=null;
		try {
			
			HttpSession session = req.getSession();
			String portafolio = (String)session.getAttribute("Portafolio");
			String query = "select ic.id,Descripcion,"+
					" (select sum(monto) from ingresosmonto im where im.ingresoid = ic.id and im.fecha = (select fechaSistema from PAPParametrosSistema where sistema = 'PAP')) mm, "+
					" (select sum(cantidad) from ingresosmonto im where im.ingresoid = ic.id and im.fecha = (select fechaSistema from PAPParametrosSistema where sistema = 'PAP')) om"+
					" from ingresosCatalogo ic where id in (96,97)";
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			LOGGER.info("conn");
                //Initialize connector
			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			c.servlet(req, res);
	        c.render_complex_sql(query,"id" , "Descripcion,mm,om");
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
