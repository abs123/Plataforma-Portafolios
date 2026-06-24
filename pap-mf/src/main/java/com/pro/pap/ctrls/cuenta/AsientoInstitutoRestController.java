package com.pro.pap.ctrls.cuenta;

import java.text.SimpleDateFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.pro.pap.mercados.service.AsientosInstitutoReglasService;
import com.pro.pap.mercados.service.EstatusClasificacionService;
import com.pro.pap.mercados.vo.AsientosInstitutoReglasVO;

@RestController
public class AsientoInstitutoRestController {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(AsientoInstitutoRestController.class);
	
	@Autowired
	AsientosInstitutoReglasService asientosInstitutoReglasService; 

	@Autowired
	EstatusClasificacionService estatusClasificacionService;

	@RequestMapping(value = "/getAsientoInstituto" )	
	public @ResponseBody Map<String, Object> getAsientoInstituto(@RequestBody AsientosInstitutoReglasVO asientoVO) {		
		Map<String, Object> respuesta = new HashMap<String, Object>();
		LOGGER.info("Fetching listLog with itemsPerPage " + asientoVO.getItemsPerPage() + " pagenumber " + asientoVO.getPagenumber());
		LOGGER.info("fecha:" + asientoVO.getFecha() );

		Map<String, Object> parametros = new HashMap<String, Object>();
		parametros.put("itemsPerPage", asientoVO.getItemsPerPage());
		parametros.put("pageNumber", asientoVO.getPagenumber());
		
		if(asientoVO.getFecha() != null){

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String fechas = sdf.format(asientoVO.getFecha());
			LOGGER.info("fechas " + fechas );
			if(!fechas.equals("1970-02-01"))	
				parametros.put("fecha", fechas);

		}

		parametros.put("descripcion", asientoVO.getDescripcion() != null ? asientoVO.getDescripcion() : null);
		parametros.put("opcnF", asientoVO.getOpcnF() != null ? asientoVO.getOpcnF() : null);
		
		parametros.put("mayorCovaf", asientoVO.getMayor() != null ? asientoVO.getMayor() : null);
		parametros.put("n2", asientoVO.getN2() != null ? asientoVO.getN2() : null);
		parametros.put("n3", asientoVO.getN3() != null ? asientoVO.getN3() : null);
		parametros.put("n4", asientoVO.getN4() != null ? asientoVO.getN4() : null);
		parametros.put("n5", asientoVO.getN5() != null ? asientoVO.getN5() : null);
		parametros.put("n6", asientoVO.getN6() != null ? asientoVO.getN6() : null);

		parametros.put("mayorInfonavit", asientoVO.getMayorF() != null ? asientoVO.getMayorF() : null);
		parametros.put("s1", asientoVO.getS1() != null ? asientoVO.getS1() : null);
		parametros.put("s2", asientoVO.getS2() != null ? asientoVO.getS2() : null);
		parametros.put("s3", asientoVO.getS3() != null ? asientoVO.getS3() : null);
		parametros.put("s4", asientoVO.getS4() != null ? asientoVO.getS4() : null);

		List<AsientosInstitutoReglasVO> listaCuenta = asientosInstitutoReglasService.buscar(parametros);
		respuesta.put("data",listaCuenta);
		respuesta.put("total_count",asientosInstitutoReglasService.contar(parametros));
		return respuesta;
	}

}