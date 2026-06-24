package com.pro.pap.ctrls.conta;

import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.TimeZone;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.base.LoadProperties;
import com.pro.base.service.BitacoraActividadService;
import com.pro.base.service.FuenteDatosService;
import com.pro.base.vo.FuenteDatosVO;
import com.pro.pad.service.FtpServicePAD;
import com.pro.pap.mercados.service.BitacoraConciliacionValoresService;
import com.pro.pap.mercados.service.CalendarService;
import com.pro.pap.mercados.service.ConciliacionCarteraService;
import com.pro.pap.mercados.vo.BitacoraConciliacionValoresVO;
import com.pro.pap.services.conta.BitacoraPolizasService;

import net.schmizz.sshj.SSHClient;
import net.schmizz.sshj.sftp.SFTPClient;

@Controller
public class BitacoraConciliacionValoresCtrl {

	private static final Logger logger = LoggerFactory.getLogger(BitacoraConciliacionValoresCtrl.class);

	@Autowired
	BitacoraConciliacionValoresService bitacoraConciliacionValoresService;

	@Autowired
	private BitacoraPolizasService bitacoraPolizasService;

	@Autowired
	@Qualifier("conciliacionCarteraServiceImpl")
	private ConciliacionCarteraService conciliacionCarteraService;
	
	@Autowired
	LoadProperties loadProperties;

	@Autowired
	private CalendarService calendarService;
	
	@Autowired
	private FtpServicePAD ftpServicePAD;
	
	@Autowired
	private FuenteDatosService fuenteDatosService;
	
	private BitacoraActividadService bitacoraActividadService;
	
	

	@RequestMapping("/bitacoraConciliacionValores")
	public String bitacoraConciliacion() {
		return "conciliacion/bitacoraConciliacionValores";
	}
	
	@RequestMapping("/bitacoraConciliacionValoresNew")
	public String bitacoraConciliacionNew() {
		return "conciliacion/bitacoraConciliacionValoresNew";
	}


	@RequestMapping(value = "/genera/conciliacion", method = RequestMethod.POST)
	public ResponseEntity <BitacoraConciliacionValoresVO> generaConciliacion(@RequestBody BitacoraConciliacionValoresVO conciliacion, HttpSession session)throws Exception{
		//Integer idUsuario = (Integer) session.getAttribute("AttrUserId");	
		String usuario = (String) session.getAttribute("AttrUserName");
        
		SimpleDateFormat df1 = new SimpleDateFormat("yyyy-MM-dd", new Locale("es_MX"));
		SimpleDateFormat df3 = new SimpleDateFormat("yyyy-MM-dd");
		df1.setTimeZone(TimeZone.getTimeZone("UTC"));

		String f1 = df1.format(conciliacion.getFecha());
		 
		SimpleDateFormat sdfYYYY = new SimpleDateFormat("yyyy");
		SimpleDateFormat sdfMM = new SimpleDateFormat("MM");
		SimpleDateFormat sdfDD = new SimpleDateFormat("dd");
		
		String ruta = loadProperties.getProperty("persistence", "conciliacion.ruta").replace("@@yyyy@@", sdfYYYY.format(df3.parse(f1)));
		String nombreArchivo = loadProperties.getProperty("persistence", "conciliacion.nombre").replace("@@yyyy@@", sdfYYYY.format(df3.parse(f1))).replace("@@mm@@", sdfMM.format(df3.parse(f1))).replace("@@dd@@", sdfDD.format(df3.parse(f1)));


		logger.info("df1.parse(f1) = " + df1.parse(f1).toString());
		logger.info("df3.parse(f1) = " + df3.parse(f1).toString());
		logger.info("df1 getTimeZone = " + df1.getTimeZone());
		logger.info("df3 getTimeZone = " + df3.getTimeZone());
		
		 
		try {
			FuenteDatosVO fuenteDatosVO = new FuenteDatosVO ();
			fuenteDatosVO = fuenteDatosService.obtenerFuenteDatosxProveedor("PAD_MF");
			logger.info("fuenteDatos "+ fuenteDatosVO.toString());
			
			if(calendarService.isHabil(df3.parse(f1))){
				conciliacion = conciliacionCarteraService.generarConciliacionCartera(df3.parse(f1), usuario, conciliacion.getComentario());
				ftpServicePAD.subeConciliacionPAD(df3.parse(f1),ruta, nombreArchivo,fuenteDatosVO);
			}else{
				conciliacion.setResultado("No es un dia habil");
			}
		} catch (Exception e) {
			logger.error("Error al generar la conciliacion de cartera.", e);
			conciliacion.setResultado("Ocurri\u00F3 un error al momento de generar la conciliaci\u00F3n.");
		}

		return new ResponseEntity <BitacoraConciliacionValoresVO >(conciliacion, HttpStatus.OK);
	}

