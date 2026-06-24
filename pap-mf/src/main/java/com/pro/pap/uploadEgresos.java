package com.pro.pap;

import java.io.File;
import java.io.IOException;
import java.sql.Connection;
import java.util.Iterator;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

import com.pro.base.LoadProperties;
import com.pro.pap.mercados.service.util.SpringContextUtil;

@WebServlet("/uploadEgresos")
public class uploadEgresos extends HttpServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(uploadEgresos.class);
	private static final long serialVersionUID = 1L;

	@Autowired
	private LoadProperties loadProperties;
	
	protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		Connection conn=null;
		try {
			
			DiskFileItemFactory factory = new DiskFileItemFactory();

			   factory.setSizeThreshold(4096);
			   factory.setRepository(new File("/Users/jcadena"));
			   ServletFileUpload upload = new ServletFileUpload(factory);
			   upload.setSizeMax(1000000);

			   List<FileItem> fileItems = upload.parseRequest((javax.servlet.http.HttpServletRequest) request);
			   Iterator i = fileItems.iterator();
			   String comment = ((FileItem)i.next()).getString();
			   FileItem fi = (FileItem)i.next();
			   String fileName = fi.getName();
			   fi.write(new File("/Users/jcadena/", fileName));		
		}catch(Exception e){
			LOGGER.error("", e);
		}
	}

	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		Connection conn=null;
		try {
						
			DiskFileItemFactory factory = new DiskFileItemFactory();
			   
			   factory.setSizeThreshold(4096);
			   factory.setRepository(new File(loadProperties.getProperty("rutas","rutaTesoUpload")));

			   ServletFileUpload upload = new ServletFileUpload(factory);
			   upload.setSizeMax(1000000);
	            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			    conn = ds.getConnection();       		

			   List<FileItem> fileItems = upload.parseRequest((javax.servlet.http.HttpServletRequest) request);
			   Iterator i = fileItems.iterator();
			   FileItem fi = (FileItem)i.next();
			   String fileName = fi.getName();
			   fi.write(new File(loadProperties.getProperty("rutas","rutaTesoUpload"), fileName));		
			   cargaArchivoEgresos cai = new cargaArchivoEgresos();
			   HttpSession session = request.getSession();
			   session.setAttribute("exitoLoadTeso", cai.load(conn, loadProperties.getProperty("rutas","rutaTesoUpload") + fileName));
			   			   
			   response.sendRedirect("datosGraficaEgresos");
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

}
