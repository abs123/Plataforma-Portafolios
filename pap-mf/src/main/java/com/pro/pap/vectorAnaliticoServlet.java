package com.pro.pap;

import java.sql.Connection;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dhtmlx.connector.DBType;
import com.dhtmlx.connector.GridConnector;
import com.dhtmlx.connector.ThreadSafeConnectorServlet;
import com.pro.pap.mercados.service.util.SpringContextUtil;

@WebServlet("/vectorAnaliticoServlet")
public class vectorAnaliticoServlet extends ThreadSafeConnectorServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(vectorAnaliticoServlet.class);
	private static final long serialVersionUID = 1L;
	
	protected void configure (HttpServletRequest req, HttpServletResponse res){
		Connection conn=null;
		try {
			
			HttpSession session = req.getSession();
			String portafolio = (String)session.getAttribute("Portafolio");
			String query = "select c.Fecha,c.TipoValor,c.Emisora,c.Serie,c.titulos, c.valorrazonable,v.PrecioSucio,v.PrecioLimpio,InteresesAcumulados,NumeroCupon,Sobretasa,NombreCompleto,Sector,MontoEmitido,MontoCirculacion,FechaEmision,PlazoEmision,FechaVto,ValorNominal,MonedaEmision,Subyacente,RendColocacion,STColocacion,FrecCupon,TasaCupon,DiasTransacCupon,ReglaCupon,CuponesEmision,CuponesPorCobrar,Moodys,SP,Bursatilidad,CambioDiario,CambioSemanal,Suspension,Duracion,DuracionMonet,Convexidad,VNA,Fitch,DuracionMaculay,TasaRendimiento,HR  from vectores24h  v, cartera24h c where v.fecha = (select max(fecha) from cartera24h) and c.fecha=v.fecha and c.tipovalor = v.tipovalor and c.emisora=v.emisora and c.serie=v.serie and portafolio = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +")";
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		

		    LOGGER.info("conn");
		    
			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			c.servlet(req, res);
			
	        c.render_complex_sql(query, "", "Fecha,TipoValor,Emisora,Serie,titulos,valorrazonable,PrecioSucio,PrecioLimpio,InteresesAcumulados,NumeroCupon,Sobretasa,NombreCompleto,Sector,MontoEmitido,MontoCirculacion,FechaEmision,PlazoEmision,FechaVto,ValorNominal,MonedaEmision,Subyacente,RendColocacion,STColocacion,FrecCupon,TasaCupon,DiasTransacCupon,ReglaCupon,CuponesEmision,CuponesPorCobrar,Moodys,SP,Bursatilidad,CambioDiario,CambioSemanal,Suspension,Duracion,DuracionMonet,Convexidad,VNA,Fitch,DuracionMaculay,TasaRendimiento,HR");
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
