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
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pro.base.dao.BitacoraActividadDAO;
import com.pro.base.dao.BitacoraActividadJPA;
import com.pro.base.dao.CatalogoEventoJPA;
import com.pro.base.dao.LogEventosJPA;
import com.pro.base.dao.SecurityUserRepositoryJPA;
import com.pro.base.entity.BitacoraActividad;
import com.pro.base.entity.CatalogoEventoBitacora;
import com.pro.base.entity.DetalleBitacoraAtividad;
import com.pro.base.entity.LogEventos;



@Service
@Transactional
public class BitacoraActividadDAOImpl extends BaseDAOImpl <BitacoraActividad> implements  BitacoraActividadDAO {

	public BitacoraActividadDAOImpl () {
		super (BitacoraActividad.class);
	}

	@PersistenceContext(unitName = "pap")
	private EntityManager entityManager;

	@Override
	protected EntityManager getEntityManager() {
		// TODO Auto-generated method stub
		return this.entityManager;
	}

	@Autowired
	private BitacoraActividadJPA actividadRepositoryJPA;
	@Autowired
	private SecurityUserRepositoryJPA logRepositoryJPA;	
	@Autowired
	private CatalogoEventoJPA CatalogoEventoJPA;
	@Autowired
	private LogEventosJPA logEventosActividad;

	private static final Logger logger = (Logger) LoggerFactory.getLogger(FuenteDatosDAOImpl.class);

	@SuppressWarnings("unchecked")
	@Override
	public  String[] findDatosUsuario(String nombreUsuario) {
		String[] listaUsuario =null;

		listaUsuario=  logRepositoryJPA.findUserByName(nombreUsuario);

		return listaUsuario; 
	}



	@Override
	public BitacoraActividad insertaBitacoraActividad(BitacoraActividad actividad) {

		return actividadRepositoryJPA.save(actividad);
	} 


	@Override
	public CatalogoEventoBitacora obtieneEvento(int idEvento) {

		return CatalogoEventoJPA.findById(idEvento);
	}
	
	@Override
	public CatalogoEventoBitacora obtieneEventoXAcronimo(String acronimo) {

		return CatalogoEventoJPA.findByAcronimo(acronimo);
	}


	@Override
	public LogEventos obtieneLogActividad(String userName) {

		return logEventosActividad.findByIdUser(userName);
	}


