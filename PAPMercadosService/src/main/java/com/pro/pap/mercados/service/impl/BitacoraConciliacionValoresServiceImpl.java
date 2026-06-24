package com.pro.pap.mercados.service.impl;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;

import javax.transaction.Transactional;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.pap.mercados.dao.BitacoraConciliacionValoresDAO;
import com.pro.pap.mercados.entity.BitacoraConciliacionValores;
import com.pro.pap.mercados.entity.SecurityUser;
import com.pro.pap.mercados.service.BitacoraConciliacionValoresService;
import com.pro.pap.mercados.service.SecurityUserService;
import com.pro.pap.mercados.vo.BitacoraConciliacionValoresVO;
import com.pro.pap.mercados.vo.SecurityUserVO;


@Service
@Transactional
public class BitacoraConciliacionValoresServiceImpl extends BaseServiceImpl<BitacoraConciliacionValoresVO>  
implements BitacoraConciliacionValoresService {

	public BitacoraConciliacionValoresServiceImpl() {
		super(BitacoraConciliacionValoresVO.class);
	}

	private static final Logger LOGGER = LoggerFactory.getLogger(BitacoraConciliacionValoresServiceImpl.class);

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@Autowired
	private BitacoraConciliacionValoresDAO bitacoraConciliacionValoresDAO;

	@Autowired
	private SecurityUserService securityUserService;

	protected BitacoraConciliacionValoresDAO getBaseDAO() {
		return this.bitacoraConciliacionValoresDAO;
	}

	public int contar(Map<String, Object> parametros) {
		int resultado = bitacoraConciliacionValoresDAO.contar(parametros);
		return resultado;
	}

	@Override
	public List<BitacoraConciliacionValoresVO> buscar(Map<String, Object> parametros) {
		bitacoraConciliacionValoresDAO.buscar(parametros);
		return null;
	}

	@Override
	public BitacoraConciliacionValoresVO buscarUnoPorFecha(Date fecha) {
		LOGGER.info("entra");
		BitacoraConciliacionValoresVO bitacoraConciliacionValoresVO  = null;
		BitacoraConciliacionValores bitacoraConciliacionValores = bitacoraConciliacionValoresDAO.buscarUnoPorFecha(fecha);
		if(bitacoraConciliacionValores != null){
			bitacoraConciliacionValoresVO = new BitacoraConciliacionValoresVO(bitacoraConciliacionValores);
		}
		return bitacoraConciliacionValoresVO;
	}

	@Override
	public List<BitacoraConciliacionValoresVO> buscarPorFechas(List<Date> fechas) {
		List<BitacoraConciliacionValoresVO> conciliaciones =  new ArrayList<BitacoraConciliacionValoresVO>();
		BitacoraConciliacionValoresVO dato = null;
		for(Date fecha: fechas){
			List<BitacoraConciliacionValores> bitacora= bitacoraConciliacionValoresDAO.buscarPorFecha(fecha);

			if(bitacora != null && !bitacora.isEmpty())
				conciliaciones.add(new BitacoraConciliacionValoresVO(bitacora.get(0)));
			else{
				dato = new BitacoraConciliacionValoresVO();
				dato.setFecha(fecha);
				dato.setEstatus("NO GENERADO");
				conciliaciones.add(dato);
			}		
		}			
		return conciliaciones;
	}

	@Override
	public List<BitacoraConciliacionValoresVO> buscarPorFechaAndGeneroError(Date fecha, Boolean generoError) {
		List<BitacoraConciliacionValoresVO> conciliaciones =  new ArrayList<BitacoraConciliacionValoresVO>();
		List<BitacoraConciliacionValores> bitacora = bitacoraConciliacionValoresDAO.buscarPorFechaAndGeneroError(fecha, generoError);
		for(BitacoraConciliacionValores bitacoraConciliacionValores : bitacora){
			conciliaciones.add(new BitacoraConciliacionValoresVO(bitacoraConciliacionValores));
		}

		return conciliaciones;
	}

	@Override
	public List<BitacoraConciliacionValoresVO> buscarPorFechas(Date fechaInicio, Date fechaFin, List<Date> fechas) {
		List<BitacoraConciliacionValoresVO> bitacora =  new ArrayList<BitacoraConciliacionValoresVO>();
		List<BitacoraConciliacionValores> conciliaciones = bitacoraConciliacionValoresDAO.buscarPorFechas(fechaInicio, fechaFin);
		BitacoraConciliacionValoresVO dato = null;


		Calendar cal1 = Calendar.getInstance();
		Calendar cal2 = Calendar.getInstance(); 

		int index = 0;	
		int indexDates = 0;

		while(indexDates < fechas.size()){
			cal1.setTime(fechas.get(indexDates)); 			

			if(!conciliaciones.isEmpty() && index < conciliaciones.size()){
				cal2.setTime(conciliaciones.get(index).getFecha());
				if(!cal1.after(cal2)){
					bitacora.add(new BitacoraConciliacionValoresVO(conciliaciones.get(index)));
					index++;
				}else{
					dato = new BitacoraConciliacionValoresVO();
					dato.setFecha(new Date(fechas.get(indexDates).getTime()));
					dato.setEstatus("NO GENERADO");
					bitacora.add(dato);
				}	
				indexDates ++;
			}else{
				dato = new BitacoraConciliacionValoresVO();
				dato.setFecha(new Date(fechas.get(indexDates).getTime()));
				dato.setEstatus("NO GENERADO");
				bitacora.add(dato);
				indexDates ++;
			}				
		}			
		return bitacora;
	}


	@Override
	public void guardar(BitacoraConciliacionValoresVO bitacoraConciliacionValoresVO) {
		BitacoraConciliacionValores bitacoraConciliacionValores = new BitacoraConciliacionValores();
		bitacoraConciliacionValores.setEstatus(bitacoraConciliacionValoresVO.getEstatus());
		bitacoraConciliacionValores.setFecha(bitacoraConciliacionValoresVO.getFecha());
		bitacoraConciliacionValores.setFechaEjeucion(bitacoraConciliacionValoresVO.getFechaEjeucion());
		bitacoraConciliacionValores.setIdBitacoraConciliacionValores(bitacoraConciliacionValoresVO.getIdBitacoraConciliacionValores());
		bitacoraConciliacionValores.setRutaDocumento(bitacoraConciliacionValoresVO.getRutaDocumento());
		bitacoraConciliacionValores.setGeneroError(bitacoraConciliacionValoresVO.getGeneroError());
		bitacoraConciliacionValores.setComentario(bitacoraConciliacionValoresVO.getComentario());		
		if(bitacoraConciliacionValoresVO.getUsuario() != null){
			SecurityUserVO usuarioBusqueda = securityUserService.buscarByUsuarioSistema(bitacoraConciliacionValoresVO.getUsuario());
			bitacoraConciliacionValores.setUsuario(new SecurityUser(usuarioBusqueda.getId(), usuarioBusqueda.getUsername()));
		}
		bitacoraConciliacionValoresDAO.guardar(bitacoraConciliacionValores);

	}


	@Override
	public void actualizar(BitacoraConciliacionValoresVO bitacoraConciliacionValoresVO) {
		BitacoraConciliacionValores bitacoraConciliacionValores = new BitacoraConciliacionValores();
		bitacoraConciliacionValores.setEstatus(bitacoraConciliacionValoresVO.getEstatus());
		bitacoraConciliacionValores.setFecha(bitacoraConciliacionValoresVO.getFecha());
		bitacoraConciliacionValores.setFechaEjeucion(bitacoraConciliacionValoresVO.getFechaEjeucion());
		bitacoraConciliacionValores.setIdBitacoraConciliacionValores(bitacoraConciliacionValoresVO.getIdBitacoraConciliacionValores());
		bitacoraConciliacionValores.setRutaDocumento(bitacoraConciliacionValoresVO.getRutaDocumento());
		bitacoraConciliacionValores.setGeneroError(bitacoraConciliacionValoresVO.getGeneroError());
		bitacoraConciliacionValores.setComentario(bitacoraConciliacionValoresVO.getComentario());
		//		if(bitacoraConciliacionValoresVO.getIdUsuario() != null){
		//			bitacoraConciliacionValores.setUsuario(new SecurityUser(bitacoraConciliacionValoresVO.getIdUsuario()));
		//		}		
		if(bitacoraConciliacionValoresVO.getUsuario() != null){
			SecurityUserVO usuarioBusqueda = securityUserService.buscarByUsuarioSistema(bitacoraConciliacionValoresVO.getUsuario());
			if(usuarioBusqueda != null)
				bitacoraConciliacionValores.setUsuario(new SecurityUser(usuarioBusqueda.getId(), usuarioBusqueda.getUsername()));
		}
		bitacoraConciliacionValoresDAO.actualizar(bitacoraConciliacionValores);

	}

}
