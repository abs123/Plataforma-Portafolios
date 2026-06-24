package com.pro.paneldeusuarios.serviceimpl;



import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.pro.paneldeusuarios.dao.RolDAO;
import com.pro.paneldeusuarios.dao.RolJPA;
import com.pro.paneldeusuarios.entity.Rol;
import com.pro.paneldeusuarios.service.RolService;
import com.pro.paneldeusuarios.vo.RolVO;




@Service
public class RolServiceImpl  implements RolService {

	private static Logger LOGGER = LoggerFactory.getLogger(RolServiceImpl.class);

	@Autowired
	RolDAO rolDAO;
	@Autowired
	RolJPA rolJPA;
//	@Autowired
//	MenuJPA menuJPA;
//	@Autowired
//	MenuDAO menuDAO;
//	@Autowired
//	MenuEventoJPA menuEventoJPA;
//	@Autowired
//	MenuService menuService;
//	@Autowired
//	RolMenuJPA rolMenuJPA;

	@Override
	@Transactional(readOnly = true)
	public List<RolVO> findAll() {
		List<RolVO> listaCatRolDTO = null;
		try {
			List<Rol> listaRol = rolDAO.findAllActivos();
			if(listaRol != null && listaRol.size() > 0){
				listaCatRolDTO =  new ArrayList<RolVO>();
				for(Rol rol: listaRol){
					RolVO rolVO = new RolVO();
					rolVO.setDescripcion(rol.getDescripcion());
					rolVO.setNombre(rol.getNombre());
					rolVO.setActivo(rol.getActivo());
					rolVO.setIdRol(rol.getIdRol());
					listaCatRolDTO.add(rolVO);
				}
			}
		} catch (Throwable e) {
			LOGGER.error("Error", e);
			e.printStackTrace();
		}

		return listaCatRolDTO;
	}


	@Override
	@Transactional
	public RolVO buscarRolPorIdConMenusSeleccionados(Integer id) {

		RolVO rolVO = null;
//		try {
//
//			if(id != null){
//				Rol rol = rolJPA.findOne(id);
//				if(rol != null ){
//					rolVO = new RolVO();
//					rolVO.setActivo(rol.getActivo());
//					rolVO.setDescripcion(rol.getDescripcion());
//					rolVO.setNombre(rol.getNombre());
//					rolVO.setIdRol(rol.getIdRol());
//
//					rolVO.setMenusDTO(menuService.obtenerMenuSeleccionadoPorRol(null, rolVO.getIdRol()));
//
//				}
//			}
//
//		} catch (Throwable e) {
//			e.printStackTrace();
//		}

		return rolVO;
	}



	@Override
//	@Transactional(readOnly = true)
	public List<RolVO> findAllActivos() throws Exception {

		List<RolVO> listaCatRolDTO = null;
		try {
			List<Rol> listaRol = rolDAO.findAllActivos();
			if(listaRol != null && listaRol.size() > 0){
				listaCatRolDTO =  new ArrayList<RolVO>();
				for(Rol rol: listaRol){
					RolVO rolVO = new RolVO();
					rolVO.setDescripcion(rol.getDescripcion());
					rolVO.setNombre(rol.getNombre());
					rolVO.setActivo(rol.getActivo());
					rolVO.setIdRol(rol.getIdRol());
					listaCatRolDTO.add(rolVO);
				}
			}
		} catch (Throwable e) {
			LOGGER.error("Error", e);
			e.printStackTrace();
		}

		return listaCatRolDTO;
	}


