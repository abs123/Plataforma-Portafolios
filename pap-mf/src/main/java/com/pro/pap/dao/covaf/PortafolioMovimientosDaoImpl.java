package com.pro.pap.dao.covaf;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.entity.PortafolioMovimiento;
import com.pro.pap.mercados.service.util.FormatUtil;
import com.pro.pap.mercados.service.util.SpringContextUtil;


@Component

@Qualifier("portafolioMovimientosDao")

public class PortafolioMovimientosDaoImpl implements PortafolioMovimientosDao{
	
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	
	
	private final static Logger LOGGER = LoggerFactory.getLogger(PortafolioMovimientosDaoImpl.class);
    
    public List<PortafolioMovimiento> getAllPortafolioMovimientosMod1() throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	Connection conn = null;
    	try{
    		
    		DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "select m.id,m.cvePortafolio, m.status,m.TipoMovimiento,m.TipoValor, m.Emisora,m.Serie,m.FechaOperacion, m.FechaLiquidacion,m.FechaVencimiento,c.cveCovaf, "
    				+ " m.Contraparte,m.Titulos,m.PrecioLimpio,m.PrecioSucio, m.monto,m.MontoSucio, m.Tasa, m.Comision,m.Impuesto, m.idCRIMS, c.numerocontrato, m.ClasificacionInstrumento "
    				+ " from PortafolioMovimiento m left join PortafolioContrapartes c on m.Contraparte = c.IDCRIMS and m.cvePortafolio = c.cvePortafolio "
    				+ " where fechaOperacion=(select fechasistema from PAPParametrosSistema) and modulo=1 and status != 'CONTRAPARTE' ";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			list = getPortafolioMovimientosRecordMod1(rs, null);
			
			rs.close();
			ps.close();
			
		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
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
    	
    	return list;
    }
    
    public List<PortafolioMovimiento> getAllPortafolioMovimientosMod3() throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	Connection conn = null;
    	try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "select m.id,m.cvePortafolio, m.status,m.TipoMovimiento,m.TipoValor, m.Emisora,m.Serie,m.FechaOperacion, m.FechaLiquidacion,m.FechaVencimiento,c.cveCovaf, "
    				+ " m.Contraparte,m.Titulos,m.PrecioLimpio,m.PrecioSucio, m.monto,m.MontoSucio, m.Tasa, m.Comision,m.Impuesto, m.idCRIMS, "
    				+ " c.numerocontrato, m.monedaoperacion, m.monedainstrumento, m.tipocambio, m.tipoliquidacion "
    				+ " from PortafolioMovimiento m left join PortafolioContrapartes c on m.Contraparte = c.IDCRIMS and m.cvePortafolio = c.cvePortafolio "
    				+ " where m.fechaOperacion=(select fechasistema from PAPParametrosSistema) and m.modulo=3 and status != 'CONTRAPARTE' ";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			list = getPortafolioMovimientosRecordMod3(rs);
			
			rs.close();
			ps.close();
			
		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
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
    	
