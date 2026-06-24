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

public class IngEmbargo extends ThreadSafeConnectorServlet {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(IngEgresosOtros.class);
	private static final long serialVersionUID = 1L;
       
	protected void configure (HttpServletRequest req, HttpServletResponse res){
		Connection conn=null;
		try {
			
			HttpSession session = req.getSession();
			String portafolio = (String)session.getAttribute("Portafolio");
			String query = "select 1 id,'Cuentas Bancarias Embargadas' Descripcion," +
						" (select sum(monto) from ingresosmonto im where im.ingresoid = 101 and im.fecha = (select fechaSistema from PAPParametrosSistema where sistema = 'PAP'))m ,(select sum(monto) from ingresosmonto im where im.ingresoid = 102 and im.fecha = (select fechaSistema from PAPParametrosSistema where sistema = 'PAP')) m1,(select sum(monto) from ingresosmonto im where im.ingresoid = 103 and im.fecha = (select fechaSistema from PAPParametrosSistema where sistema = 'PAP'))m2";
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			LOGGER.info("conn");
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
