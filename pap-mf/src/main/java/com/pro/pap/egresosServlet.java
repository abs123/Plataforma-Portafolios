package com.pro.pap;

import java.sql.Connection;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dhtmlx.connector.DBType;
import com.dhtmlx.connector.ThreadSafeConnectorServlet;
import com.dhtmlx.connector.TreeGridConnector;
import com.pro.pap.mercados.service.util.SpringContextUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/egresosServlet")
public class egresosServlet extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(egresosServlet.class);
	private static final long serialVersionUID = 1L;

	protected void configure (HttpServletRequest req, HttpServletResponse res){
		Connection conn=null;
		try {

			HttpSession session = req.getSession();
			String portafolio = (String)session.getAttribute("Portafolio");
			String query = "select id,nivel1,nivel2,nivel3,Nivel4,Descripcion,"+
					" case "+
					" when nivel2=0 then convert(varchar(10),nivel1 )"+
					" when nivel3=0 then convert(varchar(10),nivel1 ) + '-' + convert(varchar(10),nivel2  )"+
					" when nivel4=0 then convert(varchar(10),nivel1 ) + '-' + convert(varchar(10),nivel2  )+ '-' + convert(varchar(10),nivel3  )"+
					" else convert(varchar(10),nivel1 ) + '-' + convert(varchar(10),nivel2  ) + '-' + convert(varchar(10),nivel3  ) + '-' + convert(varchar(10),nivel4  )"+
					" end as miId,"+
					" case"+
					" when nivel2=0 then '0'"+
					" when nivel3=0 then convert(varchar(10),nivel1 )"+
					" when nivel4=0 then convert(varchar(10),nivel1 ) + '-' + convert(varchar(10),nivel2  )"+
					" else convert(varchar(10),nivel1 ) + '-' + convert(varchar(10),nivel2  )+ '-' + convert(varchar(10),nivel3  )"+
					" end as parentid," +
					" case " +
					" when nivel2=0 then null " +
					" when nivel3=0 then (select id from egresoscatalogo ic2 where ic2.nivel1=ic1.nivel1 and ic2.nivel2=0 and ic2.nivel3=0 and ic2.nivel4=0) " +
					" when nivel4=0 then (select id from egresoscatalogo ic2 where ic2.nivel1=ic1.nivel1 and ic2.nivel2=ic1.nivel2 and ic2.nivel3=0 and ic2.nivel4=0) " +
					" else (select id from egresoscatalogo ic2 where ic2.nivel1=ic1.nivel1 and ic2.nivel2=ic1.nivel2 and ic2.nivel3=ic1.nivel3 and ic2.nivel4=0) " +
					" end as numparentid"+
					" from egresosCatalogo ic1";
			LOGGER.info(query);

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();       		
			LOGGER.info("conn");

			TreeGridConnector c = new TreeGridConnector(conn,DBType.MSSQL);
			c.servlet(req, res);		
			c.render_complex_sql(query, "id", "nivel1,nivel2,nivel3,nivel4,descripcion","","numparentid");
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