	@Override
	public List<BitacoraActividad> obtenerBitacora(BitacoraActividad bitacoraActividades) {
		List<BitacoraActividad> resultado  =  null; 
		StringBuilder sq = new StringBuilder();

		try {
			if ( bitacoraActividades.getPagina()!= null &&  bitacoraActividades.getNumeroRegistros() != null ) {
				sq.append(" declare @pagina int = "+ bitacoraActividades.getPagina() +" , @registrosxpagina int  =  "+ bitacoraActividades.getNumeroRegistros()+"  ");
			}

			sq.append(" select * from (   ");
			sq.append( this.geneararQueryBitacora(bitacoraActividades) );

			if ( bitacoraActividades.getPagina()!= null &&  bitacoraActividades.getNumeroRegistros() != null ) {
				sq.append("  and  a.indice >= ((@registrosxpagina*@pagina )-@registrosxpagina)   and a.indice <=  (@registrosxpagina*@pagina ) ");
			}

			logger.info("query obtenerBitacotaTransaccionalidad fecha:  " + sq);

			Query query = entityManager.createNativeQuery(sq.toString());

			List<Object[]> temp = query.getResultList();


			if (temp != null && temp.size() > 0) {
				logger.info("registros recibidos de bd: " + temp.size() );
				resultado  = new ArrayList<>();
				for (Object[] obj : temp) {
					BitacoraActividad objeto = new BitacoraActividad();

					objeto.setIdBitacora(obj[0] != null ? ((BigInteger) obj[0]) : null);
					objeto.setIdPantalla(obj[1] != null ? ((Integer) obj[1]).intValue() : 0);
					objeto.setIdUsuario(obj[2] != null ? ((Integer) obj[2]).intValue() : 0);
					objeto.setIdEvento(obj[3] != null ? ((Integer) obj[3]).intValue() : 0);
					objeto.setDireccionIp(obj[4] != null ? ((String) obj[4]) : null);
					objeto.setFechaTransaccion(obj[5] != null ? (Date)obj[5] : null);
					objeto.setTabla(obj[6] != null ? ((String) obj[6]) : null);
					objeto.setQuery(obj[7] != null ? ((String) obj[7]) : null);
					
					objeto.setUsuarioUsername(obj[8] != null ? ((String) obj[8]) : null);
					objeto.setUsuarioNombres(obj[9] != null ? ((String) obj[9]) : null);
					objeto.setUsuarioCorreo(obj[10] != null ? ((String) obj[10]) : null);
					objeto.setEstatusUsuarioInt(obj[11] != null ? ((Integer) obj[11]).intValue() : 0);

					objeto.setDescripcionRole(obj[14] != null ? ((String) obj[14]) : null);
					objeto.setCodigoEvento(obj[15] != null ? ((String) obj[15]) : null);
					objeto.setNombreEvento(obj[16] != null ? ((String) obj[16]) : null);
					objeto.setDescripcionEvento(obj[17] != null ? ((String) obj[17]) : null);

					if(obj[20] != null) {
						logger.info("idDetalle:  " + obj[20]);
						DetalleBitacoraAtividad detalleBitacoraAtividad = new DetalleBitacoraAtividad(); 
						detalleBitacoraAtividad.setIdBitacora(obj[0] != null ? ((BigInteger) obj[0]) : null); 
						
						detalleBitacoraAtividad.setEstadoAnterior(obj[18] != null ? ((String) obj[18]) : null);
						detalleBitacoraAtividad.setEstadoPosterior(obj[19] != null ? ((String) obj[19]) : null);
						detalleBitacoraAtividad.setIdDetalleBitacoraAtividad((BigInteger) obj[20]);
						
						detalleBitacoraAtividad.setIdRegistroModificado(obj[24] != null ? ((BigInteger) obj[24]) : null);
						detalleBitacoraAtividad.setNombreEntidad(obj[25] != null ? ((String) obj[25]) : null);
						detalleBitacoraAtividad.setTipo_operacion(obj[26] != null ? ((String) obj[26]) : null);
						detalleBitacoraAtividad.setFechaRegistro(obj[27] != null ? (Date)obj[27] : null);
						
						objeto.setDetalleBitacoraAtividad(detalleBitacoraAtividad);
						
						
					}
					
					objeto.setUrlPantalla(obj[21] != null ? ((String) obj[21]) : null);
					objeto.setNombreModulo(obj[22] != null ? ((String) obj[22]) : null);
					objeto.setIntentosFallidos(obj[23] != null ? ((Integer) obj[23]).intValue() : 0);
					


					resultado.add(objeto);

				}
				logger.info("registros retornados del dao:  " + resultado.size());
			}
		}catch(Exception e) {
			logger.info("error: " + e.getMessage());
			e.printStackTrace();
			resultado= null; 
		}


		return resultado;
	}

	@Override
	public Integer obtenerNumeroRegistros(BitacoraActividad bitacoraActividades) {
		Integer resultado = null; 

		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select count(*) from (   ");
			sq.append( this.geneararQueryBitacora(bitacoraActividades) );

			logger.info("query obtenerfiltro:  " + sq);

			Query query = entityManager.createNativeQuery(sq.toString());

			Object obj = query.getSingleResult();


			if (obj != null) {
				logger.info("registros recibidos: " + obj );

				resultado= (obj != null ? ((Integer) obj).intValue() : 0);

				logger.info("numero de registros:  " + resultado);
			}
		}catch(Exception e) {
			logger.error("error: " + e.getMessage());
			e.printStackTrace();
			resultado= 0; 
		}

		return resultado;
	}




