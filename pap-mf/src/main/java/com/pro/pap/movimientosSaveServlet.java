package com.pro.pap;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;
import java.util.Properties;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.pro.pap.mercados.service.util.SpringContextUtil;

/**
 * Servlet implementation class movimientosSaveServlet
 */
@Component
@Scope("prototype")
@WebServlet("/movimientosSaveServlet")
public class movimientosSaveServlet extends HttpServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(movimientosSaveServlet.class);
	private static final long serialVersionUID = 1L;



	@Autowired
	ApplicationContext context;

	/**
	 * @see HttpServlet#HttpServlet()
	 */	
	public movimientosSaveServlet() {
		super();
		// TODO Auto-generated constructor stub
	}

	/**
	 * @see HttpServlet#doGet(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		// TODO Auto-generated method stub
	}

	/**
	 * @see HttpServlet#doPost(HttpServletRequest request, HttpServletResponse
	 *      response)
	 */
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		Connection conn = null;

		Properties configCIF = new Properties();
		configCIF.put("StrictHostKeyChecking", "no");

		LOGGER.info("Valida tipo se sumbit");
		Statement statement = null;

		List<String> lstIdPortafolioMovimiento = new ArrayList<>();
		int i = 0;
		try {
			HttpSession session = request.getSession();

			LOGGER.info("Empiezo");
			Enumeration attributeNames = request.getParameterNames();

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");

			conn = ds.getConnection();
			statement = conn.createStatement();

			while (attributeNames.hasMoreElements()) {

				String current = (String) attributeNames.nextElement();

				String[] updater = current.split("_");

				if (request.getParameter(current).equalsIgnoreCase("1")) {
					lstIdPortafolioMovimiento.add(updater[1]);
					i++;
					String estatus = "CONFIRMADA";
					if (request.getParameterMap().containsKey("modificar")) {
						estatus  = request.getParameter("modificar") != null?"MODIFICADA":"CONFIRMADA";
					}

					statement.addBatch(" update portafoliomovimiento set status = '" + estatus +"'  where id = " +updater[1] );


					Date date = new Date(); statement.
					addBatch(" insert into log(tipoEvento,descEvento,usuario,nivel,fecha) values ('ConfOP','"
							+"Se confirma la orden con id =" + "" + updater[1] + " Usuario: " + (String)
							session.getAttribute("AttrUserName") + " | Session: " + session.getId() +
							" | IP:" + request.getRemoteAddr()+"','"+ (String)
							session.getAttribute("AttrUserName")+"','OK', '"+ new
							java.sql.Timestamp(date.getTime()) +"')");

				}
			}

			session.setAttribute("msg", i + " movimientos fueron confirmados.");

		} catch (Exception e) {
			LOGGER.error("", e);
		} finally {

			try {
				Long inicio , fin ; 
				inicio =  new Date().getTime()	;	

				new CreaCartasThread(lstIdPortafolioMovimiento).start();
				fin =  new Date().getTime()	;	
				LOGGER.info("------------genero los hilos y tarde : " + (fin -inicio) /1000);

				inicio =  new Date().getTime()	;
				statement.executeBatch();
				fin =  new Date().getTime()	;
				LOGGER.info("------------actualiza estatus  : " + (fin -inicio) /1000);

				statement.close();
				if (conn != null) {
					conn.close();
				}
			} catch (Exception e) {
				LOGGER.error("", e);
			}
			response.sendRedirect("./movimientos.jsp");
		}

	}

	private static void createLocalDirectories(String... dirs) throws Exception {
		for (int x = 0; x < dirs.length; x++) {
			File dir = new File(dirs[x]);
			if (!dir.exists()) {
				dir.mkdirs();
			}
		}
	}

}
