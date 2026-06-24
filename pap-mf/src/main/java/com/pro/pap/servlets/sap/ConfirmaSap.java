package com.pro.pap.servlets.sap;

import java.sql.Connection;
import java.text.SimpleDateFormat;
import java.util.Calendar;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.dhtmlx.connector.DBType;
import com.dhtmlx.connector.GridConnector;
import com.dhtmlx.connector.ThreadSafeConnectorServlet;
import com.pro.pap.mercados.service.util.SpringContextUtil;
import com.pro.pap.services.mapeos.MapeoCuentasCovafService;

import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/ConfirmaSap")
public class ConfirmaSap extends ThreadSafeConnectorServlet{

	private final static Logger LOGGER = LoggerFactory.getLogger(MapeoCuentasCovafService.class);
	
	private static final long serialVersionUID = 8162653039531847691L;

	
	protected void configure(HttpServletRequest req, HttpServletResponse res) {
		Connection conn=null;
		try {
			
			String fechaStr = (String) req.getParameter("fecha");
			SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
			Calendar cal = Calendar.getInstance();
			cal.setTime(sdf.parse(fechaStr));
			cal.add(Calendar.DATE, 1);
			
			String query = "select referenciaregistro, blartd, BuksrC, Msgv1D, mensajec from RespuestaSap " +
					"where referenciaregistro = (select top 1 referenciaregistro from RespuestaSap where FechaRegistro >= '"+ fechaStr +"' and FechaRegistro < '" + sdf.format(cal.getTime()) + "' order by FechaRegistro desc) " +
					"order by fecharegistro";

            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			GridConnector c = new GridConnector(conn,DBType.MSSQL);
			
			c.servlet(req, res);
			
			c.render_complex_sql(query, "", "referenciaregistro,blartd,BuksrC,Msgv1D,mensajec");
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
