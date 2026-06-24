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

import com.dhtmlx.connector.DBType;
import com.dhtmlx.connector.GridConnector;
import com.dhtmlx.connector.ThreadSafeConnectorServlet;
import com.pro.pap.mercados.service.util.SpringContextUtil;

@WebServlet("/RespuestaSAPGrid")
public class RespuestaSAPGrid extends ThreadSafeConnectorServlet {

	public static enum FechaTiempo {
		HORA_INICIO, HORA_FIN
	}

	private final static Logger LOGGER = LoggerFactory.getLogger(RespuestaSAPGrid.class);
	private static final long serialVersionUID = 1L;

	public void configure (HttpServletRequest req, HttpServletResponse res){

		Connection conn=null;
		try {


			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			GridConnector c = new GridConnector(conn,DBType.MSSQL);

			c.servlet(req, res);

			String query = "SELECT Id,ReferenciaRegistro,BudatC,BuksrC,MensajeC,RetornoC,BelnrD,BlartD,GjahrD,Msgv1D,Msgv2D,Msgv3D,Msgv4D,XblnrD,FechaRegistro "
					+" FROM RespuestaSap "
					+" WHERE FechaRegistro between '" + getFechaTiempo(new Date(), FechaTiempo.HORA_INICIO)+"' and '" + getFechaTiempo(new Date(), FechaTiempo.HORA_FIN)+"' "
					+" ORDER BY FechaRegistro desc ";

			LOGGER.info(query);

			c.render_complex_sql(query, "Id", "ReferenciaRegistro,BudatC,BuksrC,MensajeC,RetornoC,BelnrD,BlartD,GjahrD,Msgv1D,Msgv2D,Msgv3D,Msgv4D,XblnrD,FechaRegistro");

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
