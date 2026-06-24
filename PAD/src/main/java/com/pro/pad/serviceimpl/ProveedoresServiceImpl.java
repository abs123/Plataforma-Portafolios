package com.pro.pad.serviceimpl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.service.BitacoraActividadService;
import com.pro.base.utils.StrSQLQuery;
import com.pro.pad.constants.ConstantesPAD;
import com.pro.pad.dao.ProveedoresDAO;
import com.pro.pad.dao.ProveedoresJPA;
import com.pro.pad.entity.Proveedores;
import com.pro.pad.service.ProveedoresService;
import com.pro.pad.vo.ProveedoresVO;

@Service
public class ProveedoresServiceImpl implements ProveedoresService{

	@Autowired
	private ProveedoresJPA proveedoresJPA;
	
	@Autowired 
	private ProveedoresDAO provedoresDAO;
	@Autowired 
	private BitacoraActividadService bitacoraActividadesService;

	private static final Logger logger = (Logger) LoggerFactory.getLogger(ProveedoresServiceImpl.class);


	public void guardar(ProveedoresVO proveedoresVO) {
		if (proveedoresVO != null) {
			Proveedores proveedores = new Proveedores() ;
			BeanUtils.copyProperties(proveedoresVO, proveedores);
			proveedoresJPA.save(proveedores);
			logger.info("idFuenteDatos:" + proveedores.getNombre().toString());
			//proveedores.setIdproveedor(proveedores.getIdproveedor());
			//TODO: EIBISA - Nuevo proveedor
			bitacoraActividadesService.insertaBitacoraActividadDespues(10, "proveedores","INSERT");
		}
			


	}

	/**
	 * METODO ELIMINAR
	 */
	public void eliminar(ProveedoresVO proveedoresVO) {
		List<ProveedoresVO> proveedores = new ArrayList<ProveedoresVO>();
		if (proveedoresVO != null && proveedoresVO.getIdproveedor() != 0) {
			provedoresDAO.eliminarXId( ConstantesPAD.EstatusInactivo,proveedoresVO.getIdproveedor());
			//TODO: EIBISA - Elimina proveedores
			bitacoraActividadesService.insertaBitacoraActividadDespues(9, "proveedores","DELETE");
		}
		
		
		

	}

	public List<ProveedoresVO> obtenerProveedores() {
		logger.info("entro");
		List<ProveedoresVO> listadoVO = new ArrayList<ProveedoresVO>();
		List<Proveedores> listado= proveedoresJPA.findAll();
		logger.info("resultado " + listado.size());
		
		for (Proveedores registro : listado) {
			ProveedoresVO registroVO = new ProveedoresVO();
			if (registro.getActivo() == ConstantesPAD.EstatusActivo ) {
				BeanUtils.copyProperties(registro, registroVO);
				listadoVO.add(registroVO);
				logger.info(registro.getIdproveedor()+"imprimo id desde el back####  "+registroVO.getIdproveedor());
			}
			 
		}
		logger.info("resultado " + listadoVO.size());
		
 
		return listadoVO;
	}
	
	


}
