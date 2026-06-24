package pro.pt.log;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.mercados.service.util.SpringContextUtil;

import pro.sap.model.AsientosInstitutoRegla;

public class ReadObtenerReglas {

	private final static Logger LOGGER = LoggerFactory.getLogger(ReadObtenerReglas.class);
	public List<AsientosInstitutoRegla> obtenerRegla(){
		
		Connection conn=null;
		
		List<AsientosInstitutoRegla> asientosInstitutoRegla = new ArrayList<AsientosInstitutoRegla>();
		
		try{
			
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
            
            String sql = "SELECT * FROM AsientosInstitutoReglas";
            PreparedStatement st = conn.prepareStatement(sql);
            ResultSet rs = st.executeQuery();
			
            AsientosInstitutoRegla unAsientoIns = null;
			while(rs.next())
			{
				unAsientoIns = new AsientosInstitutoRegla();
				
				//unAsientoIns.setAbono(rs.getBigDecimal("Abono"));
				//unAsientoIns.setCargo(rs.getBigDecimal("Cargo"));
				unAsientoIns.setCargoAbono(rs.getString("CargoAbono"));
				//unAsientoIns.setCargoAbonoF(rs.getString("CargoAbonoF"));
				unAsientoIns.setDescripcion(rs.getString("Descripcion"));
				//unAsientoIns.setFechaAct(rs.getDate("FechaAct"));
				//unAsientoIns.setFechaAlta(rs.getDate("FechaAlta"));
				//unAsientoIns.setImporte(rs.getBigDecimal("Importe"));
				//unAsientoIns.setInst(rs.getString("Inst"));
				unAsientoIns.setMayor(rs.getString("Mayor"));
				unAsientoIns.setMayorF(rs.getString("MayorF"));
				//unAsientoIns.setMovtoCovaf(rs.getString("MovtoCovaf"));
				unAsientoIns.setMvto(rs.getString("Mvto"));
				unAsientoIns.setN2(rs.getString("N2"));
				unAsientoIns.setN3(rs.getString("N3"));
				unAsientoIns.setN4(rs.getString("N4"));
				unAsientoIns.setN5(rs.getString("N5"));
				unAsientoIns.setN6(rs.getString("N6"));
				//unAsientoIns.setOpcn(rs.getString("Opcn"));
				unAsientoIns.setOpcnF(rs.getString("OpcnF"));
				unAsientoIns.setPoliza(rs.getString("Poliza"));
				unAsientoIns.setRegla(rs.getString("Regla"));
				//unAsientoIns.setRegla1(rs.getBigDecimal("Regla1"));
				//unAsientoIns.setRegla2(rs.getBigDecimal("Regla2"));
				//unAsientoIns.setReglaF(rs.getString("ReglaF"));
				unAsientoIns.setS1(rs.getString("S1"));
				unAsientoIns.setS2(rs.getString("S2"));
				unAsientoIns.setS3(rs.getString("S3"));
				unAsientoIns.setS4(rs.getString("S4"));
				unAsientoIns.setSts(rs.getString("Sts"));
				unAsientoIns.setTipoValor(rs.getString("TipoValor"));
				
				asientosInstitutoRegla.add(unAsientoIns);
			}
			st.close();
			conn.close();
		}catch(Exception e){
			 LOGGER.error("", e);
		 }finally {
			 try{
				 if(conn!=null){
			    	  conn.close();
			      } 
			 }
			 catch(Exception e){
				 LOGGER.error("", e);
			 }
		      
		 }
		
		return (asientosInstitutoRegla);
	}
}