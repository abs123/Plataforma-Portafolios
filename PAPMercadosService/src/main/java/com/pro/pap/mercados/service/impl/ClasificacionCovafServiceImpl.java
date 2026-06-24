package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Service;

import com.pro.email.service.EmailService;
import com.pro.pap.mercados.dao.ClasificacionBitacoraDAO;
import com.pro.pap.mercados.dao.ClasificacionCovafDAO;
import com.pro.pap.mercados.dao.ClasificacionDAO;
import com.pro.pap.mercados.dao.ClasificacionPolizasDAO;
import com.pro.pap.mercados.entity.Clasificacion;
import com.pro.pap.mercados.entity.ClasificacionBitacora;
import com.pro.pap.mercados.entity.ClasificacionCovaf;
import com.pro.pap.mercados.entity.ClasificacionPolizas;
import com.pro.pap.mercados.entity.EstatusClasificacion;
import com.pro.pap.mercados.entity.SecurityUser;
import com.pro.pap.mercados.service.ClasificacionCovafService;
import com.pro.pap.mercados.service.SecurityUserService;
import com.pro.pap.mercados.vo.ClasificacionCovafVO;
import com.pro.pap.mercados.vo.EstatusClasificacionVO;
import com.pro.pap.mercados.vo.SecurityUserVO;

