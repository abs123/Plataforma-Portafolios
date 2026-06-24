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

@WebServlet("/liquidacionServlet")
public class liquidacionServlet extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(liquidacionServlet.class);
	private static final long serialVersionUID = 1L;
   
	protected void configure (HttpServletRequest req, HttpServletResponse res){
		Connection conn=null;
		try {
			String query = "select Id, 0 'check',cvePortafolio, Status, TipoMovimiento, TipoValor, Emisora, Serie, "
					+ "TasaCupon, FechaVencimiento, FechaOperacion, FechaLiquidacion,Contraparte, Titulos, "
					+ "PrecioLimpio, Monto, Tasa, PrecioSucio, Comision, Impuesto, MontoSucio, Usuario "
					+ "from PortafolioMovimiento "
					+ "where status in ('CUSTODIO','LIQUIDADA') and fechaOperacion=(select fechasistema from PAPParametrosSistema) "
					+ "union "
					+ "select Id, 0 'check', CvePizarraFondo, Status, (tipotransaccion + tipoPosicion) TipoMovimiento, TipoValor, Emisora, Serie, "
					+ "null TasaCupon, null FechaVencimiento, FechaOperacion, FechaLiqCierre, null Contraparte, null Titulos, "
					+ "null PrecioLimpio, Nominal Monto, TasaPactada Tasa, PrecioPactado PrecioSucio, Comision, ImpuestoComision Impuesto, null MontoSucio, Usuario  "
					+ "from PortafolioMovimientoDerivados "
					+ "where status in ('CUSTODIO','LIQUIDADA') and fechaOperacion=(select fechasistema from PAPParametrosSistema) "
					+ "union "
					+ "select Id, 0 'check', CvePizarraFondo, Status, operacion TipoMovimiento, TipoValor, Emisora, Serie, "
					+ "null TasaCupon, null FechaVencimiento, FechaOperacion, FechaLiquidacion, Contraparte, Titulos, "
					+ "null PrecioLimpio, MontoMovimiento Monto, Tasa, null PrecioSucio, null Comision, null Impuesto, null MontoSucio, null Usuario "
					+ "from PortafolioMovimientoDerivadosAIM "
					+ "where status in ('CUSTODIO','LIQUIDADA') and fechaOperacion=(select fechasistema from PAPParametrosSistema) ";

			
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			LOGGER.info("conn");

			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			c.servlet(req, res);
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
