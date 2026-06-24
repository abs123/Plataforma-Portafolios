package com.pro.pap;

import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dhtmlx.connector.ConnectorServlet;
import com.dhtmlx.connector.DBType;
import com.dhtmlx.connector.GridConnector;
import com.dhtmlx.connector.ThreadSafeConnectorServlet;
import com.pro.pap.mercados.service.util.SpringContextUtil;

@WebServlet("/TipoDeCambioGrid")
public class TipoDeCambioGrid extends ThreadSafeConnectorServlet {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(TipoDeCambioGrid.class);
	private static final long serialVersionUID = 1L;
	
	public void configure (HttpServletRequest req, HttpServletResponse res){
		
		Connection conn=null;
		Date fechaHoy = null;
		
		SimpleDateFormat testSisDate = new SimpleDateFormat("dd-MM-yyyy");
		try {			
			fechaHoy = new Date();			
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();
		
		GridConnector c = new GridConnector(conn,DBType.MSSQL);
              
		c.servlet(req, res);
		
		String query = "SELECT id, TipoCambio, Ticker, UltimoPrecio, VolatilidadAnualizada, Momentum,ScSv, "
				+ "MACD, CASE Diff WHEN '-1' THEN './images/icon_flechaRoja.png' WHEN '1' THEN './images/icon_flechaVerde.png'  END  as Diff ,"
				+ "BandaBollingerA,BandaBollingerB,DMI, IIF(Dmiff <'0', './images/icon_flechaRoja.png','./images/icon_flechaVerde.png') AS Dmiff ,"
				+ "FechaOperacion FROM TipoDeCambio where FechaOperacion between '"+getFechaTiempo(fechaHoy, FechaTiempo.HORA_INICIO)+"' and '"+getFechaTiempo(fechaHoy, FechaTiempo.HORA_FIN)+"'";
		
		LOGGER.info("GridTipoDeCambio: "+query);

		c.render_complex_sql(query, "Id", "TipoCambio,Ticker,UltimoPrecio,VolatilidadAnualizada,Momentum,ScSv,MACD,Diff,BandaBollingerA,BandaBollingerB,DMI,Dmiff");
			conn.close();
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

    public static enum FechaTiempo {
	    HORA_INICIO, HORA_FIN
	}
    
    public static String getFechaTiempo(Date date, FechaTiempo tiempo){
		String fecha = "";
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		if(tiempo == FechaTiempo.HORA_INICIO){
			fecha = sdf.format(date)+" 00:00:00.000";
		}else if(tiempo == FechaTiempo.HORA_FIN){
			fecha = sdf.format(date)+" 23:59:59.999";
		}
		return fecha;
	}
}
