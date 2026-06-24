package com.pro.pap;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.text.NumberFormat;
import java.util.Enumeration;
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
 * Servlet implementation class operaciones_dia
 */
@WebServlet("/operaciones_dia")
public class operaciones_dia extends HttpServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(operaciones_dia.class);
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public operaciones_dia() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		//HttpSession session = request.getSession();
		
		Double Total = 0d;
		Double Trader = 0d;
		Double Contraparte = 0d;
		Double Confirmada = 0d;
		Double Custodio = 0d;
		Double Liquidada = 0d;
		Double PorLiquidar = 0d;
		Double YaLiquidada = 0d;
		
		Double FrontPct = 0d;
		Double MiddlePct = 0d;
		Double BackPct = 0d;
		Double DonePct = 0d;
		Double LiqPct = 0d;
		Connection conn=null;
		
		NumberFormat currencyFormatter = NumberFormat.getCurrencyInstance(new Locale("US"));
		NumberFormat percentFormatter = NumberFormat.getPercentInstance(new Locale("US"));
		NumberFormat numberFormatter = NumberFormat.getNumberInstance(new Locale("US"));
		NumberFormat priceFormatter = NumberFormat.getNumberInstance(new Locale("US"));
		NumberFormat layoutFormatter = NumberFormat.getNumberInstance(new Locale("US"));

		
		try{
			HttpSession session = request.getSession();
			String sqlTotal = "select count(*) c from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +") and fechaoperacion = (select fechaSistema from papParametrosSistema where sistema = 'PAP')";
			String sqlTrader = "select count(*) c from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +") and fechaoperacion = (select fechaSistema from papParametrosSistema where sistema = 'PAP') and status = 'TRADING'";
			String sqlContraparte = "select count(*) c from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +") and fechaoperacion = (select fechaSistema from papParametrosSistema where sistema = 'PAP') and status = 'CONTRAPARTE'";
			String sqlConfirmada="select count(*) c from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +") and fechaoperacion = (select fechaSistema from papParametrosSistema where sistema = 'PAP') and status = 'CONFIRMADA'";
			String sqlCustodio="select count(*) c from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +") and fechaoperacion = (select fechaSistema from papParametrosSistema where sistema = 'PAP') and status = 'CUSTODIO'";
			String sqlLiquidada = "select count(*) c from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +") and fechaoperacion = (select fechaSistema from papParametrosSistema where sistema = 'PAP') and status = 'LIQUIDADA'";
			String sqlPorLiquidar = "select count(*) c from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +") and fechaliquidacion = (select fechaSistema from papParametrosSistema where sistema = 'PAP') and status = 'CUSTODIO'";			
			String sqlYaLiquidada = "select count(*) c from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = "+session.getAttribute("AttrGroupId") +") and fechaliquidacion = (select fechaSistema from papParametrosSistema where sistema = 'PAP') and status = 'LIQUIDADA'";

			LOGGER.info("Empiezo");
			Enumeration attributeNames = request.getParameterNames();
			int i = 0;
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();     
		    PreparedStatement ps = conn.prepareStatement(sqlTotal);
		    ResultSet rs = ps.executeQuery();
		    if (rs.next()){
		    	Total = rs.getDouble ("c");
		    }
		    rs.close();
		    ps.close();
		    
		    ps = conn.prepareStatement(sqlTrader);
		    rs = ps.executeQuery();
		    if (rs.next()){
		    	Trader = rs.getDouble ("c");
		    }
		    rs.close();
		    ps.close();
		    
		    ps = conn.prepareStatement(sqlContraparte);
		    rs = ps.executeQuery();
		    if (rs.next()){
		    	Contraparte = rs.getDouble ("c");
		    }
		    rs.close();
		    ps.close();
		    ps = conn.prepareStatement(sqlConfirmada);
		    rs = ps.executeQuery();
		    if (rs.next()){
		    	Confirmada = rs.getDouble ("c");
		    }
		    rs.close();
		    ps.close();
		    ps = conn.prepareStatement(sqlCustodio);
		    rs = ps.executeQuery();
		    if (rs.next()){
		    	Custodio = rs.getDouble ("c");
		    }
		    rs.close();
		    ps.close();
		    ps = conn.prepareStatement(sqlLiquidada);
		    rs = ps.executeQuery();
		    if (rs.next()){
		    	Liquidada = rs.getDouble ("c");
		    }
		    rs.close();
		    ps.close();
		    ps = conn.prepareStatement(sqlPorLiquidar);
		    rs = ps.executeQuery();
		    if(rs.next()){
		    	PorLiquidar = rs.getDouble("c");
		    }
		    rs.close();
		    ps.close();
		    
		    ps = conn.prepareStatement(sqlYaLiquidada);
		    rs = ps.executeQuery();
		    if(rs.next()){
		    	YaLiquidada = rs.getDouble("c");
		    }
		    rs.close();
		    ps.close();
		    
            ps = conn.prepareStatement("select exclusa from papexclusas where Modulo='CUSTODIO'");
            rs = ps.executeQuery();
            if (rs.next()){
            	this.getServletConfig().getServletContext().setAttribute("exclusaCustodio", rs.getString("exclusa"));
            }
            rs.close();
            ps.close();
            ps = conn.prepareStatement("select exclusa from papexclusas where Modulo='CRIMS'");
            rs = ps.executeQuery();
            if (rs.next()){
            	this.getServletConfig().getServletContext().setAttribute("exclusaCRIMS", rs.getString("exclusa"));
            }
            rs.close();
            ps.close();
            ps = conn.prepareStatement("select exclusa from papexclusas where Modulo='CONTRAPARTES'");
            rs = ps.executeQuery();
            if (rs.next()){
            	this.getServletConfig().getServletContext().setAttribute("exclusaContraparte", rs.getString("exclusa"));
            }
            rs.close();
            ps.close();

		    
		    conn.close();
		    FrontPct = ((Trader)/Total) * 100;
			MiddlePct = ((Contraparte+Confirmada)/Total )* 100;
			BackPct = ((Custodio+Liquidada)/Total) * 100;
			DonePct = (Custodio/Total) * 100;
			LiqPct = ((YaLiquidada*100)/(PorLiquidar+YaLiquidada));
			
			DecimalFormatSymbols simbolo=new DecimalFormatSymbols();
		    simbolo.setDecimalSeparator('.');
			DecimalFormat formateador = new DecimalFormat("###.##",simbolo);
			
			
			String FP = formateador.format(FrontPct.isNaN()? 0d : FrontPct);
			String MP = formateador.format(MiddlePct.isNaN() ? 0d : MiddlePct);
			String BP = formateador.format(BackPct.isNaN() ? 0d : BackPct);
			String DP = formateador.format(DonePct.isNaN() ? 0d : DonePct);
			String LP = formateador.format(LiqPct.isNaN() ? 0d : LiqPct);
			String TO = numberFormatter.format(Total);
			String T = numberFormatter.format(Trader);
			String C = numberFormatter.format(Contraparte);
			String CF = numberFormatter.format(Confirmada);
			String CU = numberFormatter.format(Custodio);
			String L = numberFormatter.format(Liquidada);
			String PL = numberFormatter.format(PorLiquidar);
			String YL = numberFormatter.format(YaLiquidada);
			
			session.setAttribute("FP", FP);
			session.setAttribute("MP", MP);
			session.setAttribute("BP", BP);
			session.setAttribute("DP", DP);
			session.setAttribute("LP", LP);
			
			session.setAttribute("TO", TO);
			session.setAttribute("T", T);
			session.setAttribute("C", C);
			session.setAttribute("CF", CF);
			session.setAttribute("CU", CU);
			session.setAttribute("L", L);
			session.setAttribute("PL", PL);
			session.setAttribute("YL", YL);
			
		    response.sendRedirect("./operaciones_dia.jsp");
		    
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

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

}
