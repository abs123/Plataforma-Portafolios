package com.pro.pap;

import java.sql.Connection;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dhtmlx.connector.DBType;
import com.dhtmlx.connector.GridConnector;
import com.dhtmlx.connector.ThreadSafeConnectorServlet;
import com.pro.pap.mercados.service.util.SpringContextUtil;

import javax.servlet.ServletContext;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/movDerivadosAIMServlet")
public class movDerivadosAIMServlet extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(movDerivadosAIMServlet.class);
	private static final long serialVersionUID = 1L;
	
	protected void configure(HttpServletRequest req, HttpServletResponse res) {

		Connection conn=null;
		try {
			
			HttpSession session = req.getSession();
			
			String query = "select Id,chk,CvePizarraFondo,TipoDeSociedad,TipoValor,Emisora,Serie,Operacion,CveSocioCamaraCompensacion,Titulos,MontoMovimiento,Moneda,ModalidadTipoCambioComision,TipoCambio,TipoLiquidacion,Pais,FechaLiquidacion,NumeroDeContrato,TipoMovimientosCtasMargen "
					+ "from PortafolioMovimientoDerivadosAIM "
					+ "where CvePizarraFondo = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +") "
					+ "and FechaOperacion = (select fechaSistema from PAPParametrosSistema ) and status = 'CONTRAPARTE'";
			
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			c.servlet(req, res);
	        
	        c.render_sql(query, "Id", "chk,CvePizarraFondo,TipoDeSociedad,TipoValor,Emisora,Serie,Operacion,CveSocioCamaraCompensacion,Titulos,MontoMovimiento,Moneda,ModalidadTipoCambioComision,TipoCambio,TipoLiquidacion,Pais,FechaLiquidacion,NumeroDeContrato,TipoMovimientosCtasMargen");
	        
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
