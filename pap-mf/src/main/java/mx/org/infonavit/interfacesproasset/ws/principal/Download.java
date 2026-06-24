
package mx.org.infonavit.interfacesproasset.ws.principal;

import java.io.IOException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;


@WebServlet("/Download")  
public class Download extends HttpServlet {

	private final static Logger LOGGER = LoggerFactory.getLogger(Download.class);
	private static final long serialVersionUID = 1L;
	  
	 // InicioUsu test = new InicioUsu ();
	  
	  public Download(){ 
	  }
	  
	  protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		  int numero = Integer.parseInt(String.valueOf(request.getParameter("dni")));
		  String ruta = "";
		  
		  try{
			  
			  switch (numero) {
			case 63748:
				ruta = (String) request.getSession().getAttribute("pro1RutaCompletaBueno");
				break;
			case 28490:
				ruta = (String) request.getSession().getAttribute("pro1RutaCompletaMalo");
				break;
			case 78102:
				ruta = (String) request.getSession().getAttribute("txtPro2Bueno");
				break;
			case 50392:
				ruta = (String) request.getSession().getAttribute("txtPro2Malo");
				break;
			case 10238:
				ruta = (String) request.getSession().getAttribute("txtPro3Bueno");
				break;	
			case 41049:
				ruta = (String) request.getSession().getAttribute("txtPro3Malo");
				break;	
			default:
				break;
			}
			  
			  
//				LOGGER.info("Clase Download");
//				 response.setContentType("application/text");
//				 response.setHeader("Content-Disposition","attachment;filename=errores.txt");
//				 File file=new File(ruta);
//				 InputStream is=new FileInputStream(file);
//				 int read=0;
//				 byte[] bytes = new byte[2048];
//				 OutputStream os = response.getOutputStream();
//				 while((read = is.read(bytes))!= -1){
//				  os.write(bytes, 0, read);
//				 }
//				 os.flush();
//				 os.close();
			}catch(Exception e){
				LOGGER.error("", e);		
			}
	  }
	  
	  protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
			
		}
}