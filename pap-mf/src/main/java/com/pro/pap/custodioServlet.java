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

@WebServlet("/custodioServlet")
public class custodioServlet extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(custodioServlet.class);
	private static final long serialVersionUID = 1L;

	protected void configure (HttpServletRequest req, HttpServletResponse res){
		Connection conn=null;
		try {
			
			HttpSession session = req.getSession();
			String portafolio = (String)session.getAttribute("Portafolio");
			String query = "select Id, 0 \"check\",cvePortafolio, Status, TipoMovimiento, TipoValor, Emisora, Serie, TasaCupon, FechaVencimiento, FechaOperacion, FechaLiquidacion,Contraparte, Titulos, PrecioLimpio, Monto, Tasa, PrecioSucio, Comision, Impuesto, MontoSucio, Usuario from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = "
			+session.getAttribute("AttrGroupId") +") and fechaoperacion = (select fechaSistema from PAPParametrosSistema ) and status = 'CONFIRMADA' AND tipoMovimiento in ('CR','CD','VR','VD') ";
			LOGGER.info(query);
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			LOGGER.info(conn.toString());
			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			c.servlet(req, res);
	        //c.render_table("CatalogoEmisora", "Id", "TipoDeValor,Emisor,Serie,NombreCorto,PrecioMercado,DiasDePuesta,TipoInversion, Liquidacion,HorizonteDeInversion,Prospecto,Spread,OffSetLiquidacion");
	        c.render_complex_sql(query, "Id", "check,cvePortafolio, Status, TipoMovimiento, TipoValor, Emisora, Serie, TasaCupon, FechaVencimiento, FechaOperacion, FechaLiquidacion,Contraparte, Titulos, PrecioLimpio, Monto, Tasa, PrecioSucio, Comision, Impuesto, MontoSucio, Usuario");
		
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
