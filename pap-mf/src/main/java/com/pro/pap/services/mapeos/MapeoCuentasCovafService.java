package com.pro.pap.services.mapeos;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.beans.mapeos.MapeoCuentaCovaf;
import com.pro.pap.mercados.service.util.SpringContextUtil;

public class MapeoCuentasCovafService {

	private final static Logger LOGGER = LoggerFactory.getLogger(MapeoCuentasCovafService.class);
	
	public static List<MapeoCuentaCovaf> getAllMapeoCuentasCovaf() throws Exception{
		Connection conn = null;
		List<MapeoCuentaCovaf> mapeos = new ArrayList<MapeoCuentaCovaf>();
		
		try{
	        DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        PreparedStatement ps;
	        conn = ds.getConnection();
	        
	        String sql = "select id, mayorf+s1+s2+s3+s4 cuentaInfonavit, mayor+n2+n3+n4+n5+n6 cuentaCovaf, Descripcion, Mvto, bConciliacionCovaf, categoriaConciliacion "
	        		+ " from AsientosInstitutoReglas order by cuentaInfonavit, cuentaCovaf";

	        ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			while( rs.next() ) {
				MapeoCuentaCovaf mapeo = new MapeoCuentaCovaf();
				mapeo.setId(rs.getLong("id"));
				mapeo.setCuentaInfonavit(rs.getString("cuentaInfonavit"));
				mapeo.setCuentaCovaf(rs.getString("cuentaCovaf"));
				mapeo.setDescripcion(rs.getString("Descripcion"));
				mapeo.setMovimiento(rs.getString("Mvto"));
				mapeo.setbConciliacionCovaf(rs.getBoolean("bConciliacionCovaf"));
				mapeo.setCategoria(rs.getString("categoriaConciliacion"));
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
