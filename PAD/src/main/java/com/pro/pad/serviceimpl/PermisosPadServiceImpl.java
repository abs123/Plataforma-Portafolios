package com.pro.pad.serviceimpl;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.service.impl.FuenteDatosServiceImpl;
import com.pro.pad.constants.ConstantesPAD;
import com.pro.pad.dao.PermisosPadDAO;
import com.pro.pad.dao.PermisosPadJPA;
import com.pro.pad.entity.PermisosPad;
import com.pro.pad.service.PermisosPADService;
import com.pro.pad.vo.PermisosPadVO;

@Service
public class PermisosPadServiceImpl implements PermisosPADService{
	
	@Autowired
	private PermisosPadJPA permisosPadJPA;
	
	@Autowired
	private PermisosPadDAO permisosPADDAO;
	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(FuenteDatosServiceImpl.class);

	public List<PermisosPadVO>obtenerUsuarioPermisos() {
		List<PermisosPadVO> obtenerPermisosPADVO = new ArrayList<PermisosPadVO>();
		try {
			List<PermisosPad> listaUsuariosPermisos = permisosPADDAO.obtenerUsuarioPermisos(ConstantesPAD.EstatusActivo);
			logger.info("Entro Service: ");
			for (PermisosPad obtenerUsuariosPermisos : listaUsuariosPermisos) {
				PermisosPadVO permisosPADVO = new PermisosPadVO();
				permisosPADVO.setUserName(obtenerUsuariosPermisos.getUserName());
				obtenerPermisosPADVO.add(permisosPADVO);
			}
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return obtenerPermisosPADVO;

	}
	
	
	
	public List<PermisosPadVO> obtenerArchivosUsuarioPermisos(String userName) {
		List<PermisosPadVO> obtenerArchivosPermisosPADVO = new ArrayList<PermisosPadVO>();
		try {
			if (userName != null) {
				List<PermisosPad> listaArchivosUsuariosPermisos = permisosPADDAO
						.obtenerArchivosUsuarioPermisos(userName);

				logger.info("Entro Service obtener archivos:");
				for (PermisosPad obtenerArchivosUsuariosPermisos : listaArchivosUsuariosPermisos) {
					PermisosPadVO permisosPadVO = new PermisosPadVO();
					permisosPadVO.setUserName(obtenerArchivosUsuariosPermisos.getUserName());
					permisosPadVO.setIdArchivo(obtenerArchivosUsuariosPermisos.getIdArchivo());
					permisosPadVO.setNombreArchivo(obtenerArchivosUsuariosPermisos.getNombeArchivo());
					permisosPadVO.setPermisoCarga(obtenerArchivosUsuariosPermisos.getPermisoCarga());
					permisosPadVO.setPermisoDescarga(obtenerArchivosUsuariosPermisos.getPermisoDescarga());
					permisosPadVO.setIdPermiso(obtenerArchivosUsuariosPermisos.getIdPermiso());
					permisosPadVO.setIdPermisoDescarga(obtenerArchivosUsuariosPermisos.getIdPermisoDescarga());
				

					if (permisosPadVO.getIdPermiso() != null && permisosPadVO.getIdPermiso() == 1) {
						permisosPadVO.setPermisoCarga(true);
					}

					if (permisosPadVO.getIdPermisoDescarga() != null && permisosPadVO.getIdPermisoDescarga() == 2) {
						permisosPadVO.setPermisoDescarga(true);
					}
					obtenerArchivosPermisosPADVO.add(permisosPadVO);
				}
				
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		return obtenerArchivosPermisosPADVO;

	}
	
	

	public void guardar(PermisosPadVO permisosPadVO) {
		PermisosPad permisosPad = new PermisosPad() ;
		BeanUtils.copyProperties(permisosPadVO, permisosPad);
		permisosPadJPA.save(permisosPad);
		
	}
	

	public PermisosPadVO buscar(String userName, Integer idPermiso, BigInteger idArchivo) {
		PermisosPad permisosPad = permisosPadJPA.findByUserNameAndIdPermisoAndIdArchivo(userName, idPermiso, idArchivo);
		PermisosPadVO permisos = null;
		if (permisosPad != null) {
			permisos = new PermisosPadVO();
			BeanUtils.copyProperties(permisosPad, permisos);
		}

		return permisos;
	}

	public void eliminar (PermisosPadVO permisosPadVO) {
		PermisosPad permisosPad = new PermisosPad() ;
		BeanUtils.copyProperties(permisosPadVO, permisosPad);
		permisosPadJPA.delete(permisosPad);
		
	}
}
