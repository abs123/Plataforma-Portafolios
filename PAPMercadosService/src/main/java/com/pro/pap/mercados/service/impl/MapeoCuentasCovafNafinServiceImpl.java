package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.mercados.dao.MapeoCuentasCovafNafinDAO;
import com.pro.pap.mercados.dao.MapeoCuentasCovafNafinJPA;
import com.pro.pap.mercados.entity.MapeoCuentasCovafNafin;
import com.pro.pap.mercados.service.MapeoCuentasCovafNafinService;
import com.pro.pap.mercados.vo.MapeoCuentasCovafNafinVO;
import com.pro.pap.mercados.vo.MatrizDispersionVO;


@Service 
public class MapeoCuentasCovafNafinServiceImpl implements MapeoCuentasCovafNafinService {
	private static final Logger LOGGER = LoggerFactory.getLogger(MapeoCuentasCovafNafinServiceImpl.class);
	@Autowired
	MapeoCuentasCovafNafinDAO mapeoCuentasCovafNafinDao;

	@Autowired
	MapeoCuentasCovafNafinJPA mapeoCuentasCovafNafinJPA;
	
	@Autowired
	BitacoraActividadService bitacoraActividadesService;



	@Override
	public List<MapeoCuentasCovafNafinVO> obtenerMapeoCuentasCovafNafin() {
		LOGGER.info("entro service");
		List<MapeoCuentasCovafNafinVO> listaVO = new ArrayList<MapeoCuentasCovafNafinVO>();
		List<MapeoCuentasCovafNafin> lista = mapeoCuentasCovafNafinDao.consultaMapeoCovafNafin();
		LOGGER.info ("tamanio lista mapeo:" + lista.size());
		if(lista != null && lista.size() > 0){
			for(MapeoCuentasCovafNafin catalogoEntes: lista){
				MapeoCuentasCovafNafinVO porta = new MapeoCuentasCovafNafinVO(); 
				if (catalogoEntes.getGrupo_instr() == null) {
					catalogoEntes.setGrupo_instr("");
				}
				BeanUtils.copyProperties(catalogoEntes, porta);
				
				listaVO.add(porta);
			}
			LOGGER.info("listaVO:" +  listaVO.toString());
		}

		return listaVO;

	}


	@Override
	public boolean guardar(MapeoCuentasCovafNafinVO mapeoCuentasCovafNafinVO) {
		boolean duplicado = false;


		LOGGER.info("entro a guardar" + mapeoCuentasCovafNafinVO.toString() );
		if (mapeoCuentasCovafNafinVO != null) {
			MapeoCuentasCovafNafin mapeoCuentasCovafNafin = new MapeoCuentasCovafNafin() ;
			BeanUtils.copyProperties(mapeoCuentasCovafNafinVO, mapeoCuentasCovafNafin);

			//Nuevo registro
			if (mapeoCuentasCovafNafinVO.getId()== null) {
			//	bitacoraActividadesService.insertaBitacoraActividadDespues(10, "mapeo_cuentas_covaf_nafin", "INSERT");
				LOGGER.info("id en cero");
				MapeoCuentasCovafNafin mapeoBD = mapeoCuentasCovafNafinDao.consultaMapeo(mapeoCuentasCovafNafinVO.getMayor_covaf(),
				mapeoCuentasCovafNafinVO.getN2(),mapeoCuentasCovafNafinVO.getN3(),mapeoCuentasCovafNafinVO.getN4(),mapeoCuentasCovafNafinVO.getN5(),mapeoCuentasCovafNafinVO.getN6(),
				mapeoCuentasCovafNafinVO.getMayor_nafin(),mapeoCuentasCovafNafinVO.getS1(),mapeoCuentasCovafNafinVO.getS2(),mapeoCuentasCovafNafinVO.getS3(),mapeoCuentasCovafNafinVO.getS4(),mapeoCuentasCovafNafinVO.getS5());
				
				if (mapeoBD == null) {
					LOGGER.info("Registro no encontrado");
					duplicado = false;
					mapeoCuentasCovafNafinJPA.save(mapeoCuentasCovafNafin);
				}
				if(mapeoBD != null) {
					LOGGER.info("Registro duplicado");
					duplicado = true;
					
				}
			}
			
			//EDITAR UN REGISTRO
			if (mapeoCuentasCovafNafinVO.getId() != null) {
			 //	bitacoraActividadesService.insertaBitacoraActividadDespues(11, "mapeo_cuentas_covaf_nafin", "UPDATE");
				LOGGER.info("id actualizar: " + mapeoCuentasCovafNafinVO.getId());
				MapeoCuentasCovafNafin mapeoBD = mapeoCuentasCovafNafinDao.consultaMapeoEditar(mapeoCuentasCovafNafinVO.getMayor_covaf(),
				mapeoCuentasCovafNafinVO.getN2(),mapeoCuentasCovafNafinVO.getN3(),mapeoCuentasCovafNafinVO.getN4(),mapeoCuentasCovafNafinVO.getN5(),mapeoCuentasCovafNafinVO.getN6(),
				mapeoCuentasCovafNafinVO.getMayor_nafin(),mapeoCuentasCovafNafinVO.getS1(),mapeoCuentasCovafNafinVO.getS2(),mapeoCuentasCovafNafinVO.getS3(),mapeoCuentasCovafNafinVO.getS4(),mapeoCuentasCovafNafinVO.getS5(),
				mapeoCuentasCovafNafinVO.getDescripcion());
				
				if (mapeoBD == null) {
					LOGGER.info("Registro no encontrado");
					duplicado = false;
					mapeoCuentasCovafNafinJPA.save(mapeoCuentasCovafNafin);
				}
				if(mapeoBD != null) {
					LOGGER.info("Registro duplicado");
					duplicado = true;
					
				}
			}
	}
		return duplicado;

	}
	
	@Override
	public List<MapeoCuentasCovafNafinVO> buscarMapeoCuentasCovafNafin(MatrizDispersionVO matrizDispersionVO) {
		LOGGER.info("--> entro service:");
		List<MapeoCuentasCovafNafinVO> listaVO = new ArrayList<MapeoCuentasCovafNafinVO>();
		List<MapeoCuentasCovafNafin> lista = mapeoCuentasCovafNafinDao.buscarMapeoCuentasCovafNafin(matrizDispersionVO);
		LOGGER.info ("tamanio lista mapeo:" + lista.size());
		if(lista != null && lista.size() > 0){
			for(MapeoCuentasCovafNafin catalogoEntes: lista){
				MapeoCuentasCovafNafinVO porta = new MapeoCuentasCovafNafinVO(); 
				if (catalogoEntes.getGrupo_instr() == null) {
					catalogoEntes.setGrupo_instr("");
				}
				BeanUtils.copyProperties(catalogoEntes, porta);
				
				listaVO.add(porta);
			}
			LOGGER.info("listaVO:" +  listaVO.toString());
		}

		return listaVO;

	}


	
}