    	return list;
    }
    
    //Currency Forward (OTC)
    public List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosMod4() throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	Connection conn = null;
    	try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "select md.*,  CASE WHEN md.MonedaNominal = 'MXP' THEN (select contrato from cat_contrato where bolsa = 'MEXDER') ELSE  (select contrato from cat_contrato where bolsa = 'CHICAGO') END AS numcontrato from PortafolioMovimientoDerivados md "
    				+ "	left join portafolio port on md.cvepizarrafondo = port.cveportafolio "
					+ " where status in ('CUSTODIO','LIQUIDADA') and fechaOperacion=(select fechasistema from PAPParametrosSistema) and md.tipovalor in ('CFWD')";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			list = 	getPortafolioMovimientosDerivadosRecordMod4(rs);
			
			
			rs.close();
			ps.close();
			
		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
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
    	
    	return list;
    }
    
    public List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosMod7() throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	Connection conn = null;
    	try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "select md.*,  CASE WHEN md.MonedaNominal = 'MXP' THEN (select contrato from cat_contrato where bolsa = 'MEXDER') ELSE  (select contrato from cat_contrato where bolsa = 'CHICAGO') END AS numcontrato from PortafolioMovimientoDerivados md "
    				+ "	left join portafolio port on md.cvepizarrafondo = port.cveportafolio "
					+ " where fechaOperacion=(select fechasistema from PAPParametrosSistema) and md.tipovalor in ('FC','FD') and status != 'CONTRAPARTE' ";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			list = 	getPortafolioMovimientosDerivadosRecordMod7(rs);		
			
			
			rs.close();
			ps.close();
			
		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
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
    	
    	return list;
    }
       
    
    public List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosAimMod8() throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	Connection conn = null;
    	try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "SELECT * FROM PortafolioMovimientoDerivadosAIM where IdentificadorModulo=8  and fechaOperacion=(select fechasistema from PAPParametrosSistema)  and status != 'CONTRAPARTE' ";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			String cad;
			
			while(rs.next()){
				cad = "";
				cad += FormatUtil.formatNumber(rs.getDouble("IdentificadorModulo"), 2, 0); //1 Identificador del módulo
				cad += FormatUtil.formatString(rs.getString("TipoDeSociedad"),  3, " "); //2 Tipo de Sociedad
				cad += FormatUtil.formatString(rs.getString("CvePizarraFondo"),  10, " "); //3 Clave de Pizarra del Fondo
				cad += FormatUtil.formatString(rs.getString("TipoValor"),  4, " "); //4 Tipo Valor
				cad += FormatUtil.formatString(rs.getString("Emisora"),  10, " "); //5 Emisora
				cad += FormatUtil.formatString(rs.getString("Serie"),  10, " "); //6 Serie
				cad += FormatUtil.formatString(rs.getString("Operacion"),  3, " "); //7 Operacion
				cad += FormatUtil.formatString(rs.getString("CveSocioCamaraCompensacion"),  10, " "); //8 Clave Del Socio / Clave de Compensacion
				cad += FormatUtil.formatNumber(rs.getDouble("Titulos"), 15, 0); //9 Titulos
				cad += FormatUtil.formatNumber(rs.getDouble("MontoMovimiento"), 14, 6); //10 Monto Movimiento
				cad += FormatUtil.formatString(rs.getString("Moneda"),  3, " "); //11 Moneda 
				cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioComision"),  1, " "); //12 Modalidad TipoCambio
				cad += FormatUtil.formatNumber(rs.getDouble("TipoCambio"), 11, 6); //13 Tipo Cambio
				cad += FormatUtil.formatString(rs.getString("TipoLiquidacion"),  1, " "); //14 Tipo Liquidacion
				cad += FormatUtil.formatString(rs.getString("Pais"),  3, " "); //15 Pais
				cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacion")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiquidacion"), "yyyyMMdd"); //16 Fecha Liquidacion
				cad += FormatUtil.formatString(rs.getString("NumeroDeContrato"),  12, " "); //17 Numero de Contrato
				cad += FormatUtil.formatString(rs.getString("TipoMovimientosCtasMargen"),  4, " "); //18 Tipo Movimiento Cuentas Margen

				PortafolioMovimiento record = new PortafolioMovimiento();
				record.setId(rs.getLong("id"));
				record.setTable("PortafolioMovimientoDerivadosAIM");
				record.setRecord(cad);
				list.add(record);
			}
			
			rs.close();
			ps.close();
			
		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados aim modulo 8.");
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
    	
    	return list;
    }
    
    public List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosAimMod20() throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	Connection conn = null;
    	try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "SELECT * FROM PortafolioMovimientoDerivadosAIM where IdentificadorModulo=20  and fechaOperacion=(select fechasistema from PAPParametrosSistema) and status != 'CONTRAPARTE' ";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			String cad;
			
			while(rs.next()){
				cad = "";
				cad += FormatUtil.formatNumber(rs.getDouble("IdentificadorModulo"), 2, 0); //1
				cad += FormatUtil.formatString(rs.getString("TipoDeSociedad"),  3, " "); //2
				cad += FormatUtil.formatString(rs.getString("CvePizarraFondo"),  10, " "); //3
				cad += FormatUtil.formatString(rs.getString("TipoValor"),  4, " "); //4
				cad += FormatUtil.formatString(rs.getString("Emisora"),  10, " "); //5
				cad += FormatUtil.formatString(rs.getString("Serie"),  10, " "); //6
				cad += FormatUtil.formatString(rs.getString("CveSocioCamaraCompensacion"),  10, " "); //7
				cad += FormatUtil.formatNumber(rs.getDouble("CapitalBase"), 14, 6); //8
				cad += FormatUtil.formatNumber(rs.getDouble("Tasa"), 3, 6); //9
				cad += FormatUtil.formatNumber(rs.getDouble("DiasBase"), 3, 0); //10
				cad += FormatUtil.formatNumber(rs.getDouble("MontoMovimiento"), 14, 6); //11
				cad += FormatUtil.formatString(rs.getString("NumeroDeContrato"),  12, " "); //12
				cad += FormatUtil.formatString(rs.getString("TipoLiquidacion"),  1, " "); //13
				cad += FormatUtil.formatString(rs.getString("Moneda"),  3, " "); //14
				cad += FormatUtil.formatNumber(rs.getString("TipoCambio"), 17, 0); //15
				
				PortafolioMovimiento record = new PortafolioMovimiento();
				record.setId(rs.getLong("id"));
				record.setTable("PortafolioMovimientoDerivadosAIM");
				record.setRecord(cad);
				list.add(record);
			}
			
			rs.close();
			ps.close();
			
		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados aim modulo 20.");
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
    	
    	return list;
    }
    
    public List<PortafolioMovimiento> getAllPortafolioMovimientosDerivadosMod21() throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	Connection conn = null;
    	try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "select md.*,  CASE WHEN md.MonedaNominal = 'MXP' THEN (select contrato from cat_contrato where bolsa = 'MEXDER') ELSE  (select contrato from cat_contrato where bolsa = 'CHICAGO') END AS numcontrato from PortafolioMovimientoDerivados md "
    				+ "	left join portafolio port on md.cvepizarrafondo = port.cveportafolio "
					+ " where status = 'LIQUIDADA' and fechaOperacion=(select fechasistema from PAPParametrosSistema) and md.tipovalor in ('FB','FD')";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			list = 	getPortafolioMovimientosDerivadosRecordMod21(rs);
			
			rs.close();
			ps.close();
			
		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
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
    	
    	return list;
    }

    
    public void updatePortafolioMovimientos(List<PortafolioMovimiento> list) throws Exception{
    	Connection conn = null;
    	try{
    		
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
            String sql;

            for(PortafolioMovimiento record : list){
            	sql = "update " + record.getTable() + " set status = 'LIQUIDADA' where id = " + record.getId().longValue();
            	PreparedStatement ps = conn.prepareStatement(sql);    			
    			ps.execute();
    			ps.close();
            }
            
		}catch(Exception e){
			LOGGER.info("Error al actualizar los registros de los movimientos.");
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
    	
    }
    
    
    
//    public Date getFechaSistema() throws Exception{
//    	Date fechaSistema = null;
//    	Connection conn = null;
//    	try{
//    		
//            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
//            conn = ds.getConnection();
//    		
//			PreparedStatement ps = conn.prepareStatement("select fechasistema from PAPParametrosSistema where id=1");
//			ResultSet rs = ps.executeQuery();
//			if (rs.next()){
//				fechaSistema = rs.getDate("fechasistema");
//			}else{
//				fechaSistema = new Date();
//			}
//			
//			rs.close();
//			ps.close();
//			
//		}catch(Exception e){
//			LOGGER.info("Error al obtener fecha del sistema.");
//			throw e;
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
//    	return fechaSistema;
//    }
//    
//	public Date getFechaHabilAnterior() throws Exception{
//    	Date fechaSistema = null;
//    	Connection conn = null;
//    	try{
//    		
//            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
//            conn = ds.getConnection();
//    		
//			PreparedStatement ps = conn.prepareStatement("select top 1 fecha from fechas where fecha < (select fechasistema from PAPParametrosSistema) and fecha not in (select fecha from catalogodiasInhabiles) and not datepart(dw,fecha) in (1,7) order by fecha desc");
//			ResultSet rs = ps.executeQuery();
//			if (rs.next()){
//				fechaSistema = rs.getDate("fecha");
//			}else{
//				fechaSistema = new Date();
//			}
//			
//			rs.close();
//			ps.close();
//			
//		}catch(Exception e){
//			LOGGER.info("Error al obtener fecha del sistema.");
//			throw e;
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
//    	return fechaSistema;
//    }
//     
//	public Date getFechaFinDeMesHabil() throws Exception{
//    	Date fechaSistemaAtras = null;
//    	Date fechaSistemaActual =null;
//    	Date fechaSistema  =null;
//    	Connection conn = null;
//    	try{
//    		
//            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
//            conn = ds.getConnection();
//    		
//			PreparedStatement ps = conn.prepareStatement("select top 1 fecha from fechas where fecha < (select fechasistema from PAPParametrosSistema) and fecha not in (select fecha from catalogodiasInhabiles) and not datepart(dw,fecha) in (1,7) order by fecha desc");
//			ResultSet rs = ps.executeQuery();
//			if (rs.next()){
//				fechaSistemaAtras = rs.getDate("fecha");
//			} 
//			rs.close();
//			ps.close();
//			
//			fechaSistemaActual = getFechaSistema();
//			
//			if(fechaSistemaAtras.getMonth() != fechaSistemaActual.getMonth() ){
//				Calendar cal = Calendar.getInstance();
//				cal.setTime(fechaSistemaActual);
//				int primerDiaMes = cal.getActualMinimum(cal.DAY_OF_MONTH);
//				fechaSistemaActual.setDate(primerDiaMes);
//				cal.setTime(fechaSistemaActual);
//				cal.add(cal.DAY_OF_MONTH, -1);
//				fechaSistema = cal.getTime();
//			}else{
//				fechaSistema = fechaSistemaAtras;
//			}
//			
//		}catch(Exception e){
//			LOGGER.info("Error al obtener fecha del sistema.");
//			throw e;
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
//    	return fechaSistema;
//    }
    
    
    private List<PortafolioMovimiento> getPortafolioMovimientosRecordMod1(ResultSet rs, String newCvePortafolio) throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	String cad;
    	while(rs.next()){
    		
    		String fechaVencimiento = "";
    		if(rs.getString("TipoMovimiento").contains("R")){
    			fechaVencimiento = FormatUtil.formatDate(rs.getDate("FechaVencimiento"), "yyyyMMdd");
    		}else{
    			fechaVencimiento = FormatUtil.formatString(null, 8, " ");
    		}
    		
    		cad = "";
			cad += FormatUtil.formatString("01", 2, " "); //1 Identificador del modulo
			cad += FormatUtil.formatString("SI", 3, " "); //2 Tipo Sociedad
			if (newCvePortafolio != null){
				cad += FormatUtil.formatString(newCvePortafolio, 10, " "); //3 Clave de Pizarra Fondo
			}else{
				cad += FormatUtil.formatString(rs.getString("cvePortafolio"), 10, " "); //3 Clave de Pizarra Fondo
			}
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); //6 TipoValor
			cad += FormatUtil.formatString("0000", 4, " "); //7 Cupon
			cad += FormatUtil.formatString(null, 15, " "); //8 Isin
			
			if (rs.getString("TipoMovimiento").equals("CD")){
				cad += FormatUtil.formatString("C", 1, " "); //9 Tipo Transaccion
				cad += FormatUtil.formatString("D", 1, " "); //10 Tipo Inversion
			}else if (rs.getString("TipoMovimiento").equals("VD")){
				cad += FormatUtil.formatString("V", 1, " "); //9 Tipo Transaccion
				cad += FormatUtil.formatString("D", 1, " "); //10 Tipo Inversion
			}else if (rs.getString("TipoMovimiento").equals("CR")){
				cad += FormatUtil.formatString("C", 1, " "); //9 Tipo Transaccion
				cad += FormatUtil.formatString("R", 1, " "); //10 Tipo Inversion
			}else {
				cad += FormatUtil.formatString(null, 1, " "); //9 Tipo Transaccion
				cad += FormatUtil.formatString(null, 1, " "); //10 Tipo Inversion
			}
			cad += FormatUtil.formatNumber(rs.getLong("IDCrims"), 14, 0); //11 Numero Consecutivo
			cad += FormatUtil.formatNumber(rs.getLong("Titulos"), 15, 0); //12 Cantidad en Titulos
			cad += FormatUtil.formatNumber(rs.getDouble("monto"), 18, 2); //13 Monto Limpio
			cad += FormatUtil.formatNumber(rs.getDouble("montoSucio"), 18, 2); //14 Monto Sucio
			cad += FormatUtil.formatNumber(0d, 16, 2); //15 Intereses
			cad += FormatUtil.formatNumber(rs.getDouble("tasa"), 3, 6); //16 Tasa
			cad += FormatUtil.formatString(null, 1, " "); //17 Tipo Tasa
			cad += FormatUtil.formatString(null, 5, " "); //18 Tasa Referencia
			cad += fechaVencimiento; //19 Fecha Vencimiento Reporto
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacion"), "yyyyMMdd"); //20 Fecha Liquidacion
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); //21 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("Impuesto"), 5, 2); //22 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("cveCovaf"), 10, " "); //23 Intermediario
			cad += FormatUtil.formatDate("00:00:00", "HH:mm:ss"); //24 Hora
			cad += FormatUtil.formatString(null, 1, " "); //25 Forma Premio
			cad += FormatUtil.formatNumber(0d, 7, 2); //26 Monto Premio
			cad += FormatUtil.formatNumber(0d, 1, 5); //27 Porcentaje Aforo
			cad += FormatUtil.formatString("MX", 3, " "); //28 Pais
			cad += FormatUtil.formatString(rs.getString("numerocontrato"), 12, " "); //29 Numero de Contrato
			
			//Agregar para CUOEF
			cad += FormatUtil.formatString(rs.getString("ClasificacionInstrumento"), 3, " ");//30 Clasificacion Instrumento 
			
			//Esto es para CUFI
