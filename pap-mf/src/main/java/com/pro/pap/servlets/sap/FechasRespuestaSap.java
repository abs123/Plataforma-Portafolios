package com.pro.pap.servlets.sap;

import java.io.IOException;
import java.io.PrintWriter;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.Date;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.mercados.service.util.SpringContextUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
@WebServlet("/fechasRespuestaSap")
public class FechasRespuestaSap extends HttpServlet{
	
	private final static Logger LOGGER = LoggerFactory.getLogger(FechasRespuestaSap.class);
	private static final long serialVersionUID = 2055002251477548515L;
	
	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Connection conn = null;
		try {
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "select distinct convert(date,fecharegistro) fecha from respuestasap order by fecha desc ";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			SimpleDateFormat sdf1 = new SimpleDateFormat("yyyyMMdd");
			SimpleDateFormat sdf2 = new SimpleDateFormat("dd-MM-yyyy");
			
			String jsonres = "{ ";
			
			boolean isFirst = true; 
			while(rs.next()){
				Date f = rs.getDate("fecha");
				if(!isFirst){
					jsonres += ", ";			
				}
				jsonres += "\"" + sdf1.format(f) + "\"";
				jsonres += ": \"" + sdf2.format(f) + "\"";
				
				isFirst = false;
			}
			
			jsonres += " }";
			
			rs.close();
			ps.close();
			
			response.setContentType("application/json");      
			PrintWriter out = response.getWriter();  
			out.print(jsonres);			
			out.flush();
			
		}catch(Exception e){
			
			LOGGER.info("Error al obtener los registros de las fecha de respuesta SAP.");
			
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
