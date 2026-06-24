package com.pro.pap.ctrls.concilBancaria;

import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import com.pro.base.LoadProperties;
import com.pro.calculadoras.service.impl.ExcelResumenImpl;
import com.pro.email.service.EmailService;
import com.pro.pap.mercados.service.BitacoraConciliacionBancariaService;
import com.pro.pap.mercados.vo.BitacoraConciliacionBancariaVO;

@Controller

public class ConciliacionBancariaCtrl {
	private final static Logger LOGGER = LoggerFactory.getLogger(ConciliacionBancariaCtrl.class);

	private SimpleDateFormat sd  =  new SimpleDateFormat("yyyy-MM-dd");

	@Autowired
	private ExcelResumenImpl excelResumenService;

	@Autowired
	private BitacoraConciliacionBancariaService bitacoraConciliacionBancariaService;

	@Autowired
	@Qualifier(value="emailService")
	private EmailService emailService;

	@Autowired
	private LoadProperties loadProperties;

	@RequestMapping(value="/conciliacionBancaria")
	public String generarConciliacionBancaria() {
		return "conciliacion/conciliacionBancaria";
	}
	
	@RequestMapping(value="/conciliacionBancariaNew")
	public String generarConciliacionBancariaNew() {
		return "conciliacion/conciliacionBancariaNew";
	}
	
	
	@RequestMapping(value="/conciliacionBancariaBitacora")
	public String generarConciliacionBancariaBitacora() {
		return "conciliacion/conciliacionBancariaBitacora";
	}	

	@RequestMapping(value="/getTable")
	public @ResponseBody Map<String,Object> getTable(@RequestBody BitacoraConciliacionBancariaVO bitacoraConciliacionBancaria){

		Map<String,Object> filtro = new HashMap<String,Object>();


		filtro.put("rows", 10);
		filtro.put("indice", bitacoraConciliacionBancaria.getPage()!=null?bitacoraConciliacionBancaria.getPage():0);

		filtro.put("filtrar",  true);

		filtro.put("order", " fecha_archivo DESC ");  

		if (bitacoraConciliacionBancaria.getsFechaArchivo() != null) {
			if (!bitacoraConciliacionBancaria.getsFechaArchivo().contentEquals("")) {
				filtro.put("fecha_archivo", bitacoraConciliacionBancaria.getsFechaArchivo());
			}
		}
		if (bitacoraConciliacionBancaria.getsFechaModificacion() != null) {
			if (!bitacoraConciliacionBancaria.getsFechaModificacion().contentEquals("")) {
				filtro.put("fecha_modificacion", bitacoraConciliacionBancaria.getsFechaModificacion());
			}
		}
		if(bitacoraConciliacionBancaria.isEstatus()!=null) { filtro.put("estatus", bitacoraConciliacionBancaria.isEstatus()!=false?1:0);}; 
		if(bitacoraConciliacionBancaria.getConciliacionBancaria()!=null) {filtro.put("conciliacion_bancaria", bitacoraConciliacionBancaria.getConciliacionBancaria());}
		if(bitacoraConciliacionBancaria.getDocumentosBa()!=null) {filtro.put("documentos_ba", bitacoraConciliacionBancaria.getDocumentosBa());}
		if(bitacoraConciliacionBancaria.getUsuarioModifica()!=null) {filtro.put("usuario_modifica", bitacoraConciliacionBancaria.getUsuarioModifica());}



		return bitacoraConciliacionBancariaService.getByRango(filtro);
	}

	@RequestMapping(value="/generarConciliacion",method=RequestMethod.POST)
	public @ResponseBody void generarConciliacion(@RequestParam(value="file1",required=false) MultipartFile file1,@RequestParam(value="file2",required=false) 
	MultipartFile file2,@RequestParam("file3") MultipartFile file3,@RequestParam("fecha") String fecha,@RequestParam("desc") String desc
	,HttpServletResponse res,HttpServletRequest req) throws Exception {

		LOGGER.info("Archivo listas Ba...Procesando");
		SimpleDateFormat dfH = new SimpleDateFormat("yyyy-MM-dd");
		boolean pro = excelResumenService.listaBa(file3.getInputStream(), dfH.parse(fecha));
		String FILE_NAMEBA = loadProperties.getProperty("resumen", "file.nameBa");
		String SRC_PATH = loadProperties.getProperty("resumen", "sftp.path");
		
		if (pro == true) {

			InputStream in =excelResumenService.resumenListasBA(fecha, fecha);

			byte[] buffer = new byte[1024];
			int len = in.read(buffer);
			while (len != -1) {
				res.getOutputStream().write(buffer, 0, len);
				len = in.read(buffer);

			}
			HttpSession session = req.getSession();
			String user = (String)session.getAttribute("AttrUserName");
			System.out.println(user);

			BitacoraConciliacionBancariaVO bitacoraConciliacionBancariaVO = bitacoraConciliacionBancariaService.getById(sd.parse(fecha));


			if(bitacoraConciliacionBancariaVO==null) {
				bitacoraConciliacionBancariaVO = new BitacoraConciliacionBancariaVO();
				bitacoraConciliacionBancariaVO.setFechaArchivo(sd.parse(fecha));
				bitacoraConciliacionBancariaVO.setFechaModificacion(new Date());
				bitacoraConciliacionBancariaVO.setEstatus(true);
				bitacoraConciliacionBancariaVO.setDocumentosBa(SRC_PATH+fecha + "_" + FILE_NAMEBA);//ba
				bitacoraConciliacionBancariaVO.setUsuarioModifica(user);

			}

			bitacoraConciliacionBancariaVO.setFechaArchivo(sd.parse(fecha));
			bitacoraConciliacionBancariaVO.setEstatus(true);
			bitacoraConciliacionBancariaVO.setDocumentosBa(SRC_PATH+fecha + "_" + FILE_NAMEBA); // ba
			bitacoraConciliacionBancariaVO.setUsuarioModifica(user);


			bitacoraConciliacionBancariaService.guardar(bitacoraConciliacionBancariaVO);

			Map<String, String> mapaParametros = new HashMap<String, String>();
			mapaParametros.put("fecha", fecha);
			mapaParametros.put("tipoLista", "Listas BA");
			mapaParametros.put("msg", "correctamente");
			emailService.setDataE("CONCILIACION_BANCARIA", mapaParametros, "", "");
			emailService.run();
		}



	}

