package com.pro.paneldeusuarios.serviceimpl;




import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import org.openxmlformats.schemas.drawingml.x2006.chart.STRadarStyle;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;
import org.springframework.stereotype.Service;

import com.pro.base.service.BitacoraActividadDetalleService;
import com.pro.base.service.BitacoraActividadService;
import com.pro.base.utils.StrSQLQuery;
import com.pro.paneldeusuarios.dao.PasswordService;
import com.pro.paneldeusuarios.dao.UsuarioDAO;
import com.pro.paneldeusuarios.dao.UsuarioJPA;
import com.pro.paneldeusuarios.dao.UsuarioRolDAO;
import com.pro.paneldeusuarios.entity.Rol;
import com.pro.paneldeusuarios.entity.Usuario;
import com.pro.paneldeusuarios.service.UsuarioService;
import com.pro.paneldeusuarios.vo.RolVO;
import com.pro.paneldeusuarios.vo.UsuarioVO;
import com.pro.pap.mercados.dao.UsuarioCustodioDAO;


@Service
@Qualifier(value= "usuarioService")
@Repository
public class UsuarioServiceImpl  implements UsuarioService  {



	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@Autowired
	private UsuarioDAO usuarioDAO;
	@Autowired
	private UsuarioJPA usuarioJPA;
	@Autowired
	private PasswordService passwordService;
	@Autowired
	private UsuarioRolDAO usuarioRolDAO;
	@Autowired
	private UsuarioCustodioDAO usuarioCustodioDAO;
	@Autowired
	private BitacoraActividadService bitacoraActividadService;

	private SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyyMMdd", new Locale("es","MX"));
	private static Logger LOGGER = LoggerFactory.getLogger(UsuarioServiceImpl.class);
	
	UsuarioVO usuarioResp = new UsuarioVO();

	protected UsuarioDAO getBaseDAO() {
		return this.usuarioDAO;
	}
	
