package com.pro.pap.ctrls.mejorEjecucion;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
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
import com.pro.pap.mercados.service.BitacoraOperacionesService;
import com.pro.pap.mercados.vo.ArchivoMejorEjecucionVO;
import com.pro.pap.mercados.vo.BitacoraOperacionesVO;
import com.pro.pap.mercados.vo.ComentariosMejorEjecucionVO;
import com.pro.pap.mercados.vo.Conciliacion;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

@Controller

public class BitacoraOperacionesConsultaCtrl {

	@Autowired
	BitacoraOperacionesService bitacoraOperacionesService;
	
	@Autowired
	FtpServiceBase ftpServiceBase;

	private static final Logger LOGGER = LoggerFactory.getLogger(BitacoraOperacionesConsultaCtrl.class);

	@RequestMapping("/bitacora_operaciones_consulta")
	public String bitacoraOperacionesConsulta() throws Exception {
		return "bitacoraOperacionesConsulta";
	}



	

	/**
	 * Obtener orden
	 * @param portafolioMovimientoVO
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerBitacoraOperacionesConsulta", method = RequestMethod.POST)
	public @ResponseBody BitacoraOperacionesVO obtenerBitacoraOperaciones(@RequestBody BitacoraOperacionesVO bitacoraOperacionesVO){
		LOGGER.info("entra consulta orden usuario consulta -->: " + bitacoraOperacionesVO.getIdOrdenCrims() );
		
		return	bitacoraOperacionesService.obtenerOperacion(bitacoraOperacionesVO.getIdOrdenCrims());

	}


	
}
