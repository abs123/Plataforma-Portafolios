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

@WebServlet("/movimientosServlet")
public class movimientosServlet extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(movimientosServlet.class);
	private static final long serialVersionUID = 1L;

	protected void configure (HttpServletRequest req, HttpServletResponse res){
		HttpSession session = req.getSession();

		Connection conn=null;
		try {
			
			String query = "select Id, 0 \"check\",cvePortafolio,Status,FechaOperacion,FechaLiquidacion,TipoMovimiento,TipoValor,Emisora,Serie,PrecioSucio,"
					+"Titulos,MontoSucio,Tasa,Contraparte,Usuario,TasaCupon,FechaVencimiento,PrecioLimpio,Monto,Comision,Impuesto "
					+"from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = "
					+session.getAttribute("AttrGroupId") +") and fechaoperacion = (select fechaSistema from PAPParametrosSistema ) "+
					"and status = 'CONTRAPARTE' and modulo in (1,3) ";
			
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			LOGGER.info("AttrGroupId = " + session.getAttribute("AttrGroupId"));
            GridConnector c = new GridConnector(conn, DBType.MSSQL);
			c.servlet(req, res);
	        
	        c.render_complex_sql(query, "Id", "check,cvePortafolio,Status,FechaOperacion,FechaLiquidacion,TipoMovimiento,TipoValor,Emisora,Serie,PrecioSucio,Titulos,MontoSucio,Tasa,Contraparte,Usuario,TasaCupon,FechaVencimiento,PrecioLimpio,Monto,Comision,Impuesto");
	  	}catch (Exception e){
			e.printStackTrace();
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