	@RequestMapping(value = "/generarConciliacion2", method = RequestMethod.POST)
	public @ResponseBody void generarConciliacion2(@RequestParam("file1") MultipartFile file1,
			@RequestParam(value="file2",required=false) MultipartFile file2 , @RequestParam(value="file3",required=false) MultipartFile file3,
			@RequestParam("fecha") String fecha, @RequestParam("fecha1") String fecha1,
			@RequestParam("desc") String desc, @RequestParam("compensar") Boolean compensar, HttpServletResponse res,HttpServletRequest req) throws Exception {

		System.out.println("" + fecha);
		System.out.println("" + fecha1);
		System.out.println("" + compensar);
		SimpleDateFormat dfH = new SimpleDateFormat("yyyy-MM-dd");

		LOGGER.info("Archivo listas individuales...Procesando");	
		boolean pro = excelResumenService.listasIndividuales(file1.getInputStream(), dfH.parse(fecha));
		
		String FILE_NAME = loadProperties.getProperty("resumen", "file.name");
		String SRC_PATH = loadProperties.getProperty("resumen", "sftp.path");

		if (pro == true) {

			InputStream in = excelResumenService.resumenListasIndividuales(fecha, fecha1, desc, fecha, compensar);

			byte[] buffer = new byte[1024];
			int len = in.read(buffer);
			while (len != -1) {
				res.getOutputStream().write(buffer, 0, len);
				len = in.read(buffer);
			}
			HttpSession session = req.getSession();
			String 	user = (String)session.getAttribute("AttrUserName");
			System.out.println(user);

			BitacoraConciliacionBancariaVO bitacoraConciliacionBancariaVO = bitacoraConciliacionBancariaService.getById(sd.parse(fecha));


			if(bitacoraConciliacionBancariaVO==null) {
				bitacoraConciliacionBancariaVO = new BitacoraConciliacionBancariaVO();
				bitacoraConciliacionBancariaVO.setFechaArchivo(sd.parse(fecha));
				bitacoraConciliacionBancariaVO.setFechaModificacion(new Date());
				bitacoraConciliacionBancariaVO.setEstatus(pro);
				bitacoraConciliacionBancariaVO.setConciliacionBancaria(SRC_PATH+fecha + "_" + FILE_NAME);//ba
				bitacoraConciliacionBancariaVO.setUsuarioModifica(user);

			}

			bitacoraConciliacionBancariaVO.setFechaArchivo(sd.parse(fecha));
			bitacoraConciliacionBancariaVO.setEstatus(pro);
			bitacoraConciliacionBancariaVO.setConciliacionBancaria(SRC_PATH+fecha + "_" + FILE_NAME); // ba
			bitacoraConciliacionBancariaVO.setUsuarioModifica(user);


			bitacoraConciliacionBancariaService.guardar(bitacoraConciliacionBancariaVO);

			Map<String, String> mapaParametros = new HashMap<String, String>();
			mapaParametros.put("fecha", fecha);
			mapaParametros.put("tipoLista", "Listas Individuales");
			mapaParametros.put("msg", "correctamente");
			emailService.setDataE("CONCILIACION_BANCARIA", mapaParametros, "", "");
			emailService.run();
		}

	}

	@RequestMapping(value = "/bitacora", method = RequestMethod.POST)
	public @ResponseBody void descargaDocumentoBitacora(@RequestParam("ruta") String ruta ,HttpServletResponse response)throws Exception{



		LOGGER.info("INICIA BITACORA DEL ARCHIVO: "+ ruta);	
		InputStream downloadFile = null;

//		try {			
//			//downloadFile = sftpService.descargaArchivoActual(ruta);
//
//			if(downloadFile==null) {
//				LOGGER.info("NO HAY BITACORA DEL ARCHIVO: "+ ruta);	
//			}
//		} 
//
//		catch (IOException e) { 
//			LOGGER.info("NO HAY BITACORA DEL ARCHIVO: "+ ruta);
//		}

		byte[] buffer = new byte[1024];
		int len = downloadFile.read(buffer);
		while (len != -1) {
			response.getOutputStream().write(buffer, 0, len);
			len = downloadFile.read(buffer);
		}


	}

	@RequestMapping(value = "/cuenta", method = RequestMethod.POST)
	public @ResponseBody void cuentas(@RequestParam("file2") MultipartFile file2,
			@RequestParam(value="file1",required=false) MultipartFile file1 , @RequestParam(value="file3",required=false) MultipartFile file3,
			HttpServletResponse res) throws Exception {

		LOGGER.info("ACTUALIZAR CUENTAS CONTABLES");

		boolean cuenta = excelResumenService.cuentasContablesExcel(file2.getInputStream()); 	

		if(cuenta==true) {
			LOGGER.info("CUENTAS CONTABLES ACTUALIZADAS");
		} else {
			LOGGER.info("ERROR AL ACTUALIZAR CUUENTAS CONTABLES");
		}


	}
}

