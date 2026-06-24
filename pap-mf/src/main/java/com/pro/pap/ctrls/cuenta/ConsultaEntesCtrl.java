package com.pro.pap.ctrls.cuenta;


import java.util.List;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.SessionAttributes;

import com.pro.pap.mercados.service.CatalogoEntesNafinService;
import com.pro.pap.mercados.service.MapeoCuentasCovafNafinService;
import com.pro.pap.mercados.service.MatrizDispersionService;
import com.pro.pap.mercados.vo.CatalogoEntesNafinVO;
import com.pro.pap.mercados.vo.MapeoCuentasCovafNafinVO;
import com.pro.pap.mercados.vo.MatrizDispersionVO;

@Controller
@SessionAttributes("AttrUserName")
public class ConsultaEntesCtrl {
	@Autowired
	CatalogoEntesNafinService consultaEntesService;

	@Autowired 
	MapeoCuentasCovafNafinService mapeoCuentasCovafNafinService;
	
	@Autowired
	MatrizDispersionService matrizDispersionService;
	
	@Autowired
	CatalogoEntesNafinService catalogoEntesNafinService;

	private static final Logger LOGGER = LoggerFactory.getLogger(ConsultaEntesCtrl.class);

	@RequestMapping("/consulta_entes")
	public String reporteOperacioneEfectivo() throws Exception {
		return "consultaEntes";
	}
	
	@RequestMapping("/consulta_tipo_entes")
	public String tipoEntes() throws Exception {
		return "consultaTipoEntes";
	}
	
	
	
	
	