@Service
@Transactional
public class ClasificacionCovafServiceImpl extends BaseServiceImpl<ClasificacionCovafVO>  
implements ClasificacionCovafService  {

	private final Logger LOGGER = LoggerFactory.getLogger(ClasificacionCovafServiceImpl.class);
	
	public ClasificacionCovafServiceImpl() {
		super(ClasificacionCovafVO.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@Autowired
	private ClasificacionCovafDAO clasificacionCovafDAO;
	@Autowired
	private ClasificacionDAO clasificacionDAO;

	@Autowired
	private ClasificacionPolizasDAO clasificacionPolizasDAO;

	@Autowired
	private ClasificacionBitacoraDAO clasificacionBitacoraDAO;

	@Autowired
	private SecurityUserService securityUserService;

	@Autowired
	@Qualifier(value="emailService")
	private EmailService emailService;


	protected ClasificacionCovafDAO getBaseDAO() {
		return this.clasificacionCovafDAO;
	}

	public List<ClasificacionCovafVO> buscar(Map<String, Object> parametros) {
		List<ClasificacionCovafVO> listaVO = null;
		List<ClasificacionCovaf> lista = null;
		lista = clasificacionCovafDAO.buscar(parametros);
		if(lista != null && lista.size() > 0 ){
			listaVO = new ArrayList<ClasificacionCovafVO>();
			for(ClasificacionCovaf clasificacionCovaf:lista){
				ClasificacionCovafVO clasificacionCovafVO = new ClasificacionCovafVO();
				clasificacionCovafVO.setIdClasificacionCovaf(clasificacionCovaf.getIdClasificacionCovaf());
				clasificacionCovafVO.setClasificacionCovaf(clasificacionCovaf.getClasificacionCovaf());
				clasificacionCovafVO.setClasificacionInfonavit(clasificacionCovaf.getClasificacionInfonavit());
				clasificacionCovafVO.setConsecutivo(clasificacionCovaf.getConsecutivo());
				clasificacionCovafVO.setDescripcion(clasificacionCovaf.getDescripcion());
				clasificacionCovafVO.setFecha(clasificacionCovaf.getFecha());
				clasificacionCovafVO.setFechaL(clasificacionCovaf.getFecha().getTime());
				clasificacionCovafVO.setIdUsuario(clasificacionCovaf.getIdUsuario());
				clasificacionCovafVO.setIdEstatusClasificacion(clasificacionCovaf.getIdEstatusClasificacion());
				clasificacionCovafVO.setClasificacionDescCovaf(clasificacionCovaf.getClasificacionDescCovaf().getDescripcion());
				if(clasificacionCovaf.getClasificacionDescInfonavit() != null)
					clasificacionCovafVO.setClasificacionDescInfonavit(clasificacionCovaf.getClasificacionDescInfonavit().getDescripcion());
				SecurityUser securityUser = clasificacionCovaf.getSecurityUser();
				if( securityUser != null){
					SecurityUserVO securityUserVO = new SecurityUserVO();
					securityUserVO.setId(securityUser.getId());
					securityUserVO.setUsername(securityUser.getUsername());
					clasificacionCovafVO.setSecurityUserVO(securityUserVO);
				}
				EstatusClasificacion estatusClasificacion = clasificacionCovaf.getEstatusClasificacion();
				if( estatusClasificacion != null){
					EstatusClasificacionVO estatusClasificacionVO = new EstatusClasificacionVO();
					estatusClasificacionVO.setDescripcion(estatusClasificacion.getDescripcion());
					estatusClasificacionVO.setIdEstatusClasificacion(estatusClasificacion.getIdEstatusClasificacion());
					clasificacionCovafVO.setEstatusClasificacionVO(estatusClasificacionVO);
					if(estatusClasificacionVO.getIdEstatusClasificacion() == 2){
						ClasificacionBitacora clasificacionBitacora = clasificacionCovafDAO.buscarClasificacionBitacoraByIdClasificacion(clasificacionCovaf.getIdClasificacionCovaf());
						clasificacionCovafVO.setFechaConfirmacion(clasificacionBitacora.getFecha());
					}
				}

				listaVO.add(clasificacionCovafVO);
			}
		}
		return listaVO;
	}

	public int contar(Map<String, Object> parametros) {
		int resultado = clasificacionCovafDAO.contar(parametros);
		return resultado;
	}

	@Override
	public void confirmarClasificacion(ClasificacionCovafVO clasificacionCovafVO, String usuarioSistema) {
		Integer estatus = null;

		LOGGER.info(clasificacionCovafVO.toString());
		
		if(usuarioSistema != null){
			SecurityUserVO securityUserVO = securityUserService.buscarByUsuarioSistema(usuarioSistema);
			clasificacionCovafVO.setIdUsuario(securityUserVO.getId());
		}

		ClasificacionPolizas clasificacionPolizas = clasificacionPolizasDAO.busacarByClasificacionCovaf(clasificacionCovafVO.getClasificacionCovaf());

		ClasificacionCovaf clasificacionCovaf = clasificacionCovafDAO.busacarByIdClasificacionCovaf(clasificacionCovafVO.getIdClasificacionCovaf());

		if(clasificacionPolizas == null){

			if(clasificacionCovaf != null ){
				if( clasificacionCovaf.getIdEstatusClasificacion() == EstatusClasificacion.INSERTADA ){

					clasificacionCovaf.setClasificacionInfonavit(clasificacionCovafVO.getClasificacionInfonavit());

					clasificacionCovaf.setIdUsuario(clasificacionCovafVO.getIdUsuario());
					estatus = EstatusClasificacion.CONFIRMADA_INFONAVIT;
					clasificacionCovaf.setIdEstatusClasificacion(estatus);
					clasificacionCovaf.setClasificacionInfonavit(clasificacionCovafVO.getClasificacionInfonavit());

					clasificacionCovafDAO.actualizar(clasificacionCovaf);

					Clasificacion clasificacion = clasificacionDAO.buscarByClasificacionCovaf(clasificacionCovaf.getClasificacionInfonavit());
					clasificacionPolizas  = new ClasificacionPolizas();
					clasificacionPolizas.setClasificacionSap( clasificacionCovaf.getClasificacionInfonavit());
					if(clasificacion != null && clasificacion.getDescripcion() != null)
						clasificacionPolizas.setClasificacionCovaf(clasificacion.getDescripcion());
					clasificacionPolizas.setConsecutivo(clasificacionCovaf.getConsecutivo());
					clasificacionPolizas.setDescripcion(clasificacionCovaf.getDescripcion());
					clasificacionPolizas.setClavePortafolio(clasificacionCovaf.getClavePortafolio());
					

					clasificacionPolizasDAO.guardar(clasificacionPolizas);
				}else{

				}
			}

		}

		ClasificacionBitacora clasificacionBitacora = new ClasificacionBitacora();
		if(clasificacionCovaf != null && clasificacionCovaf.getIdClasificacionCovaf() != null)
			clasificacionBitacora.setIdClasificacionCovaf(clasificacionCovaf.getIdClasificacionCovaf());
		clasificacionBitacora.setFecha(new Date());
		clasificacionBitacora.setIdEstatusClasificacion(estatus); //inserta sistema
		clasificacionBitacora.setIdUsuarioModifica(null);

		clasificacionBitacoraDAO.guardar(clasificacionBitacora);
	}

	@Override
	public void altaClasificacion(ClasificacionCovafVO clasificacionCovafVO, String usuarioSistema) {

		LOGGER.info(clasificacionCovafVO.toString());
		
		if(usuarioSistema != null){
			SecurityUserVO securityUserVO = securityUserService.buscarByUsuarioSistema(usuarioSistema);
			clasificacionCovafVO.setIdUsuario(securityUserVO.getId());
		}

		ClasificacionPolizas clasificacionPolizas = clasificacionPolizasDAO.buscarByConsecutivo(clasificacionCovafVO.getConsecutivo());

		ClasificacionCovaf clasificacionCovaf = clasificacionCovafDAO.buscarByConsecutivo(clasificacionCovafVO.getConsecutivo());

		if(clasificacionPolizas == null){

			if(clasificacionCovaf == null){

				clasificacionCovaf = new ClasificacionCovaf();

				clasificacionCovaf.setClasificacionCovaf(clasificacionCovafVO.getClasificacionCovaf());
				clasificacionCovaf.setClasificacionInfonavit(null);
				clasificacionCovaf.setConsecutivo(clasificacionCovafVO.getConsecutivo());
				clasificacionCovaf.setDescripcion(clasificacionCovafVO.getDescripcion());
				clasificacionCovaf.setFecha(new Date());
				clasificacionCovaf.setIdEstatusClasificacion(EstatusClasificacion.INSERTADA);
				clasificacionCovaf.setIdUsuario(clasificacionCovafVO.getIdUsuario());
				clasificacionCovaf.setClavePortafolio(clasificacionCovafVO.getClavePortafolio());

				clasificacionCovafDAO.guardar(clasificacionCovaf);


				Map<String, String> mapaParametros = new HashMap<String, String>();
				mapaParametros.put("clasificacionCovaf", String.valueOf(clasificacionCovaf.getIdClasificacionCovaf()));
				mapaParametros.put("consecutivo", clasificacionCovaf.getConsecutivo());
				mapaParametros.put("descripcion", clasificacionCovaf.getDescripcion());

				emailService.sendEmailByEventoCorreo(EmailService.ALTA_CLASIFICACION, mapaParametros, null, null);

			}

		}

		ClasificacionBitacora clasificacionBitacora = new ClasificacionBitacora();
		if(clasificacionCovaf != null && clasificacionCovaf.getIdClasificacionCovaf() != null)
			clasificacionBitacora.setIdClasificacionCovaf(clasificacionCovaf.getIdClasificacionCovaf());
		clasificacionBitacora.setFecha(new Date());
		clasificacionBitacora.setIdEstatusClasificacion(EstatusClasificacion.INSERTADA); //inserta sistema
		clasificacionBitacora.setIdUsuarioModifica(null);

		clasificacionBitacoraDAO.guardar(clasificacionBitacora);

	}



}
