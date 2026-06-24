package com.pro.pap;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

/**
 * Servlet implementation class switchCustodio
 */
@WebServlet("/cambiaFechaEgresos")
public class cambiaFechaEgresos extends HttpServlet {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(cambiaFechaEgresos.class);
	private static final long serialVersionUID = 1L;
       
    /**
     * @see HttpServlet#HttpServlet()
     */
    public cambiaFechaEgresos() {
        super();
        // TODO Auto-generated constructor stub
    }

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
			HttpSession session = request.getSession();
			String fechaIni = (String)session.getAttribute("fechaIni");
			String fechaFin = (String)session.getAttribute("fechaFin");
			session.setAttribute("fechaIni", request.getAttribute("fechaIni"));
			session.setAttribute("fechaIni", request.getAttribute("fechaFin"));
			response.sendRedirect("./Ingresos.jsp");
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		// TODO Auto-generated method stub
		HttpSession session = request.getSession();
		String fechaIni = (String)session.getAttribute("fechaIni");
		String fechaFin = (String)session.getAttribute("fechaFin");
		session.setAttribute("fechaIni", request.getParameter("fechaIni"));
		session.setAttribute("fechaFin", request.getParameter("fechaFin"));
		LOGGER.info(request.getParameter("fechaIni") + "-" + request.getParameter("fechaFin"));
		response.sendRedirect("./datosGraficaEgresos");
	}

}
