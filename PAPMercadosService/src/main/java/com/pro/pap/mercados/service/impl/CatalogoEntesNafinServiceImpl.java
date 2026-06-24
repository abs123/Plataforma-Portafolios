package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;

import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.mercados.dao.CatalogoEntesNafinJPA;
import com.pro.pap.mercados.dao.EntesNafinDAO;
import com.pro.pap.mercados.entity.CatalogoEntesNafin;
import com.pro.pap.mercados.service.CatalogoEntesNafinService;
import com.pro.pap.mercados.vo.CatalogoEntesNafinVO;
import com.pro.pap.mercados.vo.MatrizDispersionVO;


@Service
public class CatalogoEntesNafinServiceImpl implements CatalogoEntesNafinService{
	private static final Logger LOGGER = LoggerFactory.getLogger(PortafolioMovimientoServiceImpl.class);

	@Autowired
	EntesNafinDAO entesNafinDao;

	@Autowired
	CatalogoEntesNafinJPA catalogoEntesNafinJPA;
	
	@Autowired
	BitacoraActividadService bitacoraActividadesService;



	/**
	 * Obtener catalogo de entes cargo
	 * @param matrizDispersionVO
	 * @return
	 */
	@Override
	public List<CatalogoEntesNafinVO> obtenerCatalogEntesNafinCargo(MatrizDispersionVO matrizDispersionVO) {
		LOGGER.info("textoNafin: "+ matrizDispersionVO.getTextoNafin() + "tipoEnteCargo:[" + matrizDispersionVO.getTipoEnteCargo() + "] ente cargo:[" + matrizDispersionVO.getEnteCargo() + "]" );

		List<CatalogoEntesNafinVO> listaReturn = new ArrayList<CatalogoEntesNafinVO>();


		boolean enteCargo = false;

		String emisora = matrizDispersionVO.getEmisora() == null ? "" : matrizDispersionVO.getEmisora();
		String serie = matrizDispersionVO.getSerie() == null ? "" : matrizDispersionVO.getSerie();
		String textoMatrizDispersion = matrizDispersionVO.getTextoNafin() == null ? "" : matrizDispersionVO.getTextoNafin();

		//Si ente_cargo tiene la palabra CAT busca solo por clave
		if(matrizDispersionVO.getEnteCargo().equals("CAT")) {
			List<CatalogoEntesNafin> lista = entesNafinDao.obtenerCatalogoEntesNafinCargo(matrizDispersionVO.getTipoEnteCargo());
			LOGGER.info("tamanio lista cuando ente cargo es igual a CAT :" + lista.size());
			if(lista != null && lista.size() > 0){

				for(CatalogoEntesNafin catalogoEntes: lista){
					CatalogoEntesNafinVO entes = new CatalogoEntesNafinVO(); 
					BeanUtils.copyProperties(catalogoEntes, entes);

					LOGGER.info("patron: " + entes.getPatron());
					if (emisora.length() !=0 || serie.length() != 0) {
						LOGGER.info("match por emisora y serie");
						//Emisora y serie
						if (matchesPattern(entes.getPatron(),emisora + " " + serie)) {
							entes.setNumero(catalogoEntes.getNumero());
							listaReturn.add(entes);
							enteCargo = true;
							break;
						}
					}
				}

				if (!enteCargo) {
					//Descripcion  si aun no ha  hecho match 
					for(CatalogoEntesNafin catalogoEntes: lista) {
						CatalogoEntesNafinVO entes = new CatalogoEntesNafinVO(); 
						BeanUtils.copyProperties(catalogoEntes, entes);
						if (matchesPattern(entes.getPatron(),matrizDispersionVO.getDescripcion())) {
							LOGGER.info("match por descripcion de cuenta columna J de la poliza original");
							entes.setNumero(catalogoEntes.getNumero());
							listaReturn.add(entes);
							enteCargo = true;
							break;
						}
					}
				}


				//TextoNafin

				if (!enteCargo) {
					//Descripcion  si aun no ha  hecho match 
					for(CatalogoEntesNafin catalogoEntes: lista) {
						CatalogoEntesNafinVO entes = new CatalogoEntesNafinVO(); 
						BeanUtils.copyProperties(catalogoEntes, entes);
						if (matchesPattern(entes.getPatron(),textoMatrizDispersion)) {
							LOGGER.info("match por texto nafin de matriz de dispersion");
							entes.setNumero(catalogoEntes.getNumero());
							listaReturn.add(entes);
							enteCargo = true;
							break;
						}
					}
				}
			}
		}
				//Si ente cargo es distinto de CAT 
				else if(matrizDispersionVO.getEnteCargo()!= "CAT"  ) {
					List<CatalogoEntesNafin> lista = entesNafinDao.obtenerCatalogoEntesNafinByNumero(matrizDispersionVO.getEnteCargo());
					LOGGER.info("tamanio lista catalogo entes:" + lista.size());
					if(lista != null && lista.size() > 0){
						for(CatalogoEntesNafin catalogoEntes: lista){
							CatalogoEntesNafinVO entes = new CatalogoEntesNafinVO(); 
							BeanUtils.copyProperties(catalogoEntes, entes);
							listaReturn.add(entes);
						}
					}
				}
				return listaReturn;
			}

