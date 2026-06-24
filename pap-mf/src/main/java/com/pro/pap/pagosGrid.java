package com.pro.pap;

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

@WebServlet("/pagosGrid")
public class pagosGrid extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(pagosGrid.class);
	private static final long serialVersionUID = 1L;

	public void configure (HttpServletRequest req, HttpServletResponse res){

		Connection conn=null;
		try {


			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			GridConnector c = new GridConnector(conn,DBType.MSSQL);

			c.servlet(req, res);
			c.dynamic_loading(100);
			String query = "select Id,cvePortafolio,fechaAplicacion,proveedor,tipoPago,descripcion,tipoDePago,montoPago,montoEfectivo,montoResultados,montoIVAResultados,montoIVARetenido,montoISRRetenido from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = 1) ";

			c.render_table("portafolioPagos", "id", "cvePortafolio,fechaAplicacion,proveedor,tipoPago,descripcion,tipoDePago,montoPago,montoEfectivo,montoResultados,montoIVAResultados,montoIVARetenido,montoISRRetenido");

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
