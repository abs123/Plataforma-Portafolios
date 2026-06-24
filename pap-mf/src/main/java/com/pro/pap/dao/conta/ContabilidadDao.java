package com.pro.pap.dao.conta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.beans.conta.ContaFile;
import com.pro.pap.mercados.service.util.SpringContextUtil;

public class ContabilidadDao {

	private final static Logger LOGGER = LoggerFactory.getLogger(ContabilidadDao.class);
	
	public static List<ContaFile> getTopContaFiles(int top){
		Connection conn = null;
		List<ContaFile> files = new ArrayList<ContaFile>();
		try{
			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        conn = ds.getConnection();
	        
	        String sql = "select top " + top + " fecha,id,dateCont,isnull(processed,0) processed,dateProcessed,lastProcessed,lastAvailable,userName,isnull(manualUpload,0) manualUpload from " + 
				"	(select fecha from fechas where fecha<(select fechasistema from papparametrossistema) and not fecha in (select fecha from CatalogoDiasInhabiles) and not DATEPART(dw,fecha) in (1,7) ) fc " +
				"	left join ArchivosContables ac on fc.fecha = ac.dateCont " +
				"order by fc.fecha desc ";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        while(rs.next()){
	        	ContaFile file = new ContaFile();
//	        	file.setDateFile(rs.getString("fecha"));
	        	file.setId(rs.getLong("id"));
	        	file.setProcessed(rs.getBoolean("processed"));
	        	file.setLastProcessed(rs.getString("lastProcessed"));
	        	file.setLastAvailable(rs.getString("lastAvailable"));
	        	file.setUser(rs.getString("userName"));
//	        	file.setManualUpload(rs.getBoolean("manualUpload"));
	        	files.add(file);
	        }
	        
		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}
			
		}
		return files;
	}
	
	
}
