package com.pro.base.service.impl;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;
import java.util.regex.Matcher;


import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.base.constantes.Constantes;
import com.pro.base.dao.BitacoraActividadDAO;
import com.pro.base.dao.CatalogoPantallaBitacoraDAO;
import com.pro.base.dto.BitacoraActividadVO;
import com.pro.base.dto.BitacoraActividadDetalleVO;
import com.pro.base.entity.BitacoraActividad;
import com.pro.base.entity.CatalogoEventoBitacora;
import com.pro.base.entity.CatalogoPantallaBitacora;
import com.pro.base.entity.DetalleBitacoraAtividad;
import com.pro.base.entity.LogEventos;
import com.pro.base.service.BitacoraActividadService;


//***********************************************//
//** FUNCIONALIDAD DEL OBJETO: Registra actividad usuario en entidad BitacoraAvidaes
//** Principal: ABS
//** Fecha Creación: 13/06/2024
//**  
//*

@Service()
public class BitacoraActividadServiceImpl implements BitacoraActividadService {
	private static final Logger logger = LoggerFactory.getLogger(BitacoraActividadServiceImpl.class);

	@Autowired
	private BitacoraActividadDAO bitacoraActividaDao;

	@Autowired
	private CatalogoPantallaBitacoraDAO catPantallaBitacoraDAO;

	@Autowired
	private HttpServletRequest request;

	@Override // datos antes loguearse el usuario
	public void insertaBitacoraActividadAntes(Integer idEvento, String url, String user, int idRol, String tabla, String sql) {  
		try {
			String nombreUsuario = user;
			String[] listaDatosUsuario = this.obtieneDatosUsuario(nombreUsuario);

			Date fechaActual = new Date();
			String[] tokens = this.obtenerTokensDatosUsuario(listaDatosUsuario);

			logger.info("idEvento= " +idEvento + ", url: " + url + ", tokens: " + tokens + ", user: " + user + ", tabla: " + tabla +", sql: " + sql + ", fechaActual: " + fechaActual );

			if (tokens != null) {
				BitacoraActividad bitacoraActividades = construirBitacora(idEvento, url, tokens, user, tabla, sql,  fechaActual);

				try {
					bitacoraActividaDao.insertaBitacoraActividad(bitacoraActividades);
				} catch (Exception e) {
					logger.error("Error al insertar la bitácora de actividades antes de loguearse el usuario", e);
				}
			}else {
				logger.warn("token nulo : " + listaDatosUsuario);
			}
		}catch(Exception e) {
			logger.error("Error al insertar la bitácora de actividades General: ", e.getMessage());
			e.printStackTrace();
		}
	}   


