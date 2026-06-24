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

@WebServlet("/custodioDerivadosAIMServlet")
public class custodioDerivadosAIMServlet extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(custodioDerivadosAIMServlet.class);
	private static final long serialVersionUID = 1L;
	

	protected void configure(HttpServletRequest req, HttpServletResponse res) {
				

		Connection conn=null;
		try {
			HttpSession session = req.getSession();
			
			String query = "select Id,chk,CvePizarraFondo,TipoDeSociedad,TipoValor,Emisora,Serie,Operacion,CveSocioCamaraCompensacion,Titulos,MontoMovimiento,Moneda,ModalidadTipoCambioComision,TipoCambio,TipoLiquidacion,Pais,FechaLiquidacion,NumeroDeContrato,TipoMovimientosCtasMargen "
					+ "from PortafolioMovimientoDerivadosAIM "
					+ "where CvePizarraFondo = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +") "
					+ "and FechaOperacion = (select fechaSistema from PAPParametrosSistema ) and status = 'CONFIRMADA'";
			
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			c.servlet(req, res);
	        
	        c.set_options("CvePizarraFondo", ComboProvider.getcCvePortafolio());
	        c.set_options("TipoDeSociedad", ComboProvider.getcTipoSociedadAIM());
	        c.set_options("Status", ComboProvider.getSatus());
	        c.set_options("Operacion", ComboProvider.getcOperacion());
	        c.set_options("ModalidadTipoCambioComision", ComboProvider.getcTipoCambio());
	        c.set_options("TipoLiquidacion", ComboProvider.getcTipoLiquidacion());
	        c.set_options("TipoValor", ComboProvider.getCCuentasMargen());
	        c.set_options("TipoMovimientosCtasMargen", ComboProvider.getCCuentasMargen());			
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