			/**
			 * Obtener catalogo de entes abono
			 * @param matrizDispersionVO
			 * @return
			 */
			@Override
			public List<CatalogoEntesNafinVO> obtenerCatalogEntesNafinAbono(MatrizDispersionVO matrizDispersionVO) {
				LOGGER.info("tipo_ente_abono:[" + matrizDispersionVO.getTipoEnteAbono() + "] ente abono:[" + matrizDispersionVO.getEnteAbono() + "]" );
				List<CatalogoEntesNafinVO> listaReturn = new ArrayList<CatalogoEntesNafinVO>();


				boolean enteAbono = false;

				String emisora = matrizDispersionVO.getEmisora() == null ? "" : matrizDispersionVO.getEmisora();
				String serie = matrizDispersionVO.getSerie() == null ? "" : matrizDispersionVO.getSerie();
				String textoMatrizDispersion = matrizDispersionVO.getTextoNafin() == null ? "" : matrizDispersionVO.getTextoNafin();

				//Si ente_cargo tiene la palabra CAT busca solo por clave
				if(matrizDispersionVO.getEnteCargo().equals("CAT")) {
					List<CatalogoEntesNafin> lista = entesNafinDao.obtenerCatalogoEntesNafinCargo(matrizDispersionVO.getTipoEnteAbono());
					LOGGER.info("tamanio lista cuando ente cargo es igual a CAT :" + lista.size());
					if(lista != null && lista.size() > 0){

						for(CatalogoEntesNafin catalogoEntes: lista){
							CatalogoEntesNafinVO entes = new CatalogoEntesNafinVO(); 
							BeanUtils.copyProperties(catalogoEntes, entes);

							LOGGER.info("patron: " + entes.getPatron());
							if (emisora.length() !=0 || serie.length() != 0) {
								LOGGER.info("match por emisora y serie");
								//Emisora y serie
								if (matchesPattern(entes.getPatron(),emisora + " " + serie)) {
									entes.setNumero(catalogoEntes.getNumero());
									listaReturn.add(entes);
									enteAbono = true;
									break;
								}
							}
						}

						if (!enteAbono) {
							//Descripcion  si aun no ha  hecho match 
							for(CatalogoEntesNafin catalogoEntes: lista) {
								CatalogoEntesNafinVO entes = new CatalogoEntesNafinVO(); 
								BeanUtils.copyProperties(catalogoEntes, entes);
								if (matchesPattern(entes.getPatron(),matrizDispersionVO.getDescripcion())) {
									LOGGER.info("match por descripcion de cuenta columna J de la poliza original");
									entes.setNumero(catalogoEntes.getNumero());
									listaReturn.add(entes);
									enteAbono = true;
									break;
								}
							}
						}


						//TextoNafin

						if (!enteAbono) {
							//Descripcion  si aun no ha  hecho match 
							for(CatalogoEntesNafin catalogoEntes: lista) {
								CatalogoEntesNafinVO entes = new CatalogoEntesNafinVO(); 
								BeanUtils.copyProperties(catalogoEntes, entes);
								if (matchesPattern(entes.getPatron(),textoMatrizDispersion)) {
									LOGGER.info("match por texto nafin de matriz de dispersion");
									entes.setNumero(catalogoEntes.getNumero());
									listaReturn.add(entes);
									enteAbono = true;
									break;
								}
							}
						}
					}
				}
						//Si ente cargo es distinto de CAT 
						else if(matrizDispersionVO.getEnteCargo()!= "CAT"  ) {
							List<CatalogoEntesNafin> lista = entesNafinDao.obtenerCatalogoEntesNafinByNumero(matrizDispersionVO.getEnteAbono());
							LOGGER.info("tamanio lista catalogo entes:" + lista.size());
							if(lista != null && lista.size() > 0){
								for(CatalogoEntesNafin catalogoEntes: lista){
									CatalogoEntesNafinVO entes = new CatalogoEntesNafinVO(); 
									BeanUtils.copyProperties(catalogoEntes, entes);
									listaReturn.add(entes);
								}
							}
						}
						return listaReturn;
			}


