//package com.pro.pap;
//
//import java.io.IOException;
//import java.sql.Connection;
//import java.sql.PreparedStatement;
//import java.sql.ResultSet;
//import java.text.NumberFormat;
//import java.util.Enumeration;
//import java.util.Locale;
//
//import javax.sql.DataSource;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import com.pro.interfaces.gmailSender;
//import com.pro.pap.mercados.service.util.SpringContextUtil;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
///**
// * Servlet implementation class movimientosSaveServlet
// */
//@WebServlet("/liquidacionSaveServlet")
//public class liquidacionSaveServlet extends HttpServlet {
//
//	private final static Logger LOGGER = LoggerFactory.getLogger(liquidacionSaveServlet.class);
//	private static final long serialVersionUID = 1L;
//
//    /**
//     * @see HttpServlet#HttpServlet()
//     */
//    public liquidacionSaveServlet() {
//        super();
//        // TODO Auto-generated constructor stub
//    }
//
//	/**
//	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		// TODO Auto-generated method stub
//	}
//
//	/**
//	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
//	 */
//	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//		Connection conn=null;
//		NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("US"));
//		NumberFormat percentFormatter = NumberFormat.getPercentInstance(new Locale("US"));
//		NumberFormat numberFormatter = NumberFormat.getNumberInstance(new Locale("US"));
//		NumberFormat priceFormatter = NumberFormat.getNumberInstance(new Locale("US"));
//		NumberFormat layoutFormatter = NumberFormat.getNumberInstance(new Locale("US"));
//
//		try {
//			
//			HttpSession session = request.getSession();
//
//			LOGGER.info("Empiezo");
//			Enumeration attributeNames = request.getParameterNames();
//			int i = 0;
//            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
//		    conn = ds.getConnection();       		
//		    String mensaje = "";
//			while(attributeNames.hasMoreElements()) {
//	            String current = (String) attributeNames.nextElement();
//	            LOGGER.info(current + "=" + request.getParameter(current));
//	
//	            String[] updater = current.split("_");
//	            if (request.getParameter(current).equalsIgnoreCase("1")){
//	                i++;            
//	                String update  = "update portafoliomovimiento set status = 'LIQUIDADA' where id = ?";
//	                PreparedStatement psUpdate = conn.prepareStatement(update);
//	                psUpdate.setInt(1, Integer.parseInt(updater[1]));
//	                psUpdate.execute();
//	                psUpdate.close();
//	                String select = "select * from PortafolioMovimiento p left outer join PortafolioContrapartes c on p.contraparte = c.idcrims where p.cvePortafolio = c.cvePortafolio and p.id = " + updater[1];
//	                PreparedStatement psSelect = conn.prepareStatement(select);
//	                //psSelect.setInt(1, Integer.parseInt(updater[1]));
//	                ResultSet rsSelect = psSelect.executeQuery();
//	                if (rsSelect.next()){
//	                	mensaje += "Se liquido la orden con Folio: " +  updater[1] + "( Contraparte: "+rsSelect.getString("NombreContraparte")+"  Instrumento: "+ rsSelect.getString("TipoValor") +" " +rsSelect.getString("Emisora")+" " +rsSelect.getString("Serie") +" | Monto: $"+numberFormatter.format(rsSelect.getDouble("monto"))+" | Titulos:"+numberFormatter.format(rsSelect.getDouble("titulos"))+" )\n";	                	
//	                }
//	            }       
//	            
//			}
//			String [] files= {};
//			gmailSender.sendEmail("alertas@pamsyst.com", "Liquidacion de Operaciones",files , mensaje);
//			LOGGER.info(mensaje);
//			response.sendRedirect("liquidacion.jsp");
//		}catch(Exception e){
//			LOGGER.error("", e);		
//		}finally{
//			try{
//				if(conn!=null){
//					conn.close();
//				}
//			}catch(Exception e){
//				LOGGER.error("", e);
//			}
//		}
//
//	}
//
//}
