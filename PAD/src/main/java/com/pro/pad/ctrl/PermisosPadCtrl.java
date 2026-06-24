package com.pro.pad.ctrl;


import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.pad.service.PermisosPADService;
import com.pro.pad.vo.PermisosPadVO;
@Controller
public class PermisosPadCtrl {
	
	@RequestMapping("permisosPAD")
	public String archivo() throws Exception {
		return "pad/permisosPAD";
	}

	@Autowired 
	private PermisosPADService permisosPADService;
	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(PermisosPadCtrl.class);

	
	/**
	 * Metodo para obtener los usuarios con permisos activos
	 * @param permisosPADVO
	 * @return
	 */
	@RequestMapping(value="/obtenerUsuarioPermisos", method = RequestMethod.POST)
	public @ResponseBody List<PermisosPadVO> obtenerUsuarioPermisos() {
		logger.info("Entro Permisos PAD "); 
		return permisosPADService.obtenerUsuarioPermisos();
	}
	
	/**
	 * Metodo para obtener la lista de archivos por usuario
	 * @param permisosPADVO
	 * @return
	 */
	@RequestMapping(value="/obtenerArchivosUsuarioPermisos", method = RequestMethod.POST)
	public @ResponseBody List<PermisosPadVO> obtenerArchivosUsuarioPermisos(@RequestBody PermisosPadVO permisosPadVO) {
		logger.info("Entro Archivos Permisos PAD " );
		logger.info("usuario: " + permisosPadVO.getUserName());
		return permisosPADService.obtenerArchivosUsuarioPermisos(permisosPadVO.getUserName());
		
	}
	
	/***
	 * Metodo para guardar en usuario_permisos
	 * @param permisosPadVO
	 * @param session
	 * @return
	 */
	@RequestMapping (value="/guardarUsuarioPermisos",method = RequestMethod.POST )
	public @ResponseBody PermisosPadVO guardar (@RequestBody PermisosPadVO permisosPadVO) {
		
		logger.info("Usuario VO: " + permisosPadVO.getUserName());
		logger.info("idPermiso: " + permisosPadVO.getIdPermiso());
		logger.info("idArchivo: " + permisosPadVO.getIdArchivo());
		
		permisosPadVO.setUserName(permisosPadVO.getUserName());
		permisosPadVO.setIdPermiso(permisosPadVO.getIdPermiso());
		permisosPadVO.setIdArchivo(permisosPadVO.getIdArchivo());
		
		
		PermisosPadVO permisosPadBuscar = permisosPADService.buscar(permisosPadVO.getUserName(), permisosPadVO.getIdPermiso(),
				permisosPadVO.getIdArchivo());
		
		
		if( permisosPadBuscar == null || (permisosPadBuscar != null && ! permisosPadBuscar.equals(permisosPadVO ))   ){
			permisosPadVO.setIdUsuarioPermisos(null);
			permisosPADService.guardar(permisosPadVO);
		}
		else {
			logger.info("Objeto es igual:");
		}
		
		
	
		
		return permisosPadVO;

	}
	
	public void eliminar () {
		PermisosPadVO permisosPadVO = new PermisosPadVO();
		permisosPadVO.setUserName("IE");
		
		permisosPADService.eliminar(permisosPadVO);

	}

}
