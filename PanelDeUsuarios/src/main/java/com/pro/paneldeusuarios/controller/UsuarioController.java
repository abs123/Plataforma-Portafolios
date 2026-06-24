package com.pro.paneldeusuarios.controller;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.paneldeusuarios.service.SecurityRolService;
import com.pro.paneldeusuarios.service.SecurityUserService;
import com.pro.paneldeusuarios.util.ResourceUtil;
import com.pro.paneldeusuarios.vo.RolVO;
import com.pro.paneldeusuarios.vo.SecurityRolVO;
import com.pro.paneldeusuarios.vo.SecurityUsersVO;
import com.pro.paneldeusuarios.vo.UsuarioVO;

@Controller
@RequestMapping("/panelDeUsuarios/")
public class UsuarioController {

	@Autowired
	private ResourceUtil resourceUtil;

	@Autowired
	private SecurityUserService securityUserService;

	@Autowired
	private SecurityRolService securityRolService;

	@RequestMapping(value = "", produces = MediaType.TEXT_HTML_VALUE)
	public @ResponseBody String index() {
		return resourceUtil.getResource("/index.html");
	}

	@RequestMapping(value = "/getUsuarios")
	public @ResponseBody Map<String, Object> getUsuarios(@RequestBody UsuarioVO usuarioVO) {

		Map<String, Object> respuesta = new HashMap<String, Object>();
		List<UsuarioVO> listaSecurityUserVO = null;



		List<SecurityUsersVO> lista =  securityUserService.buscarTodos(usuarioVO);

		if(lista!= null && lista.size() > 0){
			listaSecurityUserVO = new ArrayList<UsuarioVO>();

			for(SecurityUsersVO securityUsersVO : lista){
				UsuarioVO usuariovo = new UsuarioVO();

				usuariovo.setNombre(securityUsersVO.getUsername());
				usuariovo.setCorreo(null);
				usuariovo.setEstatus(securityUsersVO.getStatus());
				usuariovo.setPageNumber(1L);
				usuariovo.setItemsPerPage(usuarioVO.getItemsPerPage());
				usuariovo.setFechaUltimoAcceso(securityUsersVO.getFechaUltimoAcceso());
				usuariovo.setIdRol(securityUsersVO.getIdRole());
				usuariovo.setVigencia(securityUsersVO.getVigencia());
				usuariovo.setUsuario(securityUsersVO.getUsername());
				usuariovo.setFechaAlta(securityUsersVO.getFechaAlta());
				usuariovo.setFechaBaja(securityUsersVO.getFechaBaja());
				usuariovo.setIntentosFallidos(securityUsersVO.getIntentosFallidos());
				usuariovo.setBloqueadoPorIntentos(securityUsersVO.getIntentosFallidos()!=null? securityUsersVO.getIntentosFallidos() >=5?"SI":"NO":"");
				usuariovo.setEstatusDesc("Activo");
				usuariovo.setIdUsuario(securityUsersVO.getId());
				usuariovo.setTemporizadorBloqueo(securityUsersVO.getTemporizadorBloqueo());
				usuariovo.setDescripcionRoles(securityUsersVO.getSecurityRolVO()!=null?securityUsersVO.getSecurityRolVO().getNombre():"");
				usuariovo.setNombre(securityUsersVO.getNombres());
				usuariovo.setCorreo(securityUsersVO.getCorreo());
				usuariovo.setFechaUltimoAcceso(securityUsersVO.getFechaUltimoAcceso());
				listaSecurityUserVO.add(usuariovo);

			}
		}





		respuesta.put("data", listaSecurityUserVO);
		respuesta.put("total_count", securityUserService.contar(usuarioVO));

		return respuesta;
	}

