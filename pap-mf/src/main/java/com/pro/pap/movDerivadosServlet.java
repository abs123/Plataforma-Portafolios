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

@WebServlet("/movDerivadosServlet")
public class movDerivadosServlet extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(movDerivadosServlet.class);
	private static final long serialVersionUID = 1L;

	protected void configure(HttpServletRequest req, HttpServletResponse res) {

		Connection conn=null;
		try {
			
			HttpSession session = req.getSession();
					
			String query = "select Id,chk,CvePizarraFondo,TipoDeSociedad,Emisora,Serie,TipoValor,TipoPosicion,TipoTransaccion,TipoInversion,Contratos,Nocional,MonedaNocional,Nominal,MonedaNominal,ModalidadTipoCambioNominal,TipoCambioNominal,PrecioPactado,TasaPactada,GananciaOperdidaCierre,FechaLiqCierre,Comision,ImpuestoComision,MonedaComision,ModalidadTipoCambioComision,TipoCambioComision,FechaLiquidacionComision,Intermediario,PaisDondeSeAdquirioInstrumento,ObjetivoAlRealizarDerivado,TendenciaDelMercado,TipoEntrega,convert(varchar(25), Hora, 108) Hora,NumeroDeContrato,Subyacente,MonedaResultadoPorCierre,ModalidadTipoCambioResultadoPorCierre,TipoCambioResultadoPorCierre"
					+ " from PortafolioMovimientoDerivados"
					+ " where CvePizarraFondo = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +") "
					+ "and FechaOperacion = (select fechaSistema from PAPParametrosSistema ) and status = 'CONTRAPARTE'";
						
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			
			c.servlet(req, res);	        	
	        
	        c.set_options("CvePizarraFondo", ComboProvider.getcCvePortafolio());
	        c.set_options("TipoDeSociedad", ComboProvider.getcTipoSociedad());
	        c.set_options("TipoTransaccion", ComboProvider.getcTipoTransaccion());
	        c.set_options("ObjetivoAlRealizarDerivado", ComboProvider.getcObetivo());
	        c.set_options("TendenciaDelMercado", ComboProvider.getcTendencia());
	        c.set_options("TipoEntrega", ComboProvider.getcTipoEntrega());
	        c.set_options("Subyacente", ComboProvider.getcSubyacente());
	        c.set_options("ModalidadTipoCambioResultadoPorCierre", ComboProvider.getcTipoCambio());
	        c.set_options("ModalidadTipoCambioComision", ComboProvider.getcTipoCambio());
	        c.set_options("ModalidadTipoCambioNominal", ComboProvider.getcTipoCambio());
	        c.set_options("TipoPosicion", ComboProvider.getcPosicion());
	        c.render_sql(query, "Id", "chk,CvePizarraFondo,TipoDeSociedad,Emisora,Serie,TipoValor,TipoPosicion,TipoTransaccion,TipoInversion,Contratos,Nocional,MonedaNocional,Nominal,MonedaNominal,ModalidadTipoCambioNominal,TipoCambioNominal,PrecioPactado,TasaPactada,GananciaOperdidaCierre,FechaLiqCierre,Comision,ImpuestoComision,MonedaComision,ModalidadTipoCambioComision,TipoCambioComision,FechaLiquidacionComision,Intermediario,PaisDondeSeAdquirioInstrumento,ObjetivoAlRealizarDerivado,TendenciaDelMercado,TipoEntrega,Hora,NumeroDeContrato,Subyacente,MonedaResultadoPorCierre,ModalidadTipoCambioResultadoPorCierre,TipoCambioResultadoPorCierre");
	        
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
