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
import pro.sap.genera.GenerarCataloReglas;

@WebServlet("/IngComisiones")
public class IngComisiones extends ThreadSafeConnectorServlet {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(GenerarCataloReglas.class);
	private static final long serialVersionUID = 1L;

	protected void configure (HttpServletRequest req, HttpServletResponse res){
		Connection conn=null;
		try {
			
			HttpSession session = req.getSession();
			String portafolio = (String)session.getAttribute("Portafolio");
			String query = "select 'Ingresos' descripcion, "
					+" (select sum(monto) from IngresosMonto im where im.ingresoid = 9 AND fecha='20150225') dia,"
					+" (select sum(monto) from IngresosMonto im where im.ingresoid = 9 and fecha between '20150201' and '20150228') mes, "
					+" (select sum(monto) from IngresosMonto im where im.ingresoid = 9 and fecha between '20150101' and '20151231') annio"
					+" UNION"
					+" select 'Egresos' descripcion, "
					+" (select sum(monto) from EgresosMonto im where im.ingresoid = 152 AND fecha='20150225') dia,"
					+" (select sum(monto) from EgresosMonto im where im.ingresoid = 152 and fecha between '20150201' and '20150228') mes, "
					+" (select sum(monto) from EgresosMonto im where im.ingresoid = 152 and fecha between '20150101' and '20151231') annio";
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			LOGGER.info("conn");
			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			c.servlet(req, res);
	        c.render_complex_sql(query,"" , "descripcion,dia,mes,annio");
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
