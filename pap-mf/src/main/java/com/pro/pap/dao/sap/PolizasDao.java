package com.pro.pap.dao.sap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.beans.PolizaBean;
import com.pro.pap.mercados.service.util.SpringContextUtil;

public class PolizasDao {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(PolizasDao.class);

	public void savePolizas(List<PolizaBean> polizas) throws Exception{
		
		String cuenta = "";
    	
        DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
        Connection conn = ds.getConnection();
        PreparedStatement ps = null;
        
    	try{
    		
            String sql = "TRUNCATE TABLE temporalPolizasCovaf ";
    		ps = conn.prepareStatement(sql);
    		
            ps.execute();
            
            sql = "INSERT INTO temporalPolizasCovaf"
            		+ "(fecha,poliza,tipoPoliza,mayor,n2,n3,n4,n5,n6,descCuenta,consecutivo,cargo,abono,dif,descPoliza,tipoValor,emisora,intermediario,serie) "
            		+ " VALUES(?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?,?)";
            
//    		List<AsientosInstitutoRegla> mapaCuentas = new CompararExcel().obtenerRegla();
            
            int count = 0;
            for(PolizaBean poliza : polizas){
            	cuenta = poliza.getCuentaCovaf();
            	
//            	for(AsientosInstitutoRegla mapa : mapaCuentas){
//            		if(cuenta.equals(mapa.getCuentaCovaf())){
//            			count++;
//            			LOGGER.info("Insertada cuenta " + count + " covaf: " + cuenta + " >> instituto: " + mapa.getCuentaInstituto());
//            		}
//            	}
            	
            	ps = conn.prepareStatement(sql);
	            ps.setString(1, poliza.getFecha());
	            ps.setString(2, poliza.getNumPoliza());
	            ps.setString(3, poliza.getTipoPoliza());
	            ps.setString(4, poliza.getMayor());
	            ps.setString(5, poliza.getN2());
	            ps.setString(6, poliza.getN3());
	            ps.setString(7, poliza.getN4());
	            ps.setString(8, poliza.getN5());
	            ps.setString(9, poliza.getN6());
	            ps.setString(10, poliza.getDescCuenta());
	            ps.setString(11, poliza.getConsecutivo());
	            ps.setDouble(12, poliza.getCargo());
	            ps.setDouble(13, poliza.getAbono());
	            ps.setDouble(14, poliza.getDif());
	            ps.setString(15, poliza.getDescPoliza());
	            ps.setString(16, poliza.getTipoValor());
	            ps.setString(17, poliza.getEmisora());
	            ps.setString(18, poliza.getIntermediario());
	            ps.setString(19, poliza.getSerie());
            
	            ps.execute();
	            count++;
	            LOGGER.info("Insertada cuenta " + count + " covaf: " + cuenta);
            }
            
            LOGGER.info("Se insertaron todas las cuentas correctamente.");
            
		}catch(Exception e){
			LOGGER.info("Error al insertar la cuenta covaf: " + cuenta);
			LOGGER.error("", e);
			throw new Exception("Error al insertar la cuenta covaf: " + cuenta);
		}finally{
			if (ps != null)
				ps.close();
			conn.close();
		}
    	
    }	
	
}
