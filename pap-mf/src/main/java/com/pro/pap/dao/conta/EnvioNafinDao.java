package com.pro.pap.dao.conta;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.beans.GrupoInstrumento;
import com.pro.pap.beans.MapeoCuentaCovafNafin;
import com.pro.pap.beans.conta.EnteNafin;
import com.pro.pap.beans.conta.MapeoCovafNafin;
import com.pro.pap.mercados.entity.MatrizDispersion;
import com.pro.pap.mercados.service.util.SpringContextUtil;

public class EnvioNafinDao {

	private final static Logger LOGGER = LoggerFactory.getLogger(EnvioNafinDao.class);
	
//	public static List<MapeoCovafNafin> getAllMapeosCovafNafin(){
//		Connection conn = null;
//		List<MapeoCovafNafin> mapeos = new ArrayList<MapeoCovafNafin>();
//		try{
//	        DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
//	        conn = ds.getConnection();
//	        
//	        String sql = "select id,mayor,n2,n3,conceptoCovaf,descCovaf,aplica,conceptoNafin,operacionNafin,tipoEnteCargo,enteCargo,tipoEnteAbono,enteAbono,textoNafin,cargoabono "
//	        		+ " from mapeoConceptosNafin";
////	        		+ " where conceptoCovaf in ('11594')";
//	        PreparedStatement ps = conn.prepareStatement(sql);
//	        ResultSet rs = ps.executeQuery();
//	        
//	        while(rs.next()){
//	        	MapeoCovafNafin mapeo = new MapeoCovafNafin();
//	        	mapeo.setId(rs.getInt("id"));
//	        	mapeo.setMayor(rs.getString("mayor"));
//	        	mapeo.setN2(rs.getString("n2"));
//	        	mapeo.setN3(rs.getString("n3"));
//	        	mapeo.setConceptoCovaf(rs.getInt("conceptoCovaf"));
//	        	mapeo.setDescCovaf(rs.getString("descCovaf"));
//	        	mapeo.setAplica(rs.getBoolean("aplica"));
//	        	mapeo.setConceptoNafin(rs.getInt("conceptoNafin"));
//	        	mapeo.setOperacionNafin(rs.getInt("operacionNafin"));
////	        	mapeo.setTipoEnteCargo(rs.getInt("tipoEnteCargo"));
////	        	mapeo.setEnteCargo(rs.getString("enteCargo"));
////	        	mapeo.setTipoEnteAbono(rs.getInt("tipoEnteAbono"));
////	        	mapeo.setEnteAbono(rs.getString("enteAbono"));
////	        	mapeo.setTextoNafin(rs.getString("textoNafin"));
//	        	mapeo.setCargoAbono(rs.getString("cargoabono"));
//	        	mapeos.add(mapeo);
//	        }
//	        
//		}catch(Exception e){
//			LOGGER.error("", e);
//		}finally{
//			try{
//				if(conn!=null){
//					conn.close();
//				}
//			}catch(Exception e){
//				LOGGER.error("", e);
//			}
//			
//		}
//		return mapeos;
//	}
	
//	public static List<MapeoDesgloseCovafNafin> getAllMapeosDesgloseCovafNafin(){
//		Connection conn = null;
//		List<MapeoDesgloseCovafNafin> mapeos = new ArrayList<MapeoDesgloseCovafNafin>();
//		try{
//	        DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
//	        conn = ds.getConnection();
//	        
//	        String sql = "select id,mayor,n2,n3,grupoInstr,conceptoCovaf,conceptoNafin,operacionNafin,tipoEnteCargo,enteCargo,tipoEnteAbono,enteAbono,textoNafin,cargoabono "
//	        		+ " from gposInstrVsConceptos";
//	        PreparedStatement ps = conn.prepareStatement(sql);
//	        ResultSet rs = ps.executeQuery();
//	        
//	        while(rs.next()){
//	        	MapeoDesgloseCovafNafin mapeo = new MapeoDesgloseCovafNafin();
//	        	mapeo.setId(rs.getInt("id"));
//	        	mapeo.setMayor(rs.getString("mayor"));
//	        	mapeo.setN2(rs.getString("n2"));
//	        	mapeo.setN3(rs.getString("n3"));
//	        	mapeo.setGrupoInstr(rs.getString("grupoInstr"));
//	        	mapeo.setConceptoCovaf(rs.getInt("conceptoCovaf"));
//	        	mapeo.setConceptoNafin(rs.getInt("conceptoNafin"));
//	        	mapeo.setOperacionNafin(rs.getInt("operacionNafin"));
//	        	mapeo.setTipoEnteCargo(rs.getInt("tipoEnteCargo"));
//	        	mapeo.setEnteCargo(rs.getString("enteCargo"));
//	        	mapeo.setTipoEnteAbono(rs.getInt("tipoEnteAbono"));
//	        	mapeo.setEnteAbono(rs.getString("enteAbono"));
//	        	mapeo.setTextoNafin(rs.getString("textoNafin"));
//	        	mapeo.setCargoAbono(rs.getString("cargoabono"));
//	        	mapeos.add(mapeo);
//	        }
//	        
//		}catch(Exception e){
//			LOGGER.error("", e);
//		}finally{
//			try{
//				if(conn!=null){
//					conn.close();
//				}
//			}catch(Exception e){
//				LOGGER.error("", e);
//			}
//			
//		}
//		return mapeos;
//	}
	
	
	public static List<MapeoCovafNafin> getAllMapeosCovafNafin2(){
		Connection conn = null;
		List<MapeoCovafNafin> mapeos = new ArrayList<MapeoCovafNafin>();
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        conn = ds.getConnection();
	        
	        String sql = "select id,mayor,n2,n3,n4,conceptoCovaf,descCovaf,aplica,conceptoNafin,operacionNafin,cargoabono,grupoInstr,desglosa "
	        		+ " from mapeoConceptosNafin ";
//	        		+ " from mapeoConceptosNafin where conceptoCovaf=11616 ";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        while(rs.next()){
	        	MapeoCovafNafin mapeo = new MapeoCovafNafin();
	        	mapeo.setId(rs.getInt("id"));
	        	mapeo.setMayor(rs.getString("mayor"));
	        	mapeo.setN2(rs.getString("n2"));
	        	mapeo.setN3(rs.getString("n3"));
	        	mapeo.setN4(rs.getString("n4"));
	        	mapeo.setConceptoCovaf(rs.getInt("conceptoCovaf"));
	        	mapeo.setDescCovaf(rs.getString("descCovaf"));
	        	mapeo.setAplica(rs.getBoolean("aplica"));
	        	mapeo.setConceptoNafin(rs.getInt("conceptoNafin"));
	        	mapeo.setOperacionNafin(rs.getInt("operacionNafin"));
	        	mapeo.setCargoAbono(rs.getString("cargoabono"));
	        	mapeo.setGrupoInstr(rs.getString("grupoInstr"));
	        	mapeo.setDesglosa(rs.getBoolean("desglosa"));
	        	mapeos.add(mapeo);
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
		return mapeos;
	}
	
