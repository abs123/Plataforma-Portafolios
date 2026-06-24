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

@WebServlet("/eventosServlet")
public class eventosServlet extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(eventosServlet.class);
	private static final long serialVersionUID = 1L;

	protected void configure (HttpServletRequest req, HttpServletResponse res){
		Connection conn=null;
		try {

			HttpSession session = req.getSession();
			String portafolio = (String)session.getAttribute("Portafolio");
			String query = "select Id, cveportafolio, fecha,isnull(fechaOperacion,fecha)operacion, tipovalor,emisora,serie, monto,titulos,tipoevento from portafolioeventos where fecha >= (select fechasistema from papparametrossistema where sistema = 'PAP') and cveportafolio = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +") UNION select Id, cveportafolio, fechaAplicacion,fechaaplicacion, 'PAGO',cvePortafolio,Proveedor, montoPago*-1 monto,0,'Pago' from PortafolioPagos where fechaAplicacion >= (select fechasistema from papparametrossistema where sistema = 'PAP') and cveportafolio = (select cveportafolio from portafolio where id = 1)";
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			LOGGER.info("conn");
                //Initialize connector
			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			c.servlet(req, res);
	        c.render_complex_sql(query, "Id", "cveportafolio, operacion,fecha, tipovalor,emisora,serie, monto,titulos,tipoevento");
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
