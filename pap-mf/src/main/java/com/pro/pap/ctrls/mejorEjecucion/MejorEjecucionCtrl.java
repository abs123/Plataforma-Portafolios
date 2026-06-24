package com.pro.pap.ctrls.mejorEjecucion;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import javax.servlet.http.HttpServletResponse;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.security.authentication.AnonymousAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;


import com.dropbox.core.DbxException;
import com.pro.calculadoras.service.MejorEjecucionService;
import com.pro.mejorEjecucion.service.ReporteService;
import com.pro.pap.mercados.entity.SecurityUser;
import com.pro.pap.mercados.service.DocumentoService;
import com.pro.pap.mercados.service.DropBoxService;
import com.pro.pap.mercados.vo.DocumentoVO;
import com.pro.pap.mercados.vo.MejorEjecucionVO;
import com.pro.pap.security.CuentaUsuarioServiceImpl;

import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

@Controller
public class MejorEjecucionCtrl {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(MejorEjecucionCtrl.class);

	private final String cronReporteDiario = "00 38 15 * * *";
	
	@Autowired
	private DocumentoService documentoService;

	@Autowired
	private ReporteService reporteService;

	@Autowired
	private DropBoxService dropBoxService;
	
	@Autowired
	private CuentaUsuarioServiceImpl cuentaUsuarioServiceImpl;
	
	@Autowired
	private MejorEjecucionService mejorEjecucionService;

	SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd", new Locale("es", "ES"));
	
	@RequestMapping(value="mejor_ejecucion",method=RequestMethod.GET)
	public String mejorEjecuacionView(){
		return "mejorEjecucion/mejor_ejecucion";
		
	}
	
	@RequestMapping(value="/mejor_ejecucion/detalles/{idMejorEjecucion}",method=RequestMethod.GET)
	public String detalles(@PathVariable  Integer idMejorEjecucion){
		
		
		
		return "/mejorEjecucion/detalles";
		
	}
	
	@RequestMapping(value="/mejorEjecucion/getByIdMejorEjecucion",method=RequestMethod.POST)
	public @ResponseBody Set<DocumentoVO> property(@RequestBody Integer idMEjorEjecucion){
		
		
		
		return documentoService.getDocumentoByIdMejorEjecucion(idMEjorEjecucion);
		
	}
	
	
	@RequestMapping(value="/mejorEjecucion/guardar",method=RequestMethod.POST)
	public @ResponseBody DocumentoVO  guardar(@RequestParam("file") MultipartFile file,@RequestParam("idMejorEjecucion") Integer idMejorEjecucion){
		
		DocumentoVO documento = new DocumentoVO();
		documento.setIdMejorEjecucion(idMejorEjecucion);
		
		Authentication auth = SecurityContextHolder.getContext().getAuthentication();
		if (!(auth instanceof AnonymousAuthenticationToken)) {
			UserDetails userDetail = (UserDetails) auth.getPrincipal();
			SecurityUser  usuario = cuentaUsuarioServiceImpl.getUserAttempts(userDetail.getUsername());
			documento.setIdUsuarioSubio(usuario.getId());

		}
		
		
		MejorEjecucionVO mejorEjecucion  = mejorEjecucionService.getByIdPortafolioMovimiento(idMejorEjecucion);
	
		documento.setNombre(file.getOriginalFilename());
		documento.setRuta("/MejorEjecucion/"+formato.format(mejorEjecucion.getMejorEjecucionPK().getFechaOperacion())+"/"+mejorEjecucion.getMejorEjecucionPK().getiDcrims()+"/");
		documento.setTipoDocumento(0);
		documento.setFechaCreacion(new Date());
		
		
		return documentoService.guardarDocumento(documento);
		
	}
	
	
	@RequestMapping(value="/mejorEjecucion/descargarArchivoJustificante",method=RequestMethod.POST)
	public @ResponseBody void  descargarArchivoJustificante(@RequestBody DocumentoVO documento ,HttpServletResponse response){
		
	
		
		InputStream in = null;
		OutputStream out;
		
		
		
		
			try {
				out = response.getOutputStream();
				//in = dropBoxService.downloadDocumento(documento.getRuta()+documento.getNombre());
				
				IOUtils.copy(in,out);
				in.close();
				out.close();
				
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
				
	}
	
	

	@RequestMapping(value = "/mejorEjecucion/obtenerPortafolio", method = RequestMethod.POST)
	public @ResponseBody Object obtenerPorFecha(@RequestBody String fecha) throws ParseException {

		return reporteService.getMejorEjecucion(formato.parse(fecha));
	}

	@RequestMapping(value = "/mejorEjecucion/generarReporte", method = RequestMethod.POST)
	public void obtenerGenerarReporte(@RequestBody String fecha, HttpServletResponse response)
			throws ParseException, IOException {

		byte[] fileInputStream = reporteService.generarReportt(formato.parse(fecha));

		OutputStream os = response.getOutputStream();

		os.write(fileInputStream);
		os.close();

	}

	//@Scheduled(cron = cronReporteDiario)
	public void generarReporteFinDeDia() {
		
		Date dia = new Date();
		try{
			
			byte[] fileInputStream = reporteService.generarReportt(dia);

//			dropBoxService.upload2dropBox(fileInputStream,
//					loadProperties.getProperty("config", "config.dropBoxReporteDiario"), formato.format(dia) + ".xlsx");
			
		}catch(Exception e){
			LOGGER.error(e.toString());
		}
			

	

	}

}
 