	public static List<MapeoCuentaCovafNafin> getAllMapeosCuentasCovafNafin(){
		Connection conn = null;
		List<MapeoCuentaCovafNafin> mapeos = new ArrayList<MapeoCuentaCovafNafin>();
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        conn = ds.getConnection();
	        
	        String sql = "select id, mayor_covaf, n2, n3, n4, n5, n6, descripcion, mayor_nafin, s1, s2, s3, s4, s5, grupo_instr "
	        		+ " from mapeo_cuentas_covaf_nafin order by  mayor_covaf desc, n2 desc, n3 desc, n4 desc, n5 desc, n6 desc";
	        
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        while(rs.next()){
	        	MapeoCuentaCovafNafin mapeocuenta = new MapeoCuentaCovafNafin();
	        	mapeocuenta.setId(rs.getInt("id"));
	        	mapeocuenta.setMayorCovaf(rs.getInt("mayor_covaf"));
	        	mapeocuenta.setN2(rs.getInt("n2"));
	        	mapeocuenta.setN3(rs.getInt("n3"));
	        	mapeocuenta.setN4(rs.getInt("n4"));
	        	mapeocuenta.setN5(rs.getInt("n5"));
	        	mapeocuenta.setN6(rs.getInt("n6"));
	        	mapeocuenta.setDescripcion(rs.getString("descripcion"));
	        	mapeocuenta.setMayorNafin(rs.getInt("mayor_nafin"));
	        	mapeocuenta.setS1(rs.getInt("s1"));
	        	mapeocuenta.setS2(rs.getInt("s2"));
	        	mapeocuenta.setS3(rs.getInt("s3"));
	        	mapeocuenta.setS4(rs.getInt("s4"));
	        	mapeocuenta.setS5(rs.getInt("s5"));
	        	mapeocuenta.setGrupoInstr(rs.getString("grupo_instr"));
	        	mapeos.add(mapeocuenta);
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
		return mapeos;
	}
	
	public static List<MapeoCuentaCovafNafin> getCuentas_ignorar(String  fechaPoliza){
		Connection conn = null;
		List<MapeoCuentaCovafNafin> mapeos = new ArrayList<MapeoCuentaCovafNafin>();
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        conn = ds.getConnection();
	        
	        String sql = "select id, mayor_covaf, n2,n3,n4,n5,n6, descripcion from cuentas_ignorar where fechaPoliza = '"+fechaPoliza+"'";
	        LOGGER.info(sql);
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        while(rs.next()){
	        	MapeoCuentaCovafNafin mapeocuenta = new MapeoCuentaCovafNafin();
	        	mapeocuenta.setId(rs.getInt("id"));
	        	mapeocuenta.setMayorCovaf(rs.getInt("mayor_covaf"));
	        	mapeocuenta.setN2(rs.getInt("n2"));
	        	mapeocuenta.setN3(rs.getInt("n3"));
	        	mapeocuenta.setN4(rs.getInt("n4"));
	        	mapeocuenta.setN5(rs.getInt("n5"));
	        	mapeocuenta.setN6(rs.getInt("n6"));
	        	mapeocuenta.setDescripcion(rs.getString("descripcion"));
	        	


	        	mapeos.add(mapeocuenta);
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
		return mapeos;
	}
	
	
	public static List<MatrizDispersion> getMatrizDispersion(){
		Connection conn = null;
		List<MatrizDispersion> list = new ArrayList<MatrizDispersion>();
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        conn = ds.getConnection();
	        
	        String sql = "select id, concepto_nafin, operacion_nafin, mayor_c, s1_c, s2_c, s3_c, s4_c, s5_c, tipo_ente_cargo, ente_cargo, mayor_a, s1_a, s2_a, s3_a, s4_a, s5_a, tipo_ente_abono, ente_abono, texto_nafin, 0 puente from matriz_dispersion where mayor_c <> 1101 and mayor_a <>  1101 union"
	        		+ " select id, concepto_nafin, operacion_nafin, mayor_c, s1_c, s2_c, s3_c, s4_c, s5_c, tipo_ente_cargo, ente_cargo, mayor_a, s1_a, s2_a, s3_a, s4_a, s5_a, tipo_ente_abono, ente_abono, texto_nafin, 1 puente from matriz_dispersion where mayor_c = 1101 or mayor_a = 1101 order by puente asc";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        while(rs.next()){
	        	MatrizDispersion matriz = new MatrizDispersion();
	        	matriz.setId(rs.getInt("id"));
	        	matriz.setConceptoNafin(rs.getInt("concepto_nafin"));
	        	matriz.setOperacionNafin(rs.getInt("operacion_nafin"));
	        	matriz.setMayorCargo(rs.getInt("mayor_c"));
	        	matriz.setS1Cargo(rs.getInt("s1_c"));
	        	matriz.setS2Cargo(rs.getInt("s2_c"));
	        	matriz.setS3Cargo(rs.getInt("s3_c"));
	        	matriz.setS4Cargo(rs.getInt("s4_c"));
	        	matriz.setS5Cargo(rs.getInt("s5_c"));
	        	matriz.setTipoEnteCargo(rs.getInt("tipo_ente_cargo"));
	        	matriz.setEnteCargo(rs.getString("ente_cargo"));
	        	matriz.setMayorAbono(rs.getInt("mayor_a"));
	        	matriz.setS1Abono(rs.getInt("s1_a"));
	        	matriz.setS2Abono(rs.getInt("s2_a"));
	        	matriz.setS3Abono(rs.getInt("s3_a"));
	        	matriz.setS4Abono(rs.getInt("s4_a"));
	        	matriz.setS5Abono(rs.getInt("s5_a"));
	        	matriz.setTipoEnteAbono(rs.getInt("tipo_ente_abono"));
	        	matriz.setEnteAbono(rs.getString("ente_abono"));
	        	matriz.setTextoNafin(rs.getString("texto_nafin"));
	        	matriz.setPuente(rs.getBoolean("puente"));
	        	list.add(matriz);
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
		return list;
	}
	
	public static List<MatrizDispersion> getMatrizDispersionSinPuente(){
		Connection conn = null;
		List<MatrizDispersion> list = new ArrayList<MatrizDispersion>();
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        conn = ds.getConnection();
	        
	        String sql = "select id, concepto_nafin, operacion_nafin, mayor_c, s1_c, s2_c, s3_c, s4_c, s5_c, tipo_ente_cargo, ente_cargo, mayor_a, s1_a, s2_a, s3_a, s4_a, s5_a, tipo_ente_abono, ente_abono, texto_nafin, 0 puente from matriz_dispersion where mayor_c <> 1101 and mayor_a <>  1101";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        while(rs.next()){
	        	MatrizDispersion matriz = new MatrizDispersion();
	        	matriz.setId(rs.getInt("id"));
	        	matriz.setConceptoNafin(rs.getInt("concepto_nafin"));
	        	matriz.setOperacionNafin(rs.getInt("operacion_nafin"));
	        	matriz.setMayorCargo(rs.getInt("mayor_c"));
	        	matriz.setS1Cargo(rs.getInt("s1_c"));
	        	matriz.setS2Cargo(rs.getInt("s2_c"));
	        	matriz.setS3Cargo(rs.getInt("s3_c"));
	        	matriz.setS4Cargo(rs.getInt("s4_c"));
	        	matriz.setS5Cargo(rs.getInt("s5_c"));
	        	matriz.setTipoEnteCargo(rs.getInt("tipo_ente_cargo"));
	        	matriz.setEnteCargo(rs.getString("ente_cargo"));
	        	matriz.setMayorAbono(rs.getInt("mayor_a"));
	        	matriz.setS1Abono(rs.getInt("s1_a"));
	        	matriz.setS2Abono(rs.getInt("s2_a"));
	        	matriz.setS3Abono(rs.getInt("s3_a"));
	        	matriz.setS4Abono(rs.getInt("s4_a"));
	        	matriz.setS5Abono(rs.getInt("s5_a"));
	        	matriz.setTipoEnteAbono(rs.getInt("tipo_ente_abono"));
	        	matriz.setEnteAbono(rs.getString("ente_abono"));
	        	matriz.setTextoNafin(rs.getString("texto_nafin"));
	        	matriz.setPuente(rs.getBoolean("puente"));
	        	list.add(matriz);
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
		return list;
	}
	
	public static List<MatrizDispersion> getMatrizDispersionConPuente(){
		Connection conn = null;
		List<MatrizDispersion> list = new ArrayList<MatrizDispersion>();
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        conn = ds.getConnection();
	        
	        String sql = "select id, concepto_nafin, operacion_nafin, mayor_c, s1_c, s2_c, s3_c, s4_c, s5_c, tipo_ente_cargo, ente_cargo, mayor_a, s1_a, s2_a, s3_a, s4_a, s5_a, tipo_ente_abono, ente_abono, texto_nafin, 1 puente from matriz_dispersion where mayor_c = 1101 or mayor_a = 1101";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        while(rs.next()){
	        	MatrizDispersion matriz = new MatrizDispersion();
	        	matriz.setId(rs.getInt("id"));
	        	matriz.setConceptoNafin(rs.getInt("concepto_nafin"));
	        	matriz.setOperacionNafin(rs.getInt("operacion_nafin"));
	        	matriz.setMayorCargo(rs.getInt("mayor_c"));
	        	matriz.setS1Cargo(rs.getInt("s1_c"));
	        	matriz.setS2Cargo(rs.getInt("s2_c"));
	        	matriz.setS3Cargo(rs.getInt("s3_c"));
	        	matriz.setS4Cargo(rs.getInt("s4_c"));
	        	matriz.setS5Cargo(rs.getInt("s5_c"));
	        	matriz.setTipoEnteCargo(rs.getInt("tipo_ente_cargo"));
	        	matriz.setEnteCargo(rs.getString("ente_cargo"));
	        	matriz.setMayorAbono(rs.getInt("mayor_a"));
	        	matriz.setS1Abono(rs.getInt("s1_a"));
	        	matriz.setS2Abono(rs.getInt("s2_a"));
	        	matriz.setS3Abono(rs.getInt("s3_a"));
	        	matriz.setS4Abono(rs.getInt("s4_a"));
	        	matriz.setS5Abono(rs.getInt("s5_a"));
	        	matriz.setTipoEnteAbono(rs.getInt("tipo_ente_abono"));
	        	matriz.setEnteAbono(rs.getString("ente_abono"));
	        	matriz.setTextoNafin(rs.getString("texto_nafin"));
	        	matriz.setPuente(rs.getBoolean("puente"));
	        	list.add(matriz);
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
		return list;
	}
	
	public static List<GrupoInstrumento> getAllGruposInstrumentosWithoutEmisora(){
		Connection conn = null;
		List<GrupoInstrumento> grupos = new ArrayList<GrupoInstrumento>();
		try{
			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        conn = ds.getConnection();
	        
	        String sql = "select id,tipoValor,grupoInstr,descripcion from gruposInstrumentos where emisora is null";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        while(rs.next()){
	        	GrupoInstrumento grupo = new GrupoInstrumento();
	        	grupo.setId(rs.getInt("id"));
	        	grupo.setTipoValor(rs.getString("tipoValor"));
	        	grupo.setGrupoInstr(rs.getString("grupoInstr"));
	        	grupo.setDesc(rs.getString("descripcion"));
	        	grupos.add(grupo);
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
		return grupos;
	}
	
	public static List<GrupoInstrumento> getAllGruposInstrumentosWithEmisora(){
		Connection conn = null;
		List<GrupoInstrumento> grupos = new ArrayList<GrupoInstrumento>();
		try{
			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        conn = ds.getConnection();
	        
	        String sql = "select id,tipoValor,emisora,grupoInstr,descripcion from gruposInstrumentos where emisora is not null";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        while(rs.next()){
	        	GrupoInstrumento grupo = new GrupoInstrumento();
	        	grupo.setId(rs.getInt("id"));
	        	grupo.setTipoValor(rs.getString("tipoValor"));
	        	grupo.setEmisora(rs.getString("emisora"));
	        	grupo.setGrupoInstr(rs.getString("grupoInstr"));
	        	grupo.setDesc(rs.getString("descripcion"));
	        	grupos.add(grupo);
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
		return grupos;
	}
	
	public static List<EnteNafin> getAllEntesNafin(){
		Connection conn = null;
		List<EnteNafin> catalog = new ArrayList<EnteNafin>();
		try{
			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        conn = ds.getConnection();
	        
	        String sql = "select id, clave, numero, nombre, serie, patron from catalogoEntesNafin";
	        PreparedStatement ps = conn.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        while(rs.next()){
	        	EnteNafin ente = new EnteNafin();
	        	ente.setId(rs.getInt("id"));
	        	ente.setClave(rs.getInt("clave"));
	        	ente.setNumero(rs.getString("numero"));
	        	ente.setNombre(rs.getString("nombre"));
	        	ente.setSerie(rs.getString("serie"));
	        	ente.setPatron(rs.getString("patron"));
	        	catalog.add(ente);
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
		return catalog;
	}
	
}