	@Override
	@Transactional
	public void actualizar(RolVO rolVO) {
		if(rolVO != null){

			Rol rol = new Rol();
			rol.setIdRol(rolVO.getIdRol());
			rol.setActivo(true);
			rol.setDescripcion(rolVO.getDescripcion());
			if(rolVO.getDescripcion() != null){
				String[] nombres = rolVO.getDescripcion().toUpperCase().split(" ");
				String nombre = "";

				for(String nom:nombres ){
					nombre = nombre + nom + "_";
				}
				if(nombre.length()>2)
					nombre = nombre.substring(0, nombre.length()-1);

				rol.setNombre(nombre);
			}
			rolJPA.save(rol);

//			menuDAO.borrarByIdRol(rolVO.getIdRol());
//			this.actualizar(rolVO.getMenusDTO(), rolVO.getIdRol());
//			this.eliminar(rolVO.getMenusDTO(), rolVO.getIdRol());
		}
	}

//	private void actualizar(Set<MenuVO> menusDTO,  Integer idRol) {
//		if(menusDTO != null){
//			for(MenuVO menuVO : menusDTO){
//
//				if(menuVO.getSeleccionado() != null && menuVO.getSeleccionado() 
//						&& menuVO.getIdEventoMenu() != null && menuVO.getIdEventoMenu() > 0 ){
//
//					RolMenuPK rolMenuPK = new RolMenuPK();
//					rolMenuPK.setIdMenu(menuVO.getIdMenu());
//					rolMenuPK.setIdRol(idRol);
//					rolMenuPK.setIdEvento(menuVO.getIdEventoMenu());
//					RolMenu rolMenu = new RolMenu();
//					rolMenu.setId(rolMenuPK);
//
//					RolMenu rolMenuTemp = rolMenuJPA.findOne(rolMenuPK);
//					if(rolMenuTemp == null){
//						LOGGER.info("guardar --> idRol = " + idRol + " idMenu = " + menuVO.getIdMenu() + " titulo = " + menuVO.getTitulo() + " menuPadre = " + menuVO.getMenuPadre() );
//						rolMenuJPA.save(rolMenu);
//					}
//
//					if( menuVO.getMenuPadre() != null ){
//						boolean nodoFinal = menuDAO.esNodoFinal(menuVO.getIdMenu());
//						boolean tieneHijosActivo = menuService.tieneHijoActivo(menuVO.getIdMenu(), idRol);
//						if(nodoFinal || (!nodoFinal && tieneHijosActivo)){
//							MenuVO menuPadreLocalDTO = menuService.findById(menuVO.getMenuPadre());
//							menuPadreLocalDTO.setSeleccionado(true);
//							menuPadreLocalDTO.setIdEventoMenu(1); //TOTAL
//							this.actualizarPadre(menuPadreLocalDTO, idRol);
//						}
//					}
//				}
//
//				if(menuVO.getMenusDTO() != null && menuVO.getMenusDTO().size() > 0)
//					this.actualizar(menuVO.getMenusDTO(), idRol);
//			}
//		}
//	}
//
//	private void actualizarPadre(MenuVO menuVO,  Integer idRol) {
//		if(menuVO != null){
//
//			if(menuVO.getSeleccionado() != null && menuVO.getSeleccionado() 
//					&& menuVO.getIdEventoMenu() != null && menuVO.getIdEventoMenu() > 0 ){
//
//				RolMenuPK rolMenuPK = new RolMenuPK();
//				rolMenuPK.setIdMenu(menuVO.getIdMenu());
//				rolMenuPK.setIdRol(idRol);
//				rolMenuPK.setIdEvento(menuVO.getIdEventoMenu());
//				RolMenu rolMenu = new RolMenu();
//				rolMenu.setId(rolMenuPK);
//
//				RolMenu rolMenuTemp = rolMenuJPA.findOne(rolMenuPK);
//				if(rolMenuTemp == null){
//					LOGGER.info("guardar --> idRol = " + idRol + " idMenu = " + menuVO.getIdMenu() + " titulo = " + menuVO.getTitulo() + " menuPadre = " + menuVO.getMenuPadre() );
//					rolMenuJPA.save(rolMenu);
//				}
//
//				if(menuVO.getMenuPadre() != null){
//					MenuVO menuPadreLocalDTO = menuService.findById(menuVO.getMenuPadre());
//					menuPadreLocalDTO.setSeleccionado(true);
//					menuPadreLocalDTO.setIdEventoMenu(1); //TOTAL
//					this.actualizarPadre(menuPadreLocalDTO, idRol);
//				}
//			}
//
//		}
//
//	}
//
//	private void eliminar(Set<MenuVO> menusDTO,  Integer idRol) {
//		if(menusDTO != null){
//			for(MenuVO menuVO : menusDTO){
//				LOGGER.info("intenta eliminar --> idRol = " + idRol + " idMenu = " + menuVO.getIdMenu() + " titulo = " + menuVO.getTitulo() + " menuPadre = " + menuVO.getMenuPadre() );
//
//				if(menuVO.getSeleccionado() != null && menuVO.getSeleccionado() 
//						&& menuVO.getIdEventoMenu() != null && menuVO.getIdEventoMenu() > 0 ){
//
//					boolean nodoFinal = menuService.esNodoFinal(menuVO.getIdMenu());
//					boolean tieneHijosActivo = menuService.tieneHijoActivo(menuVO.getIdMenu(), idRol);
//
//					if(!nodoFinal && !tieneHijosActivo){
//						LOGGER.info("eliminar --> idRol = " + idRol + " idMenu = " + menuVO.getIdMenu() + " titulo = " + menuVO.getTitulo() + " menuPadre = " + menuVO.getMenuPadre() );
//						RolMenuPK rolMenuPK = new RolMenuPK();
//						rolMenuPK.setIdMenu(menuVO.getIdMenu());
//						rolMenuPK.setIdRol(idRol);
//						rolMenuPK.setIdEvento(menuVO.getIdEventoMenu());
//
//						RolMenu rolMenu = rolMenuJPA.findOne(rolMenuPK);
//						if(rolMenu != null)
//							rolMenuJPA.delete(rolMenu);
//						if( menuVO.getMenuPadre() != null ){
//							MenuVO menuPadreLocalDTO = menuService.findById(menuVO.getMenuPadre());
//							menuPadreLocalDTO.setSeleccionado(true);
//							menuPadreLocalDTO.setIdEventoMenu(1); //TOTAL
//							Set<MenuVO> menusPadreDTO = new HashSet<MenuVO>();
//							menusPadreDTO.add(menuPadreLocalDTO);
//							this.eliminar(menusPadreDTO, idRol);
//						}
//					}
//
//				}
//				if(menuVO.getMenusDTO() != null && menuVO.getMenusDTO().size() > 0)
//					this.eliminar(menuVO.getMenusDTO(), idRol);
//			}
//		}
//	}