//			cad += FormatUtil.formatNumber(0, 5, 0); //30 Volumen Recompra Acciones
//			cad += FormatUtil.formatNumber(0, 5, 0); //31 Volumen Suscripcion Acciones
//			cad += FormatUtil.formatNumber(102, 4, 0); //32 Compra Mercado Primario
//			cad += FormatUtil.formatNumber(103, 4, 0); //33 Medio Concentracion Operacion
//			cad += FormatUtil.formatNumber(101, 10, 0); //34 Calificacion de Contraparte
//			cad += FormatUtil.formatNumber(25003, 6, 0); //35 Clave Calificadora
			
			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimiento");
			record.setRecord(cad);
			list.add(record);
		}
    	
    	return list;
    }
    
    private List<PortafolioMovimiento> getPortafolioMovimientosRecordMod3(ResultSet rs) throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	String cad;
    	while(rs.next()){
    		
    		String tipoMovimiento = rs.getString("TipoMovimiento");
//    		Double monto = rs.getDouble("monto");
    		Double titulos = rs.getDouble("Titulos");
//    		String monedaOperacion = rs.getString("MonedaOperacion");
//    		if(monedaOperacion.contains("MX")){
//    			monedaOperacion = "MXP";
//    		}
    		
    		String monedaInstrumento = rs.getString("monedaInstrumento");
    		if(monedaInstrumento.contains("MX")){
    			monedaInstrumento = "MXP";
    		}
    		
//    		String tipoLiquidacion = rs.getString("TipoLiquidacion");
    		String tipoLiquidacion = "P";
    		Double tipoCambio = rs.getDouble("TipoCambio");
//    		if(tipoLiquidacion.equalsIgnoreCase("R")){
//    			tipoCambio = 0d;
//    		}
    		
    		cad = "";
			cad += FormatUtil.formatString("03", 2, " "); //1 Identificador del modulo
			cad += FormatUtil.formatString("SI", 3, " "); //2 Tipo Sociedad
			cad += FormatUtil.formatString(rs.getString("cvePortafolio"), 10, " "); //3 Clave de Pizarra Fondo
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); //6 TipoValor
			cad += FormatUtil.formatString("0000", 4, " "); //7 Cupon
			cad += FormatUtil.formatString(null, 15, " "); //8 Isin
			cad += FormatUtil.formatString(null, 9, " "); //9 CUSIP
			cad += FormatUtil.formatString(tipoMovimiento.substring(0, 1), 1, " "); //10 Tipo Transaccion
			cad += FormatUtil.formatString(tipoMovimiento.substring(1, 2), 1, " "); //11 Tipo Inversion
			cad += FormatUtil.formatNumber(rs.getLong("IDCrims"), 14, 0); //12 Numero Consecutivo
			cad += FormatUtil.formatNumber(titulos, 15, 8); //13 Cantidad en Titulos
			cad += FormatUtil.formatNumber(1d, 15, 6); //14 Costo Unitario en moneda extranjera
			cad += FormatUtil.formatNumber(titulos, 18, 6); //15 Monto Limpio
			cad += FormatUtil.formatNumber(titulos, 18, 6); //16 Monto Sucio
			cad += FormatUtil.formatNumber(0d, 16, 6); //17 Intereses
			cad += FormatUtil.formatNumber(rs.getDouble("tasa"), 3, 6); //18 Tasa
			cad += FormatUtil.formatNumber(0d, 4, 0); //19 Plazo
			cad += FormatUtil.formatString(monedaInstrumento, 5, " "); //20 Moneda Operacion
			cad += FormatUtil.formatString(tipoLiquidacion, 1, " "); //21 Tipo Liquidacion
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacion"), "yyyyMMdd"); //22 Fecha Liquidacion
			cad += FormatUtil.formatNumber(tipoCambio, 11, 6); //23 Tipo Cambio
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); //24 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("Impuesto"), 5, 2); //25 Impuesto Comision
			cad += FormatUtil.formatString(tipoLiquidacion, 1, " "); //26 Tipo Liquidacion Comision
			cad += FormatUtil.formatString(monedaInstrumento, 5, " "); //27 Moneda Comision
			cad += FormatUtil.formatNumber(tipoCambio, 11, 6); //28 Tipo Cambio Comision
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacion"), "yyyyMMdd"); //29 Fecha Liquidacion Comision
			cad += FormatUtil.formatString(rs.getString("cveCovaf"), 10, " "); //30 Intermediario
			cad += FormatUtil.formatDate("00:00:00", "HH:mm:ss"); //31 Hora
			cad += FormatUtil.formatNumber(0d, 7, 2); //32 Monto Premio
			cad += FormatUtil.formatNumber(tipoCambio, 11, 6); //33 Tipo Cambio Premio
			cad += FormatUtil.formatString("MX", 3, " "); //34 Pais
			cad += FormatUtil.formatString(monedaInstrumento, 5, " "); //35 Moneda Pago
			
			//ESTO ERA PARA CUOEF
			cad += FormatUtil.formatString("N", 3, " "); //37 Pais
			
			//ESTO ERA PARA CUFI