	StringBuilder geneararQueryBitacora(BitacoraActividad bitacoraActividades) {
		StringBuilder sq = new StringBuilder();
		try {
			 
			sq.append(" select bitacora.Id_bitacora,bitacora.id_pantalla, bitacora.id_usuario, bitacora.id_Evento, bitacora.direccion_ip  , bitacora.fecha_transaccion,bitacora.tabla,bitacora.query,   ");
			sq.append(" usuario.username , usuario.nombres, usuario.correo ,  usuario.status status,  usuario.fecha_ultimo_acceso,   ");
			sq.append(" role.id, role.Descripcion descripcionr,   ");
			sq.append(" evento.codigo_transaccion codigoEvento, evento.nombre nombre_evento, evento.descripcion descripcione,   ");
			sq.append(" detalle.estado_anterior , detalle.estado_posterior , detalle.id_log    , ");
			sq.append(" pantalla.url_pantalla , ");
			sq.append(" modulo.nombre nombre_modulo, ");
			sq.append(" usuario.intentosfallidos,  ");
			sq.append(" detalle.id_registro_modificado ,detalle.nombre_entidad ,detalle.tipo_operacion ,detalle.fecha_registro , ");
			sq.append(" ROW_NUMBER() OVER(ORDER BY bitacora.Id_bitacora ASC) AS indice ");
			sq.append(" from bitacora_actividad bitacora   ");
			sq.append(" left join SecurityUser usuario on usuario.id  = bitacora.id_usuario  ");
			sq.append(" left join SecurityRole role on  role.Id  = usuario.idrole ");
			sq.append(" left join cat_evento_bitacora evento on bitacora.id_Evento =  evento.id_evento    ");
			sq.append(" left join bitacora_actividad_detalle detalle on detalle.id_bitacora = bitacora.Id_bitacora  ");
			sq.append(" left join cat_pantalla_bitacora pantalla on pantalla.id_pantalla = bitacora.id_pantalla ");
			sq.append(" left join cat_modulo_bitacora modulo on modulo.id_modulo =  pantalla.id_modulo  ");
			sq.append(" where  1=1  ");

			if(bitacoraActividades != null && bitacoraActividades.getFechaInicio()!= null ) {
				logger.debug("fecha Inicio: " + bitacoraActividades.getFechaInicio() );
				sq.append(" and CONVERT(date, bitacora.fecha_transaccion)  >=  '" + bitacoraActividades.getFechaInicio() + "' ");
			}

			if(bitacoraActividades != null && bitacoraActividades.getFechaFin()!= null ) {
				logger.debug("fecha Inicio: " + bitacoraActividades.getFechaFin()); 
				sq.append(" and CONVERT(date, bitacora.fecha_transaccion)  <=  '" + bitacoraActividades.getFechaFin() + "' ");
			}

			if(bitacoraActividades != null && bitacoraActividades.getUsuarioUsername()!= null ) {
				logger.info("Username  : " + bitacoraActividades.getUsuarioUsername()); 
				sq.append(" and usuario.username =  '" + bitacoraActividades.getUsuarioUsername() + "' ");
			}
			if(bitacoraActividades != null && bitacoraActividades.getCodigoEvento()!= null ) {
				logger.debug("codigo_transacción: " + bitacoraActividades.getCodigoEvento()); 
				sq.append(" and evento.codigo_transaccion  =  '" + bitacoraActividades.getCodigoEvento() + "' ");
			}
			if(bitacoraActividades != null && bitacoraActividades.getDescripcionEvento()!= null ) {
				logger.debug("descripcion evento : " + bitacoraActividades.getDescripcionEvento()); 
				sq.append(" and  evento.descripcion  =  '" + bitacoraActividades.getDescripcionEvento() + "' ");
			}
			if(bitacoraActividades != null && bitacoraActividades.getUsuarioNombres()!= null ) {
				logger.debug("usuario nombres : " + bitacoraActividades.getUsuarioNombres()); 
				sq.append(" and usuario.nombres  =  '" + bitacoraActividades.getUsuarioNombres() + "' ");
			}
			if(bitacoraActividades != null && bitacoraActividades.getCorreo()!= null ) {
				logger.debug("correo_usuario : " + bitacoraActividades.getCorreo()); 
				sq.append(" and  usuario.correo =  '" + bitacoraActividades.getCorreo() + "' ");
			}
			
			if(bitacoraActividades != null && bitacoraActividades.getIntentosFallidos()!= null ) {
				logger.debug("usuario intentos fallidos : " + bitacoraActividades.getIntentosFallidos()); 
				sq.append(" and  usuario.intentosfallidos =  '" + bitacoraActividades.getIntentosFallidos() + "' ");
			}
			if(bitacoraActividades != null && bitacoraActividades.getEstatusUsuarioInt()!= null ) {
				logger.debug("Status: " + bitacoraActividades.getEstatusUsuarioInt() ); 
				sq.append(" and  usuario.status  =  " + bitacoraActividades.getEstatusUsuarioInt() + " ");
			}
			if(bitacoraActividades != null && bitacoraActividades.getDireccionIp()!= null ) {
				logger.debug("direccion_ip: " + bitacoraActividades.getDireccionIp() ); 
				sq.append(" and  bitacora.direccion_ip  =  '" + bitacoraActividades.getDireccionIp() + "' ");
			}
			if(bitacoraActividades != null && bitacoraActividades.getDescripcionRole()!= null ) {
				logger.debug("RolDescripcion: " + bitacoraActividades.getDescripcionRole() ); 
				sq.append(" and  role.Descripcion  =  '" + bitacoraActividades.getDescripcionRole() + "' ");
			}
			if(bitacoraActividades != null && bitacoraActividades.getUrlPantalla()!= null ) {
				logger.debug("urlPantalla: " + bitacoraActividades.getUrlPantalla() ); 
				sq.append(" and  pantalla.url_pantalla  =  '" + bitacoraActividades.getUrlPantalla() + "' ");
			}
			if(bitacoraActividades != null && bitacoraActividades.getNombreModulo()!= null ) {
				logger.debug("NombreModulo: " + bitacoraActividades.getNombreModulo() ); 
				sq.append(" and  modulo.nombre nombre_modulo  =  '" + bitacoraActividades.getNombreModulo() + "' ");
			}

			sq.append(" ) as a where 1=1  "); 




			logger.debug("query obtenerBitacotaTransaccionalidad fecha:  " + sq);
		}catch(Exception e) {
			logger.error("Error generando query dinamico para bitacora Actividades " + e.getMessage());
			e.printStackTrace();
			sq =  null; 
		}

		return sq; 
	}


