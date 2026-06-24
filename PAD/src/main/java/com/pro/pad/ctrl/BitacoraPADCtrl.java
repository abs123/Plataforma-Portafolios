package com.pro.pad.ctrl;


import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.pad.service.BitacoraPADService;
import com.pro.pad.vo.BitacoraPADVO;
@Controller
public class BitacoraPADCtrl {

	@RequestMapping("bitacora")
	public String archivo() throws Exception {
		return "pad/bitacora";
	}
	@Autowired 
	private BitacoraPADService bitacoraPADService  ;
	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(BitacoraPADCtrl.class);
	
	@RequestMapping(value = "/obtenerBitacora", method = RequestMethod.POST)
	public @ResponseBody List<BitacoraPADVO> listaBitacora(@RequestBody BitacoraPADVO bitacoraPADVO){
		logger.info("Entro controller: " + bitacoraPADVO.getFecha() );
		return bitacoraPADService.obtenerBitacora(bitacoraPADVO.getFecha());

	}

	
	@RequestMapping(value="/eliminarBitacoraPAD", method = RequestMethod.GET)
	public void eliminar() {
		BitacoraPADVO bitacoraVO  = new BitacoraPADVO();
		bitacoraVO.setIdUsuario(10);
		bitacoraPADService.eliminar(bitacoraVO);

	}
	
	/**
	 * METODO PARA PAGINADO 
	 * @param bitacoraPADVO
	 * @return
	 */
	@RequestMapping("/ejecutarQuery")
	public @ResponseBody Map<String, Object> ejecutarQuery(@RequestBody BitacoraPADVO bitacoraPADVO) {
		logger.info("entra");
		Integer totalItems = bitacoraPADService.obtenerTotalRegistros(bitacoraPADVO);
		Map <String, Object> mapa = new HashMap<String,Object>();
		mapa.put("totalItems", totalItems);
		return mapa;
	}
	

}
