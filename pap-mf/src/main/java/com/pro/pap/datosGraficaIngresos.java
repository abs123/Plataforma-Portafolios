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
@WebServlet("/datosGraficaIngresos")
public class datosGraficaIngresos extends HttpServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(datosGraficaIngresos.class);
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public datosGraficaIngresos() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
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
            PreparedStatement ps = conn.prepareStatement("select distinct isnull((select monto from IngresosMonto im2, IngresosCatalogo ic where ic.id=im2.ingresoid and nivel1=1 and nivel2=0 and nivel3=0 and nivel4=0 and im2.fecha = im.fecha),0)ingresos,isnull((select monto from IngresosMonto im2, IngresosCatalogo ic where ic.id=im2.ingresoid and nivel1=11 and nivel2=0 and nivel3=0 and nivel4=0 and im2.fecha = im.fecha),0) comisiones,fecha from IngresosMonto im where fecha between '"+fechaIni+"' and '"+fechaFin+"' order by fecha");
            ResultSet rs = ps.executeQuery();
            String data = "var data=[\n";
            boolean first = true;
            String resultado = "";
            double max = 0d;
            while (rs.next()){
            	if (!first) {data+=",";}
            	first = false;
            	data+="{\"Ingreso\":\""+ currencyFormatter.format(rs.getDouble("Ingresos")) + "\",\"Comisiones\":\""+ currencyFormatter.format(rs.getDouble("Comisiones")) +"\",\"Fecha\":\""+ rs.getString("fecha") + "\"}\n";
            	if (max<rs.getDouble("Ingresos")){
            		max = rs.getDouble("Ingresos");
            	}
            	session.setAttribute("max", max);
            	session.setAttribute("step", max/20);
            	
            }
            data +="];";
            session.setAttribute("var", data);
            LOGGER.info(data);
            rs.close();
            ps.close();
            request.getRequestDispatcher("./Ingresos.jsp").forward(request, response);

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
