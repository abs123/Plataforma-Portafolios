package com.pro.base.dao.impl;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.dao.CatalogoPantallaBitacoraDAO;
import com.pro.base.dao.CatalogoPantallaBitacoraJPA;
import com.pro.base.entity.BitacoraActividad;
import com.pro.base.entity.CatalogoPantallaBitacora;
import com.pro.base.entity.DetalleBitacoraAtividad;
 

@Repository
@Transactional
public class CatalogoPantallaBitacoraDAOImpl implements CatalogoPantallaBitacoraDAO{
	
	private final static Logger LOGGER = LoggerFactory.getLogger(CatalogoPantallaBitacoraDAOImpl.class);
	
	@Autowired
	private CatalogoPantallaBitacoraJPA catPantallaBitacoraRepositoryJPA;
	
	@PersistenceContext(unitName = "pap")
	private EntityManager entityManager;

	 
	
	@Override
	public  CatalogoPantallaBitacora  ObtieneIdPantalla(String url) {
		 CatalogoPantallaBitacora catPantallaBitacora= null;
		try {
		  LOGGER.debug("url:" +  url);
		  catPantallaBitacora=catPantallaBitacoraRepositoryJPA.findByUrlPantallaIgnoreCaseContaining(url);
		  LOGGER.debug("catPantallaBitacora:" +  (catPantallaBitacora != null? catPantallaBitacora.toString(): "Cat_pantalla_bitacora no encontrado"));
		}catch(Exception e){
			LOGGER.error("Error : " +e.getMessage());
			e.printStackTrace();
			catPantallaBitacora= null; 
		}
		return catPantallaBitacora;
		
	}



	@Override
	public List<CatalogoPantallaBitacora> buscarListaPantallasModulo(Integer activo) {
		List<CatalogoPantallaBitacora>  resultado = null; 
		StringBuilder sq = new StringBuilder();
		try {
			sq.append(" select  pantalla.id_pantalla, pantalla.nombre, pantalla.url_pantalla , pantalla.usuario , pantalla.fecha_ultima_actualizacion , pantalla.activo , pantalla.id_modulo , modulo.descripcion  ");
			sq.append(" from cat_pantalla_bitacora pantalla , cat_modulo_bitacora modulo  ");
			sq.append(" where modulo.id_modulo = pantalla.id_pantalla and pantalla.activo = ?  ");
			
			

			LOGGER.info("query buscarListaPantallasModulo activo ("+ activo +"):  " + sq);

			Query query = entityManager.createNativeQuery(sq.toString());
			query.setParameter(1, activo);

			List<Object[]> temp = query.getResultList();


			if (temp != null && temp.size() > 0) {
				LOGGER.info("registros recibidos de bd: " + temp.size() );
				resultado  = new ArrayList<>();
				for (Object[] obj : temp) {
					CatalogoPantallaBitacora objeto = new CatalogoPantallaBitacora();
					
					objeto.setIdPantalla(obj[0] != null ? ((Integer) obj[0]).intValue() : 0);
					objeto.setNombre(obj[1] != null ? ((String) obj[1]) : null);
					objeto.setUrlPantalla(obj[2] != null ? ((String) obj[2]) : null);
					objeto.setUsuario(obj[3] != null ? ((String) obj[3]) : null);
					objeto.setFechaUltimaActualizacion(obj[4] != null ? (Date)obj[4] : null);
					objeto.setActivo(obj[5] != null ? ((Integer) obj[5]).intValue() : 0);
					objeto.setIdModulo(obj[6] != null ? ((Integer) obj[6]).intValue() : 0);
					objeto.setModulo(obj[7] != null ? ((String) obj[7]) : null);
					
					resultado.add(objeto);

				}
				LOGGER.info("registros retornados del dao:  " + resultado.size());
			}
		}catch(Exception e) {
			LOGGER.info("error: " + e.getMessage());
			e.printStackTrace();
			resultado= null; 
		}


		return resultado;
	}
	
			
			@Override
			public List<CatalogoPantallaBitacora> buscarListaModulo(Integer activo) {
				List<CatalogoPantallaBitacora>  resultado = null; 
				StringBuilder sq = new StringBuilder();
				try {
					
					sq.append(" select  modulo.id_modulo, modulo.nombre, modulo.descripcion, modulo.usuario, modulo.fecha_ultima_actualizacion, modulo.activo   ");
					sq.append(" from  cat_modulo_bitacora modulo   ");
					sq.append(" where modulo.activo =  ?  ");
					

					LOGGER.info("query buscarListaPantallasModulo activo ("+ activo +"):  " + sq);

					Query query = entityManager.createNativeQuery(sq.toString());
					query.setParameter(1, activo);

					List<Object[]> temp = query.getResultList();


					if (temp != null && temp.size() > 0) {
						LOGGER.info("registros recibidos de bd: " + temp.size() );
						resultado  = new ArrayList<>();
						for (Object[] obj : temp) {
							CatalogoPantallaBitacora objeto = new CatalogoPantallaBitacora();
							
							objeto.setIdModulo(obj[0] != null ? ((Integer) obj[0]).intValue() : 0);
							objeto.setNombre(obj[1] != null ? ((String) obj[1]) : null);
							objeto.setModulo(obj[2] != null ? ((String) obj[2]) : null);
							objeto.setUsuario(obj[3] != null ? ((String) obj[3]) : null);
							objeto.setFechaUltimaActualizacion(obj[4] != null ? (Date)obj[4] : null);
							objeto.setActivo(obj[5] != null ? ((Integer) obj[5]).intValue() : 0);

							resultado.add(objeto);

						}
						LOGGER.info("registros retornados del dao:  " + resultado.size());
					}
				}catch(Exception e) {
					LOGGER.info("error: " + e.getMessage());
					e.printStackTrace();
					resultado= null; 
				}


				return resultado;
			}

}
