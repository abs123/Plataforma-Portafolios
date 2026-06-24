package pro.pt.sec;

import java.sql.Connection;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dhtmlx.connector.ConnectorServlet;
import com.dhtmlx.connector.DBType;
import com.dhtmlx.connector.GridConnector;
import com.dhtmlx.connector.ThreadSafeConnectorServlet;
import com.pro.pap.mercados.service.util.SpringContextUtil;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/recursosGrid")
public class recursosGrid extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(recursosGrid.class);
	private static final long serialVersionUID = 1L;

	public void configure (HttpServletRequest req, HttpServletResponse res){
		
		Connection conn=null;
		try {
			
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();

			GridConnector c = new GridConnector(conn,DBType.MSSQL);
	
			c.servlet(req, res);
	        c.dynamic_loading(100);
	        c.render_table("securitypermission", "id", "nombre,url");
				
		} catch (Throwable e) {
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