	/**
	 * Consulta de entes cargo 
	 * @param matrizDispersionVO
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerCatologoEntesNafinCargo", method = RequestMethod.POST)
	public @ResponseBody List<CatalogoEntesNafinVO> obtenerCatalogoEntesCargo(@RequestBody MatrizDispersionVO matrizDispersionVO){
		LOGGER.info("entra controller catologo de entes nafin cargo: " + matrizDispersionVO );
		return	consultaEntesService.obtenerCatalogEntesNafinCargo(matrizDispersionVO);

	}
	
	/**
	 * Consulta de entes abono 
	 * @param matrizDispersionVO
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerCatologoEntesNafinAbono", method = RequestMethod.POST)
	public @ResponseBody List<CatalogoEntesNafinVO> obtenerCatalogoEntesAbono(@RequestBody MatrizDispersionVO matrizDispersionVO){
		LOGGER.info("entra controller catologo de entes nafin abono #####" + matrizDispersionVO );
		return	consultaEntesService.obtenerCatalogEntesNafinAbono(matrizDispersionVO);

	}
	
	
	/**
	 * Consulta para obtener el mapeo de cuentas covaf 
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerMapeoCuentasCovaf", method = RequestMethod.POST)
	public @ResponseBody List<MapeoCuentasCovafNafinVO> obtenerMapeoCuentasCovaf(){
		LOGGER.info("entraa controller #####");
		return	mapeoCuentasCovafNafinService.obtenerMapeoCuentasCovafNafin();

	}
	
	
	/**
	 * Consulta para obtener el mapeo de cuentas covaf  abono 
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerMapeoCuentasCovafAbono", method = RequestMethod.POST)
	public @ResponseBody List<MapeoCuentasCovafNafinVO> obtenerMapeoCuentasCovafAbono(){
		LOGGER.info("entra controller mapeo cuentas covaf abono #####");
		return	mapeoCuentasCovafNafinService.obtenerMapeoCuentasCovafNafin();

	}
	
	
	
	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerMatrizDispersion", method = RequestMethod.POST)
	public @ResponseBody List<MatrizDispersionVO> obtenerMatrizDispersion(@RequestBody MatrizDispersionVO matrizDispersionVO){
		LOGGER.info("entraa controller #####" +matrizDispersionVO );
		return	matrizDispersionService.obtenerMatrizDispersion(matrizDispersionVO);

	}
	
	
	
	/**
	 * Metodo para guardar en MapeoCuentasCovafNafin
	 * @param mapeoCuentasCovafNafinVO
	 * @param session
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/guardarMapeoCuentasCovaf", method = RequestMethod.POST)
	public @ResponseBody MapeoCuentasCovafNafinVO guardar(@RequestBody MapeoCuentasCovafNafinVO mapeoCuentasCovafNafinVO){
		LOGGER.info("Entro a guardar" + mapeoCuentasCovafNafinVO.toString());
		boolean respuesta = mapeoCuentasCovafNafinService.guardar(mapeoCuentasCovafNafinVO);
		LOGGER.info("respuesta:" + respuesta );
		mapeoCuentasCovafNafinVO.setErrorDescripcion(respuesta ? "" :"error");
		return mapeoCuentasCovafNafinVO;
	}
	
	
	/**
	 * Metodo para guardar en MatrizDispersion
	 * @param matrizDispersionVO
	 * @param session
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/guardarMatrizDispersion", method = RequestMethod.POST)
	public @ResponseBody MatrizDispersionVO guardar(@RequestBody MatrizDispersionVO matrizDispersionVO){
		LOGGER.info("Entro a guardar" + matrizDispersionVO.toString());
		boolean respuesta = matrizDispersionService.guardar(matrizDispersionVO);
		LOGGER.info("respuesta:" + respuesta );
		matrizDispersionVO.setErrorDescripcion(respuesta ? "" :"error");
		return matrizDispersionVO;
	}
	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/guardarCatalogoEntesCargo", method = RequestMethod.POST)
	public @ResponseBody CatalogoEntesNafinVO guardar(@RequestBody CatalogoEntesNafinVO catalogoEntesNafinVO){
		LOGGER.info("Entro a guardar catalogo entes cargo" + catalogoEntesNafinVO.toString());
		boolean respuesta = catalogoEntesNafinService.guardar(catalogoEntesNafinVO);
		LOGGER.info("respuesta:" + respuesta );
		catalogoEntesNafinVO.setErrorDescripcion(respuesta ? "":"error");
		return catalogoEntesNafinVO;
	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/guardarCatalogoEntesAbono", method = RequestMethod.POST)
	public @ResponseBody CatalogoEntesNafinVO guardarEntesAbono(@RequestBody CatalogoEntesNafinVO catalogoEntesNafinVO){
		LOGGER.info("Entro a guardar catalogo entes" + catalogoEntesNafinVO.toString());
		boolean respuesta = catalogoEntesNafinService.guardar(catalogoEntesNafinVO);
		LOGGER.info("respuesta:" + respuesta );
		catalogoEntesNafinVO.setErrorDescripcion(respuesta ? "":"error");
		return catalogoEntesNafinVO;
	}
	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerEntesNafinProveedor", method = RequestMethod.POST)
	public @ResponseBody List<CatalogoEntesNafinVO> obtenerEntesProveedor(){
		LOGGER.info("-->Consulta controller:");
		return	consultaEntesService.obtenerEntesNafin();

	}
	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerEntesNafinPatrimonio", method = RequestMethod.POST)
	public @ResponseBody List<CatalogoEntesNafinVO> obtenerEntesPatrimonio(){
		LOGGER.info("-->Consulta controller:");
		return	consultaEntesService.obtenerEntesNafin();

	}
	
	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerEntesNafinCargo", method = RequestMethod.POST)
	public @ResponseBody List<CatalogoEntesNafinVO> obtenerEntesCargo(){
		LOGGER.info("-->Consulta controller:");
		return	consultaEntesService.obtenerEntesNafin();

	}
	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerEntesNafinAbono", method = RequestMethod.POST)
	public @ResponseBody List<CatalogoEntesNafinVO> obtenerEntesAbono(){
		LOGGER.info("-->Consulta controller:");
		return	consultaEntesService.obtenerEntesNafin();

	}
	
	
	
	
	/**
	 * Buscar en matriz dispersion por concepto,tipo de ente y ente
	 * @param matrizDispersionVO
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/buscarMatrizDispersion", method = RequestMethod.POST)
	public @ResponseBody List<MatrizDispersionVO> buscarMatrizDispersion(@RequestBody MatrizDispersionVO matrizDispersionVO){
		LOGGER.info("entraa controller #####");
		return	matrizDispersionService.buscarMatrizDispersion(matrizDispersionVO);

	}
	
	/***
	 * Buscar en mapeo cuentas covaf nafin con los datos de matriz de disperison 
	 * @param matrizDispersionVO
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/buscarMapeoCuentasCovaf", method = RequestMethod.POST)
	public @ResponseBody List<MapeoCuentasCovafNafinVO> obtenerMapeoCuentasCovaf(@RequestBody MatrizDispersionVO matrizDispersionVO){
		LOGGER.info("entraa controller buscar en mapeo");
		return	mapeoCuentasCovafNafinService.buscarMapeoCuentasCovafNafin(matrizDispersionVO);

	}
	
	
	/**
	 *  Buscar en matriz dispersion por concepto,tipo de ente y ente para entes patrimonio
	 * @param matrizDispersionVO
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/buscarMatrizDispersionPatrimonio", method = RequestMethod.POST)
	public @ResponseBody List<MatrizDispersionVO> buscarMatrizDispersionPatrimonio(@RequestBody MatrizDispersionVO matrizDispersionVO){
		LOGGER.info("entraa controller #####");
		return	matrizDispersionService.buscarMatrizDispersion(matrizDispersionVO);

	}




}
