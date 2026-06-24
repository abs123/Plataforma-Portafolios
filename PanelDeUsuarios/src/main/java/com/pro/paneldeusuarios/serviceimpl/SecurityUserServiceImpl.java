package com.pro.paneldeusuarios.serviceimpl;


import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.math.BigInteger;
import java.security.NoSuchAlgorithmException;
import java.security.spec.InvalidKeySpecException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Repository;

import com.pro.base.dto.BitacoraActividadVO;
import com.pro.base.entity.BitacoraActividadDetalle;
import com.pro.base.service.BitacoraActividadDetalleService;
import com.pro.base.service.BitacoraActividadService;
import com.pro.email.dao.entity.EventoCorreo;
import com.pro.email.service.EmailService;
import com.pro.paneldeusuarios.dao.SecurityUsersDAO;
import com.pro.paneldeusuarios.entity.SecurityUsers;
import com.pro.paneldeusuarios.service.SecurityUserService;
import com.pro.paneldeusuarios.vo.RolVO;
import com.pro.paneldeusuarios.vo.SecurityRolVO;
import com.pro.paneldeusuarios.vo.SecurityUsersVO;
import com.pro.paneldeusuarios.vo.UsuarioVO;
import com.pro.pap.mercados.service.util.UtilPassword;





@Repository("UsuarioSecurityUserServiceImpl")
public class SecurityUserServiceImpl extends BaseServiceImpl<SecurityUsersVO>  
implements SecurityUserService  {
	
	private static Logger LOGGER = LoggerFactory.getLogger(SecurityUserServiceImpl.class);
	
	@Autowired
	private BitacoraActividadService bitacoraActividadService;

	
	@Autowired
	private BitacoraActividadDetalleService bitacoraActividadDetalleService;

	@Autowired
	@Qualifier(value="emailService")
	private EmailService emailService;
	
	private SimpleDateFormat formatoFecha = new SimpleDateFormat("yyyyMMdd", new Locale("es","MX"));
	private SimpleDateFormat formatoFecha2 = new SimpleDateFormat("yyyy-MM-dd", new Locale("es","MX"));
	
	


	public SecurityUserServiceImpl() {
		super(SecurityUsersVO.class);
	}


	@Autowired
	private SecurityUsersDAO securityUserDAO;


	protected SecurityUsersDAO getBaseDAO() {
		return this.securityUserDAO;
	}

	public List<SecurityUsersVO> buscarTodos(UsuarioVO usuarioVO) {
		List<SecurityUsersVO> listaVO = null;
		List<SecurityUsers> lista = null;

		lista =         securityUserDAO.buscar(this.mapeaParametros(usuarioVO)); //securityUserDAO.buscarTodos();
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<SecurityUsersVO>();
			for(SecurityUsers securityUser:lista){
				SecurityUsersVO securityUserVO = new SecurityUsersVO();
				SecurityRolVO securityRoleVO = new SecurityRolVO();
				securityUserVO.setEsNueva(securityUser.getEsNueva());
				securityUserVO.setFechaAlta(securityUser.getFechaAlta());
				securityUserVO.setFechaBaja(securityUser.getFechaBaja());
				securityUserVO.setFechaCambioPwd(securityUser.getFechaCambioPwd());
				securityUserVO.setFechaUltimoAcceso(securityUser.getFechaUltimoAcceso());
				securityUserVO.setHashedPassword(securityUser.getHashedPassword());
				securityUserVO.setId(securityUser.getId());
				securityUserVO.setIdAgrupacion(securityUser.getIdAgrupacion());
				securityUserVO.setIdPoliza(securityUser.getIdPoliza());
				securityUserVO.setIdRole(securityUser.getIdRole());
				securityUserVO.setIntentosFallidos(securityUser.getIntentosFallidos());
				securityUserVO.setIterations(securityUser.getIterations());
				securityUserVO.setSalt(securityUser.getSalt());
				securityUserVO.setStatus(securityUser.getStatus());
				securityUserVO.setCorreo(securityUser.getCorreo());
				securityUserVO.setTemporizadorBloqueo(securityUser.getTemporizadorBloqueo());
				securityUserVO.setUsername(securityUser.getUsername());
				securityUserVO.setVigencia(securityUser.getVigencia());
				securityUserVO.setNombres(securityUser.getNombres());
				securityRoleVO.setEstatus(securityUser.getRol().getEstatus());
				securityRoleVO.setId(securityUser.getRol().getId());
				securityRoleVO.setNombre(securityUser.getRol().getNombre());
				
				securityUserVO.setSecurityRolVO(securityRoleVO);
				listaVO.add(securityUserVO);
			}
		}
		return listaVO;
	}

	public List<SecurityUsersVO> buscarTodosByNombre() {
		List<SecurityUsersVO> listaVO = null;
		List<SecurityUsers> lista = null;

		lista = securityUserDAO.buscarTodosByNombre();
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<SecurityUsersVO>();
			for(SecurityUsers securityUser:lista){
				SecurityUsersVO securityUserVO = new SecurityUsersVO();

				securityUserVO.setUsername(securityUser.getUsername());

				listaVO.add(securityUserVO);
			}
		}
		return listaVO;
	}


	public SecurityUsersVO buscarByIdUsuarioSistema(Integer idUsuarioSistema){

		SecurityUsersVO securityUserVO = null;
		SecurityUsers securityUser = null;

		securityUser = securityUserDAO.buscarByIdUsuarioSistema(idUsuarioSistema);
		if(securityUser != null  ){
			securityUserVO = new SecurityUsersVO();
			SecurityRolVO securityRoleVO = new SecurityRolVO();
			securityUserVO.setEsNueva(securityUser.getEsNueva());
			securityUserVO.setFechaAlta(securityUser.getFechaAlta());
			securityUserVO.setFechaBaja(securityUser.getFechaBaja());
			securityUserVO.setFechaCambioPwd(securityUser.getFechaCambioPwd());
			securityUserVO.setFechaUltimoAcceso(securityUser.getFechaUltimoAcceso());
			securityUserVO.setHashedPassword(securityUser.getHashedPassword());
			securityUserVO.setId(securityUser.getId());
			securityUserVO.setIdAgrupacion(securityUser.getIdAgrupacion());
			securityUserVO.setIdPoliza(securityUser.getIdPoliza());
			securityUserVO.setIdRole(securityUser.getIdRole());
			securityUserVO.setIntentosFallidos(securityUser.getIntentosFallidos());
			securityUserVO.setIterations(securityUser.getIterations());
			securityUserVO.setSalt(securityUser.getSalt());
			securityUserVO.setStatus(securityUser.getStatus());
			securityUserVO.setTemporizadorBloqueo(securityUser.getTemporizadorBloqueo());
			securityUserVO.setUsername(securityUser.getUsername());
			securityUserVO.setNombres(securityUser.getNombres());
			securityUserVO.setVigencia(securityUser.getVigencia());
			securityUserVO.setCorreo(securityUser.getCorreo());
			securityRoleVO.setEstatus(securityUser.getRol().getEstatus());
			securityRoleVO.setId(securityUser.getRol().getId());
			securityRoleVO.setNombre(securityUser.getRol().getNombre());
			
			securityUserVO.setSecurityRolVO(securityRoleVO);
		}
		return securityUserVO;

	}


	public List<SecurityUsersVO> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int contar(UsuarioVO usuarioVO) {

		int total = securityUserDAO.contar(this.mapeaParametros(usuarioVO));

		return total;
	}

	@Override
	public SecurityUsersVO buscarByUsuarioSistema(String usuarioSistema) {
		SecurityUsersVO securityUserVO = null;
		SecurityUsers securityUser = null;

		securityUser = securityUserDAO.buscarByUsuarioSistema(usuarioSistema);
		if(securityUser != null  ){
			securityUserVO = new SecurityUsersVO();
			securityUserVO.setEsNueva(securityUser.getEsNueva());
			securityUserVO.setFechaAlta(securityUser.getFechaAlta());
			securityUserVO.setFechaBaja(securityUser.getFechaBaja());
			securityUserVO.setFechaCambioPwd(securityUser.getFechaCambioPwd());
			securityUserVO.setFechaUltimoAcceso(securityUser.getFechaUltimoAcceso());
			securityUserVO.setHashedPassword(securityUser.getHashedPassword());
			securityUserVO.setId(securityUser.getId());
			securityUserVO.setIdAgrupacion(securityUser.getIdAgrupacion());
			securityUserVO.setIdPoliza(securityUser.getIdPoliza());
			securityUserVO.setIdRole(securityUser.getIdRole());
			securityUserVO.setIntentosFallidos(securityUser.getIntentosFallidos());
			securityUserVO.setIterations(securityUser.getIterations());
			securityUserVO.setSalt(securityUser.getSalt());
			securityUserVO.setStatus(securityUser.getStatus());
			securityUserVO.setTemporizadorBloqueo(securityUser.getTemporizadorBloqueo());
			securityUserVO.setUsername(securityUser.getUsername());
			securityUserVO.setVigencia(securityUser.getVigencia());
		}
		return securityUserVO;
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
	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void generarNuevoPassword(UsuarioVO usuarioVO) {
		
		boolean continuar = true;
		try{

			SecurityUsers usuario = securityUserDAO.buscarByIdUsuarioSistema(usuarioVO.getIdUsuario());
			
			

			if(usuario == null){
				
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" No se encontro el usuario ");
				continuar = false;
			}else {
				usuario.setCorreo(usuarioVO.getCorreo());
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

			if(continuar && usuario.getStatus()!= 1){
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" El usuario no se encuentra activo ");
				continuar = false;
			}

			if(continuar){
				String tempPassword =UtilPassword.getRandomPassword();

						
						String newStrongPass = UtilPassword.generateStrongPasswordHash(tempPassword);
						String[] argumentos = newStrongPass.split(":");

						String salt = argumentos[1];
						String hash = argumentos[2];
						usuario.setSalt(salt);
						usuario.setHashedPassword(hash);

						usuario.setIntentosFallidos(0);
						usuario.setFechaCambioPwd(new Date());
						
						securityUserDAO.actualizar(usuario);
						
						usuarioVO.setIdError("0");
						
				System.out.println(tempPassword);

				Map<String, String> mapaParametros = new HashMap<String, String>();
				mapaParametros.put("usuario", usuario.getUsername());
				mapaParametros.put("password", tempPassword);
				emailService.setData(EventoCorreo.GENERAR_PASSWORD, mapaParametros, usuarioVO.getCorreo(), "");
				emailService.run();
			}

		} catch (Throwable e) {
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		}

		return;
		
		
	}

	@Override
	public void generarNuevoPasswordByUsuarioSistema(UsuarioVO usuarioVO) {
		
		boolean continuar = true;
		try{

			SecurityUsers usuario = securityUserDAO.buscarByUsuarioSistema(usuarioVO.getUsuario());
			SecurityUsers securityUsersDestino = null; 
			

			if(usuario == null){
				
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" No se encontro el usuario ");
				continuar = false;
			}else {
				usuario.setCorreo(usuarioVO.getCorreo());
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

			if(continuar && usuario.getStatus()!= 1){
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" El usuario no se encuentra activo ");
				continuar = false;
			}

			if(continuar){
				String tempPassword =UtilPassword.getRandomPassword();

						
						String newStrongPass = UtilPassword.generateStrongPasswordHash(tempPassword);
						String[] argumentos = newStrongPass.split(":");

						String salt = argumentos[1];
						String hash = argumentos[2];
						usuario.setSalt(salt);
						usuario.setHashedPassword(hash);

						usuario.setIntentosFallidos(0);
						usuario.setFechaCambioPwd(new Date());
						
						securityUsersDestino =  securityUserDAO.actualizar(usuario);
						
						usuarioVO.setIdError("0");
						
				System.out.println(tempPassword);

				Map<String, String> mapaParametros = new HashMap<String, String>();
				mapaParametros.put("usuario", usuario.getUsername());
				mapaParametros.put("password", tempPassword);
				emailService.setData(EventoCorreo.GENERAR_PASSWORD, mapaParametros, usuarioVO.getCorreo(), "");
				emailService.run();
			}

			try {
				BitacoraActividadVO bitacoraActividadVO = bitacoraActividadService.insertaBitacoraActividadDespuesSeguridad(10, "SecurityUser", "Cambio Password"  ,usuarioVO.getUrl());
				
				if(bitacoraActividadVO!= null && bitacoraActividadVO.getIdBitacora()!= null) {
					BitacoraActividadDetalle  bitacoraActividadDetalle = new BitacoraActividadDetalle(); 
					bitacoraActividadDetalle.setIdBitacora(bitacoraActividadVO.getIdBitacora());
					bitacoraActividadDetalle.setFechaRegistro(new Date());
					bitacoraActividadDetalle.setEstadoAnterior(bitacoraActividadService.getEntityState(usuario));
					bitacoraActividadDetalle.setEstadoPosterior(bitacoraActividadService.getEntityState(securityUsersDestino));
					bitacoraActividadDetalle.setTipoOperacion("UPDATE");
					bitacoraActividadDetalle.setNombreEntidad("SecurityUser");
					bitacoraActividadDetalle.setIdRegistroModificado(BigInteger.valueOf(securityUsersDestino.getId()));
					LOGGER.info("objetoDetalle a insertar: " + bitacoraActividadDetalle); 
					bitacoraActividadDetalleService.saveLog(bitacoraActividadDetalle);
				}
			}catch(Exception e) {
				LOGGER.error(e.getMessage());
				e.printStackTrace();
			}

		} catch (Throwable e) {
			e.printStackTrace();
			usuarioVO.setIdError("-1");
		}

		return;
		
		
	}

	@Override
	public void desactivarUsuario(UsuarioVO usuarioVO) {
		usuarioVO.setIdError("0");
		SecurityUsers usuario = securityUserDAO.buscarByIdUsuarioSistema(usuarioVO.getIdUsuario());
		
		if(usuario!=null) {
			usuario.setStatus(0);
		}else {
			usuarioVO.setIdError("-1");
			usuarioVO.setDescripcionError(" No se encontro el usuario ");
		}

		SecurityUsers  securityUsersDestino = securityUserDAO.actualizar(usuario);
		

		try {
			BitacoraActividadVO bitacoraActividadVO = bitacoraActividadService.insertaBitacoraActividadDespuesSeguridad(23, "SecurityUser", usuarioVO.getIdUsuario().toString() ,usuarioVO.getUrl());
			
			if(bitacoraActividadVO!= null && bitacoraActividadVO.getIdBitacora()!= null) {
				BitacoraActividadDetalle  bitacoraActividadDetalle = new BitacoraActividadDetalle(); 
				bitacoraActividadDetalle.setIdBitacora(bitacoraActividadVO.getIdBitacora());
				bitacoraActividadDetalle.setFechaRegistro(new Date());
				bitacoraActividadDetalle.setEstadoAnterior(bitacoraActividadService.getEntityState(usuario));
				bitacoraActividadDetalle.setEstadoPosterior(bitacoraActividadService.getEntityState(securityUsersDestino));
				bitacoraActividadDetalle.setTipoOperacion("UPDATE");
				bitacoraActividadDetalle.setNombreEntidad("SecurityUser");
				bitacoraActividadDetalle.setIdRegistroModificado(BigInteger.valueOf(securityUsersDestino.getId()));
				LOGGER.info("objetoDetalle a insertar: " + bitacoraActividadDetalle); 
				bitacoraActividadDetalleService.saveLog(bitacoraActividadDetalle);
			}
		}catch(Exception e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
		}

		
	}

	@SuppressWarnings("unused")
	@Override
	public void desbloquePorIntentos(UsuarioVO usuarioVO) {
		usuarioVO.setIdError("0");
		SecurityUsers usuario = securityUserDAO.buscarByIdUsuarioSistema(usuarioVO.getIdUsuario());
		usuario.setStatus(0);
		SecurityUsers  securityUsersDestino =securityUserDAO.actualizar(usuario);
		
		if(usuario != null){
			usuario.setIntentosFallidos(0);
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.MINUTE, -1);
			usuario.setTemporizadorBloqueo(cal.getTime());
			securityUserDAO.actualizar(usuario);
		}else{
			usuarioVO.setIdError("-1");
			usuarioVO.setDescripcionError(" No se encontro el usuario ");
		}


		try {
			BitacoraActividadVO bitacoraActividadVO = bitacoraActividadService.insertaBitacoraActividadDespuesSeguridad(24, "SecurityUser", usuarioVO.getIdUsuario().toString() ,usuarioVO.getUrl());
			
			if(bitacoraActividadVO!= null && bitacoraActividadVO.getIdBitacora()!= null) {
				BitacoraActividadDetalle  bitacoraActividadDetalle = new BitacoraActividadDetalle(); 
				bitacoraActividadDetalle.setIdBitacora(bitacoraActividadVO.getIdBitacora());
				bitacoraActividadDetalle.setFechaRegistro(new Date());
				bitacoraActividadDetalle.setEstadoAnterior(bitacoraActividadService.getEntityState(usuario));
				bitacoraActividadDetalle.setEstadoPosterior(bitacoraActividadService.getEntityState(securityUsersDestino));
				bitacoraActividadDetalle.setTipoOperacion("UPDATE");
				bitacoraActividadDetalle.setNombreEntidad("SecurityUser");
				bitacoraActividadDetalle.setIdRegistroModificado(BigInteger.valueOf(securityUsersDestino.getId()));
				LOGGER.info("objetoDetalle a insertar: " + bitacoraActividadDetalle); 
				bitacoraActividadDetalleService.saveLog(bitacoraActividadDetalle);
			}
		}catch(Exception e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
		}

		return;
	}

	@Override
	public void cambiarPassword(UsuarioVO usuarioVO) {
		
		usuarioVO.setIdError("0");
		try{

			SecurityUsers usuario = securityUserDAO.buscarByIdUsuarioSistema(usuarioVO.getIdUsuario());
			SecurityUsers  securityUsersDestino = null; 
			boolean continuar = true;

			if(usuario == null){
				usuarioVO.setIdError("-1");
				usuarioVO.setDescripcionError(" no se encontro el usuario ");
				continuar = false;
			}else {
				usuario.setCorreo(usuarioVO.getCorreo());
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

			if(continuar && usuario.getStatus() != 1){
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
				
				String newStrongPass = UtilPassword.generateStrongPasswordHash(usuarioVO.getPassword());
				String[] argumentos = newStrongPass.split(":");

				String salt = argumentos[1];
				String hash = argumentos[2];
				usuario.setSalt(salt);
				usuario.setHashedPassword(hash);

				usuario.setIntentosFallidos(0);
				usuario.setFechaCambioPwd(new Date());
				
				securityUsersDestino = securityUserDAO.actualizar(usuario);

				Map<String, String> mapaParametros = new HashMap<String, String>();
				mapaParametros.put("usuario", usuarioVO.getPassword());
				mapaParametros.put("password", usuarioVO.getPassword());
				emailService.setData(EventoCorreo.CAMBIAR_PASSWORD, mapaParametros, usuarioVO.getCorreo(), "");
				emailService.run();
			}


			try {
				BitacoraActividadVO bitacoraActividadVO = bitacoraActividadService.insertaBitacoraActividadDespuesSeguridad(5, "SecurityUser", usuarioVO.getIdUsuario().toString() ,usuarioVO.getUrl());
				
				if(bitacoraActividadVO!= null && bitacoraActividadVO.getIdBitacora()!= null) {
					BitacoraActividadDetalle  bitacoraActividadDetalle = new BitacoraActividadDetalle(); 
					bitacoraActividadDetalle.setIdBitacora(bitacoraActividadVO.getIdBitacora());
					bitacoraActividadDetalle.setFechaRegistro(new Date());
					bitacoraActividadDetalle.setEstadoAnterior(bitacoraActividadService.getEntityState(usuario));
					bitacoraActividadDetalle.setEstadoPosterior(bitacoraActividadService.getEntityState(securityUsersDestino));
					bitacoraActividadDetalle.setTipoOperacion("UPDATE");
					bitacoraActividadDetalle.setNombreEntidad("SecurityUser");
					bitacoraActividadDetalle.setIdRegistroModificado(BigInteger.valueOf(securityUsersDestino.getId()));
					LOGGER.info("objetoDetalle a insertar: " + bitacoraActividadDetalle); 
					bitacoraActividadDetalleService.saveLog(bitacoraActividadDetalle);
				}
			}catch(Exception e) {
				LOGGER.error(e.getMessage());
				e.printStackTrace();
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
	public void activarUsuario(UsuarioVO usuarioVO) {
		usuarioVO.setIdError("0");
		SecurityUsers usuario = securityUserDAO.buscarByIdUsuarioSistema(usuarioVO.getIdUsuario());
		
		if(usuario!=null) {
			usuario.setStatus(1);
		}else {
			usuarioVO.setIdError("-1");
			usuarioVO.setDescripcionError(" No se encontro el usuario ");
		}
		
		SecurityUsers  securityUsersDestino = securityUserDAO.actualizar(usuario);

		try {
			BitacoraActividadVO bitacoraActividadVO =bitacoraActividadService.insertaBitacoraActividadDespuesSeguridad(61, "SecurityUser", usuarioVO.getIdUsuario().toString() ,usuarioVO.getUrl());
			
			if(bitacoraActividadVO!= null && bitacoraActividadVO.getIdBitacora()!= null) {
				BitacoraActividadDetalle  bitacoraActividadDetalle = new BitacoraActividadDetalle(); 
				bitacoraActividadDetalle.setIdBitacora(bitacoraActividadVO.getIdBitacora());
				bitacoraActividadDetalle.setFechaRegistro(new Date());
				bitacoraActividadDetalle.setEstadoAnterior(bitacoraActividadService.getEntityState(usuario));
				bitacoraActividadDetalle.setEstadoPosterior(bitacoraActividadService.getEntityState(securityUsersDestino));
				bitacoraActividadDetalle.setTipoOperacion("UPDATE");
				bitacoraActividadDetalle.setNombreEntidad("SecurityUser");
				bitacoraActividadDetalle.setIdRegistroModificado(BigInteger.valueOf(securityUsersDestino.getId()));
				LOGGER.info("objetoDetalle a insertar: " + bitacoraActividadDetalle); 
				bitacoraActividadDetalleService.saveLog(bitacoraActividadDetalle);
			}
		}catch(Exception e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
		}

	}

	@Override
	public void guardar(UsuarioVO usuarioVO) {
		
		if(usuarioVO==null) {
			usuarioVO = new UsuarioVO();
			usuarioVO.setIdError("-1");
			usuarioVO.setDescripcionError("El usuario no puede estar vacio");
			return;
		}
		
		usuarioVO.setIdError("0");
		
		SecurityUsers securityuser = securityUserDAO.buscarByUsuarioSistema(usuarioVO.getUsuario());
		
		if(securityuser == null){
			securityuser = new SecurityUsers();
			Set<RolVO> rolesDTO = usuarioVO.getRoles();
			for (RolVO rolVO : rolesDTO) {
				securityuser.setIdRole(rolVO.getIdRol());
				
						
			}
			securityuser.setId(null);
				securityuser.setIterations(usuarioVO.getIterations());
				securityuser.setSalt(usuarioVO.getSalt());
				securityuser.setTemporizadorBloqueo(usuarioVO.getTemporizadorBloqueo());
				securityuser.setFechaUltimoAcceso(usuarioVO.getFechaUltimoAcceso());
				securityuser.setFechaCambioPwd(new Date());

				securityuser.setIntentosFallidos(usuarioVO.getIntentosFallidos());
				securityuser.setStatus(1); //ACTIVO
				securityuser.setUsername(usuarioVO.getUsuario());
				securityuser.setCorreo(usuarioVO.getCorreo());
				securityuser.setNombres(usuarioVO.getNombre());
				securityuser.setFechaAlta(new Date());
				Calendar cal = Calendar.getInstance();
				cal.add(Calendar.SECOND, -1);
				securityuser.setTemporizadorBloqueo(cal.getTime());

				//securityuser.setRoles(roles);


				String[] argumentos = null;
				String passwordGenerado = null;
				String ramdom = UtilPassword.getRandomPassword();
				boolean isRandom = false;
				if(usuarioVO.getGenerarPassword() != null && usuarioVO.getGenerarPassword()){
					 try {
						passwordGenerado = UtilPassword.generateStrongPasswordHash(ramdom);
						System.out.println(ramdom);
						isRandom = true;
					} catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}

				}else{
					try {
						passwordGenerado = UtilPassword.generateStrongPasswordHash(usuarioVO.getPassword());
					} catch (NoSuchAlgorithmException | InvalidKeySpecException e) {
						// TODO Auto-generated catch block
						e.printStackTrace();
					}
				}
				argumentos = passwordGenerado.split(":");

				String salt = argumentos[1];
				String hash = argumentos[2];
				
				usuarioVO.setCambiarPassword(true);
				securityuser.setHashedPassword(hash);
				securityuser.setSalt(salt);
				securityuser.setIterations(Integer.valueOf(10000));
				securityuser.setIntentosFallidos(0);

				
				SecurityUsers securityUsersDestino = securityUserDAO.actualizar(securityuser);
				
				String pass = "";
				
				if(isRandom){
					pass = ramdom;
				}else{
					pass = usuarioVO.getPassword();
				}
				
				
				Map<String, String> mapaParametros = new HashMap<String, String>();
				mapaParametros.put("usuario", securityuser.getUsername());
				mapaParametros.put("password", pass);
				emailService.setData(EventoCorreo.NUEVA_CUENTA_PLATAFORMA, mapaParametros, usuarioVO.getCorreo(), "");
				emailService.run();
//				usresp = usuarioDAO.guardarUsuario();
//				this.usuarioResp.setIdUsuario(usresp.getIdUsuario());
//				usuarioVO.setIdUsuario(usuario.getIdUsuario());
			
			
			try {
				BitacoraActividadVO bitacoraActividadVO = bitacoraActividadService.insertaBitacoraActividadDespuesSeguridad(10, "SecurityUser", usuarioVO.getUsuario() ,usuarioVO.getUrl());
				
				if(bitacoraActividadVO!= null && bitacoraActividadVO.getIdBitacora()!= null) {
					BitacoraActividadDetalle  bitacoraActividadDetalle = new BitacoraActividadDetalle(); 
					bitacoraActividadDetalle.setIdBitacora(bitacoraActividadVO.getIdBitacora());
					bitacoraActividadDetalle.setFechaRegistro(new Date());
					bitacoraActividadDetalle.setEstadoAnterior(null);
					bitacoraActividadDetalle.setEstadoPosterior(bitacoraActividadService.getEntityState(securityUsersDestino));
					bitacoraActividadDetalle.setTipoOperacion("INSERT");
					bitacoraActividadDetalle.setNombreEntidad("SecurityUser");
					bitacoraActividadDetalle.setIdRegistroModificado(BigInteger.valueOf(securityUsersDestino.getId()));
					LOGGER.info("objetoDetalle a insertar: " + bitacoraActividadDetalle); 
					bitacoraActividadDetalleService.saveLog(bitacoraActividadDetalle);
				}
			}catch(Exception e) {
				LOGGER.error(e.getMessage());
				e.printStackTrace();
			}
			
			
		}else {
			usuarioVO.setIdError("-1");
			usuarioVO.setDescripcionError("El usuario ya existe, no se puede volver a guardar");
		}
		
		
		

		
		
		return;
	}

	@Override
	public void actualizar(UsuarioVO usuarioVO) {
//		try {
		SecurityUsers securityuser = securityUserDAO.buscarByUsuarioSistema(usuarioVO.getUsuario());
		securityuser.setId(usuarioVO.getIdUsuario());
		securityuser.setNombres(usuarioVO.getNombre());
		securityuser.setCorreo(usuarioVO.getCorreo());

		//securityuser.setTemporizadorBloqueo(usuarioVO.getTemporizadorBloqueo());
		//securityuser.setFechaUltimoAcceso(usuarioVO.getFechaUltimoAcceso());
		//securityuser.setFechaCambioPwd(usuarioVO.getFechaCambioPw());

		securityuser.setIntentosFallidos(usuarioVO.getIntentosFallidos());

		Set<RolVO> rolesDTO = usuarioVO.getRoles();
		for (RolVO rolVO : rolesDTO) {
			 if(rolVO.getSeleccionado()!=null && rolVO.getSeleccionado() == true) {
				 securityuser.setIdRole(rolVO.getIdRol());
			 }
			
			
					
		}
	

		SecurityUsers securityUsersDestino = securityUserDAO.actualizar(securityuser);

		usuarioVO.setIdError("0");
//		}catch(Exception e) {
//			usuarioVO.setIdError("1");
//		}
		
		try {
			BitacoraActividadVO bitacoraActividadVO = bitacoraActividadService.insertaBitacoraActividadDespuesSeguridad(10, "SecurityUser", usuarioVO.getUsuario() ,usuarioVO.getUrl());
			
			if(bitacoraActividadVO!= null && bitacoraActividadVO.getIdBitacora()!= null) {
				BitacoraActividadDetalle  bitacoraActividadDetalle = new BitacoraActividadDetalle(); 
				bitacoraActividadDetalle.setIdBitacora(bitacoraActividadVO.getIdBitacora());
				bitacoraActividadDetalle.setFechaRegistro(new Date());
				bitacoraActividadDetalle.setEstadoAnterior(bitacoraActividadService.getEntityState(securityuser));
				bitacoraActividadDetalle.setEstadoPosterior(bitacoraActividadService.getEntityState(securityUsersDestino));
				bitacoraActividadDetalle.setTipoOperacion("UPDATE");
				bitacoraActividadDetalle.setNombreEntidad("SecurityUser");
				bitacoraActividadDetalle.setIdRegistroModificado(BigInteger.valueOf(securityUsersDestino.getId()));
				LOGGER.info("objetoDetalle a insertar: " + bitacoraActividadDetalle); 
				bitacoraActividadDetalleService.saveLog(bitacoraActividadDetalle);
			}
		}catch(Exception e) {
			LOGGER.error(e.getMessage());
			e.printStackTrace();
		}
		
		
		return;
		
	}
	
	@Override
	public byte[] generarReporteUsuarios() throws IOException {
		
		 Workbook workbook = new XSSFWorkbook();
			
		 Sheet firstSheet =   workbook.createSheet();

		List<SecurityUsers> usuarios = securityUserDAO.buscarTodos();
		
		int fila = 1;
		
		 Row header = firstSheet.createRow(fila++);
		 Cell head1 = header.createCell(1);
		 Cell head2 = header.createCell(2);
		 Cell head3 = header.createCell(3);
		 head1.setCellValue("Usuario");
		 head2.setCellValue("Ultimo Acceso");
		 head3.setCellValue("Rol");

		for (SecurityUsers securityUsers : usuarios) {
			if(securityUsers.getStatus() == 1){
				    Row row = firstSheet.createRow(fila++);		
				 
					Cell usuario = row.createCell(1);
					Cell ultimoAcceso  = row.createCell(2);
					Cell rol  = row.createCell(3);
					
					usuario.setCellValue(securityUsers.getUsername());
					ultimoAcceso.setCellValue( securityUsers.getFechaUltimoAcceso()!=null?formatoFecha2.format(securityUsers.getFechaUltimoAcceso()):"" );
					rol.setCellValue(securityUsers.getRol().getNombre());
			}
           
			
		}
		
		firstSheet.autoSizeColumn(1);
		firstSheet.autoSizeColumn(2);
		firstSheet.autoSizeColumn(3);

		//this.autoSizeColumns(workbook);
		ByteArrayOutputStream baos = new ByteArrayOutputStream();
		workbook.write(baos);
		workbook.close();
		baos.close();
		
		try {
			 bitacoraActividadService.insertaBitacoraActividadDespuesSeguridad(27, "SecurityUser",null,  "usuario.html");
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return baos.toByteArray();
	}
	
	public void autoSizeColumns(Workbook workbook) {
	    int numberOfSheets = workbook.getNumberOfSheets();
	    for (int i = 0; i < numberOfSheets; i++) {
	        Sheet sheet = workbook.getSheetAt(i);
	        if (sheet.getPhysicalNumberOfRows() > 0) {
	            Row row = sheet.getRow(0);
	            if(row != null){
		            Iterator<Cell> cellIterator = row.cellIterator();
		            while (cellIterator.hasNext()) {
		                Cell cell = cellIterator.next();
		                int columnIndex = cell.getColumnIndex();
		                sheet.autoSizeColumn(columnIndex);
		            }
	            }

	        }
	    }
	}

	
	


}
