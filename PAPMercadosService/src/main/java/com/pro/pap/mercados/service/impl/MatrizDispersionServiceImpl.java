package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.mercados.dao.MatrizDispersionDAO;
import com.pro.pap.mercados.dao.MatrizDispersionJPA;
import com.pro.pap.mercados.entity.CatalogoEntesNafin;
import com.pro.pap.mercados.entity.MatrizDispersion;
import com.pro.pap.mercados.service.MatrizDispersionService;
import com.pro.pap.mercados.vo.CatalogoEntesNafinVO;
import com.pro.pap.mercados.vo.MapeoCuentasCovafNafinVO;
import com.pro.pap.mercados.vo.MatrizDispersionVO;

@Service
public class MatrizDispersionServiceImpl implements MatrizDispersionService {
	private static final Logger LOGGER = LoggerFactory.getLogger(MatrizDispersionServiceImpl.class);
	@Autowired
	MatrizDispersionDAO matrizDispersionDAO;

	@Autowired
	MatrizDispersionJPA matrizDispersionJPA;
	
	@Autowired
	BitacoraActividadService bitacoraActividadesService;


	@Override
	public List<MatrizDispersionVO> obtenerMatrizDispersion(MatrizDispersionVO matrizDispersionVO) {
		List<MatrizDispersionVO> listaMatrizDispersionVO = null;
		boolean respuesta = false;
		LOGGER.info ("entro service matriz" + matrizDispersionVO);
		// Consulta en matriz sin puente repentando el orden de cargo y el orden abono si trae valores solo el top 1
		// sin puente Si no vuleves hacer el mismo metodo invertirlos cargo -> abono y abono -> cargo si trae valores solo el top 1


		// Si no en matriz con puente busco solo con cargo si trae valores solo el top 1
		// si no em matriz con puente busco solo con abono 

		if (matrizDispersionVO != null) {
			List<MatrizDispersion> listaMatrizDispersion = null;
			
			
			listaMatrizDispersion = matrizDispersionDAO.consultaMatrizDispersionSinPuente(
					matrizDispersionVO.getMayorC(), matrizDispersionVO.getS1C(), matrizDispersionVO.getS2C(),
					matrizDispersionVO.getS3C(), matrizDispersionVO.getS4C(), matrizDispersionVO.getS5C());
			if (listaMatrizDispersion != null) {
				listaMatrizDispersionVO = new ArrayList<MatrizDispersionVO>();
				LOGGER.info ("Registro encontado sin puente");
				for (MatrizDispersion matrizDispersion : listaMatrizDispersion) {
					MatrizDispersionVO matriz = new MatrizDispersionVO();
					BeanUtils.copyProperties(matrizDispersion, matriz);
					listaMatrizDispersionVO.add(matriz);
					respuesta = true;
				}
				
				
				
			}
			


			if (!respuesta) {
				listaMatrizDispersion = matrizDispersionDAO.consultaMatrizDispersionConPuente(
						matrizDispersionVO.getMayorC(), matrizDispersionVO.getS1C(), matrizDispersionVO.getS2C(),
						matrizDispersionVO.getS3C(), matrizDispersionVO.getS4C(), matrizDispersionVO.getS5C(),
						matrizDispersionVO.getMayorA(), matrizDispersionVO.getS1A(), matrizDispersionVO.getS2A(),
						matrizDispersionVO.getS3A(), matrizDispersionVO.getS4A(), matrizDispersionVO.getS5A());
				LOGGER.info("tamanio lista matriz dispersion: " + listaMatrizDispersion.size());
				if (listaMatrizDispersion != null) {
					LOGGER.info ("Registro encontado con puente");
					listaMatrizDispersionVO = new ArrayList<MatrizDispersionVO>();
					for (MatrizDispersion matrizDispersion : listaMatrizDispersion) {
						MatrizDispersionVO matriz = new MatrizDispersionVO();
						BeanUtils.copyProperties(matrizDispersion, matriz);

						listaMatrizDispersionVO.add(matriz);
						respuesta = true;

					}

				}
			}


			if (!respuesta) {
				listaMatrizDispersion = matrizDispersionDAO.consultaMatrizDispersionConPuenteInvertido(
						matrizDispersionVO.getMayorC(), matrizDispersionVO.getS1C(), matrizDispersionVO.getS2C(),
						matrizDispersionVO.getS3C(), matrizDispersionVO.getS4C(), matrizDispersionVO.getS5C(),
						matrizDispersionVO.getMayorA(), matrizDispersionVO.getS1A(), matrizDispersionVO.getS2A(),
						matrizDispersionVO.getS3A(), matrizDispersionVO.getS4A(), matrizDispersionVO.getS5A());
				if (listaMatrizDispersion != null) {
					for (MatrizDispersion matrizDispersion : listaMatrizDispersion) {
						MatrizDispersionVO matriz = new MatrizDispersionVO();
						BeanUtils.copyProperties(matrizDispersion, matriz);

						listaMatrizDispersionVO.add(matriz);
						respuesta = true;
						break;
					}
				}
				respuesta = false;
			}

			if (listaMatrizDispersion == null && !respuesta) {

				respuesta = false;

			}
		}
		return listaMatrizDispersionVO;
	}