	@RequestMapping(value = "/conciliacion/descarga", method = RequestMethod.POST)
	public @ResponseBody void descargaConciliacion(@RequestBody BitacoraConciliacionValoresVO conciliacion ,HttpServletResponse response)throws Exception{
		try {
		String path  = null;
		InputStream dbxFile = null;
		ServletOutputStream responseOut = null;
		
		FuenteDatosVO fuenteDatosVO = new FuenteDatosVO ();
		fuenteDatosVO = fuenteDatosService.obtenerFuenteDatosxProveedor("PAD_MF");
		logger.info("fuenteDatos "+ fuenteDatosVO.toString());

		if(conciliacion.getRutaDocumento() != null && conciliacion.getRutaDocumento().contains(".xls")){
			path = conciliacion.getRutaDocumento();
			String rutaLocal  = System.getProperty("java.io.tmpdir");
			if( rutaLocal.substring(rutaLocal.length()-1).equalsIgnoreCase(File.separator)) {
				rutaLocal = rutaLocal.substring(0,rutaLocal.length()-1 ); 
			}
			logger.info("El directorio temporal del sistema es "
					  + rutaLocal);

			
			
			
			
			SSHClient sshClient = new SSHClient(); 
			SFTPClient  c = null; 
			try {
				c = ftpServicePAD.conectarSSHClient(sshClient, fuenteDatosVO);
				ftpServicePAD.descargaArchivo(path, rutaLocal, fuenteDatosVO.getIdFuenteDatos(), fuenteDatosVO); 
				
			}catch(Exception e) {
				logger.error(e.getMessage());
				e.printStackTrace();
			}finally {
				if (c!= null) {
					ftpServicePAD.desconectarSSHClient(sshClient, c, fuenteDatosVO);
				}
			}

			String[] rutas = path.split("/"); 
			String nombre  =  rutas[rutas.length-1];
			
			logger.info(rutaLocal+ File.separator  + nombre);

			File initialFile = new File(rutaLocal + File.separator + nombre);
			if (!initialFile.exists()) {
				logger.error(" no se desargo el archivo");
			}
			
			dbxFile = new FileInputStream(initialFile);

			if(dbxFile != null){		
				byte[] buffer = new byte[ 1024];
				int len;
				while ((len = dbxFile.read(buffer)) > -1 ) {
					response.getOutputStream().write(buffer, 0, len);
				}
				responseOut = (ServletOutputStream) response.getOutputStream();
				responseOut.close();
				if (dbxFile!= null) {
					dbxFile.close();
				}
				if (initialFile!= null) {
					if (initialFile.delete()) {
		            	logger.info(initialFile.getName() + " fue eliminado!");
		            } else {
		            	logger.info("Sorry, unable to delete the file.");
		            }
				}
			}
		}else {
				logger.error("ImputStream vacio no se desargo el archivo");
		}
		
		}catch(Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
		}
		 
	}	

	@RequestMapping(value = "/obtener/conciliaciones", method = RequestMethod.POST)
	public ResponseEntity < List<BitacoraConciliacionValoresVO> > getListBitacoraConciliaciones(@RequestParam("fechaInicial") Date fechaInicio, @RequestParam("fechaFinal") Date fechaFin){
		List<BitacoraConciliacionValoresVO> resultado = null;
		List<Date> dates = null;
		try {
			dates = bitacoraPolizasService.getDatesBetweenSinFinDeMes(fechaInicio, fechaFin);
			Comparator<Date> comparador = Collections.reverseOrder();
			Collections.sort(dates, comparador);
		} catch (Exception e) {
			logger.error("Error al obtener la lista de fechas validas.", e);
		}
		resultado = bitacoraConciliacionValoresService.buscarPorFechas(fechaInicio, fechaFin, dates); 

		return new ResponseEntity < List<BitacoraConciliacionValoresVO> >(resultado, HttpStatus.OK);
	}

	@RequestMapping(value = "/guardar/comentario/bitacora", method = RequestMethod.POST)
	public ResponseEntity <BitacoraConciliacionValoresVO> guardarComentario(@RequestBody BitacoraConciliacionValoresVO conciliacion, HttpSession session)throws Exception{
		//String usuario = (String) session.getAttribute("AttrUserName");
		Integer idUsuario =(Integer) session.getAttribute("AttrUserId");
		conciliacion.setIdUsuario(idUsuario);
		String comentario = conciliacion.getComentario();
		try {
			BitacoraConciliacionValoresVO conciliacionTemp = bitacoraConciliacionValoresService.buscarUnoPorFecha(conciliacion.getFecha()); 
			if(conciliacionTemp == null){
				conciliacion.setFechaEjeucion(new Date());
				conciliacion.setComentario(comentario);
				bitacoraConciliacionValoresService.guardar(conciliacion);
			}else{
				conciliacionTemp.setComentario(comentario);
				bitacoraConciliacionValoresService.actualizar(conciliacionTemp);

			}
		} catch (Exception e) {
			logger.error("Error al generar la conciliacion de cartera.", e);
			conciliacion.setResultado("Ocurri\u00F3 un error al momento de guardar comentario");
		}

		return new ResponseEntity <BitacoraConciliacionValoresVO >(conciliacion, HttpStatus.OK);
	}
}
