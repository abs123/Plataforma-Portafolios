//package com.pro.pap.utils;
//
//import java.io.File;
//import java.io.IOException;
//
//import javax.servlet.ServletException;
//import javax.servlet.annotation.WebServlet;
//import javax.servlet.http.HttpServlet;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//import javax.servlet.http.HttpSession;
//
//import org.slf4j.Logger;
//import org.slf4j.LoggerFactory;
//
//import com.pro.pap.uploadEgresos;
//import com.pro.pap.service.PAPMonitorProccess;
//
///**
// * Servlet implementation class MonitoreoUtilServlet
// */
//@WebServlet("/MonitoreoUtilServlet")
//public class MonitoreoUtilServlet extends HttpServlet {
//
//	private final static Logger LOGGER = LoggerFactory.getLogger(uploadEgresos.class);
//	
//	private static final long serialVersionUID = -353603436977056641L;
//	private MonitoreoUtil papMonitoreo = new MonitoreoUtil();
//	private PAPMonitorProccess monitorProcess = new PAPMonitorProccess();
//	private String dataValue;
//       
//    /**
//     * @see HttpServlet#HttpServlet()
//     */
//    public MonitoreoUtilServlet() {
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
//		try{			
//			papMonitoreo.loadProperties();
//			HttpSession msession=request.getSession();
//			String Session=msession.getId();
//			
//			String componentId 	= (String) request.getParameter("componentId");
//			String fileName 	= (String) request.getParameter("fileName");
//			String typeRegistro = (String) request.getParameter("typeRegistro");
//			String mensaje = "";
//			
//			Object value = papMonitoreo.getValueXfieldName(componentId);
//			
//			if(Integer.valueOf(typeRegistro) == 0){  // -- REGISTRO DE EVENTO CARGA PDF.
//				File f = new File(request.getSession().getServletContext().getRealPath(fileName));
//				mensaje = (f.exists() && !f.isDirectory()) ? "Carga de Reporte PDF: " : "Error en carga de Reporte PDF, no se localizo el archivo: ";
//				
//				monitorProcess.callRegistroMonitorProcesoApp(
//						papMonitoreo.ACTIVITY_ID, 
//						(int) value,
//						mensaje + fileName,
//						papMonitoreo.EVENT_TYPE_ACT_AUT_FRONT, 
//						null, 0, null, 
//						(String) request.getSession().getAttribute("AttrUserName"),
//						(Integer) request.getSession().getAttribute("AttrUserId")
//					);			
//			}else if(Integer.valueOf(typeRegistro) == 1){  // -- REGISTRO DE EVENTO DESCARGA ' A HREF ' HTML.
//				File f = new File(request.getSession().getServletContext().getRealPath(fileName));
//				mensaje = (f.exists() && !f.isDirectory()) ? "Descarga de archivo: " : "Error en descarga de archivo: ";
//				
//				monitorProcess.callRegistroMonitorProcesoApp(
//						papMonitoreo.ACTIVITY_ID, 
//						(int) value,
//						mensaje + fileName,
//						papMonitoreo.EVENT_TYPE_ACT_USR_FRONT, 
//						null, 0, null, 
//						(String) request.getSession().getAttribute("AttrUserName"),
//						(Integer) request.getSession().getAttribute("AttrUserId")
//					);
//			}else if(Integer.valueOf(typeRegistro) == 11){  // -- REGISTRO DE EVENTO ' A HREF ' HTML sin DESCARGA.				
//				monitorProcess.callRegistroMonitorProcesoApp(
//						papMonitoreo.ACTIVITY_ID, 
//						(int) value,
//						fileName,
//						papMonitoreo.EVENT_TYPE_ACT_USR_FRONT, 
//						null, 0, null, 
//						(String) request.getSession().getAttribute("AttrUserName"),
//						(Integer) request.getSession().getAttribute("AttrUserId")
//					);
//			}else if(Integer.valueOf(typeRegistro) == 2){  // -- REGISTRO DE EVENTO EXPORT -- DHTMLX.				
//				monitorProcess.callRegistroMonitorProcesoApp(
//						papMonitoreo.ACTIVITY_ID, 
//						(int) value,
//						fileName,
//						papMonitoreo.EVENT_TYPE_ACT_USR_FRONT, 
//						null, 0, null, 
//						(String) request.getSession().getAttribute("AttrUserName"),
//						(Integer) request.getSession().getAttribute("AttrUserId")
//					);
//			}else if(Integer.valueOf(typeRegistro) == 3){  // -- REGISTRO DE EVENTO MANEJO 'ADD COLUMN GRID' DHTMLX...
//				monitorProcess.callRegistroMonitorProcesoApp(
//						papMonitoreo.ACTIVITY_ID, 
//						(int) value,
//						"Se agrega registro a grid en pantalla: " + fileName,
//						papMonitoreo.EVENT_TYPE_ACT_USR_FRONT, 
//						null, 0, null, 
//						(String) request.getSession().getAttribute("AttrUserName"),
//						(Integer) request.getSession().getAttribute("AttrUserId")
//					);			
//			}else if(Integer.valueOf(typeRegistro) == 4){  // -- REGISTRO DE EVENTO MANEJO 'EDIT COLUMN GRID' DHTMLX...
//				monitorProcess.callRegistroMonitorProcesoApp(
//						papMonitoreo.ACTIVITY_ID, 
//						(int) value,
//						"Se modifica registro a grid en pantalla: " + fileName,
//						papMonitoreo.EVENT_TYPE_ACT_USR_FRONT, 
//						null, 0, null, 
//						(String) request.getSession().getAttribute("AttrUserName"),
//						(Integer) request.getSession().getAttribute("AttrUserId")
//					);			
//			}else if(Integer.valueOf(typeRegistro) == 5){  // -- REGISTRO DE EVENTO MANEJO 'DELETE COLUMN GRID' DHTMLX...
//				monitorProcess.callRegistroMonitorProcesoApp(
//						papMonitoreo.ACTIVITY_ID, 
//						(int) value,
//						"Se elimina registro a grid en pantalla: " + fileName,
//						papMonitoreo.EVENT_TYPE_ACT_USR_FRONT, 
//						null, 0, null, 
//						(String) request.getSession().getAttribute("AttrUserName"),
//						(Integer) request.getSession().getAttribute("AttrUserId")
//					);
//			}else if(Integer.valueOf(typeRegistro) == 6){  // -- Acceso URL Remoto... embebedd
//				monitorProcess.callRegistroMonitorProcesoApp(
//						papMonitoreo.ACTIVITY_ID, 
//						(int) value,
//						"Acceso a URL remoto: " + fileName,
//						papMonitoreo.EVENT_TYPE_ACT_USR_FRONT, 
//						null, 0, null, 
//						(String) request.getSession().getAttribute("AttrUserName"),
//						(Integer) request.getSession().getAttribute("AttrUserId")
//					);			
//			}else if(Integer.valueOf(typeRegistro) == 30){  // -- calculadora
//				dataValue="el usuario : "+(String) request.getSession().getAttribute("AttrUserName")+" ha descargado "+fileName;
//				monitorProcess.callRegistroMonitorProcesoApp(papMonitoreo.ACTIVITY_ID, (int) value,
//						dataValue,
//						papMonitoreo.EVENT_TYPE_ACT_USR_FRONT, 
//						null, 0, null, 
//						Session,
//						(Integer) request.getSession().getAttribute("AttrUserId")
//					);			
//			}else if(Integer.valueOf(typeRegistro) == 31){  // -- pdf Regimen de inversion
//				//dataValue="el usuario : "+(String) request.getSession().getAttribute("AttrUserName")+" ha accesado a  "+fileName;
//				dataValue="Acceso a "+fileName+" - usuario :"+(String) request.getSession().getAttribute("AttrUserName");
//				monitorProcess.callRegistroMonitorProcesoApp(papMonitoreo.ACTIVITY_ID, (int) value,
//						dataValue,
//						papMonitoreo.EVENT_TYPE_ACT_USR_FRONT, 
//						null, 0, null, 
//						Session,
//						(Integer) request.getSession().getAttribute("AttrUserId")
//					);				
//			}else if(Integer.valueOf(typeRegistro) == 33){  // -- contabilidad mantenimiento sap
//				dataValue="el usuario : "+(String) request.getSession().getAttribute("AttrUserName")+" ha  "+fileName;
//				monitorProcess.callRegistroMonitorProcesoApp(papMonitoreo.ACTIVITY_ID, (int) value,
//						dataValue,
//						papMonitoreo.EVENT_TYPE_ACT_USR_FRONT, 
//						null, 0, null, 
//						Session,
//						(Integer) request.getSession().getAttribute("AttrUserId")
//					);			
//			}else if(Integer.valueOf(typeRegistro) == 34){  // -- contabilidad mantenimiento sap subir arhivo
//				dataValue=fileName+" ";
//				monitorProcess.callRegistroMonitorProcesoApp(papMonitoreo.ACTIVITY_ID, (int) value,
//						dataValue,
//						papMonitoreo.EVENT_TYPE_ACT_USR_FRONT, 
//						null, 0, null, 
//						Session,
//						(Integer) request.getSession().getAttribute("AttrUserId") 
//					);			
//			}else if(Integer.valueOf(typeRegistro) == 43){  // -- acceso a JSP
//				dataValue="Acceso a "+fileName+" - usuario :"+(String) request.getSession().getAttribute("AttrUserName");
//				monitorProcess.callRegistroMonitorProcesoApp(papMonitoreo.ACTIVITY_ID, (int) value,
//				dataValue,
//				papMonitoreo.EVENT_TYPE_ACT_USR_FRONT, 
//				null, 0, null, 
//				Session,
//				(Integer) request.getSession().getAttribute("AttrUserId")
//				);	
//			}
//
//
//			
//		}catch(Exception e){
//			LOGGER.error("", e);
//		}
//	}
//
//}