	@Override
	public List<UsuarioVO> buscarTodosPorRol(Integer idRol) {
		List<UsuarioVO> listaVO = null;
		List<Usuario> lista = null;

		lista = usuarioDAO.buscarTodosPorRol(idRol);
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<UsuarioVO>();
			for(Usuario usuario:lista){
				UsuarioVO usuarioVO = new UsuarioVO();

				usuarioVO.setId(usuario.getIdUsuario());
				usuario.setUsuario(usuario.getUsuario());
				usuarioVO.setNombre(usuario.getNombre()+" "+usuario.getPaterno()+" "+usuario.getMaterno());
				
				
				listaVO.add(usuarioVO);
			}
			//TODO: EIBISA - Implementa Bitacora de actividades
			bitacoraActividadService.insertaBitacoraActividadDespues(12, "usuario,usuario_tramite" ,StrSQLQuery.QUERY_USUARIO);
			
		}
		return listaVO;
	}

	public List<UsuarioVO> buscarTodos() {
		List<UsuarioVO> listaVO = null; 
		List<Usuario> lista = null;

		lista = usuarioDAO.buscarTodos();
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<UsuarioVO>();
			for(Usuario usuario:lista){
				UsuarioVO usuarioVO = new UsuarioVO();

				Set<RolVO> rolesDTO = null;
				Set<Rol> roles = null;
				roles =  usuario.getRoles();
				if (roles != null){
					rolesDTO = new HashSet<RolVO>();
					for(Rol rol: roles){
						RolVO rolVO = new RolVO();
						rolVO.setDescripcion(rol.getDescripcion());
						rolVO.setIdRol(rol.getIdRol());
						rolVO.setNombre(rol.getNombre());
						rolVO.setSeleccionado(rol.getSeleccionado());
						rolesDTO.add(rolVO);
					}
					usuarioVO.setRoles(rolesDTO);
				}

				usuarioVO.setPassword(usuario.getPassword());
				usuarioVO.setId(usuario.getIdUsuario());
				usuarioVO.setIntentosFallidos(usuario.getIntentosFallidos());
				if(usuarioVO.getIntentosFallidos() != null && usuarioVO.getIntentosFallidos() < 5)
					usuarioVO.setBloqueadoPorIntentos("NO");
				else
					usuarioVO.setBloqueadoPorIntentos("SI");
				usuarioVO.setIterations(usuario.getIterations());
				usuarioVO.setSalt(usuario.getSalt());
				usuarioVO.setEstatus(usuario.getEstatus());
				if(usuario.getEstatus() != null && usuario.getEstatus().intValue() == 1)
					usuarioVO.setEstatusDesc("Activo");
				else
					usuarioVO.setEstatusDesc("Inactivo");
				usuarioVO.setTemporizadorBloqueo(usuario.getTemporizadorBloqueo());
				usuarioVO.setUsuario(usuario.getUsuario());
				usuarioVO.setCorreo(usuario.getCorreo());
				usuarioVO.setNombre(usuario.getNombre());
				usuarioVO.setFechaUltimoAcceso(usuario.getFechaUltimoAcceso());
				usuarioVO.setFechaAlta(usuario.getFechaAlta());
				if(usuarioVO.getRoles() != null && usuarioVO.getRoles().size()>0)
					usuarioVO.setDescripcionRoles(usuarioVO.getRoles().toString());

				listaVO.add(usuarioVO);
			}
			//TODO: EIBISA - Implementa Bitacora de actividades
			 bitacoraActividadService.insertaBitacoraActividadDespues(12, "Usuario" ,"SELECT su FROM Usuario AS su  LEFT JOIN FETCH su.roles  as roless");
			
		}
		return listaVO;
	}
	
	@Override
	public UsuarioVO buscarPorIdUsuarioSistema(String usuarioSistema, Boolean conRoles){
		UsuarioVO usuarioVO = null;
		Usuario usuario = usuarioJPA.usuario(usuarioSistema);
		if(usuario != null){
			usuarioVO = new UsuarioVO();

			if(conRoles){
				Set<RolVO> rolesDTO = null;
				Set<Rol> roles = null;
				try {
					roles = usuarioRolDAO.buscarRolesSeleccionadosPorUsuario(usuario.getIdUsuario());
				} catch (Exception e) {
					e.printStackTrace();
				}
				if (roles != null){
					rolesDTO = new LinkedHashSet<RolVO>();
					for(Rol rol: roles){
						RolVO rolVO = new RolVO();
						rolVO.setDescripcion(rol.getDescripcion());
						rolVO.setIdRol(rol.getIdRol());
						rolVO.setNombre(rol.getNombre());
						rolVO.setSeleccionado(rol.getSeleccionado());
						rolesDTO.add(rolVO);
					}
				}
				usuarioVO.setRoles(rolesDTO);
			}
			usuarioVO.setFechaCambioPw(usuario.getFechaCambioPw());
			usuarioVO.setPassword(usuario.getPassword());
			usuarioVO.setId(usuario.getIdUsuario());
			usuarioVO.setIntentosFallidos(usuario.getIntentosFallidos());
			if(usuarioVO.getIntentosFallidos() != null && usuarioVO.getIntentosFallidos() < 5)
				usuarioVO.setBloqueadoPorIntentos("NO");
			else
				usuarioVO.setBloqueadoPorIntentos("SI");
			usuarioVO.setIterations(usuario.getIterations());
			usuarioVO.setSalt(usuario.getSalt());
			usuarioVO.setEstatus(usuario.getEstatus());
			if(usuario.getEstatus() != null && usuario.getEstatus().intValue() == 1)
				usuarioVO.setEstatusDesc("Activo");
			else
				usuarioVO.setEstatusDesc("Inactivo");
			usuarioVO.setTemporizadorBloqueo(usuario.getTemporizadorBloqueo());
			usuarioVO.setUsuario(usuario.getUsuario());
			usuarioVO.setCorreo(usuario.getCorreo());
			usuarioVO.setNombre(usuario.getNombre());
			usuarioVO.setPaterno(usuario.getPaterno());
			usuarioVO.setMaterno(usuario.getMaterno());
			usuarioVO.setFechaUltimoAcceso(usuario.getFechaUltimoAcceso());
			usuarioVO.setFechaAlta(usuario.getFechaAlta());
			if(usuarioVO.getRoles() != null && usuarioVO.getRoles().size()>0)
				usuarioVO.setDescripcionRoles(usuarioVO.getRoles().toString());
			usuarioVO.setCambiarPassword(usuario.getCambiarPassword());
			//TODO: EIBISA - Implementa Bitacora de actividades 
			bitacoraActividadService.insertaBitacoraActividadDespues(12,"cat_rol,usurio_rol", StrSQLQuery.QUERY_ROL);
			
		}
		return usuarioVO;
	}
	
	@Override
	public List<UsuarioVO> buscar(UsuarioVO usuarioVO, Boolean conRoles) {
		List<UsuarioVO> listaVO = null;
		List<Usuario> lista = null;

		lista = usuarioDAO.buscar(this.mapeaParametros(usuarioVO));
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<UsuarioVO>();
			for(Usuario usuario:lista){
				UsuarioVO localSecurityUserVO = new UsuarioVO();

				if(conRoles){
					Set<RolVO> rolesDTO = null;
					Set<Rol> roles = null;
					try {
						roles = usuarioRolDAO.buscarRolesPorUsuario(usuario.getIdUsuario());
					} catch (Exception e) {
						e.printStackTrace();
					}
					if (roles != null){
						rolesDTO = new HashSet<RolVO>();
						for(Rol rol: roles){
							RolVO rolVO = new RolVO();
							rolVO.setDescripcion(rol.getDescripcion());
							rolVO.setIdRol(rol.getIdRol());
							rolVO.setNombre(rol.getNombre());
							rolVO.setSeleccionado(true);
							rolesDTO.add(rolVO);
						}
					}
					localSecurityUserVO.setRoles(rolesDTO);
				}

				localSecurityUserVO.setPassword(usuario.getPassword());
				localSecurityUserVO.setId(usuario.getIdUsuario());
				localSecurityUserVO.setIntentosFallidos(usuario.getIntentosFallidos());
				if(localSecurityUserVO.getIntentosFallidos() != null && localSecurityUserVO.getIntentosFallidos() < 5)
					localSecurityUserVO.setBloqueadoPorIntentos("NO");
				else
					localSecurityUserVO.setBloqueadoPorIntentos("SI");
				localSecurityUserVO.setIterations(usuario.getIterations());
				localSecurityUserVO.setSalt(usuario.getSalt());
				localSecurityUserVO.setEstatus(usuario.getEstatus());
				if(usuario.getEstatus() != null && usuario.getEstatus().intValue() == 1)
					localSecurityUserVO.setEstatusDesc("Activo");
				else
					localSecurityUserVO.setEstatusDesc("Inactivo");
				localSecurityUserVO.setTemporizadorBloqueo(usuario.getTemporizadorBloqueo());
				localSecurityUserVO.setUsuario(usuario.getUsuario());
				localSecurityUserVO.setCorreo(usuario.getCorreo());
				localSecurityUserVO.setNombre(usuario.getNombre());
				localSecurityUserVO.setFechaUltimoAcceso(usuario.getFechaUltimoAcceso());
				localSecurityUserVO.setFechaAlta(usuario.getFechaAlta());
				if(localSecurityUserVO.getRoles() != null && localSecurityUserVO.getRoles().size()>0)
					localSecurityUserVO.setDescripcionRoles(localSecurityUserVO.getRoles().toString());

				listaVO.add(localSecurityUserVO);
				//TODO: EIBISA - Implementa Bitacora de actividades 
				bitacoraActividadService.insertaBitacoraActividadDespues(12,"cat_rol,usuario_rol",StrSQLQuery.QUERY_ROL_USUARIO);
				
			}
		}
		return listaVO;
	}

	@Override
	public int contar(UsuarioVO usuarioVO) {

		int total = usuarioDAO.contar(this.mapeaParametros(usuarioVO));

		return total;
	}

	public int contar(Map<String, Object> parametros) {

		int total = usuarioDAO.contar(parametros);

		return total;
	}

	@Override
	public List<UsuarioVO> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	private Map<String, Object> mapeaParametros(UsuarioVO usuarioVO){
		Map<String, Object> parametros = null;

		if(usuarioVO != null){
			parametros = new HashMap<String, Object>();

			if(usuarioVO.getItemsPerPage() != null)
				parametros.put("itemsPerPage", usuarioVO.getItemsPerPage());

			if(usuarioVO.getPageNumber() != null)
				parametros.put("pageNumber", usuarioVO.getPageNumber());

			if(usuarioVO.getUsuario() != null && !usuarioVO.getUsuario().equals(""))
				parametros.put("username", usuarioVO.getUsuario());

			if(usuarioVO.getNombre() != null && !usuarioVO.getNombre().equals(""))
				parametros.put("nombre", usuarioVO.getNombre());

			if(usuarioVO.getCorreo()!= null && !usuarioVO.getCorreo().equals(""))
				parametros.put("correo", usuarioVO.getCorreo());

			if(usuarioVO.getEstatus() != null){
				if(usuarioVO.getEstatus() == 1)
					parametros.put("status", 1);
				else  if(usuarioVO.getEstatus() == 2)
					parametros.put("status", 0);

			}

			if(usuarioVO.getBloqueadoPorIntentos() != null){
				if(usuarioVO.getBloqueadoPorIntentos().equals("1"))
					parametros.put("intentosFallidos", ">= 5");
				else  if(usuarioVO.getBloqueadoPorIntentos().equals("2"))
					parametros.put("intentosFallidos", "< 5");
			}

			if(usuarioVO.getFechaAlta() != null){
				parametros.put("fechaAlta", formatoFecha.format(usuarioVO.getFechaAlta()));
			}

			if(usuarioVO.getFechaUltimoAcceso() != null)
				parametros.put("fechaUltimoAcceso", formatoFecha.format(usuarioVO.getFechaUltimoAcceso()));

			if(usuarioVO.getIdRol() != null && usuarioVO.getIdRol() > 0 )
				parametros.put("idRol", usuarioVO.getIdRol());
		}
		return parametros;
	}


	@Override
	public void guardar(UsuarioVO usuarioVO, boolean prospecto) {
          Usuario usresp = new Usuario();
		try{
			if(usuarioVO != null){
				if( usuarioDAO.buscarByIdUsuarioSistema(usuarioVO.getUsuario()) == null){
					Set<RolVO> rolesDTO = usuarioVO.getRoles();
					Set<Rol> roles = null;
					if (rolesDTO != null){
						roles = new HashSet<Rol>();
						for(RolVO rolVO: rolesDTO){
							Rol rol = new Rol();
							rol.setDescripcion(rolVO.getDescripcion());
							rol.setIdRol(rolVO.getIdRol());
							rol.setNombre(rolVO.getNombre());
							roles.add(rol);
						}
					}

					Usuario usuario = new Usuario();

					usuario.setIdUsuario(null);
					
					usuario.setMaterno(usuarioVO.getMaterno());
					usuario.setPaterno(usuarioVO.getPaterno());
					
					usuario.setIdProspecto(usuarioVO.getIdPospecto());
					

					usuario.setIterations(usuarioVO.getIterations());
					usuario.setSalt(usuarioVO.getSalt());
					usuario.setTemporizadorBloqueo(usuarioVO.getTemporizadorBloqueo());
					usuario.setFechaUltimoAcceso(usuarioVO.getFechaUltimoAcceso());
					usuario.setFechaCambioPw(new Date());

					usuario.setIntentosFallidos(usuarioVO.getIntentosFallidos());
					usuario.setEstatus(1); //ACTIVO
					usuario.setUsuario(usuarioVO.getUsuario());
					usuario.setCorreo(usuarioVO.getCorreo());
					usuario.setNombre(usuarioVO.getNombre());
					usuario.setFechaAlta(new Date());
					Calendar cal = Calendar.getInstance();
					cal.add(Calendar.SECOND, -1);
					usuario.setTemporizadorBloqueo(cal.getTime());

					usuario.setRoles(roles);


					String[] argumentos = null;
					String passwordGenerado = null;
					if(usuarioVO.getGenerarPassword() != null && usuarioVO.getGenerarPassword()){
						passwordGenerado = passwordService.generarPassword2(usuario.getUsuario());
					}else{
						passwordGenerado = passwordService.generatePasswordWithPassword(usuarioVO.getPassword());
					}
					argumentos = passwordGenerado.split(":");

					passwordGenerado = argumentos[0];
					String iterations = argumentos[1];
					String salt = argumentos[2];
					String hash = argumentos[3];
					
					usuario.setCambiarPassword(true);
					usuario.setPassword(hash);
					usuario.setSalt(salt);
					usuario.setIterations(Integer.valueOf(iterations));
					usuario.setIntentosFallidos(0);

					usuarioDAO.guardar(usuario);
					usresp = usuarioDAO.guardarUsuario();
					this.usuarioResp.setIdUsuario(usresp.getIdUsuario());
					usuarioVO.setIdUsuario(usuario.getIdUsuario());
					//TODO: EIBISA - Implementa Bitacora de actividades 
					bitacoraActividadService.insertaBitacoraActividadDespues(10, "usuario",null);
					
					Map<String, String> mapaParametros = new HashMap<String, String>();
					mapaParametros.put("usuario", usuario.getUsuario());
					mapaParametros.put("correo", usuario.getCorreo());
					mapaParametros.put("password", passwordGenerado);
					String to = usuario.getCorreo();
/*					if(prospecto){
						emailService.setData(EventoCorreo.CONFIRMACION_ALTA_CUENTA, mapaParametros, to, "");
					}else{
						emailService.setData(EventoCorreo.ALTA_USUARIO, mapaParametros, to, "" );
					}
					emailService.run();*/
					
					usuarioVO.setIdError("0");
				}else{
					usuarioVO.setIdError("-1");
					usuarioVO.setDescripcionError("El usuario ya existe, no se puede volver a guardar");
				}
			}else{
				usuarioVO = new UsuarioVO();
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError("El usuario no puede estar vacio");
			}
		}catch(Exception e){
			e.printStackTrace();
			usuarioVO.setDescripcionError("Error desconocido, favor de verificar con sistemas");
			usuarioVO.setIdError("-1");
		}


		return;
	}
	
	@Override
	public void guardar(UsuarioVO usuarioVO) {

		this.guardar(usuarioVO, false);
	}

	@Override
	public void actualizar(UsuarioVO usuarioVO) {

		try{

			Set<RolVO> rolesDTO = usuarioVO.getRoles();
			Set<Rol> roles = null;
			if (rolesDTO != null){
				roles = new HashSet<Rol>();
				for(RolVO rolVO: rolesDTO){
					if(rolVO.getSeleccionado()){
						Rol rol = new Rol();
						rol.setDescripcion(rolVO.getDescripcion());
						rol.setIdRol(rolVO.getIdRol());
						rol.setNombre(rolVO.getNombre());
						roles.add(rol);
					}
				}
			}

			Usuario usuario = usuarioDAO.buscarByIdUsuarioSistema(usuarioVO.getUsuario());

			usuario.setNombre(usuarioVO.getNombre());
			usuario.setCorreo(usuarioVO.getCorreo());

			usuario.setTemporizadorBloqueo(usuarioVO.getTemporizadorBloqueo());
			usuario.setFechaUltimoAcceso(usuarioVO.getFechaUltimoAcceso());
			usuario.setFechaCambioPw(usuarioVO.getFechaCambioPw());

			usuario.setIntentosFallidos(usuarioVO.getIntentosFallidos());

			usuario.setRoles(roles);

			usuarioDAO.guardar(usuario);
			//TODO: EIBISA - Implementa Bitacora de actividades 
			bitacoraActividadService.insertaBitacoraActividadDespues(10, "usuario",null);

			usuarioVO.setIdError("0");
		}catch (Throwable e) {
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		}


		return;
	}

	@Override
	public void recuperarPassword(UsuarioVO usuarioVO) {

		usuarioVO.setIdError("0");
		
		usuarioVO.setUsuario(usuarioVO.getCorreo());
		
		boolean continuar = true;
		Usuario usuario = null;
		try{
			if(usuarioVO.getUsuario() != null ){
				usuario = usuarioDAO.buscarByIdUsuarioSistema(usuarioVO.getUsuario());
				continuar = this.usuarioValido(usuario, usuarioVO);
			}else{
					usuarioVO.setIdError("-1");
					usuarioVO.setDescripcionError(" Hubo un error al recuperar la contrase\u00f1a ");
					continuar = false;
				
			}

			if(continuar && usuario != null){

				String tempPassword = passwordService.generarPassword(usuario.getUsuario());

				Map<String, String> mapaParametros = new HashMap<String, String>();
				mapaParametros.put("usuario", usuario.getUsuario());
				mapaParametros.put("password", tempPassword);
				/*emailService.setData(EventoCorreo.RECUPERAR_PASSWORD, mapaParametros, usuarioVO.getCorreo(), "");
				emailService.run();*/
				//TODO: EIBISA - Implementa Bitacora de actividades 
				bitacoraActividadService.insertaBitacoraActividadDespues(12, "Usuario",null);
			}

		}catch (Throwable e) {
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		}

		return;
	}
	
	private boolean usuarioValido(Usuario usuario, UsuarioVO usuarioVO){
		boolean continuar = true;
		
		if(usuario == null){
			usuarioVO.setIdError("-1");
			usuarioVO.setDescripcionError(" Hubo un error al recuperar la contrase\u00f1a ");
			continuar = false;
		}

		if(continuar && usuarioVO.getCorreo() == null ){
			usuarioVO.setIdError("-1");
			usuarioVO.setDescripcionError(" El correo no puede estar vacio ");
			continuar = false;
		}

		if(continuar && !usuario.getCorreo().equals(usuarioVO.getCorreo())){
			usuarioVO.setIdError("-1");
			usuarioVO.setDescripcionError(" Hubo un error al recuperar la contrase\u00f1a ");
			continuar = false;
		}

		if(continuar && usuario.getEstatus() != 1){
			usuarioVO.setIdError("-1");
			usuarioVO.setDescripcionError(" Hubo un error al recuperar la contrase\u00f1a ");
			continuar = false;
		}
		 
		
		return continuar;
	}

	@Override
	public void generarNuevoPassword(UsuarioVO usuarioVO) {

		usuarioVO.setIdError("0");
		boolean continuar = true;
		try{

			Usuario usuario = usuarioDAO.buscarByIdUsuarioSistema(usuarioVO.getUsuario());

			if(usuario == null){
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" No se encontro el usuario ");
				continuar = false;
			}

			if(continuar && usuario.getCorreo() == null ){
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" El correo no puede estar vacio ");
				continuar = false;
			}

			if(continuar && !usuario.getCorreo().equals(usuarioVO.getCorreo()) ){
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" El correo que se introdujo no es el mismo que se tienen en el sistema ");
				continuar = false;
			}

			if(continuar && usuario.getEstatus() != 1){
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" El usuario no se encuentra activo ");
				continuar = false;
			}

			if(continuar){

				String tempPassword = passwordService.generarPassword(usuario.getUsuario());

				Map<String, String> mapaParametros = new HashMap<String, String>();
				mapaParametros.put("usuario", usuario.getUsuario());
				mapaParametros.put("password", tempPassword);
/*				emailService.setData(EventoCorreo.GENERAR_PASSWORD, mapaParametros, usuarioVO.getCorreo(), "");
				emailService.run();*/
				//TODO: EIBISA - Implementa Bitacora de actividades 
				bitacoraActividadService.insertaBitacoraActividadDespues(12,"Usuario","select * from usuario where usuario = ?1");
			}

		} catch (Throwable e) {
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		}

		return;
	}

	@Override
	public void activarUsuario(UsuarioVO usuarioVO) {

		usuarioVO.setIdError("0");
		try{

			Usuario usuario = usuarioDAO.buscarByIdUsuarioSistema(usuarioVO.getUsuario());

			if(usuario != null){
				usuario.setEstatus(1);
				usuarioDAO.guardar(usuario);
			}else{
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" No se encontro el usuario ");
			}
			//TODO: EIBISA - Implementa Bitacora de actividades 
			bitacoraActividadService.insertaBitacoraActividadDespues(12,"Usuario","select * from usuario where usuario = ?1");
		}catch(Exception e){
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		} catch (Throwable e) {
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		}


		return;
	}

	@Override
	public void desactivarUsuario(UsuarioVO usuarioVO) {

		usuarioVO.setIdError("0");
		try{

			Usuario usuario = usuarioDAO.buscarByIdUsuarioSistema(usuarioVO.getUsuario());

			if(usuario != null){
				usuario.setEstatus(0);
				usuarioDAO.guardar(usuario);
				//TODO: EIBISA - Implementa Bitacora de actividades 
				bitacoraActividadService.insertaBitacoraActividadDespues(24, "Usuario",null);
			}else{
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" No se encontro el usuario ");
			}


		}catch(Exception e){
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		} catch (Throwable e) {
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		}


		return;
	}

	@Override
	public void cambiarPassword(UsuarioVO usuarioVO) {

		usuarioVO.setIdError("0");
		try{

			Usuario usuario = usuarioDAO.buscarByIdUsuarioSistema(usuarioVO.getUsuario());
			boolean continuar = true;

			if(usuario == null){
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" no se encontro el usuario ");
				continuar = false;
			}

			if(continuar && usuario.getCorreo() == null ){
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" el correo no puede estar vacio ");
				continuar = false;
			}

			if(continuar && !usuario.getCorreo().equals(usuarioVO.getCorreo())){
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" el correo que se introdujo no es el mismo que se tienen en el sistema ");
				continuar = false;
			}

			if(continuar && usuario.getEstatus() != 1){
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" el usuario no se encuentra activo ");
				continuar = false;
			}

			if(continuar && ( usuarioVO.getPassword() == null || usuarioVO.getPassword().equals("") || usuarioVO.getPassword().length() < 8 )){
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" introducir un contrase\u00f1aa con almenos una longitud de 8 caracteres ");
				continuar = false;
			}

			if(continuar){
				passwordService.cambiaPassword(usuario.getUsuario(), usuarioVO.getPassword());

				Map<String, String> mapaParametros = new HashMap<String, String>();
				mapaParametros.put("usuario", usuario.getUsuario());
				mapaParametros.put("password", usuarioVO.getPassword());
				/*emailService.setData(EventoCorreo.CAMBIAR_PASSWORD, mapaParametros, usuarioVO.getCorreo(), "");
				emailService.run();*/
				//TODO: EIBISA - Implementa Bitacora de actividades 
				bitacoraActividadService.insertaBitacoraActividadDespues(5, "Usuario",null);
			}

			
		}catch(Exception e){
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		} catch (Throwable e) {
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		}


		return;
	}

	@Override
	public void desbloquePorIntentos(UsuarioVO usuarioVO) {
		usuarioVO.setIdError("0");
		try{

			Usuario usuario = usuarioDAO.buscarByIdUsuarioSistema(usuarioVO.getUsuario());

			if(usuario != null){
				usuario.setIntentosFallidos(0);
				Calendar cal = Calendar.getInstance();
				cal.add(Calendar.MINUTE, -1);
				usuario.setTemporizadorBloqueo(cal.getTime());
				usuarioDAO.guardar(usuario);
				//TODO: EIBISA - Implementa Bitacora de actividades 
				bitacoraActividadService.insertaBitacoraActividadDespues(25, "Usuario",null);
			}else{
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" No se encontro el usuario ");
			}


		}catch(Exception e){
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		} catch (Throwable e) {
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		}


		return;
	}

	@Override
	public UsuarioVO buscarUsuarioPorId(int id) {
		Usuario user = usuarioDAO.buscarUsuarioPorId(id);
		UsuarioVO usuario = null;
		
		if(user != null){
			usuario = new UsuarioVO();
			
			usuario.setId(id);
			usuario.setUsuario(user.getUsuario());
			usuario.setEstatus(user.getEstatus());
			usuario.setNombre(user.getNombre());
			usuario.setPaterno(user.getPaterno());
			usuario.setMaterno(user.getMaterno());
			usuario.setCorreo(user.getCorreo());
			usuario.setFechaAlta(user.getFechaAlta());
			usuario.setIdPospecto(user.getIdProspecto());
			//TODO: EIBISA - Implementa Bitacora de actividades 
			bitacoraActividadService.insertaBitacoraActividadDespues(12, "Usuario","SELECT * FROM usuario WHERE id_usuario =?1");
		}
		return usuario;
	}

	@Override
	public List<UsuarioVO> usuariosCreadosHoy() {
	 List<Usuario> listUsuarios =	usuarioDAO.buscarUsuariosCreadosHoy();
	 List<UsuarioVO> listUsuariosVO = null;
	 
	 if(listUsuarios.size()>0){
		 listUsuariosVO = new ArrayList<UsuarioVO>();
		 for (Usuario user : listUsuarios) {
			 
			 UsuarioVO usuario = new UsuarioVO();
				
				usuario.setId(user.getIdUsuario());
				usuario.setUsuario(user.getUsuario());
				usuario.setEstatus(user.getEstatus());
				usuario.setNombre(user.getNombre());
				usuario.setPaterno(user.getPaterno());
				usuario.setMaterno(user.getMaterno());
				usuario.setCorreo(user.getCorreo());
				usuario.setFechaAlta(user.getFechaAlta());
				
				listUsuariosVO.add(usuario);
			  
		}
		    //TODO: EIBISA - Implementa Bitacora de actividades 
			bitacoraActividadService.insertaBitacoraActividadDespues(10, "Usuario",StrSQLQuery.QUERY_CREADOS_HOY);
	 }
		return listUsuariosVO;
	}

	@Override
	public UsuarioVO obtener() {
		// TODO Auto-generated method stub
		return this.usuarioResp;
	}

	@Override
	public String buscarUsuarioCustodioXUsuarioSistema(String usuarioSistema) {
		
		
		return usuarioCustodioDAO.buscarUsuarioCustodioXUsuarioSistema(usuarioSistema);
	}


}
