package com.pro.base.ctrl;

import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import com.pro.base.service.BitacoraActividadService;

@Controller
public class LogController {
	@Autowired
	BitacoraActividadService bitacoraActividadesService;
	
	@RequestMapping("/api/logDownload")
    public ResponseEntity<Void> logDownload(@RequestBody Map<String, String> request) {
        String fileName = request.get("fileName");
                
        bitacoraActividadesService.insertaBitacoraActividadDespues(27, "Descarga_archivo", fileName);
        	
        return ResponseEntity.ok().build();
    }
	
	

}
