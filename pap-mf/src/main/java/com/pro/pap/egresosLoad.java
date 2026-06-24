package com.pro.pap;

import java.io.IOException;
import java.io.Writer;
import java.sql.Connection;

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
@WebServlet("/egresosLoad")
public class egresosLoad extends HttpServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(egresosLoad.class);
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public egresosLoad() {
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
			String fechaIni = (String)session.getAttribute("fechaIni");
			String fechaFin = (String)session.getAttribute("fechaFin");
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
/*			NumberFormat currencyFormatter = NumberFormat.getNumberInstance(new Locale("US"));
			currencyFormatter.setMaximumFractionDigits(2);
			currencyFormatter.setMinimumFractionDigits(2);
            PreparedStatement ps = conn.prepareStatement("select CONVERT(VARCHAR(10), fechaLiquidacion, 103) fechaLiquidacion, "
            		+ "((select isnull(sum(montoSucio),0) from PortafolioMovimiento p2 where p2.fechaliquidacion = p.fechaliquidacion and tipoMovimiento='VD')+ isnull((select sum(monto) from portafolioEventos e where e.tipoEvento not in ('CPADIR','VTADIR') and e.fecha = p.FechaLiquidacion and monto>0),0)) Ingresos,"
            		+ "((select isnull(sum(montoSucio),0) from PortafolioMovimiento p2 where p2.fechaliquidacion = p.fechaliquidacion and tipoMovimiento='CD')+ isnull((select sum(monto*-1) from portafolioEventos e where e.tipoEvento not in ('CPADIR','VTADIR') and e.fecha = p.FechaLiquidacion and monto<0),0)) Egresos "
            		+ "from  PortafolioMovimiento p where fechaLiquidacion >= (select fechasistema from PAPParametrosSistema where sistema='PAP')  and cvePortafolio = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +")  group by p.fechaliquidacion");
            ResultSet rs = ps.executeQuery();
            String data = "var data=[\n";
            boolean first = true;
            String resultado = "";
            while (rs.next()){
            	if (!first) {data+=",";}
            	first = false;
            	data+="{\"Ingreso\":\""+ currencyFormatter.format(rs.getDouble("Ingresos")/1000000) + "\",\"Egreso\":\""+ currencyFormatter.format(rs.getDouble("Egresos")/1000000) +"\",\"Fecha\":\""+ rs.getString("fechaLiquidacion") + "\"}\n";
            	Double Neto = (rs.getDouble("Ingresos") - rs.getDouble("Egresos"));
            	resultado += "<tr><td>" + rs.getString("fechaLiquidacion") + "</td><td align=\"right\">"+  currencyFormatter.format(Neto) + "</td></tr>";
            }
            session.setAttribute("Neto", resultado);
            data +="];";
            LOGGER.info(data);
            session.setAttribute("data", data);
            rs.close();
            ps.close();*/
		    Writer w = response.getWriter();
		    printEgresosTree pw = new printEgresosTree();
		    w.write(pw.print(conn, 0,true,fechaIni,fechaFin));
		    w.flush();
            //request.getRequestDispatcher("./eventos.jsp").forward(request, response);
//            response.sendRedirect("./eventos.jsp");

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