	@RequestMapping(value = "/generarReporteDeUsuarios" , method=RequestMethod.POST)
	public @ResponseBody byte[] generarReporteDeUsuarios(){
		byte[] reporte = null;
		try {
			reporte = securityUserService.generarReporteUsuarios();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return reporte;

	}


	@RequestMapping(value = "/getRoles" , produces="application/json")
	public ResponseEntity<List<RolVO>> getRoles() {

		List<RolVO> roles = new ArrayList<RolVO>();


		List<SecurityRolVO> listSecurityRol = securityRolService.getAllActive();

		for (SecurityRolVO securityRolVO : listSecurityRol) {
			RolVO rolVO = new RolVO(); 
			rolVO.setActivo(securityRolVO.getEstatus()!=null?(securityRolVO.getEstatus()==1?true:false):null);
			rolVO.setDescripcion(securityRolVO.getNombre());
			rolVO.setIdRol(securityRolVO.getId());
			rolVO.setNombre(securityRolVO.getNombre());

			roles.add(rolVO);
		}



		return new ResponseEntity<List<RolVO>>(roles, HttpStatus.OK); 
	}	 



	@RequestMapping(value = "/getUsuario", method = RequestMethod.POST)
	public @ResponseBody UsuarioVO editarUsuario(@RequestBody Integer id)  {

		SecurityUsersVO securityUsersVO = securityUserService.buscarByIdUsuarioSistema(id);

		UsuarioVO usuariovo = new UsuarioVO();

		usuariovo.setNombre(securityUsersVO.getUsername());
		usuariovo.setCorreo("");
		usuariovo.setEstatus(securityUsersVO.getStatus());
		usuariovo.setPageNumber(1L);
		usuariovo.setItemsPerPage(null);
		usuariovo.setFechaUltimoAcceso(securityUsersVO.getFechaUltimoAcceso());
		usuariovo.setIdRol(securityUsersVO.getIdRole());
		usuariovo.setVigencia(securityUsersVO.getVigencia());
		usuariovo.setUsuario(securityUsersVO.getUsername());
		usuariovo.setFechaAlta(securityUsersVO.getFechaAlta());
		usuariovo.setFechaBaja(securityUsersVO.getFechaBaja());
		usuariovo.setIntentosFallidos(securityUsersVO.getIntentosFallidos());
		usuariovo.setCorreo(securityUsersVO.getCorreo());
		usuariovo.setBloqueadoPorIntentos("NO");
		usuariovo.setEstatusDesc("Activo");
		usuariovo.setIdUsuario(securityUsersVO.getId());
		usuariovo.setTemporizadorBloqueo(securityUsersVO.getTemporizadorBloqueo());
		usuariovo.setNombre(securityUsersVO.getNombres());
		usuariovo.setDescripcionRoles(securityUsersVO.getSecurityRolVO()!=null?securityUsersVO.getSecurityRolVO().getNombre():"");
		Set<RolVO> roles = new HashSet<RolVO>();
		RolVO rolVO = new RolVO();
		SecurityRolVO rol = securityUsersVO.getSecurityRolVO();
		rolVO.setDescripcion(rol.getNombre());
		rolVO.setIdRol(rol.getId());
		rolVO.setNombre(rol.getNombre());
		rolVO.setSeleccionado(true);
		rolVO.setActivo(rol.getEstatus()!=null?rol.getEstatus()==1?true:false:false);
		roles.add(rolVO);
		usuariovo.setRoles(roles);
		return usuariovo;
	}

	@RequestMapping(value = "/generarNuevoPassword/" , produces="application/json")
	public ResponseEntity<UsuarioVO> generarNuevoPassword(@RequestBody UsuarioVO usuarioVO) {

		securityUserService.generarNuevoPasswordByUsuarioSistema(usuarioVO);
		return new ResponseEntity<UsuarioVO>(usuarioVO, HttpStatus.OK);
	}

	@RequestMapping(value = "/desactivarUsuario/" , produces="application/json")
	public ResponseEntity<UsuarioVO> desactivarUsuario(@RequestBody UsuarioVO usuarioVO) {

		securityUserService.desactivarUsuario(usuarioVO);
		return new ResponseEntity<UsuarioVO>(usuarioVO, HttpStatus.OK);
	}

	@RequestMapping(value = "/desbloquePorIntentos/" , produces="application/json")
	public ResponseEntity<UsuarioVO> desbloquePorIntentos(@RequestBody UsuarioVO usuarioVO) {

		securityUserService.desbloquePorIntentos(usuarioVO);
		return new ResponseEntity<UsuarioVO>(usuarioVO, HttpStatus.OK);
	}

	@RequestMapping(value = "/cambiarPassword/" , produces="application/json")
	public ResponseEntity<UsuarioVO> cambiarPassword(@RequestBody UsuarioVO usuarioVO) {

		securityUserService.cambiarPassword(usuarioVO);
		return new ResponseEntity<UsuarioVO>(usuarioVO, HttpStatus.OK);
	}

	@RequestMapping(value = "/activarUsuario/" , produces="application/json")
	public ResponseEntity<UsuarioVO> activarUsuario(@RequestBody UsuarioVO usuarioVO) {

		securityUserService.activarUsuario(usuarioVO);
		return new ResponseEntity<UsuarioVO>(usuarioVO, HttpStatus.OK);
	}

	@RequestMapping(value = "/guardarUsuario/" , produces="application/json")
	public ResponseEntity<UsuarioVO> guardarUsuario(@RequestBody UsuarioVO usuarioVO) {

		securityUserService.guardar(usuarioVO);
		return new ResponseEntity<UsuarioVO>(usuarioVO, HttpStatus.OK);
	}	 

	@RequestMapping(value = "/actualizarUsuario/" , produces="application/json")
	public ResponseEntity<UsuarioVO> actualizarUsuario(@RequestBody UsuarioVO usuarioVO) {

		securityUserService.actualizar(usuarioVO);
		return new ResponseEntity<UsuarioVO>(usuarioVO, HttpStatus.OK);
	}	 


}
