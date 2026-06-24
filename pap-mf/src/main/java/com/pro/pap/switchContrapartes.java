package com.pro.pap;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.mercados.service.util.SpringContextUtil;

/**
 * Servlet implementation class switchCustodio
 */
@WebServlet("/switchContrapartes")
public class switchContrapartes extends HttpServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(switchContrapartes.class);
	private static final long serialVersionUID = 1L;
	
    /**
     * @see HttpServlet#HttpServlet()
     */
    public switchContrapartes() {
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
            
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		    conn = ds.getConnection();       		
		    PreparedStatement psUpdate = conn.prepareStatement("update papexclusas set exclusa = ~exclusa where modulo='CONTRAPARTES'");
            psUpdate.execute();
            psUpdate.close();
            PreparedStatement ps = conn.prepareStatement("select exclusa from papexclusas where Modulo='CONTRAPARTES'");
            ResultSet rs = ps.executeQuery();
            String statusExclusa= "0";
            if (rs.next()){
            	this.getServletConfig().getServletContext().setAttribute("exclusaContraparte", rs.getString("exclusa"));
            	statusExclusa = rs.getString("exclusa");
            }
            rs.close();
            ps.close();
            if (statusExclusa.equals("1")){statusExclusa = "CERRADA. NO se podran confirmar operaciones provenientes de contrapartes."; 	                
            	logger.log(conn, "ExclCTCERR", "Se cerro la exclusa de Contrapartes"+" Usuario: " + (String)session.getAttribute("AttrUserName")+ " | Session: "+session.getId()+" | IP:" + request.getRemoteAddr(), (String)session.getAttribute("AttrUserName"), "OK");
            };
            if (statusExclusa.equals("0")){statusExclusa = "ABIERTA. SI se podran confirmar operaciones provenientes de contrapartes.";
            	logger.log(conn, "ExclCTCERR", "Se cerro la exclusa de Contrapartes"+" Usuario: " + (String)session.getAttribute("AttrUserName")+ " | Session: "+session.getId()+" | IP:" + request.getRemoteAddr(), (String)session.getAttribute("AttrUserName"), "OK");
            };
            String [] files = {};
            String usuario =(String) session.getAttribute("AttrUserName");
//            gmailSender.sendEmail("alertas@pamsyst.com", "ALERTA - Status Exclusa", files, "Se cambia el status de la exclusa de CRIMS, el nuevo status es: " + statusExclusa + ". El cambio fue realizado por: " + usuario );

            response.sendRedirect("./operaciones_dia");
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
