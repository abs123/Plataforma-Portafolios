package com.pro.calculadoras.service.impl;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.base.LoadProperties;
import com.pro.calculadoras.dao.AfiliadosFondoDAO;
import com.pro.calculadoras.entity.AfiliadosFondo;
import com.pro.calculadoras.service.AfiliadosFondoService;
import com.pro.calculadoras.vo.AfiliadosFondoVO;


@Repository
public class AfiliadosFondoServiceImpl 
implements AfiliadosFondoService {
	
	@Autowired
	AfiliadosFondoDAO afiliadosFondoDAO;
	
	@Autowired
	LoadProperties loadProperties;
	
	@Override
	public void actualizar(AfiliadosFondoVO afiliadosFondoVO) {
		if(afiliadosFondoVO != null){
			AfiliadosFondo afiliados = new AfiliadosFondo();
			afiliados.setFecha(afiliadosFondoVO.getFecha());
			afiliados.setFechaArchivo(afiliadosFondoVO.getFechaArchivo());
			afiliados.setFondo(afiliadosFondoVO.getFondo());
			afiliados.setNumeroAfiliados(afiliadosFondoVO.getNumeroAfiliados());
			afiliados.setIdUsuario(afiliadosFondoVO.getIdUsuario());
			afiliados.setIdAfiliadosFondos(afiliadosFondoVO.getIdAfiliadosFondo());
			afiliadosFondoDAO.actualizar(afiliados);
		}	
			
	}

	@Override
	public List<AfiliadosFondoVO> buscar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public int contar(Map<String, Object> parametros) {
		// TODO Auto-generated method stub
		return 0;
	}

	@Override
	public void eliminar(AfiliadosFondoVO entity) {
		// TODO Auto-generated method stub
		
	}

	@Override
	public void guardar(AfiliadosFondoVO afiliadosFondoVO) {
		if(afiliadosFondoVO != null){
			AfiliadosFondo afiliados = new AfiliadosFondo();
			afiliados.setFecha(afiliadosFondoVO.getFecha());
			afiliados.setFechaArchivo(afiliadosFondoVO.getFechaArchivo());
			afiliados.setFondo(afiliadosFondoVO.getFondo());
			afiliados.setNumeroAfiliados(afiliadosFondoVO.getNumeroAfiliados());
			afiliados.setIdUsuario(afiliadosFondoVO.getIdUsuario());
			if(afiliadosFondoVO.getIdAfiliadosFondo() != null)
				afiliados.setIdAfiliadosFondos(afiliadosFondoVO.getIdAfiliadosFondo());
			
			afiliadosFondoDAO.guardar(afiliados);
			afiliadosFondoVO.setIdAfiliadosFondo(afiliados.getIdAfiliadosFondos());
						
		}
	}

	@Override
	public List<AfiliadosFondoVO> buscaPorFecha(Date fecha) {
		List<AfiliadosFondoVO> afiliados = new ArrayList<AfiliadosFondoVO>();
		String[] fondos =  loadProperties.getProperty("tipocambio","numafiliados.fondo").split(",");
		
		for(int x=0; x<fondos.length; x++){
			AfiliadosFondoVO elemento = this.buscaPorFechaArchivoYFondo(fecha,fondos[x]);
			if(elemento == null){
				elemento = new AfiliadosFondoVO(fecha, fondos[x]);
			}
			afiliados.add(elemento);
		}
		return afiliados;
	}
	
	@Override
	public AfiliadosFondoVO buscaPorFechaArchivoYFondo(Date fechaArchivo, String fondo) {
		AfiliadosFondoVO afiliados = null;
		AfiliadosFondo result = afiliadosFondoDAO.buscaByFechaArrchivoAndFondo(fechaArchivo, fondo);
		
		if(result != null){
			afiliados = new AfiliadosFondoVO(fechaArchivo, fondo);
			afiliados.setFecha(result.getFecha());
			afiliados.setIdUsuario(result.getIdUsuario());
			afiliados.setNumeroAfiliados(result.getNumeroAfiliados());
			afiliados.setIdAfiliadosFondo(result.getIdAfiliadosFondos());
		}			
		return afiliados;
	}

}
