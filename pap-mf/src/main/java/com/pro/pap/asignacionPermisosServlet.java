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


@WebServlet("/asignacionPermisosServlet")
public class asignacionPermisosServlet extends ThreadSafeConnectorServlet {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(asignacionPermisosServlet.class);
	private static final long serialVersionUID = 1L;	
	
	protected void configure (HttpServletRequest req, HttpServletResponse res){
		Connection conn=null;
		try {
			
			HttpSession session = req.getSession();
			String portafolio = (String)session.getAttribute("Portafolio");
			Integer su = (Integer)session.getAttribute("selectedFunction");
			if(su==null){
				su = 0;
			}
			int selectedFunction = su.intValue();
			
			String query = "select id,"+selectedFunction+" as idFuncion ,nombre,Url, isnull((select 1 from SecurityFunctionPermission f where p.id = f.IdPage and f.IdFuncion = "+selectedFunction+" ),0) as asigna from SecurityPermission p ";
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			LOGGER.info("conn");
			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			
			c.servlet(req, res);
			c.render_complex_sql(query, "id", "id,idFuncion,nombre,Url,asigna");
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
