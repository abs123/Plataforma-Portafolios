package com.pro.pap.ctrls.mejorEjecucion;

import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.multipart.MultipartFile;

import com.pro.base.service.FtpServiceBase;
import com.pro.email.service.EmailService;
import com.pro.pap.mercados.dao.impl.ConstantesMejorEjecucion;
import com.pro.pap.mercados.service.BitacoraOperacionesService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.util.SpringContextUtil;
import com.pro.pap.mercados.vo.ArchivoMejorEjecucionVO;
import com.pro.pap.mercados.vo.BitacoraOperacionesVO;
import com.pro.pap.mercados.vo.ComentariosMejorEjecucionVO;

@Controller

public class BitacoraOperacionesCtrl {

	@Autowired
	BitacoraOperacionesService bitacoraOperacionesService;
	
	@Autowired
	FtpServiceBase ftpServiceBase;
	
	@Autowired
	@Qualifier(value="emailService")
	private EmailService emailService;
	
	@Autowired
	PapParametrosSistemaService papParametrosSistemaService;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(BitacoraOperacionesCtrl.class);

	@RequestMapping("/bitacora_operaciones")
	public String bitacoraOperaciones() throws Exception {
		return "bitacoraOperaciones";
	}



	

	/**
	 * Obtener orden
	 * @param portafolioMovimientoVO
	 * @return
	 * @throws IOException 
	 * @throws ServletException 
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerBitacoraOperaciones", method = RequestMethod.POST)
	public @ResponseBody BitacoraOperacionesVO obtenerBitacoraOperaciones(@RequestBody BitacoraOperacionesVO bitacoraOperacionesVO,HttpServletRequest request,HttpServletResponse response,HttpSession session) throws ServletException, IOException{
		LOGGER.info("entra consulta orden -->: " + bitacoraOperacionesVO.getIdOrdenCrims() );
		Boolean existeRolFront = false;
		String username = (String) session.getAttribute("AttrUserName");
		
		BitacoraOperacionesVO lista = bitacoraOperacionesService.obtenerOperacion(bitacoraOperacionesVO.getIdOrdenCrims());
		
		Map<String, String> roles = new HashMap<String, String>();
		this.obtenerRoles(request,roles,username);
		
		if (roles.containsValue("FrontOfficeBitacora")) {
			existeRolFront = true;
			lista.setExisteRolFront(existeRolFront);
			LOGGER.info("rol de front: " + lista.getExisteRolFront() );
		}
		
		
		return	lista ;

	}


	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/guardarComentario", method = RequestMethod.POST)
	public @ResponseBody ComentariosMejorEjecucionVO guardar( @RequestParam("idOrdenCrims") String idOrdenCrims,@RequestBody ComentariosMejorEjecucionVO comentariosMejorEjecucionVO,HttpSession session){

		LOGGER.info("Entro a guardar comentario: " + comentariosMejorEjecucionVO.getObservacionesGenerales() + " idOrdenCrims: " + idOrdenCrims);
		String username = (String) session.getAttribute("AttrUserName");

		comentariosMejorEjecucionVO.setUserName(username);
		comentariosMejorEjecucionVO.setFechaComentario(new Date());
		comentariosMejorEjecucionVO.setIdOrdenCrims(Long.decode(idOrdenCrims));

		boolean respuesta = bitacoraOperacionesService.guardarComentario(comentariosMejorEjecucionVO, Long.decode(idOrdenCrims));
		LOGGER.info("respuesta:" + respuesta );
		comentariosMejorEjecucionVO.setErrorDescripcion(respuesta ? "":"error");

		return comentariosMejorEjecucionVO;
	}

	@ResponseStatus(HttpStatus.OK)
    @RequestMapping(value = "/uploadArchivoBitacora")
    public @ResponseBody String uploadArchivoBitacora(@RequestParam("file") MultipartFile file, @RequestParam("idOrdenCrims") String idOrdenCrims,@RequestParam("nombreArchivo") String nombreArchivo,HttpSession session) throws IOException {
		
		LOGGER.info("LLEGO idOrdenCrims: " + idOrdenCrims + " ,nombreArchivo: " + nombreArchivo);
		BitacoraOperacionesVO bitacoraOperacionesVO = bitacoraOperacionesService.obtenerOperacion(Long.decode(idOrdenCrims));
		String username = (String) session.getAttribute("AttrUserName");
		ArchivoMejorEjecucionVO archivoMejorEjecucionVO = bitacoraOperacionesService.cargaArhivoBitacoraMejorEjecucion( file, username,bitacoraOperacionesVO,nombreArchivo);
		return archivoMejorEjecucionVO.getNombreArchivo(); 
    }
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerListaArchivosMejorEjecucion", method = RequestMethod.POST)
	public @ResponseBody List<ArchivoMejorEjecucionVO> obtenerListaArchivosMejorEjecucion(@RequestBody Long idOrdenCrims){

		LOGGER.info("Se actualiza lista de archivos idOrdenCrims: "+ idOrdenCrims);
		return bitacoraOperacionesService.obtenerListaArchivosMejorEjecucion(idOrdenCrims);
	}
	
	
	@RequestMapping(value = "/descargarArchivosZIP", method = RequestMethod.POST)
	public void descargarArchivosZIP(@RequestBody BitacoraOperacionesVO bitacoraOperacionesVO, HttpServletResponse response,  HttpSession session) throws Exception{

		LOGGER.info("Entro a descargar archivos: " + bitacoraOperacionesVO.getIdOrdenCrims() );
		String filename = bitacoraOperacionesVO.getIdOrdenCrims()+ ".zip";
		String rutaTemporal = bitacoraOperacionesService.descargarArchivosZIP(bitacoraOperacionesVO, (String) session.getAttribute("AttrUserName"));
		LOGGER.info("Entro a descargar archivos: " + filename+rutaTemporal );
		OutputStream os = response.getOutputStream();
		response.setContentType("application/octet-stream");
		response.setHeader("Content-Disposition", "attachment; filename=\""+ filename +"\"");
		 byte[] archivo = Files.readAllBytes(Paths.get(rutaTemporal+filename));
		os.write(archivo);
		os.close();
		
		//archivo zip
		bitacoraOperacionesService.eliminaArchivoLocal(filename);
		//todos los archivos internos del idcrim
		for  (ArchivoMejorEjecucionVO archivoMejorEjecucionVO: bitacoraOperacionesVO.getListarchivoMejorEjecucionVO()) {
			bitacoraOperacionesService.eliminaArchivoLocal(bitacoraOperacionesVO.getIdOrdenCrims() + File.separator + archivoMejorEjecucionVO.getNombreArchivo());
		}
		//el directorio vacio
		bitacoraOperacionesService.eliminaArchivoLocal(bitacoraOperacionesVO.getIdOrdenCrims().toString());

	}

	@RequestMapping(value = "/descargarArchivo", method = RequestMethod.POST)
	public void descargarArchivo(@RequestBody String nombreArchivo, HttpServletResponse response,  HttpSession session) throws Exception{

		LOGGER.info("Entro a descargar  nombreArchivo:  " + nombreArchivo );
		try {
			String idCrimsStr  = nombreArchivo.substring(0,nombreArchivo.indexOf("_"));
			LOGGER.info("idcrims " + idCrimsStr); 
			String rutaTemporal = bitacoraOperacionesService.descargarArchivo(Long.decode(idCrimsStr),nombreArchivo, (String) session.getAttribute("AttrUserName"));
			LOGGER.info("RutaLocal de archivo " + rutaTemporal+nombreArchivo); 
			OutputStream os = response.getOutputStream();
			response.setContentType("application/octet-stream");
			response.setHeader("Content-Disposition", "attachment; filename=\""+ nombreArchivo +"\"");
			 byte[] archivo = Files.readAllBytes(Paths.get(rutaTemporal+nombreArchivo));
			 
			os.write(archivo);
			os.close();
			
			bitacoraOperacionesService.eliminaArchivoLocal(nombreArchivo);
		}catch(Exception e) {
			LOGGER.error(e.toString());
			e.getStackTrace();
		}

	}
	
	@RequestMapping(value = "/aperturaOrden", method = RequestMethod.POST)
	public @ResponseBody void  envioNotificacionCompliance(@RequestBody BitacoraOperacionesVO bitacoraOperacionesVO,HttpSession session){
		LOGGER.info("entra usuario front a  solicitar apertura de orden idOrdenCrims: " + bitacoraOperacionesVO.getIdOrdenCrims() + "idEstatus: " + bitacoraOperacionesVO.getIdEstatus() );
		LOGGER.info("usuario:[ " +bitacoraOperacionesVO.getUsuario() + "] correo copia a front cc:[ " + bitacoraOperacionesVO.getCorreo() + "]");
		
		
		String html = "";
		String username = (String) session.getAttribute("AttrUserName");
		String cadena = "";
		Map<String, String> params = new HashMap<String , String>();
		
		try{
			params.put("usuario",bitacoraOperacionesVO.getUsuario());
			params.put("IdOrdenCrims",bitacoraOperacionesVO.getIdOrdenCrims().toString());
			//Correo copia a Front
			emailService.sendEmailByEventoCorreo(30,params, null, bitacoraOperacionesVO.getCorreo());
			LOGGER.info("Correo Enviado.");
		}catch(Exception e){
			LOGGER.info("Fallo el envio de correo.");
		}
		
		
		
		bitacoraOperacionesVO.setId(null);
		bitacoraOperacionesVO.setIdOrdenCrims(bitacoraOperacionesVO.getIdOrdenCrims());
		bitacoraOperacionesVO.setIdEstatus(bitacoraOperacionesVO.getIdEstatus());
		bitacoraOperacionesVO.setFechaEvento(new Date());
		bitacoraOperacionesVO.setIdEvento(ConstantesMejorEjecucion.SE_SOLICITA_PRORROGA);
		bitacoraOperacionesVO.setUsuario (username);
		bitacoraOperacionesService.insertaBitacoraMejorEjecucion(bitacoraOperacionesVO);
		
		
	}
	
	
	protected void obtenerRoles (HttpServletRequest request,Map<String, String> roles,String username) throws ServletException, IOException {

		LOGGER.info("entro consultar rol usuario: " + username);
		Connection connst = null;
		try{
			HttpSession session = request.getSession();

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			connst= ds.getConnection();

			String sql = "select sr.id, sr.nombre from SecurityRole sr inner join securityUser su on sr.id = su. IdRole where su.username =  '"+username+"'  ";
			PreparedStatement ps = connst.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			while (rs.next()){
				roles.put(rs.getString("Nombre"),rs.getString("Nombre"));


			}
			session.setAttribute("Roles", roles);
			LOGGER.info("rol: " + session.getAttribute("Roles"));

		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			try{
				if(connst!=null){
					connst.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}
		}
	}
	
	

	
	//validacion del boton de solicitud de prorroga para el usuario front
	@RequestMapping(value = "/existeSolicitudProrroga", method = RequestMethod.POST)
	public @ResponseBody boolean existeSolicitudProrroga(@RequestBody BitacoraOperacionesVO bitacoraOperacionesVO) throws ServletException, IOException{
		LOGGER.info("entra ctrl existe Solicitud prorroga: " + bitacoraOperacionesVO.getIdOrdenCrims() );
		return bitacoraOperacionesService.validarSolicitudProrroga(bitacoraOperacionesVO.getIdOrdenCrims());
	}

}
