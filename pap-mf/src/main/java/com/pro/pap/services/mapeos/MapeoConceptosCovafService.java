package com.pro.pap.services.mapeos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.beans.mapeos.MapeoConceptoCovaf;
import com.pro.pap.mercados.service.util.SpringContextUtil;

public class MapeoConceptosCovafService {

	private final static Logger LOGGER = LoggerFactory.getLogger(MapeoConceptosCovafService.class);
	
	public static List<MapeoConceptoCovaf> getAllMapeoConceptosCovaf() throws Exception{
		Connection conn = null;
		List<MapeoConceptoCovaf> mapeos = new ArrayList<MapeoConceptoCovaf>();
		
		try{
	        DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        PreparedStatement ps;
	        conn = ds.getConnection();
	        
	        String sql = "select id,consecutivo,descripcion,clasif,clasifSap from clasificacionPolizas "
	        		+ " where not consecutivo='99999' order by clasifSap, consecutivo ";

	        ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			while( rs.next() ) {
				MapeoConceptoCovaf mapeo = new MapeoConceptoCovaf();
				mapeo.setId(rs.getInt("id"));
				mapeo.setConsecutivo(rs.getString("consecutivo"));
				mapeo.setDescripcion(rs.getString("descripcion"));
				mapeo.setClasificacion(rs.getString("clasif"));
				mapeo.setClasificacionSap(rs.getString("clasifSap"));
				mapeos.add(mapeo);
			}
			
			ps.close();
			
		}catch(Exception e){
			LOGGER.error("", e);
			throw e;
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}
			
		}
		
		return mapeos;
	}
	
}
