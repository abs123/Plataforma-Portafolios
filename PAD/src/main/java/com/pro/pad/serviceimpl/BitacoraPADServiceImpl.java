package com.pro.pad.serviceimpl;

import java.math.BigInteger;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.entity.BitacoraActividad;
import com.pro.base.service.BitacoraActividadService;
import com.pro.base.utils.StrSQLQuery;
import com.pro.pad.dao.BitacoraPADDAO;
import com.pro.pad.dao.BitacoraPADJPA;
import com.pro.pad.entity.BitacoraPAD;
import com.pro.pad.service.BitacoraPADService;
import com.pro.pad.vo.BitacoraPADVO;



@Service
public class BitacoraPADServiceImpl implements BitacoraPADService {

	@Autowired
	private BitacoraPADJPA bitacoraPADJPA;
	
	@Autowired
	private BitacoraPADDAO bitacoraPADDAO;
	
	
	
	private static final Logger logger = LoggerFactory.getLogger(BitacoraPADServiceImpl.class);


	public void eliminar (BitacoraPADVO bitacoraPADVO) {
		BitacoraPAD bitacora = new BitacoraPAD();
		BeanUtils.copyProperties(bitacoraPADVO, bitacora);
		bitacoraPADJPA.delete(bitacora);
	}

	public List<BitacoraPADVO>obtenerBitacora(Date fecha) {
		List<BitacoraPADVO> obtenerBitacoraVO = new ArrayList<BitacoraPADVO>();
		try {
			List<BitacoraPAD> listaBitacora = bitacoraPADDAO.obtenerBitacora(fecha);
			logger.info("Entro Service: ");
			for (BitacoraPAD obtenerBitacora : listaBitacora) {
				BitacoraPADVO bitacoraPADVO = new BitacoraPADVO();
				bitacoraPADVO.setIdBitacora(obtenerBitacora.getIdBitacora());
				bitacoraPADVO.setNombreArchivo(obtenerBitacora.getNombreArchivo());
				bitacoraPADVO.setDescripcion(obtenerBitacora.getEstatus());
				bitacoraPADVO.setUserName(obtenerBitacora.getUserName());
				bitacoraPADVO.setFecha(obtenerBitacora.getFechaCarga());
				bitacoraPADVO.setTamanio(obtenerBitacora.getTamanio());
				bitacoraPADVO.setFechaModificacionArchivo(obtenerBitacora.getFechaModificacionArchivo());
				obtenerBitacoraVO.add(bitacoraPADVO);
			}
			
		}
		catch (Exception e) {
			e.printStackTrace();
		}
		return obtenerBitacoraVO;

	}
	
	
	
	public Integer obtenerTotalRegistros(BitacoraPADVO bitacoraPADVO) {
		
		List<BitacoraPAD> listaBitacora = bitacoraPADDAO.obtenerBitacora(bitacoraPADVO.getFecha());
		logger.info("entra fecha : " + bitacoraPADVO.getFecha());
		Integer resultado = null;
		if (listaBitacora != null) {
			String query = this.obtenerQueryTotalRegistros(bitacoraPADVO);	
			resultado = bitacoraPADDAO.obtenerTotalDeRegistros(query);
			 
		}
		logger.info("termina");
		
		return resultado;
	}
	
		
	

	public String obtenerQueryTotalRegistros(BitacoraPADVO bitacoraPADVO) {
		List<BitacoraPAD> listaBitacora = bitacoraPADDAO.obtenerBitacora(bitacoraPADVO.getFecha());
		logger.info("obtenerQueryTotalRegistros:"+  bitacoraPADVO.getFecha());
		String query = null;
		if (listaBitacora != null) {
			
			query = bitacoraPADDAO.obtenerQueryTotalRegistros(bitacoraPADVO.getIdBitacora(),"bitacora");
			 
		}
		logger.info("termina");
		return query;
	}

	
	
	public BitacoraPADVO obtenerEstatusCarga(BigInteger idArchivo,Date fecha) {
		BitacoraPADVO resultado =  null;
		try{
			
			BitacoraPAD estatus = bitacoraPADDAO.obtenerEstatusCarga(idArchivo, fecha);
			
			if (estatus!= null) {
				resultado = new BitacoraPADVO();
				BeanUtils.copyProperties(estatus, resultado);
				logger.info ("estatus" + resultado.getIdEstatus());
				 
			}
			
		}
		catch (Exception e) {
			e.printStackTrace();
			
		}
		return resultado;
		
		
				
	}


	
	

	
	
	
	
	
	
	

	
}