	@Override
	public List<RolVO> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}


	@Override
	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}


	@Override
	public void eliminar(RolVO rolVO) {
		if(rolVO != null && rolVO.getIdRol() != null){
			Rol rol = new Rol();
			rol.setActivo(false);
			rol.setDescripcion(rolVO.getDescripcion());
			rol.setIdRol(rolVO.getIdRol());

			rolJPA.save(rol);
		}
	}


	@Override
	@Transactional
	public void guardar(RolVO rolVO) {
		if(rolVO != null){
			Rol rol = new Rol();
			rol.setActivo(true);
			rol.setDescripcion(rolVO.getDescripcion());
			String nombre = "";
			if(rolVO.getDescripcion() != null){
				String[] nombres = rolVO.getDescripcion().toUpperCase().split(" ");

				for(String nom:nombres ){
					nombre = nombre + nom + "_";
				}
				if(nombre.length()>2)
					nombre = nombre.substring(0, nombre.length()-1);

				rol.setNombre(nombre);
				rolVO.setNombre(nombre);
			}
			if(rolJPA.findRolByNombre(nombre) == null){
				rolJPA.save(rol);

//				this.actualizar(rolVO.getMenusDTO(), rol.getIdRol());
//				this.eliminar(rolVO.getMenusDTO(), rol.getIdRol());
				rolVO.setIdError("0");
			}else{
				rolVO.setIdError("-1");
				rolVO.setDescripcionError("El rol ya existe y no se puede existir otro con el mismo nombre");
			}
		}else{
			rolVO = new RolVO();
			rolVO.setIdError("-1");
			rolVO.setDescripcionError("El rol no puede ser vacio");
		}
		LOGGER.info("selected = ");
	}

//	@Override
//	public PapUserDetails getAuthenticatedUser() {
//		// TODO Auto-generated method stub
//		return null;
//	}

	@Override
	public List<String> obtenerRolesPorUsuario(String username) {
		return rolDAO.obtenerRolesPorUsuario(username);
	}

	@Override
	public List<String> obtenerListaCorreoRevisor(String rol) {
		return rolDAO.getCorreoByRol(rol);
	}

	@Override
	public String getCorreoByRol(String rol) {
		String correos = "";
		List<String> listaRol = rolDAO.getCorreoByRol(rol);
		if( listaRol != null && listaRol.size()> 0 ){
			for(String correo: listaRol){
				correos = correos + correo + ",";
			}
			correos = correos.substring(0,  correos.length() -1 );
		}
		return correos;
	}
	
	@Override
	public List<RolVO> obtenerIdRolesPorUsuario(int idUsuario){
		 List<Rol> roles = rolDAO.obtenerIdRolesPorUsuario(idUsuario);
		 List<RolVO> listRoles  = null;
		 if(roles.size() > 0){
			 listRoles = new ArrayList<RolVO>();
			 
			 for (Rol rol : roles) {
				  RolVO rolvo = new RolVO();
				  rolvo.setActivo(rol.getActivo());
				  rolvo.setDescripcion(rol.getDescripcion());
				  rolvo.setNombre(rol.getNombre());
				  rolvo.setIdRol(rol.getIdRol());
				  
				  listRoles.add(rolvo);
			}
		 }
		return listRoles;
		
	}
	
}
