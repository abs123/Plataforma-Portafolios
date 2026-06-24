package com.pro.pap.ctrls.cuenta;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.pro.pap.mercados.service.AsientoCovafService;
import com.pro.pap.mercados.service.EstatusAsientoService;
import com.pro.pap.mercados.service.SecurityUserService;
import com.pro.pap.mercados.vo.AsientoCovafVO;
import com.pro.pap.mercados.vo.EstatusAsientoVO;
import com.pro.pap.mercados.vo.SecurityUserVO;

@RestController
public class AsientoCovafRestController {

	private final static Logger LOGGER = LoggerFactory.getLogger(AsientoCovafRestController.class);
	
	@Autowired
	AsientoCovafService asientoCovafService; 
	
	@Autowired
	SecurityUserService securityUserService;

	@Autowired
	EstatusAsientoService estatusAsientoService;

//	@RequestMapping(value = "/getAsientoCovaf/{itemsPerPage}/{pagenumber}/{fecha}/{estatus}/{usuario}" )
	@RequestMapping(value = "/getAsientoCovaf" )	
	public @ResponseBody Map<String, Object> getAsientoCovaf(
			@RequestParam("itemsPerPage") long itemsPerPage, 
			@RequestParam("pagenumber") long pagenumber, 
			@RequestParam("fecha") Date fecha, 
			@RequestParam("estatus") Integer estatus, 
			@RequestParam("usuario") Integer usuario) {		
		Map<String, Object> respuesta = new HashMap<String, Object>();
		LOGGER.info("Fetching listLog with itemsPerPage " + itemsPerPage + " pagenumber " + pagenumber);
		LOGGER.info("fecha:" + fecha + " estatus:" + estatus + " usuario:" + usuario);

		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("itemsPerPage", itemsPerPage);
		parametros.put("pageNumber", pagenumber);
		if(fecha != null ){
			
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String fechas = sdf.format(fecha);
			LOGGER.info("fechas " + fechas );
			if(!fechas.equals("1970-02-01"))	
			parametros.put("fecha", fechas);

		}
		
		if(estatus > 0  ){
			parametros.put("estatus", estatus);
		}
		
		if(usuario > 0 ){
			parametros.put("usuario", usuario);
		}
		
		List<AsientoCovafVO> listaCuenta = asientoCovafService.buscar(parametros);
		
		for(AsientoCovafVO asientoCovafVO: listaCuenta ){
			asientoCovafVO.setCuentaINFONAVIT(asientoCovafVO.getCuentaINFONAVIT());
			asientoCovafVO.setCuentaINFONAVITG(asientoCovafVO.getCuentaINFONAVITG());
			asientoCovafVO.setCuentaCOVAF(asientoCovafVO.getCuentaCOVAF());
			asientoCovafVO.setCuentaCOVAFG(asientoCovafVO.getCuentaCOVAFG());
		}
		
		respuesta.put("data",listaCuenta);
		respuesta.put("total_count",asientoCovafService.contar(parametros));
		return respuesta;
	}
	

    @RequestMapping(value = "/getUsuarios")
    public ResponseEntity<List<SecurityUserVO>> listAllUsers() {
        List<SecurityUserVO> users = securityUserService.buscarTodos();
        users.add(0, new SecurityUserVO(0, "Todos"));
        if(users.isEmpty()){
            return new ResponseEntity<List<SecurityUserVO>>(HttpStatus.NO_CONTENT);//You many decide to return HttpStatus.NOT_FOUND
        }
        return new ResponseEntity<List<SecurityUserVO>>(users, HttpStatus.OK);
    }

    @RequestMapping(value = "/getEstatusAsiento")
    public ResponseEntity<List<EstatusAsientoVO>> getEstatusAsiento() {
        List<EstatusAsientoVO> estatuss = estatusAsientoService.buscarTodos();
        estatuss.add(0, new EstatusAsientoVO(0, "Todos"));
        if(estatuss.isEmpty()){
            return new ResponseEntity<List<EstatusAsientoVO>>(HttpStatus.NO_CONTENT);//You many decide to return HttpStatus.NOT_FOUND
        }
        return new ResponseEntity<List<EstatusAsientoVO>>(estatuss, HttpStatus.OK);
    }
	

}