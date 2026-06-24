package com.pro.calculadoras.service.impl;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.calculadoras.dao.VectorAnalitico24HPipDao;
import com.pro.calculadoras.dao.VectorAnalitico24HValmerDao;
import com.pro.calculadoras.dao.VectorAnaliticoMDPipDao;
import com.pro.calculadoras.dao.VectorAnaliticoMDValmerDao;
import com.pro.calculadoras.entity.VectorAnalitico24HPip;
import com.pro.calculadoras.entity.VectorAnalitico24HValmer;
import com.pro.calculadoras.entity.VectorAnaliticoMDPip;
import com.pro.calculadoras.entity.VectorAnaliticoMDValmer;
import com.pro.calculadoras.service.PipService;

@Service
public class PipServiceImpl implements PipService {
	
	private static final Logger logger = LoggerFactory.getLogger(PipServiceImpl.class);
	
	@Autowired
	VectorAnalitico24HPipDao vectorAnalitico24HPipDao;
	
	@Autowired
	VectorAnalitico24HValmerDao vectorAnalitico24HValmerDao;
	
	@Autowired
	VectorAnaliticoMDPipDao vectorAnaliticoMDPipDao;
	
	@Autowired
	VectorAnaliticoMDValmerDao vectorAnaliticoMDValmerDao;
	
	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;
	
	@SuppressWarnings("unchecked")
	@Override
	public List<String> getListTipoValor(String emisora, String serie){
		List<String> result = new ArrayList<String>();
		String andEmisora = emisora == null ? "" : (" AND EMISORA='" + emisora + "'");
		String andSerie = serie == null ? "" : (" AND SERIE='" + serie + "'");
		
		String sql = "SELECT TV FROM BASEBANCARIA WHERE TV <> '' AND TV IS NOT NULL" + andEmisora + andSerie + " UNION " +
			"SELECT TV FROM BASECORPORATIVOS WHERE TV <> '' AND TV IS NOT NULL" + andEmisora + andSerie + " UNION " +
			"SELECT TV FROM BASEEUROBONOS WHERE TV <> '' AND TV IS NOT NULL" + andEmisora + andSerie + " ORDER BY TV ASC";
		Query query = entityManager.createNativeQuery(sql);
		for(Object valor: query.getResultList()){
			result.add((String) valor);
		}		
		return result;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<String> getListEmisora(String tv, String serie){
		List<String> result = new ArrayList<String>();
		String andTv = tv == null ? "" : (" AND TV='" + tv + "'");
		String andSerie = serie == null ? "" : (" AND SERIE='" + serie + "'");
		
		String sql = "SELECT EMISORA FROM BASEBANCARIA WHERE EMISORA <> '' AND EMISORA IS NOT NULL" + andTv + andSerie + " UNION " +
			"SELECT EMISORA FROM BASECORPORATIVOS WHERE EMISORA <> '' AND EMISORA IS NOT NULL" + andTv + andSerie + " UNION " +
			"SELECT EMISORA FROM BASEEUROBONOS WHERE EMISORA <> '' AND EMISORA IS NOT NULL" + andTv + andSerie + " ORDER BY EMISORA ASC";
		Query query = entityManager.createNativeQuery(sql);
		for(Object valor: query.getResultList()){
			result.add((String) valor);
		}		
		return result;
	}
	
	@SuppressWarnings("unchecked")
	@Override
	public List<String> getListSerie(String tv, String emisora){
		List<String> result = new ArrayList<String>();
		String andTv = tv == null ? "" : (" AND TV='" + tv + "'");
		String andEmisora = emisora == null ? "" : (" AND EMISORA='" + emisora + "'");
		
		String sql = "SELECT SERIE FROM BASEBANCARIA WHERE SERIE <> '' AND SERIE IS NOT NULL" + andTv + andEmisora + " UNION " +
			"SELECT SERIE FROM BASECORPORATIVOS WHERE SERIE <> '' AND SERIE IS NOT NULL" + andTv + andEmisora + " UNION " +
			"SELECT SERIE FROM BASEEUROBONOS WHERE SERIE <> '' AND SERIE IS NOT NULL" + andTv + andEmisora + " ORDER BY SERIE ASC";
		Query query = entityManager.createNativeQuery(sql);
		for(Object valor: query.getResultList()){
			result.add((String) valor);
		}		
		return result;
	}
	
	@Override
	public List<VectorAnalitico24HPip> getListUnAnioVectorAnalitico24HPip(String fecha, String tipoValor, String emisora, String serie){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		List<VectorAnalitico24HPip> list = new ArrayList<VectorAnalitico24HPip>();
		try {
			Date fechaFin = sdf.parse(fecha);
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.YEAR, -1);
			Date fechaIni = cal.getTime();
			list = vectorAnalitico24HPipDao.findListVectorAnalitico24HPip(fechaIni, fechaFin, tipoValor, emisora, serie);
		} catch (ParseException e) {
			list = new ArrayList<VectorAnalitico24HPip>();
			logger.error("Error en formato de fecha.", e);
		}
		
		return list;
	}
	