	@Override
	public List<String> obtenerfiltro(BitacoraActividad bitacoraActividades, String filtro) {
		List<String> resultado = null;
		try {
			StringBuilder sq = new StringBuilder();

			sq.append(" select cast("+ filtro +" AS varchar) from (   ");
			sq.append( this.geneararQueryBitacora(bitacoraActividades) );
			sq.append(" group by  " + filtro );

			logger.debug("query obtenerfiltro:  " + sq);

			Query query = entityManager.createNativeQuery(sq.toString());

			List<Object[]> temp = query.getResultList();


			if (temp != null && temp.size() > 0) {
				logger.debug("registros recibidos: " + temp.size() );
				resultado  = new ArrayList<>();
				for (Object obj : temp) {
					resultado.add(obj != null ? ((String) obj) : null); 
				}
				logger.debug("numero de registros:  " + resultado.size());
			}
		}catch(Exception e) {
			logger.error("error: " + e.getMessage());
			e.printStackTrace();
			resultado= null; 
		}

		return resultado;
	}



	@Override
	public DetalleBitacoraAtividad obtenerListaDetalleBitacoraActividades(Integer idBitacora) {
		StringBuilder sq = new StringBuilder();
		DetalleBitacoraAtividad detalleBitacoraAtividad = null; 

		try {

			sq.append("SELECT registra.id_registro_modificado ,registra.nombre_entidad ,registra.tipo_operacion ,registra.estado_anterior ,registra.estado_posterior ");
			sq.append(",registra.fecha_registro ,registra.id_bitacora ");
			sq.append("FROM bitacora_actividad_detalle registra where registra.id_bitacora   = ? ");



			logger.info("query obtenerListaDetalleBitacoraActividades idbitacora ("+ idBitacora +"):  " + sq);

			Query query = entityManager.createNativeQuery(sq.toString())
					.setParameter(1, idBitacora);

			List<Object[]> temp = query.getResultList();


			if (temp != null && temp.size()>0 ) {
				for (Object[] obj : temp) {
					detalleBitacoraAtividad = new DetalleBitacoraAtividad(); 
					
					detalleBitacoraAtividad.setIdRegistroModificado(obj[0] != null ? ((BigInteger) obj[0]) : null);
					detalleBitacoraAtividad.setNombreEntidad(obj[1] != null ? ((String) obj[1]) : null);
					detalleBitacoraAtividad.setTipo_operacion(obj[2] != null ? ((String) obj[2]) : null);
					detalleBitacoraAtividad.setEstadoAnterior(obj[3] != null ? ((String) obj[3]) : null);
					detalleBitacoraAtividad.setEstadoPosterior(obj[4] != null ? ((String) obj[4]) : null);
					detalleBitacoraAtividad.setFechaRegistro(obj[5] != null ? (Date)obj[5] : null);
					detalleBitacoraAtividad.setIdBitacora(obj[6] != null ? ((BigInteger) obj[6]) : null);

				}
				logger.info("detalle:  " + detalleBitacoraAtividad);
			}
		}catch(Exception e) {
			logger.info("error: " + e.getMessage());
			e.printStackTrace();
			detalleBitacoraAtividad= null; 
		}
		return detalleBitacoraAtividad;
	}
}
