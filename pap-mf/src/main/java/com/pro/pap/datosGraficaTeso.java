package com.pro.pap;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.NumberFormat;
import java.util.Locale;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.mercados.service.util.SpringContextUtil;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class switchCustodio
 */
@WebServlet("/datosGraficaTeso")
public class datosGraficaTeso extends HttpServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(datosGraficaTeso.class);
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public datosGraficaTeso() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		
		LOGGER.info("entrando a datos grafica.java---------------------");
		Connection conn=null;
		try {
			HttpSession session = request.getSession();
			if (session.getAttribute("fechaIni")==null){session.setAttribute("fechaIni", "20150224");} 
			if (session.getAttribute("fechaFin")==null){session.setAttribute("fechaFin", "20150225");}

            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
			NumberFormat currencyFormatter = NumberFormat.getNumberInstance(new Locale("US"));
			currencyFormatter.setMaximumFractionDigits(2);
			currencyFormatter.setMinimumFractionDigits(2);
			currencyFormatter.setGroupingUsed(false);
			String fechaIni = (String)session.getAttribute("fechaIni");
			String fechaFin = (String)session.getAttribute("fechaFin");
			String query = "select distinct "
+" isnull((select monto from IngresosMonto im2, IngresosCatalogo ic where ic.id=im2.ingresoid and nivel1=1 and nivel2=0 and nivel3=0 and nivel4=0 and im2.fecha = im.fecha),0)Ingresos,"
+" isnull((select monto from EgresosMonto im2, EgresosCatalogo ic where ic.id=im2.ingresoid and nivel1=2 and nivel2=0 and nivel3=0 and nivel4=0 and im2.fecha = im.fecha),0)egresos,"
+" (isnull((select monto from EgresosMonto im2, EgresosCatalogo ic where ic.id=im2.ingresoid and nivel1=12 and nivel2=0 and nivel3=0 and nivel4=0 and im2.fecha = im.fecha),0)+"
+" isnull((select monto from IngresosMonto im2, IngresosCatalogo ic where ic.id=im2.ingresoid and nivel1=11 and nivel2=0 and nivel3=0 and nivel4=0 and im2.fecha = im.fecha),0)) comisiones,datepart(day,fecha ) fecha" 
+" from fechas im where fecha between '20150201' and '20150228' order by fecha";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();
            String data = "var data=[\n";
            boolean first = true;
            String resultado = "";
            double max = 0d;
            while (rs.next()){
            	if (!first) {data+=",";}
            	first = false;
            	data+="{\"Ingreso\":\""+ currencyFormatter.format(rs.getDouble("Ingresos")) + "\",\"Comisiones\":\""+ currencyFormatter.format(rs.getDouble("Comisiones")) + "\",\"Egreso\":\""+ currencyFormatter.format(rs.getDouble("Egresos")) +"\",\"Fecha\":\""+ rs.getString("fecha") + "\"}\n";
            	if (max<rs.getDouble("Ingresos")){
            		max = rs.getDouble("Ingresos");
            	}
            	if (max<rs.getDouble("Egresos")){
            		max = rs.getDouble("Egresos");
            	}

            	session.setAttribute("max", max);
            	session.setAttribute("step", max/20);
            	
            }
            data +="];";
            session.setAttribute("var", data);
            LOGGER.info(data);
            rs.close();
            ps.close();
            request.getRequestDispatcher("./ReporteIngresoEgreso.jsp").forward(request, response);

		}catch(Exception e){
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

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