	@Override
	public boolean guardar(MatrizDispersionVO matrizDispersionVO) {
		boolean duplicado = false;

		LOGGER.info("entro a guardar matriz" + matrizDispersionVO.toString() );
		if (matrizDispersionVO != null) {
			MatrizDispersion matrizDispersion = new MatrizDispersion() ;
			BeanUtils.copyProperties(matrizDispersionVO, matrizDispersion);

			//Registro nuevo
			if (matrizDispersion.getId() == null) {
				bitacoraActividadesService.insertaBitacoraActividadDespues(10, "matriz_dispersion", "INSERT");
				LOGGER.info("id en cero:");
				//Valida  que no exista 
				MatrizDispersion matrizBD = matrizDispersionDAO.consultaMatriz(matrizDispersion.getMayorC(),
						matrizDispersion.getS1C(),matrizDispersion.getS2C(),matrizDispersion.getS3C(),matrizDispersion.getS4C(),matrizDispersion.getS5C(),
						matrizDispersion.getMayorA(),matrizDispersion.getS1A(),matrizDispersion.getS2A(),matrizDispersion.getS3A(),matrizDispersion.getS4A(),
						matrizDispersion.getS5A(),matrizDispersion.getConceptoNafin(),matrizDispersion.getTextoNafin());
				if (matrizBD == null) {
					LOGGER.info("Registro no encontrado");
					duplicado = false;
					matrizDispersionJPA.save(matrizDispersion);
				}

				if (matrizBD != null) {
					LOGGER.info("Registro duplicado");
					duplicado = true;
				}
			}


			if (matrizDispersion.getId() != null) {
				bitacoraActividadesService.insertaBitacoraActividadDespues(11, "matriz_dispersion", "UPDATE");
				LOGGER.info("id actualizar:" + matrizDispersion.getId() );
				MatrizDispersion registroBD = matrizDispersionDAO.consultaMatriz(matrizDispersion.getMayorC(),
						matrizDispersion.getS1C(),matrizDispersion.getS2C(),matrizDispersion.getS3C(),matrizDispersion.getS4C(),matrizDispersion.getS5C(),
						matrizDispersion.getMayorA(),matrizDispersion.getS1A(),matrizDispersion.getS2A(),matrizDispersion.getS3A(),matrizDispersion.getS4A(),
						matrizDispersion.getS5A(),matrizDispersion.getConceptoNafin(),matrizDispersion.getTextoNafin());
				LOGGER.info ("--> registro:" + registroBD );
				if (registroBD == null || (registroBD != null && matrizDispersion.getId() == registroBD.getId() )  ) {
					LOGGER.info("Registro no encontrado");
					duplicado = false;
					matrizDispersionJPA.save(matrizDispersion);

				}

				else if (registroBD != null && matrizDispersion.getId() == registroBD.getId() ) {
					LOGGER.info("Registro duplicado");
					duplicado = true;
				}
			}

		}
		return duplicado;
	}


	@Override
	public List<MatrizDispersionVO> buscarMatrizDispersion(MatrizDispersionVO matrizDispersionVO) {

		LOGGER.info("entro service buscar por concepto");
		List<MatrizDispersionVO> listaVO = new ArrayList<MatrizDispersionVO>();
		List<MatrizDispersion> lista = matrizDispersionDAO.buscarMatrizDispersion(matrizDispersionVO);

		LOGGER.info("Tamaño lista : " +  lista.size());
		if(lista != null && lista.size() > 0){
			for(MatrizDispersion matrizDispersion: lista){
				MatrizDispersionVO matriz = new MatrizDispersionVO(); 
				BeanUtils.copyProperties(matrizDispersion, matriz);

				listaVO.add(matriz);
			}
		}

		return listaVO;

	}





}