	@Override // datos despues de loguearse el usuario
	public BitacoraActividadVO insertaBitacoraActividadDespues(Integer idEvento, String tabla, String sql) {
		BitacoraActividadVO resultado = null; 
		try {
			String[] listaDatosUsuario = this.obtieneDatosUsuario(this.getCurrentUsername());

			Date fechaActual = new Date();
			String[] tokens = this.obtenerTokensDatosUsuario(listaDatosUsuario);

			logger.info("idEvento= " +idEvento + ", tokens: " + tokens  + ", tabla: " + tabla +", sql: " + sql + ", fechaActual: " + fechaActual + "listaDatosUsuario: " + listaDatosUsuario);


			BitacoraActividad bitacoraActividades=null;

			if (tokens != null) {
				logger.debug("obtenerURLpagina: " + obtieneLogActividad(this.getCurrentUsername()).getDescEvento());
				String urlPagina = this.obtieneUrlcadena(obtieneLogActividad(this.getCurrentUsername()).getDescEvento());
				logger.info( "url Pagina: " + urlPagina ); 
				try {
					if (!"inicionew.jsp".equals(urlPagina)) {
						bitacoraActividades = construirBitacora(idEvento, urlPagina, tokens,
								getCurrentUsername(), tabla, sql, fechaActual);

						if(bitacoraActividades.getIdPantalla()!=null) {	     
							BitacoraActividad bitacoraActividadR   = bitacoraActividaDao.insertaBitacoraActividad(bitacoraActividades);
							if (bitacoraActividadR != null ) {
								resultado = new BitacoraActividadVO();
								BeanUtils.copyProperties(bitacoraActividadR, resultado);
							}
							
							
						}
					}
				} catch (Exception e) {
					logger.error("Error al insertar la bitácora de actividades después de loguearse el usuario", e.getMessage());
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
		}
		return resultado;
	}

	public BitacoraActividad obtieneIdBitacora(Integer idEvento,String tabla,String tipoOperacion) {
    	
		 BitacoraActividad bitacoraActividades =null;
		 Date fechaActual = new Date();
	     String[] tokens = obtenerTokensDatosUsuario(this.obtieneDatosUsuario(this.getCurrentUsername()));

	        if (tokens != null) {
	            String urlPagina = obtieneUrlcadena(obtieneLogActividad(getCurrentUsername()).getDescEvento());

	              bitacoraActividades = construirBitacora(idEvento, urlPagina, tokens, this.getCurrentUsername(), tabla, tipoOperacion, fechaActual);

	            try {
	                 bitacoraActividaDao.insertaBitacoraActividad(bitacoraActividades);
	            } catch (Exception e) {
	                logger.error("Error al insertar la bitácora de actividades después de loguearse el usuario", e);
	            }
	        }
	        return bitacoraActividades;
	}
	
	
 
	
	
	@Transactional(Transactional.TxType.REQUIRES_NEW)
	public BitacoraActividad obtieneIdBitacoraFueraTransaccion(Integer idEvento, String tabla, String tipoOperacion) {
	    try {
	        return obtieneIdBitacora(idEvento,tabla,tipoOperacion);
	    } catch (Exception e) {         
	        
	        System.err.println("Error al obtener la bitácora para el idEvento: " + idEvento);
	        e.printStackTrace();         
	        return null;
	    }
	}

	 
	 
	 
	private String[] obtenerTokensDatosUsuario(String[] listaDatosUsuario) {
		if (listaDatosUsuario != null && listaDatosUsuario.length > 0) {
			return listaDatosUsuario[0].split(",");
		}
		return null;
	}

	private BitacoraActividad construirBitacora(Integer idEvento, String urlPagina, String[] tokens, String user,
			String tabla, String sql,  Date fechaActual) {	
		logger.info("idEvento: " +  idEvento + " ,url: " +  urlPagina + " ,tokens: "+ tokens + " ,user: "+ user + 
				" , tabla: "+ tabla + " ,sql: " + (sql!=null? "incluye query": "Query null" ) + "  ,fecha: "+  fechaActual + " ,idusuario: " + tokens[3]);

		String idUser = tokens[3];

		BitacoraActividad bitacoraActividades = new BitacoraActividad();

		try {
			CatalogoPantallaBitacora cpb = ObtieneIdPantalla(urlPagina);

			if(cpb!=null) {

				bitacoraActividades.setCodigoTransaccion(obtieneEvento(idEvento).getCodigo());		
				bitacoraActividades.setIdUsuario(Integer.parseInt(idUser));
				bitacoraActividades.setIdPantalla(cpb.getIdPantalla());
				bitacoraActividades.setIdEvento(obtieneEvento(idEvento).getId());
				bitacoraActividades.setDireccionIp(getClientIpAddress(request));
				bitacoraActividades.setModuloAcceso(urlPagina);
				bitacoraActividades.setFechaTransaccion(fechaActual);
				bitacoraActividades.setTabla(tabla);
				bitacoraActividades.setQuery(sql);
				logger.debug("" + bitacoraActividades);
			} else {
				logger.warn("idPantalla  validar url: " + urlPagina);
			}

		} catch (Exception e) {
			logger.error("Error : " + e.getMessage());
			e.printStackTrace(); 
			bitacoraActividades=  null; 
		} 
		return bitacoraActividades;
	}

	@Override
	public CatalogoEventoBitacora obtieneEvento(int idEvento) {
		CatalogoEventoBitacora resultado=  new CatalogoEventoBitacora(); 
		try {
			resultado= bitacoraActividaDao.obtieneEvento(idEvento);
			logger.debug("CatEvento:  " + resultado);
		} catch (Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
			resultado = null; 
		}
		return resultado;
	}

	@Override
	public LogEventos obtieneLogActividad(String userName) {

		LogEventos resultado=  new LogEventos(); 
		try {
			resultado= bitacoraActividaDao.obtieneLogActividad(userName);
			logger.debug("LogEventos:  " + resultado);
		} catch (Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
			resultado = null; 
		}
		return resultado;
	}



	public CatalogoPantallaBitacora ObtieneIdPantalla(String urlPagina) {
		CatalogoPantallaBitacora resultado=  new CatalogoPantallaBitacora(); 
		try {
			resultado= catPantallaBitacoraDAO.ObtieneIdPantalla(urlPagina);
			logger.info("CatPantallaBitacora:  " + resultado);
		} catch (Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
			resultado = null; 
		}
		return resultado;
	}

	private String[] obtieneDatosUsuario(String nombreUsuario) {

		String[] listaDatosUsuario = null;
		try {

			listaDatosUsuario = bitacoraActividaDao.findDatosUsuario(nombreUsuario);

			logger.info("usuario logueado  " + nombreUsuario);
		} catch (Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
			listaDatosUsuario = null; 
		}
		return listaDatosUsuario;
	}

	@SuppressWarnings("unused")
	private String getCurrentUsername() {
		String username=null;
		try {
			Authentication authentication = SecurityContextHolder.getContext().getAuthentication();

			if (authentication == null || !authentication.isAuthenticated()) {
				logger.warn("No hay usuario autenticado");
				return "No hay usuario autenticado";
			}
			Object principal = authentication.getPrincipal();


			if (authentication.getPrincipal() instanceof UserDetails) {
				username = ((UserDetails) authentication.getPrincipal()).getUsername();

			} else {
				username = authentication.getPrincipal().toString();		}

		} catch (Exception e) {
			logger.error(("Error al obtener el nombre de usuario actual" +e.getMessage()));
			e.printStackTrace();

		}
		return username;
	}

	// obtine rol uusuario
	private String obtenerRolUsuario() {
		String resultado =  null; 
		try {
			Authentication auth = SecurityContextHolder.getContext().getAuthentication();
			if (auth.isAuthenticated()) {

				Object principal = auth.getPrincipal();
				if (principal instanceof UserDetails) {
					UserDetails userDetails = (UserDetails) principal;

					for (GrantedAuthority authority : userDetails.getAuthorities()) {
						resultado =  authority.getAuthority();
					}
				}
			}
		} catch (Exception e) {
			logger.error("", e.getMessage());
			e.printStackTrace();
			resultado = null;
		}
		return resultado;
	}

	private String getClientIpAddress(HttpServletRequest request) {
		String ipAddress = null; 
		try {
			ipAddress = request.getHeader("X-Forwarded-For");
			if (ipAddress == null || ipAddress.isEmpty() || "unknown".equalsIgnoreCase(ipAddress)) {
				ipAddress = request.getHeader("Proxy-Client-IP");
			}
			if (ipAddress == null || ipAddress.isEmpty() || "unknown".equalsIgnoreCase(ipAddress)) {
				ipAddress = request.getHeader("WL-Proxy-Client-IP");
			}
			if (ipAddress == null || ipAddress.isEmpty() || "unknown".equalsIgnoreCase(ipAddress)) {
				ipAddress = request.getHeader("HTTP_CLIENT_IP");
			}
			if (ipAddress == null || ipAddress.isEmpty() || "unknown".equalsIgnoreCase(ipAddress)) {
				ipAddress = request.getHeader("HTTP_X_FORWARDED_FOR");
			}
			if (ipAddress == null || ipAddress.isEmpty() || "unknown".equalsIgnoreCase(ipAddress)) {
				ipAddress = request.getRemoteAddr();
			}
		} catch (Exception e) {
			logger.error("", e.getMessage());
			e.printStackTrace();
			ipAddress = null;
		}
		return ipAddress;
	}


	  


	private String obtieneUrlcadena(String cadena) {
		String[] parts = cadena.split("\\|");
		String result = "";
		try {

			if (parts.length > 0) {
				result = parts[0].trim();
				String regex = ".*/([^/]+\\.jsp)";
				Pattern pattern = Pattern.compile(regex);
				Matcher matcher = pattern.matcher(result);
				if (matcher.find()) {
					result = matcher.group(1);
				} else {
					logger.info("No hay coincidencia en la cadena " + result);
				}
				logger.info("Acceso a la Página: --->" + result);
			} else {
				logger.info("No se encontró el carácter | en la cadena.");
			}

		} catch (Exception e) {
			logger.error("Error: " + e.getMessage());
			e.printStackTrace();
		}
		return result;
	}

	public Date convierteFechaString(String dateString) {
		Date date = null;
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss.SS");

		try {
			date = formatter.parse(dateString);

		} catch (Exception e) {
			logger.error("Error: " + e.getMessage());
			e.printStackTrace();
			date = null; 
		}

		return date;
	}

	@Override
	public List<BitacoraActividadVO> obtenerBitacora(BitacoraActividadVO bitacoraActividadVO) {

		List<BitacoraActividadVO> resultado =  null; 
		try {
			BitacoraActividad bitacoraActividadesOrigen = new BitacoraActividad (); 
			BeanUtils.copyProperties(bitacoraActividadVO, bitacoraActividadesOrigen);

			List<BitacoraActividad> listBitacoraActividades =  bitacoraActividaDao.obtenerBitacora(bitacoraActividadesOrigen); 
			if (listBitacoraActividades!= null && listBitacoraActividades.size()>0) {
				resultado =  new ArrayList<>();
				for (BitacoraActividad bitacoraActividades : listBitacoraActividades) {
					logger.debug("" + bitacoraActividades);
					BitacoraActividadVO registroVO = new BitacoraActividadVO();
					BeanUtils.copyProperties(bitacoraActividades, registroVO);

					if (bitacoraActividades.getDetalleBitacoraAtividad() != null) {
						BitacoraActividadDetalleVO detalleBitacoraAtividadVO = new BitacoraActividadDetalleVO();
						BeanUtils.copyProperties(bitacoraActividades.getDetalleBitacoraAtividad(), detalleBitacoraAtividadVO);

						registroVO.setDetalleBitacoraAtividadVO(detalleBitacoraAtividadVO);
					}
					registroVO.setClaveAplicativo(Constantes.CLAVE_APLICATIVO_PAP_MF);
					resultado.add(registroVO);
				}

				logger.info("resultado " + resultado.size());
			}
		}catch(Exception e) {
			logger.error("Error: " + e.getMessage());
			e.printStackTrace();
			resultado =  null;

		}

		return resultado;
	}


	@Override
	public Integer obtenerNumeroRegistros(BitacoraActividadVO bitacoraActividadVO) {
		Integer resultado = null; 

		try {
			BitacoraActividad bitacoraActividadesOrigen = new BitacoraActividad (); 
			BeanUtils.copyProperties(bitacoraActividadVO, bitacoraActividadesOrigen);
			resultado = bitacoraActividaDao.obtenerNumeroRegistros( bitacoraActividadesOrigen);
			logger.info("Total de registros  " + resultado);
		}catch(Exception e) {
			logger.error("Error: " + e.getMessage());
			e.printStackTrace();
			resultado =  0;

		}
		return resultado;  
	}

	@Override
	public Map<String, List<String>> obtenerfiltro(BitacoraActividadVO bitacoraActividadVO, String[] fields) {
		Map<String, List<String>> results = new HashMap<String, List<String>>();
		try {
			BitacoraActividad bitacoraActividadesOrigen = new BitacoraActividad (); 
			BeanUtils.copyProperties(bitacoraActividadVO, bitacoraActividadesOrigen);

			for (String filtro :fields) {
				try {

					List<String> listaFiltro = bitacoraActividaDao.obtenerfiltro(bitacoraActividadesOrigen,  filtro) ;

					if(filtro.equalsIgnoreCase("status") && listaFiltro!= null ) {
						List<String> listaStatus  =  new ArrayList <>(); 
						for (String filtroStatus :listaFiltro) {
							switch (filtroStatus) {
							case "1":
								listaStatus.add("Activo");
								break;

							case "0":
								listaStatus.add("Inactivo");
								break;

							default:
								listaStatus.add(filtroStatus);
								break;	

							}
						}
						results.put("agg" + filtro, listaStatus);

					}else {
						results.put("agg" + filtro, listaFiltro);
					}
				}catch(Exception e) {
					logger.error("Error: " + e.getMessage());
					e.printStackTrace();
				}
			}
		}catch(Exception e) {
			logger.error("Error: " + e.getMessage());
			e.printStackTrace();
			results= null;
		}
		return results; 
	}

	@Override
	public BitacoraActividadVO obtenerListaDetalleBitacoraActividades(Integer idBitacora) {
		BitacoraActividadVO resultado =  null; 
		try {

			DetalleBitacoraAtividad detalleBitacoraAtividad =  bitacoraActividaDao.obtenerListaDetalleBitacoraActividades(idBitacora); 
			logger.debug("resultadoDAO : " + detalleBitacoraAtividad);
			if (detalleBitacoraAtividad!= null) {
				resultado = new BitacoraActividadVO();
				BitacoraActividadDetalleVO detalleBitacoraAtividadVO = new BitacoraActividadDetalleVO (); 
				BeanUtils.copyProperties(detalleBitacoraAtividad, detalleBitacoraAtividadVO);

				logger.debug("resultado :  " + detalleBitacoraAtividadVO);

				resultado.setIdBitacora(detalleBitacoraAtividadVO.getIdBitacora());
				resultado.setDetalleBitacoraAtividadVO(detalleBitacoraAtividadVO);

			}
		}catch(Exception e) {
			logger.error("Error: " + e.getMessage());
			e.printStackTrace();
			resultado =  null;

		}

		return resultado;
	}


	@Override
	public void obtieneUsuarioRecuperaContrasenia(Integer idEvento,String userName,String url,String descripcion) {
		try { 
		String[] listaDatosUsuario = this.obtieneDatosUsuario(userName);

		Date fechaActual = new Date();
	
		String[] tokens = this.obtenerTokensDatosUsuario(listaDatosUsuario);
       
		if (tokens != null) {
			BitacoraActividad bitacoraActividades = construirBitacora(idEvento, url, tokens, userName, descripcion, null,  fechaActual);

			try {
				bitacoraActividaDao.insertaBitacoraActividad(bitacoraActividades);
			} catch (Exception e) {
				logger.error("Error al insertar la bitácora de actividades antes de loguearse el usuario", e);
			}
		}else {
			logger.warn("token nulo : " + listaDatosUsuario);
		}
	}catch(Exception e) {
		logger.error("Error al insertar la bitácora de actividades General: ", e.getMessage());
		e.printStackTrace();
	}
	 
}


	@Override // datos despues de loguearse el usuario
	public BitacoraActividadVO insertaBitacoraActividadDespuesSeguridad(Integer idEvento, String tabla, String sql,String urlPagina) {
		BitacoraActividadVO bitacoraActividadVO = null;
		try {
			String[] listaDatosUsuario = this.obtieneDatosUsuario(this.getCurrentUsername());

			Date fechaActual = new Date();
			String[] tokens = this.obtenerTokensDatosUsuario(listaDatosUsuario);

			logger.info("idEvento= " +idEvento + ", tokens: " + tokens  + ", tabla: " + tabla +", sql: " + sql + ", fechaActual: " + fechaActual + "listaDatosUsuario: " + listaDatosUsuario);


			BitacoraActividad bitacoraActividades=null;

			if (tokens != null) {
				
				logger.info( "url Pagina: " + urlPagina ); 
				try {
					if (!"inicionew.jsp".equals(urlPagina)) {
						bitacoraActividades = construirBitacora(idEvento, urlPagina, tokens,
								getCurrentUsername(), tabla, sql, fechaActual);

						if(bitacoraActividades.getIdPantalla()!=null) {	     
							BitacoraActividad bitacoraActividadDestino = bitacoraActividaDao.insertaBitacoraActividad(bitacoraActividades);
							if (bitacoraActividadDestino != null ) {
								bitacoraActividadVO = new BitacoraActividadVO();
								BeanUtils.copyProperties(bitacoraActividadDestino, bitacoraActividadVO);
							}
						}
					}
					
				} catch (Exception e) {
					logger.error("Error al insertar la bitácora de actividades después de loguearse el usuario", e.getMessage());
					e.printStackTrace();
				}
			}
		} catch (Exception e) {
			logger.error(e.getMessage());
			e.printStackTrace();
			bitacoraActividadVO = null; 
		}
		
		return bitacoraActividadVO; 
	}
	
	@Override
	public String getEntityState(Object entity) {
		ObjectMapper objectMapper = new ObjectMapper();
		try {
			return objectMapper.writeValueAsString(entity);
		} catch (Exception e) {
			return null;
		}
	}
	 
}