//			cad += FormatUtil.formatNumber(107, 4, 0); //36 Compra Mercado Primario	
//			cad += FormatUtil.formatNumber(103, 4, 0); //37 Medio Concentracion Operacion
//			cad += FormatUtil.formatNumber(101, 10, 0); //38 Calificacion de Contraparte
//			cad += FormatUtil.formatNumber(25003, 6, 0); //39 Clave Calificadora
			
			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimiento");
			record.setRecord(cad);
			list.add(record);
		}
    	
    	return list;
    }
    
    //Currency Forward (OTC)
    private List<PortafolioMovimiento> getPortafolioMovimientosDerivadosRecordMod4(ResultSet rs) throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	String cad;
    	while(rs.next()){
			cad = "";
			cad += FormatUtil.formatNumber(rs.getDouble("IdentificadorModulo"), 2, 0); //1 Identificador del Modulo
			cad += FormatUtil.formatString(rs.getString("TipoDeSociedad"), 3, " "); //2 Tipo de Sociedad
			cad += FormatUtil.formatString(rs.getString("CvePizarraFondo"), 10, " "); //3 Clave de Pizzarra del Fondo
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); //6 Tipo Valor
			cad += FormatUtil.formatString(rs.getString("TipoPosicion"), 1, " "); //7 Tipo Posicion
			cad += FormatUtil.formatString(rs.getString("TipoTransaccion"), 3, " "); //8 Tipo Transaccion
			cad += FormatUtil.formatString("G", 1, " "); //9 Tipo Inversion
			cad += FormatUtil.formatNumber(rs.getLong("IDCrims"), 10, 0); //10 Consecutivo de la emisora
			cad += FormatUtil.formatNumber(rs.getDouble("Contratos"), 15, 0); //11 Contratos
			cad += FormatUtil.formatNumber(rs.getDouble("Nocional"), 14, 6); //12 Nocional
			cad += FormatUtil.formatString(rs.getString("MonedaNocional"), 3, " "); //13 Moneda Nocional
			cad += FormatUtil.formatNumber(rs.getDouble("Nominal"), 14, 6); //14 Nominal
			cad += FormatUtil.formatString(rs.getString("MonedaNominal"), 3, " "); //15 Moneda Nominal
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioNominal"), 1, " "); //16 Modalidad Tipo Cambio Nominal
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioNominal"), 11, 6); //17 Tipo Cambio Nominal
			cad += FormatUtil.formatNumber(rs.getDouble("PrecioPactado"), 6, 6); //18 Precio Pactado
			cad += FormatUtil.formatNumber(rs.getDouble("TasaPactado"), 3, 3); //19 Tasa Pactada
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); //20 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("ImpuestoComision"), 5, 2); //21 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("MonedaComision"), 3, " "); //22 Moneda Comision
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioComision"), 1, " "); //23 Modalidad Tipo Cambio Comision
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioComision"), 11, 6); //24 Tipo Cambio Comision
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacionComision")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiquidacionComision"), "yyyyMMdd"); //25 Fecha Liquidacion Comision
			cad += FormatUtil.formatString(rs.getString("Intermediario"), 10, " "); //26 Intermediario
			cad += FormatUtil.formatString(rs.getString("PaisDondeSeAdquirioInstrumento"), 3, " "); //27 Pais Donde se Adquirio el Instrumento
			cad += FormatUtil.formatNumber(rs.getDouble("GananciaOperdidaCierre"), 18, 2); //28 Resultado del Cierre
			cad += FormatUtil.formatDate(rs.getDate("FechaLiqCierre")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiqCierre"), "yyyyMMdd"); //29 Fecha de Liquidacion Cierre
			cad += FormatUtil.formatDate(rs.getTime("Hora")==null ? rs.getDate("FechaOperacion") : rs.getTime("Hora"), "HH:mm:ss"); //30 Hora
			
			String objetivo = rs.getString("ObjetivoAlRealizarDerivado");
			if(objetivo!=null && objetivo.contains("COB")){
				objetivo = "101";
			}else if(objetivo!=null && objetivo.contains("ESP")){
				objetivo = "102";
			}
			cad += FormatUtil.formatString(objetivo, 3, " "); //31 Objetivo Realizar Derivado
			cad += FormatUtil.formatString(rs.getString("TendenciaDelMercado"), 5, " "); //32 Tendencia del Mercado
			cad += FormatUtil.formatString("114", 10, " "); //33 Subyacente
			cad += FormatUtil.formatDate(rs.getDate("FechaInicioContrato"), "yyyyMMdd");//34 Falta fecha de inicio contrato ******************PREGUNTAR**********************
			cad += FormatUtil.formatDate(rs.getDate("FechaVencimientoContrato"), "yyyyMMdd");//35 Falta fecha de vencimiento de contrato ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(null, 15, " "); //36 ISIN
			cad += FormatUtil.formatNumber(null, 13, 0); //37 Indice Pactado
			cad += FormatUtil.formatString("102", 4, " "); //38 Tipo Entrega
			cad += FormatUtil.formatString(rs.getString("MonedaResultadoPorCierre"), 3, " "); //39 Moneda Resultado Cierre
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioResultadoPorCierre"), 1, " "); //40 Modalidad Tipo Cambio Resultado Cierre
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioResultadoPorCierre"), 11, 6); //41 Tipo Cambio Resultado Cierre
			
			//ZONA DEFULTEADA
			cad += FormatUtil.formatNumber(107, 4, 0); //42 Compra Mercado Primario
			cad += FormatUtil.formatNumber(103, 4, 0); //43 Medio Concertacion Operacion
			cad += FormatUtil.formatNumber(105, 4, 0); //44 Mercado Concertacion
			cad += FormatUtil.formatNumber(101, 10, 0); //45 Calificacion de Contraparte
			
			
			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimientoDerivados");
			record.setRecord(cad);
			list.add(record);
		}
    	
    	return list;
    }
    
    private List<PortafolioMovimiento> getPortafolioMovimientosDerivadosRecordMod7(ResultSet rs) throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	String cad;
    	while(rs.next()){
			cad = "";
			cad += FormatUtil.formatNumber(rs.getDouble("IdentificadorModulo"), 2, 0); //1 Identificador del Modulo
			cad += FormatUtil.formatString(rs.getString("TipoDeSociedad"), 3, " "); //2 Tipo de Sociedad
			cad += FormatUtil.formatString(rs.getString("CvePizarraFondo"), 10, " "); //3 Clave Pizarra del Fondo
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); //6 Tipo Valor
			cad += FormatUtil.formatString(rs.getString("TipoPosicion"), 1, " "); //7 Tipo Posicion
			cad += FormatUtil.formatString(rs.getString("TipoTransaccion"), 3, " "); //8 Tipo Transaccion
			cad += FormatUtil.formatString("F", 1, " "); //9 Tipo de Inversion
			cad += FormatUtil.formatNumber(rs.getDouble("Contratos"), 15, 0); //10 Contratos
			cad += FormatUtil.formatNumber(rs.getDouble("Nocional"), 14, 6); //11 Nocional
			cad += FormatUtil.formatString(rs.getString("MonedaNocional"), 3, " "); //12 Moneda Nocional
			cad += FormatUtil.formatNumber(rs.getDouble("Nominal"), 14, 6); //13 Nominal 
			cad += FormatUtil.formatString(rs.getString("MonedaNominal"), 3, " "); //14 Moneda Nomial
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioNominal"), 1, " "); //15 Modalidad Tipo Cambio Nominal
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioNominal"), 11, 6); //16 Tipo Cmabio Nominal
			cad += FormatUtil.formatNumber(rs.getDouble("PrecioPactado"), 6, 6); //17 Precio Pactado
			cad += FormatUtil.formatNumber(rs.getDouble("TasaPactada"), 3, 6); //18 Tasa Pactada
			cad += FormatUtil.formatNumber(rs.getDouble("GananciaOperdidaCierre"), 14, 6); //19 Ganancia o Perdida por Cierre
			cad += FormatUtil.formatDate(rs.getDate("FechaLiqCierre")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiqCierre"), "yyyyMMdd"); //20 Fecha Liquidacion Cierre
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); //21 Comision 
			cad += FormatUtil.formatNumber(rs.getDouble("ImpuestoComision"), 5, 2); //22 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("MonedaComision"), 3, " "); //23 Moneda Comision
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioComision"), 1, " "); //24 Modalidad Tipo Cambio Comision
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioComision"),11, 6); //25 Tipo Cambio Comision
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacionComision")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiquidacionComision"), "yyyyMMdd"); //26 Fecha Liquidacion Comision
			cad += FormatUtil.formatString(rs.getString("Intermediario"), 10, " "); //27 Intermediario
			cad += FormatUtil.formatString(rs.getString("PaisDondeSeAdquirioInstrumento"), 3, " "); //28 Pais donde se Adquirio el Instrumento
			
			String objetivo = rs.getString("ObjetivoAlRealizarDerivado");
			if(objetivo!=null && objetivo.contains("COB")){
				objetivo = "101";
			}else if(objetivo!=null && objetivo.contains("ESP")){
				objetivo = "102";
			}
			cad += FormatUtil.formatString(objetivo, 3, " "); //29 Objetivo al Realizar Derivado
			
			cad += FormatUtil.formatString(rs.getString("TendenciaDelMercado"), 5, " "); //30 Tendencia del Mercado
			cad += FormatUtil.formatString("102", 4, " "); //31 Tipo de Entrega
			cad += FormatUtil.formatDate(rs.getTime("Hora")==null ? rs.getDate("FechaOperacion") : rs.getTime("Hora"), "HH:mm:ss"); //32 Hora 
			cad += FormatUtil.formatString(null, 105, " "); //33 al 45 Vacios
			cad += FormatUtil.formatString(rs.getString("numcontrato"), 12, " "); //46 Numero de Contrato
			cad += FormatUtil.formatString("107", 10, " "); //47 Subyacente
			cad += FormatUtil.formatString("F", 1, " "); //48 Identificador Fin de Cadena
			cad += FormatUtil.formatString(rs.getString("MonedaResultadoPorCierre"), 3, " "); //49 Moneda Resultado por Cierre
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioResultadoPorCierre"), 1, " "); //50 Modalidad Tipo Cambio Resultado por Cierre
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioResultadoPorCierre"), 11, 6); //51 Tipo Cambio Resultado por Cierre
			
			//ZONA DEFULTEADA
			cad += FormatUtil.formatNumber(107, 4, 0); //52 Compra en Mercado Primario
			cad += FormatUtil.formatNumber(103, 4, 0); //53 Medio de Concertacion de la Operacion
			cad += FormatUtil.formatNumber(102, 4, 0); //54 Mercado de Concertacion
			cad += FormatUtil.formatNumber(0, 13, 0); //55 Indice Pactado
			cad += FormatUtil.formatNumber(101, 10, 0); //56 Calificacion de la Contraparte
			cad += FormatUtil.formatNumber(rs.getDouble("consecutivo"), 10, 0); //57 Consecutivo
			
			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimientoDerivados");
			record.setRecord(cad);
			list.add(record);
		}
    	
    	return list;
    }
    
    //SWAPS (OTC)
	private List<PortafolioMovimiento> getPortafolioMovimientosDerivadosRecordMod19(ResultSet rs) throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	String cad;
    	while(rs.next()){
    		
    		String objetivo = rs.getString("ObjetivoAlRealizarDerivado");
			if(objetivo!=null && objetivo.contains("COB")){
				objetivo = "101";
			}else if(objetivo!=null && objetivo.contains("ESP")){
				objetivo = "102";
			}
    		
			cad = "";
			cad += FormatUtil.formatNumber(rs.getDouble("IdentificadorModulo"), 2, 0); //1 Identificador del Modulo
			cad += FormatUtil.formatString(rs.getString("TipoDeSociedad"), 3, " "); //2 Tipo de Sociedad
			cad += FormatUtil.formatString(rs.getString("CvePizarraFondo"), 10, " "); //3 Clave de Pizzarra del Fondo
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); //6 Tipo Valor
			cad += FormatUtil.formatString(rs.getString("TipoTransaccion"), 3, " "); //7 Tipo Transaccion
			cad += FormatUtil.formatString("S", 1, " "); //8 Tipo Inversion
			cad += FormatUtil.formatNumber(rs.getLong("IDCrims"), 10, 0); //9 Consecutivo de la emisora
			cad += FormatUtil.formatNumber(rs.getDouble("Contratos"), 15, 0); //10 Contratos
			cad += FormatUtil.formatNumber(rs.getDouble("Nominal"), 14, 6); //11 Nominal Posision Activa ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(rs.getString("MonedaNominal"), 3, " "); //12 Moneda Nominal Posicion Activa ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioNominal"), 1, " "); //13 Modalidad Tipo Cambio Nominal Posicion Activa ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioNominal"), 11, 6); //14 Tipo Cambio Nominal Posicion Activa ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("NominalPasivo"), 14, 6); //15 Nominal Posision Pasiva ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(rs.getString("MonedaNominalPasivo"), 3, " "); //16 Moneda Nominal Posicion Pasiva ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioNominalPasivo"), 1, " "); //17 Modalidad Tipo Cambio Nominal Posicion Pasiva ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioNominalPasivo"), 11, 6); //18 Tipo Cambio Nominal Posicion Pasiva ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); //19 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("ImpuestoComision"), 5, 2); //20 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("MonedaComision"), 3, " "); //21 Moneda Comision
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioComision"), 1, " "); //22 Modalidad Tipo Cambio Comision
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioComision"), 11, 6); //23 Tipo Cambio Comision
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacionComision")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiquidacionComision"), "yyyyMMdd"); //24 Fecha Liquidacion Comision
			cad += FormatUtil.formatString(rs.getString("Intermediario"), 10, " "); //25 Intermediario
			cad += FormatUtil.formatString(rs.getString("PaisDondeSeAdquirioInstrumento"), 3, " "); //26 Pais Donde se Adquirio el Instrumento
			cad += FormatUtil.formatNumber(rs.getDouble("ImporteCierreActiva"), 18, 2); //27 Importe Limpio Resultado de Cierre Posicion Activa ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("ImporteCierrePasiva"), 18, 2); //28 Importe Limpio Resultado de Cierre Posicion Pasiva ******************PREGUNTAR**********************
			cad += FormatUtil.formatDate(rs.getDate("FechaLiqCierre")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiqCierre"), "yyyyMMdd"); //29 Fecha de Liquidacion Cierre
			cad += FormatUtil.formatDate(rs.getTime("Hora")==null ? rs.getDate("FechaOperacion") : rs.getTime("Hora"), "HH:mm:ss"); //30 Hora
			cad += FormatUtil.formatString(objetivo, 3, " "); //31 Objetivo Realizar Derivado
			cad += FormatUtil.formatString(rs.getString("TendenciaDelMercado"), 5, " "); //32 Tendencia del Mercado
			cad += FormatUtil.formatString(rs.getString("ModalidadDelDerivado"), 12, " "); //33 Modalidad del Derivado ******************PREGUNTAR**********************
			cad += FormatUtil.formatDate(rs.getDate("FechaInicioContrato"), "yyyyMMdd"); //34 Falta fecha de inicio contrato ******************PREGUNTAR**********************
			cad += FormatUtil.formatDate(rs.getDate("FechaVencimientoContrato"), "yyyyMMdd"); //35 Falta fecha de vencimiento de contrato ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(null, 15, " "); //36 ISIN
			cad += FormatUtil.formatString("102", 4, " "); //37 Tipo Entrega
			cad += FormatUtil.formatString(rs.getString("MonedaResultadoPorCierre"), 3, " "); //38 Moneda Resultado Cierre
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioResultadoPorCierre"), 1, " "); //39 Modalidad Tipo Cambio Resultado Cierre
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioResultadoPorCierre"), 11, 6); //40 Tipo Cambio Resultado Cierre
			cad += FormatUtil.formatNumber(rs.getDouble("TamanoContrato"), 18, 0); //41 Tamaño Contrato ******************PREGUNTAR**********************
			cad += FormatUtil.formatString("114", 10, " "); //42 Subyacente
			cad += FormatUtil.formatString("105", 6, " "); //43 Mercado de Concertacion
			cad += FormatUtil.formatNumber(107, 4, 0); //44 Compra Mercado Primario
			cad += FormatUtil.formatNumber(103, 4, 0); //45 Medio Concertacion Operacion
			cad += FormatUtil.formatNumber(null, 13, 0); //46 Indice Pactado
			cad += FormatUtil.formatNumber(101, 10, 0); //47 Calificacion de Contraparte
			
			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimientoDerivados");
			record.setRecord(cad);
			list.add(record);
		}
    	
    	return list;
    }
    
    //Modulo 21
    private List<PortafolioMovimiento> getPortafolioMovimientosDerivadosRecordMod21(ResultSet rs) throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	String cad;
    	while(rs.next()){
    		
			cad = "";
			cad += FormatUtil.formatNumber(rs.getDouble("IdentificadorModulo"), 2, 0); 	//1 Identificador del Modulo
			cad += FormatUtil.formatString(rs.getString("TipoDeSociedad"), 3, " "); 	//2 Tipo de Sociedad
			cad += FormatUtil.formatString(rs.getString("CvePizarraFondo"), 10, " "); 	//3 Clave de Pizzarra del Fondo
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); 			//4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); 			//5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); 			//6 Tipo Valor
			cad += FormatUtil.formatString(rs.getString("TipoTransaccion"), 1, " "); 	//7 Tipo Transaccion
			cad += FormatUtil.formatNumber(rs.getDouble("CantidadTitulos"), 15, 8);		//8 Cantidad de Titulos ******************PREGUNTAR********************** 
			cad += FormatUtil.formatNumber(rs.getDouble("MontoLimpioOperacion"), 18, 6);//9 Monto Limpo de la Operacion ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("MontoSucioOperacion"), 18, 6); //10 Monto Sucio de la Operacion ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("InteresesOperacion"), 16, 6); 	//11 Intereses de la Operacion ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("Tasa"), 3, 6); 				//12 Tasa ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(rs.getString("MonedaOperacion"), 5, " ");	//13 Moneda de la Operacion ******************PREGUNTAR**********************
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioOperacion"), 1, " ");	//14 Modalidad Tipo de Cambio Operacion ******************PREGUNTAR**********************
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioOperacion"), 11, 6);				//15 Tipo de Cambio de la Operacion ******************PREGUNTAR**********************
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacionOperacion")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiquidacionOperacion"), "yyyyMMdd"); //16 Fecha Liquidacion Comision
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); 			//17 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("ImpuestoComision"), 5, 2); 	//18 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("MonedaComision"), 5, " "); 	//19 Moneda Comision
			cad += FormatUtil.formatString(rs.getString("ModalidadTipoCambioComision"), 1, " "); //20 Modalidad Tipo Cambio Comision
			cad += FormatUtil.formatNumber(rs.getDouble("TipoCambioComision"), 11, 6); 			 //21 Tipo Cambio Comision
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacionComision")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaLiquidacionComision"), "yyyyMMdd"); //22 Fecha Liquidacion Comision
			cad += FormatUtil.formatString(rs.getString("Intermediario"), 10, " "); 	//23 Intermediario
			cad += FormatUtil.formatDate(rs.getTime("Hora")==null ? rs.getDate("FechaOperacion") : rs.getTime("Hora"), "HH:mm:ss"); //24 Hora
			cad += FormatUtil.formatString(rs.getString("PaisDondeSeAdquirioInstrumento"), 3, " ");	//25 Pais
			cad += FormatUtil.formatDate(rs.getDate("FechaInicioOperacionGarantia")==null ? rs.getDate("FechaOperacion") : rs.getDate("FechaInicioOperacionGarantia"), "yyyyMMdd"); //26 Fecha de inicio de la operaci�n que recibe garant�a
			
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " ");		//27 Tipo Valor
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); 		//28 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); 		//29 Serie
			cad += FormatUtil.formatString(rs.getString("TipoPosicion"), 1, " "); 	//30 Tipo de Posicion
			cad += FormatUtil.formatNumber(rs.getLong("IDCrims"), 10, 0); 			//31 Consecutivo de la emisora
			cad += FormatUtil.formatString(rs.getString("Intermediario"), 10, " "); //32 Intermediario			
			cad += FormatUtil.formatString(rs.getString("TipoInversion"), 1, " ");  //33 Tipo Inversion
			
			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimientoDerivados");
			record.setRecord(cad);
			list.add(record);
		}
    	
    	return list;
    }
    
    public List<PortafolioMovimiento> getAllPortafolioMovimientosModEfect(Map<String, Double> mapaPrecios) throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	Connection conn = null;
    	try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "select m.id,m.cvePortafolio, m.status,m.TipoMovimiento,m.TipoValor, m.Emisora,m.Serie,m.FechaOperacion, m.FechaLiquidacion,m.FechaVencimiento,c.cveCovaf, "
    				+ " m.Contraparte,m.Titulos,m.PrecioLimpio,m.PrecioSucio, m.monto,m.MontoSucio, m.Tasa, m.Comision,m.Impuesto, m.idCRIMS, c.numerocontrato "
    				+ " from PortafolioMovimiento m left join PortafolioContrapartes c on m.Contraparte = c.IDCRIMS and m.cvePortafolio = c.cvePortafolio "
    				+ " where m.fechaOperacion=(select fechasistema from PAPParametrosSistema) and m.modulo=1001 and m.subtipo IN ('INOUTFIN','INOUTTESO') and m.TipoMovimiento='FTC' and status != 'CONTRAPARTE' ";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			
			 
			updateTransferPreConData(rs, mapaPrecios);
			
			//actualiza la consulta contemplando los valores de precon
			rs = ps.executeQuery();
			list = getPortafolioMovimientosRecordModEfect(rs, null);
			
			rs.close();
			ps.close();
			
		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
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
    	
    	return list;
    }
    
	
    
    public List<PortafolioMovimiento> getAllPrestamoValores( Date fechaOperacion) throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    	Connection conn = null;
    	try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "select pv.id, pv.clave_portafolio, pv.status, pv.tipo_movimiento, pv.tipo_valor, pv.emisora, pv.serie, pv.fecha_operacion, pv.fecha_liquidacion, " + 
				" pv.fecha_vencimiento, c.cveCovaf, pv.contraparte, pv.titulos, pv.monto_premio, pv.id_crims, pv.comision, pv.impuesto, c.numerocontrato " +
				" from prestamos_valores pv left join PortafolioContrapartes c on pv.contraparte = c.IDCRIMS and pv.clave_portafolio = c.cvePortafolio " +
				" where  pv.fecha_operacion = '" + sdf.format(fechaOperacion) + "' ";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			rs = ps.executeQuery();
			list = getPortafolioMovimientosRecordModPrestamoValores(rs);
			
			rs.close();
			ps.close();
			
		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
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
    	
    	return list;
    }
    
    public List<PortafolioMovimiento> getAllGarantiaPrestamoValores( Date fechaOperacion) throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    	Connection conn = null;
    	try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "select g.id, g.id_crims_prestamo_valores, g.tipo_valor, g.emisora, g.serie, g.titulos, g.contraparte, " +
					" pv.clave_portafolio, pv.fecha_operacion, pv.monto_premio, c.cveCovaf, c.numerocontrato, " +
					" pv.tipo_valor pv_tipo_valor, pv.emisora pv_emisora, pv.serie pv_serie, 'C' tipo_transaccion " +
					" from garantias_prestamo_valores g  " +
					" inner join prestamos_valores pv on g.id_crims_prestamo_valores = pv.id_crims  " +
					" left join PortafolioContrapartes c on pv.contraparte = c.IDCRIMS and pv.clave_portafolio = c.cvePortafolio " +
					" where g.vigente=1 and g.status='CONFIRMADA' and g.fecha_alta between '" + sdf.format(fechaOperacion) + " 00:00:00.000' and '" + sdf.format(fechaOperacion) + " 23:59:59.999' union " +
					" select g.id, g.id_crims_prestamo_valores, g.tipo_valor, g.emisora, g.serie, g.titulos, g.contraparte, " +
					" pv.clave_portafolio, pv.fecha_operacion, pv.monto_premio, c.cveCovaf, c.numerocontrato, " +
					" pv.tipo_valor pv_tipo_valor, pv.emisora pv_emisora, pv.serie pv_serie, 'V' tipo_transaccion " +
					" from garantias_prestamo_valores g  " +
					" inner join prestamos_valores pv on g.id_crims_prestamo_valores = pv.id_crims  " +
					" left join PortafolioContrapartes c on pv.contraparte = c.IDCRIMS and pv.clave_portafolio = c.cvePortafolio " +
					" where g.vigente=0 and g.fecha_baja between '" + sdf.format(fechaOperacion) + " 00:00:00.000' and '" + sdf.format(fechaOperacion) + " 23:59:59.999'";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			rs = ps.executeQuery();
			list = getPortafolioMovimientosRecordModGarantiaPrestamoValores(rs);
			
			rs.close();
			ps.close();
			
		}catch(Exception e){
			LOGGER.info("Error al obtener los registros de portafolio movimientos derivados.");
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
    	
    	return list;
    }
    
    private List<PortafolioMovimiento> getPortafolioMovimientosRecordModEfect(ResultSet rs, String newCvePortafolio) throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	String cad;
    	while(rs.next()){
    		
    		double monto = rs.getDouble("monto");
    		
    		cad = "";
			cad += FormatUtil.formatString("01", 2, " "); //1 Identificador del modulo
			cad += FormatUtil.formatString("SI", 3, " "); //2 Tipo Sociedad
			if (newCvePortafolio != null){
				cad += FormatUtil.formatString(newCvePortafolio, 10, " "); //3 Clave de Pizarra Fondo
			}else{
				cad += FormatUtil.formatString(rs.getString("cvePortafolio"), 10, " "); //3 Clave de Pizarra Fondo
			}
			cad += FormatUtil.formatString(rs.getString("Emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("Serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("TipoValor"), 4, " "); //6 TipoValor
			cad += FormatUtil.formatString("0000", 4, " "); //7 Cupon
			cad += FormatUtil.formatString(null, 15, " "); //8 Isin
			
			if(monto < 0){
				cad += FormatUtil.formatString("C", 1, " "); //9 Tipo Transaccion
			}else{
				cad += FormatUtil.formatString("V", 1, " "); //9 Tipo Transaccion
			}
			
			cad += FormatUtil.formatString("D", 1, " "); //10 Tipo Inversion
			cad += FormatUtil.formatNumber(rs.getLong("IDCrims"), 14, 0); //11 Numero Consecutivo
			cad += FormatUtil.formatNumber(Math.abs(rs.getLong("Titulos")), 15, 0); //12 Cantidad en Titulos
			cad += FormatUtil.formatNumber(Math.abs(monto), 18, 2); //13 Monto Limpio
			cad += FormatUtil.formatNumber(Math.abs(rs.getDouble("montoSucio")), 18, 2); //14 Monto Sucio
			cad += FormatUtil.formatNumber(0d, 16, 2); //15 Intereses
			cad += FormatUtil.formatNumber(rs.getDouble("tasa"), 3, 6); //16 Tasa
			cad += FormatUtil.formatString(null, 1, " "); //17 Tipo Tasa
			cad += FormatUtil.formatString(null, 5, " "); //18 Tasa Referencia
			cad += FormatUtil.formatString(null, 8, " "); //19 Fecha Vencimiento Reporto
			cad += FormatUtil.formatDate(rs.getDate("FechaLiquidacion"), "yyyyMMdd"); //20 Fecha Liquidacion
			cad += FormatUtil.formatNumber(rs.getDouble("Comision"), 6, 2); //21 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("Impuesto"), 5, 2); //22 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("cveCovaf"), 10, " "); //23 Intermediario
			cad += FormatUtil.formatDate("00:00:00", "HH:mm:ss"); //24 Hora
			cad += FormatUtil.formatString(null, 1, " "); //25 Forma Premio
			cad += FormatUtil.formatNumber(0d, 7, 2); //26 Monto Premio
			cad += FormatUtil.formatNumber(0d, 1, 5); //27 Porcentaje Aforo
			cad += FormatUtil.formatString("MX", 3, " "); //28 Pais
			cad += FormatUtil.formatString(rs.getString("numerocontrato"), 12, " "); //29 Numero de Contrato
			
			
			//ZONA DEFAULTEADA
			cad += FormatUtil.formatNumber(0, 5, 0); //30 Volumen Recompra Acciones
			cad += FormatUtil.formatNumber(0, 5, 0); //31 Volumen Suscripcion Acciones
			cad += FormatUtil.formatNumber(102, 4, 0); //32 Compra Mercado Primario
			cad += FormatUtil.formatNumber(103, 4, 0); //33 Medio Concentracion Operacion
			cad += FormatUtil.formatNumber(101, 10, 0); //34 Calificacion de Contraparte
			cad += FormatUtil.formatNumber(25003, 6, 0); //35 Clave Calificadora
			
			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("PortafolioMovimiento");
			record.setRecord(cad);
			list.add(record);
		}
    	
    	return list;
    }
    
    private List<PortafolioMovimiento> getPortafolioMovimientosRecordModPrestamoValores(ResultSet rs) throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	String cad;
    	while(rs.next()){
    		    		
    		cad = "";
			cad += FormatUtil.formatString("01", 2, " "); //1 Identificador del modulo
			cad += FormatUtil.formatString("SI", 3, " "); //2 Tipo Sociedad
			cad += FormatUtil.formatString(rs.getString("clave_portafolio"), 10, " "); //3 Clave de Pizarra Fondo
			cad += FormatUtil.formatString(rs.getString("emisora"), 10, " "); //4 Emisora
			cad += FormatUtil.formatString(rs.getString("serie"), 10, " "); //5 Serie
			cad += FormatUtil.formatString(rs.getString("tipo_valor"), 4, " "); //6 TipoValor
			cad += FormatUtil.formatString("0000", 4, " "); //7 Cupon
			cad += FormatUtil.formatString(null, 15, " "); //8 Isin
			cad += FormatUtil.formatString("V", 1, " "); //9 Tipo Transaccion
			cad += FormatUtil.formatString("T", 1, " "); //10 Tipo Inversion
			cad += FormatUtil.formatNumber(rs.getLong("id_crims"), 14, 0); //11 Numero Consecutivo
			cad += FormatUtil.formatNumber(Math.abs(rs.getLong("titulos")), 15, 0); //12 Cantidad en Titulos
			cad += FormatUtil.formatNumber(0d, 18, 2); //13 Monto Limpio
			cad += FormatUtil.formatNumber(0d, 18, 2); //14 Monto Sucio
			cad += FormatUtil.formatNumber(0d, 16, 2); //15 Intereses
			cad += FormatUtil.formatNumber(0d, 3, 6); //16 Tasa
			cad += FormatUtil.formatString(null, 1, " "); //17 Tipo Tasa
			cad += FormatUtil.formatString(null, 5, " "); //18 Tasa Referencia
			cad += FormatUtil.formatDate(rs.getDate("fecha_vencimiento"), "yyyyMMdd"); //19 Fecha Vencimiento Reporto
			cad += FormatUtil.formatDate(rs.getDate("fecha_liquidacion"), "yyyyMMdd"); //20 Fecha Liquidacion
			cad += FormatUtil.formatNumber(rs.getDouble("comision"), 6, 2); //21 Comision
			cad += FormatUtil.formatNumber(rs.getDouble("impuesto"), 5, 2); //22 Impuesto Comision
			cad += FormatUtil.formatString(rs.getString("cveCovaf"), 10, " "); //23 Intermediario
			cad += FormatUtil.formatDate("00:00:00", "HH:mm:ss"); //24 Hora
			cad += FormatUtil.formatString("F", 1, " "); //25 Forma Premio
			cad += FormatUtil.formatNumber(rs.getDouble("monto_premio"), 7, 2); //26 Monto Premio
			cad += FormatUtil.formatNumber(0d, 1, 5); //27 Porcentaje Aforo
			cad += FormatUtil.formatString("MX", 3, " "); //28 Pais
			cad += FormatUtil.formatString(rs.getString("numerocontrato"), 12, " "); //29 Numero de Contrato
			cad += FormatUtil.formatString("N", 3, " ");//30 Clasificacion Instrumento
			
			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("prestamos_valores");
			record.setRecord(cad);
			list.add(record);
		}
    	
    	return list;
    }
    
    private List<PortafolioMovimiento> getPortafolioMovimientosRecordModGarantiaPrestamoValores(ResultSet rs) throws Exception{
    	List<PortafolioMovimiento> list = new ArrayList<PortafolioMovimiento>();
    	String cad;
    	while(rs.next()){
    		    		
    		cad = "";
			cad += FormatUtil.formatString("02", 2, " "); //1 Identificador del modulo
			cad += FormatUtil.formatString("SI", 3, " "); //2 Tipo Sociedad
			cad += FormatUtil.formatString(rs.getString("clave_portafolio"), 10, " "); //3 Clave de Pizarra Fondo
			cad += FormatUtil.formatDate(rs.getDate("fecha_operacion"), "yyyyMMdd"); //4 Fecha de inicio de la operacion que recibe garantias
			cad += FormatUtil.formatNumber(rs.getLong("id_crims_prestamo_valores"), 14, 0);//5 Número consecutivo original de la operación que recibe garantias (a)
			cad += FormatUtil.formatString(rs.getString("emisora"), 10, " "); //6 Emisora
			cad += FormatUtil.formatString(rs.getString("serie"), 10, " "); //7 Serie
			cad += FormatUtil.formatString(rs.getString("tipo_valor"), 4, " "); //8 TipoValor
			cad += FormatUtil.formatString(rs.getString("tipo_transaccion"), 3, " "); //9 Tipo Transaccion
			cad += FormatUtil.formatNumber(rs.getLong("titulos"), 15, 2); //10 Cantidad en Titulos
			cad += FormatUtil.formatNumber(rs.getDouble("monto_premio"), 18, 2); //11 Monto Premio
			cad += FormatUtil.formatString(rs.getString("cveCovaf"), 10, " "); //12 Intermediario
			cad += FormatUtil.formatNumber(1, 1, 0);//13 Negociabilidad
			cad += FormatUtil.formatNumber(0, 1, 5); //14 Porcentaje de Aforo
			cad += FormatUtil.formatString(rs.getString("pv_tipo_valor"), 4, " "); //15 TipoValor
			cad += FormatUtil.formatString(rs.getString("pv_emisora"), 10, " "); //16 Emisora
			cad += FormatUtil.formatString(rs.getString("pv_serie"), 10, " "); //17 Serie
			cad += FormatUtil.formatString(null, 10, " ");//18 Consecutivo (solo aplica a derivados)
			cad += FormatUtil.formatString(null, 1, " "); //19 Tipo de Posicion
			cad += FormatUtil.formatString("T", 1, " "); //20 Tipo Inversion
			
			PortafolioMovimiento record = new PortafolioMovimiento();
			record.setId(rs.getLong("id"));
			record.setTable("garantias_prestamo_valores");
			record.setRecord(cad);
			list.add(record);
		}
    	
    	return list;
    }
    
    private void updateTransferPreConData(ResultSet rs, Map<String, Double> mapaPrecios) throws Exception {
		
        DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
        Connection conn = null;
        
        try{
        	
        	conn = ds.getConnection();
        	
        	String sqlcount = "select count(*) c from PortafolioMovimiento where status = 'LIQUIDADA' and fechaOperacion=(select fechasistema from PAPParametrosSistema) and modulo=1001 and subtipo is not null and TipoMovimiento='FTC' ";
        	PreparedStatement psCount = conn.prepareStatement(sqlcount);
			ResultSet rsCount = psCount.executeQuery();
			rsCount.next();
			int count = rsCount.getInt("c");
			
			if(count>0){
				
		        
		        while(rs.next()){
		        	
		        	String portafolio = rs.getString("cvePortafolio");
		        	double monto = rs.getDouble("monto");
		        	
		        	
		        	double precon =0;
		        	if (mapaPrecios.get(portafolio) == null || mapaPrecios.get(portafolio)==0 ) {
		        		precon =1;
		        	}else {
		        		precon = mapaPrecios.get(portafolio);
		        	}
		        	long titulos = new Long(Math.abs(Math.round( monto / precon )));
		        	
		        	LOGGER.info("portafolio:" + portafolio + "PRECON : " + precon + " ,TITULOS: "+ titulos + " ,monto:"+ monto +" portafolioMovimientos.id: " + rs.getLong("id") +  " monto de archivo precon: "+  mapaPrecios.get(portafolio)+ " ;");
		        	
			        String sql = "update PortafolioMovimiento set preciolimpio=?, preciosucio=?, titulos=? where id = ? ";
			        LOGGER.info("actualziacion  portafolioMovimiento por precon: (" + precon + ","+ precon+ ","+ titulos + ","+ rs.getLong("id")+") -->>" + sql.toString());
			        PreparedStatement ps = conn.prepareStatement(sql);
			    	ps.setDouble(1, precon);
			    	ps.setDouble(2, precon);
			    	ps.setLong(3, titulos);
			    	ps.setLong(4, rs.getLong("id"));
					ps.execute();
					ps.close();
		        }
			}
        	
        }catch(Exception e){
			LOGGER.info("Error al procesar precon.");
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
        
	}
    
}
