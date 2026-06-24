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
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/asignacionPortafolioServlet")
public class asignacionPortafolioServlet extends ThreadSafeConnectorServlet {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(asignacionPortafolioServlet.class);
	private static final long serialVersionUID = 1L;

	protected void configure (HttpServletRequest req, HttpServletResponse res){
		Connection conn=null;
		try {
			
			HttpSession session = req.getSession();
			String portafolio = (String)session.getAttribute("Portafolio");
			Integer su = (Integer)session.getAttribute("selectedUser");
			if(su==null){
				su = 0;
			}
			int selectedUser = su.intValue();
			
			String query = "select row_number()OVER(ORDER BY u.username) [id] ,u.id userid,p.id portafolioid,u.username, p.cveportafolio, isnull((select top 1 [view] from PortafolioUsuarioPermission pu where pu.userid=u.id and pu.portafolioid=p.id ),0)consulta,isnull((select top 1 [edit] from PortafolioUsuarioPermission pu where pu.userid=u.id and pu.portafolioid=p.id),0)opera  from SecurityUser u, Portafolio p where u.id = "+selectedUser+" order by u.username";
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			LOGGER.info("conn");
              
			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			
			c.servlet(req, res);
	        
			c.render_complex_sql(query, "id", "userid,portafolioid,username,cveportafolio, consulta, opera");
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
