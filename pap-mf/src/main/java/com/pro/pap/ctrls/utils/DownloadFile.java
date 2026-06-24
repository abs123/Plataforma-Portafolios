package com.pro.pap.ctrls.utils;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import javax.servlet.ServletException;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class DownloadFile {

	private final static Logger LOGGER = LoggerFactory.getLogger(DownloadFile.class);
	
//	@ResponseStatus(HttpStatus.OK)
//    @RequestMapping(value = "/download/generic/file", method = RequestMethod.GET)
	public void downloadFile(@RequestParam("dwnlddir") String dwnlddir, @RequestParam("dwnldfile") String dwnldfile, @RequestParam("dwnldtype") String dwnldtype, HttpServletResponse response) throws ServletException, IOException {
		
		ServletOutputStream  os = response.getOutputStream();
		String contentType = "text/plain";
		
		try{
			dwnlddir = "C:/appfiles/2015/DICIEMBRE/FANVIT1/Proceso/";
			
			Path path = Paths.get(dwnlddir + dwnldfile);
			Files.copy(path, os);
			
			switch(dwnldtype){
			case "xls":
				contentType = "application/octet-stream";
				break;
			case "csv":
				contentType = "application/octet-stream";
				break;
			default:
				contentType = "text/plain";
				break;
			}
			response.setContentType(contentType);
			response.setHeader("Content-Disposition", "attachment; filename=" + dwnldfile);
			
//			os.write(bin);
			os.close();
		
		}catch(Exception e){
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			os.print("Hubo un error en la operacion. Contacte al area de soporte.");
			LOGGER.error("", e);
		}

	}
	
	public static byte[] getFileToBytes(String dir, String file) throws Exception{
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		Path path = Paths.get(dir + file);
		Files.copy(path, baos);
		baos.close();
		return baos.toByteArray();
	}
	
}