	@Override
	public List<VectorAnalitico24HValmer> getListUnAnioVectorAnalitico24HValmer(String fecha, String tipoValor, String emisora, String serie){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		List<VectorAnalitico24HValmer> list = new ArrayList<VectorAnalitico24HValmer>();
		try {
			Date fechaFin = sdf.parse(fecha);
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.YEAR, -1);
			Date fechaIni = cal.getTime();
			list = vectorAnalitico24HValmerDao.findListVectorAnalitico24HValmer(fechaIni, fechaFin, tipoValor, emisora, serie);
		} catch (ParseException e) {
			list = new ArrayList<VectorAnalitico24HValmer>();
			logger.error("Error en formato de fecha.", e);
		}
		
		return list;
	}
	
	@Override
	public List<VectorAnaliticoMDPip> getListUnAnioVectorAnaliticoMDPip(String fecha, String tipoValor, String emisora, String serie){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		List<VectorAnaliticoMDPip> list = new ArrayList<VectorAnaliticoMDPip>();
		try {
			Date fechaFin = sdf.parse(fecha);
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.YEAR, -1);
			Date fechaIni = cal.getTime();
			list = vectorAnaliticoMDPipDao.findListVectorAnaliticoMDPip(fechaIni, fechaFin, tipoValor, emisora, serie);
		} catch (ParseException e) {
			list = new ArrayList<VectorAnaliticoMDPip>();
			logger.error("Error en formato de fecha.", e);
		}
		
		return list;
	}
	
	@Override
	public List<VectorAnaliticoMDValmer> getListUnAnioVectorAnaliticoMDValmer(String fecha, String tipoValor, String emisora, String serie){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		List<VectorAnaliticoMDValmer> list = new ArrayList<VectorAnaliticoMDValmer>();
		try {
			Date fechaFin = sdf.parse(fecha);
			Calendar cal = Calendar.getInstance();
			cal.add(Calendar.YEAR, -1);
			Date fechaIni = cal.getTime();
			list = vectorAnaliticoMDValmerDao.findListVectorAnaliticoMDValmer(fechaIni, fechaFin, tipoValor, emisora, serie);
		} catch (ParseException e) {
			list = new ArrayList<VectorAnaliticoMDValmer>();
			logger.error("Error en formato de fecha.", e);
		}
		
		return list;
	}
	
	@Override
	public Map<String,Object> getDataTablePipVsValmer(String fecha, String tipoValor, String emisora, String serie){
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		
		Map<String,Object> map = new HashMap<String,Object>();
		
		VectorAnalitico24HPip pip24h = null;
		VectorAnalitico24HValmer valmer24h = null;
		VectorAnaliticoMDPip pipmd = null;
		VectorAnaliticoMDValmer valmermd = null;
		
		VectorAnalitico24HValmer dif24h = new VectorAnalitico24HValmer();
		VectorAnaliticoMDValmer difmd = new VectorAnaliticoMDValmer();
		
		try {
			Date fechaArchivo = sdf.parse(fecha);
			
			pip24h = vectorAnalitico24HPipDao.findByFechaArchivoAndTvAndEmisoraAndSerie(fechaArchivo, tipoValor, emisora, serie);
			valmer24h = vectorAnalitico24HValmerDao.findByFechaArchivoAndTvAndEmisoraAndSerie(fechaArchivo, tipoValor, emisora, serie);
			pipmd = vectorAnaliticoMDPipDao.findByFechaArchivoAndTvAndEmisoraAndSerie(fechaArchivo, tipoValor, emisora, serie);
			valmermd = vectorAnaliticoMDValmerDao.findByFechaArchivoAndTvAndEmisoraAndSerie(fechaArchivo, tipoValor, emisora, serie);
			
			if(pip24h==null) pip24h = new VectorAnalitico24HPip();
			if(pip24h.getPrecioLimpio()==null) pip24h.setPrecioLimpio(0.0d);
			if(pip24h.getPrecioSucio()==null) pip24h.setPrecioSucio(0.0d);
			
			if(valmer24h==null) valmer24h = new VectorAnalitico24HValmer();
			if(valmer24h.getPrecioLimpio()==null) valmer24h.setPrecioLimpio(0.0d);
			if(valmer24h.getPrecioSucio()==null) valmer24h.setPrecioSucio(0.0d);
			
			if(pipmd==null) pipmd = new VectorAnaliticoMDPip();
			if(pipmd.getPrecioLimpio()==null) pipmd.setPrecioLimpio(0.0d);
			if(pipmd.getPrecioSucio()==null) pipmd.setPrecioSucio(0.0d);
			if(pipmd.getSobretasa()==null) pipmd.setSobretasa(0.0d);
			if(pipmd.getTasaRendimiento()==null) pipmd.setTasaRendimiento(0.0d);
			
			if(valmermd==null) valmermd = new VectorAnaliticoMDValmer();
			if(valmermd.getPrecioLimpio()==null) valmermd.setPrecioLimpio(0.0d);
			if(valmermd.getPrecioSucio()==null) valmermd.setPrecioSucio(0.0d);
			if(valmermd.getSobretasa()==null) valmermd.setSobretasa(0.0d);
			if(valmermd.getTasaRendimiento()==null) valmermd.setTasaRendimiento(0.0d);
			
			dif24h.setPrecioLimpio(Math.abs( (pip24h!=null && pip24h.getPrecioLimpio()!=null ? pip24h.getPrecioLimpio() : 0) - (valmer24h!=null && valmer24h.getPrecioLimpio()!=null ? valmer24h.getPrecioLimpio() : 0) ));
			dif24h.setPrecioSucio(Math.abs( (pip24h!=null && pip24h.getPrecioSucio()!=null ? pip24h.getPrecioSucio() : 0) - (valmer24h!=null && valmer24h.getPrecioSucio()!=null ? valmer24h.getPrecioSucio() : 0) ));
			
			difmd.setPrecioLimpio(Math.abs( (pipmd!=null && pipmd.getPrecioLimpio()!=null ? pipmd.getPrecioLimpio() : 0) - (valmermd!=null && valmermd.getPrecioLimpio()!=null ? valmermd.getPrecioLimpio() : 0) ));
			difmd.setPrecioSucio(Math.abs( (pipmd!=null && pipmd.getPrecioSucio()!=null ? pipmd.getPrecioSucio() : 0) - (valmermd!=null && valmermd.getPrecioSucio()!=null ? valmermd.getPrecioSucio() : 0) ));
			difmd.setSobretasa(Math.abs( (pipmd!=null && pipmd.getSobretasa()!=null ? pipmd.getSobretasa() : 0) - (valmermd!=null && valmermd.getSobretasa()!=null ? valmermd.getSobretasa() : 0) ));
			difmd.setTasaRendimiento(Math.abs( (pipmd!=null && pipmd.getTasaRendimiento()!=null ? pipmd.getTasaRendimiento() : 0) - (valmermd!=null && valmermd.getTasaRendimiento()!=null ? valmermd.getTasaRendimiento() : 0)) );
			
		} catch (ParseException e) {
			logger.error("Error en formato de fecha.", e);
		}
		
		map.put("pip24h", pip24h);
		map.put("valmer24h", valmer24h);
		map.put("pipmd", pipmd);
		map.put("valmermd", valmermd);
		map.put("dif24h", dif24h);
		map.put("difmd", difmd);
		
		return map;
	}

}
