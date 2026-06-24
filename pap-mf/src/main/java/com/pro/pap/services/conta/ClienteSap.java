package com.pro.pap.services.conta;

import com.sap.document.sap.rfc.functions6_0.ZFISIMULAPOLIZAPROASS;
import com.sap.document.sap.rfc.functions6_0.ZFISIMULAPOLIZAPROASSResponse;

import mx.org.infonavit.fanvit.sndsimulapoliza6_0.SISimulaPolizaSO;
import mx.org.infonavit.fanvit.sndsimulapoliza6_0.SISimulaPolizaSOService;

public class ClienteSap {
	
	 public static void main(String[] args) {
	        // Crear una instancia del servicio
	        SISimulaPolizaSOService service = new SISimulaPolizaSOService();

	        // Obtener el puerto (implementación del servicio)
	        SISimulaPolizaSO port = service.getHTTPPort();

	        // Crear un objeto de solicitud
	        ZFISIMULAPOLIZAPROASS request = new ZFISIMULAPOLIZAPROASS();
	        // Configurar valores en la solicitud (rellena según los campos requeridos)
	        // request.setCampo1(...);
	        // request.setCampo2(...);

	        try {
	            // Llamar al servicio
	            ZFISIMULAPOLIZAPROASSResponse response = port.siSimulaPolizaSO(request);

	            // Procesar la respuesta
	            System.out.println("Respuesta del servicio: " + response);
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }
	

}