			@Override
			public boolean guardar(CatalogoEntesNafinVO catalogoEntesNafinVO) {
				boolean duplicado = false;

				LOGGER.info("entro a guardar en catalogo Entes Nafin");
				if (catalogoEntesNafinVO != null) {
					CatalogoEntesNafin catalogoEntesNafin = new CatalogoEntesNafin();
					BeanUtils.copyProperties(catalogoEntesNafinVO, catalogoEntesNafin);
					// REGISTRO NUEVO
					if (catalogoEntesNafinVO.getId() == null) {
						bitacoraActividadesService.insertaBitacoraActividadDespues(10, "catalogoEntesNafin", "INSERT");
						LOGGER.info("id en cero");
						CatalogoEntesNafin cat = entesNafinDao.obtenerCatalogoAbono(catalogoEntesNafinVO.getClave(),
								catalogoEntesNafinVO.getNumero(), catalogoEntesNafinVO.getNombre(),
								catalogoEntesNafinVO.getPatron(), catalogoEntesNafinVO.getSerie());
						if (cat == null) {
							LOGGER.info("Registro no encontrado");
							duplicado = false;
							catalogoEntesNafinJPA.save(catalogoEntesNafin);
						}
						if (cat != null) {
							LOGGER.info("Registro duplicado");
							duplicado = true;
						}

					}

					if (catalogoEntesNafinVO.getId() != null) {
						bitacoraActividadesService.insertaBitacoraActividadDespues(11, "catalogoEntesNafin", "INSERT");
						LOGGER.info("id actualizar");
						CatalogoEntesNafin cat = entesNafinDao.obtenerCatalogoAbono(catalogoEntesNafinVO.getClave(),
								catalogoEntesNafinVO.getNumero(), catalogoEntesNafinVO.getNombre(),
								catalogoEntesNafinVO.getPatron(), catalogoEntesNafinVO.getSerie());
						if (cat == null) {
							LOGGER.info("Registro no encontrado");
							duplicado = false;
							catalogoEntesNafinJPA.save(catalogoEntesNafin);
						}

						if (cat != null) {
							LOGGER.info("Registro duplicado");
							duplicado = true;
						}
					}
				}
				return duplicado;
			}


			private boolean matchesPattern(String regex, String... strs) {
				Pattern pat = Pattern.compile(regex);
				Matcher mat;
				for (String str : strs) {
					if (str != null) {
						mat = pat.matcher(str);
						if (mat.find()) {
							LOGGER.info(
									"PATRON: " + regex + " CADENA: " + str + " INICIO:" + mat.start() + " FIN:" + mat.end());
							return true;
						}
					}
				}
				return false;
			}


			@Override
			public List<CatalogoEntesNafinVO> obtenerEntesNafin() {
				LOGGER.info("entro service consultar entes ");
				List<CatalogoEntesNafinVO> listaVO = new ArrayList<CatalogoEntesNafinVO>();
				List<CatalogoEntesNafin> lista = entesNafinDao.getcatalogoEntesNafin();
				LOGGER.info("Tamaño lista entes: " +  lista.size());
				if(lista != null && lista.size() > 0){
					for(CatalogoEntesNafin catalogoEntes: lista){
						CatalogoEntesNafinVO porta = new CatalogoEntesNafinVO(); 
						BeanUtils.copyProperties(catalogoEntes, porta);

						listaVO.add(porta);
					}
				}

				return listaVO;

			}	


		}

