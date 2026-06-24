package com.pro.pap.mercados.service.impl;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.base.service.BitacoraActividadService;
import com.pro.base.utils.StrSQLQuery;
import com.pro.pap.mercados.service.CalendarService;
import com.pro.pap.mercados.service.util.SpringContextUtil;
import com.pro.pap.mercados.vo.Inhabil;

@Service
public class CalendarServiceImpl implements CalendarService{

	private final static Logger LOGGER = LoggerFactory.getLogger(CalendarServiceImpl.class);
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;
	
	public List<Inhabil> getAllDiasInhabilesEntreSemana() throws Exception{
		List<Inhabil> list = new ArrayList<Inhabil>();
		Connection conn = null;
		try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "select fecha, descripcion from CatalogoDiasInhabiles where DATEPART(dw,fecha) not in (1,7)";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()){
				Inhabil inhabil = new Inhabil();
				inhabil.setFecha(rs.getDate("fecha"));
				inhabil.setDescripcion(rs.getString("descripcion"));
				list.add(inhabil);
			}
		
			rs.close();
			ps.close();
			
			
		}catch(Exception e){
			LOGGER.info("Error al obtener las las fechas inhabiles.");
			throw e;
		}finally{
			if(conn != null){
				try{
					conn.close();
				}catch (SQLException e){
					LOGGER.error("", e);
				}
			}
		}
		//if(!list.isEmpty()) //TODO: EIBISA - Implementa Bitacora de actividades 
		// bitacoraActividadesService.insertaBitacoraActividadDespues(12, "CatalogoDiasInhabiles", StrSQLQuery.QUERY_CALENDAR_SQL_A);
			
		return list;
	}

	
	public List<Inhabil> getDiasInhabiles(Date fecha) throws Exception{
		List<Inhabil> list = new ArrayList<Inhabil>();
		Connection conn = null;
		try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
            
    		String sql = "select fecha, descripcion from CatalogoDiasInhabiles where DATEPART(dw,fecha) not in (1,7) AND YEAR(fecha) = YEAR(?) ORDER BY fecha ASC ";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ps.setDate(1, new java.sql.Date(fecha.getTime()));
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()){
				Inhabil inhabil = new Inhabil();
				inhabil.setFecha(rs.getDate("fecha"));
				inhabil.setDescripcion(rs.getString("descripcion"));
				list.add(inhabil);
			}
		
			rs.close();
			ps.close();
		 	
			
		}catch(Exception e){
			LOGGER.info("Error al obtener las las fechas inhabiles.");
			throw e;
		}finally{
			if(conn != null){
				try{
					conn.close();
				}catch (SQLException e){
					LOGGER.error("", e);
				}
			}
		}
	//	if(!list.isEmpty())//TODO: EIBISA - Implementa Bitacora de actividades 
		//  bitacoraActividadesService.insertaBitacoraActividadDespues(12, "CatalogoDiasInhabiles", StrSQLQuery.QUERY_CALENDAR_SQL_B);
		
		return list;
	}


	@Override
	public boolean isInhabil(Date fecha) throws Exception{
		Connection conn = null;
		boolean inhabil = false;
		try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
            
    		String sql = "select fecha, descripcion from CatalogoDiasInhabiles where DATEPART(dw,fecha) not in (1,7) AND YEAR(fecha) = YEAR(?) AND fecha = ? ";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ps.setDate(1, new java.sql.Date(fecha.getTime()));
			ps.setDate(2, new java.sql.Date(fecha.getTime()));
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()){
				inhabil = true;
			}
			
			rs.close();
			ps.close();
			//TODO: EIBISA - Implementa Bitacora de actividades 
		//	bitacoraActividadesService.insertaBitacoraActividadDespues(12, "CatalogoDiasInhabiles", sql);
		}catch(Exception e){
			LOGGER.info("Error al obtener las las fechas inhabiles.");
			throw e;
		}finally{
			if(conn != null){
				try{
					conn.close();
				}catch (SQLException e){
					LOGGER.error("", e);
				}
			}
		}
			
		return inhabil;
	}

	@Override
	public boolean isHabil(Date fecha){
		Connection conn = null;
		boolean habil = true;
		try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
            
    		String sql = "select fecha, descripcion from CatalogoDiasInhabiles where fecha = ? ";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ps.setDate(1, new java.sql.Date(fecha.getTime()));
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()){
				habil = false;
			}
			
			rs.close();
			ps.close();
			//TODO: EIBISA - Implementa Bitacora de actividades 
			//bitacoraActividadesService.insertaBitacoraActividadDespues(12, "CatalogoDiasInhabiles", sql);
			
		}catch(Exception e){
			LOGGER.info("Error al obtener las las fechas inhabiles.");
		}finally{
			if(conn != null){
				try{
					conn.close();
				}catch (SQLException e){
					LOGGER.error("", e);
				}
			}
		}
		
		return habil;
	}
	
	public String getAllDiasInhabilesEntreSemanaAsJson() throws Exception{
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(getAllDiasInhabilesEntreSemana());
	}
	
	public String getAllDiasJson(Date fecha) throws Exception{
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(getDiasInhabiles(fecha));
	}
	
	public boolean deleteDiaInhabil(Inhabil inhabil) throws Exception{
		LOGGER.info("diaEliminar:" + inhabil.getFecha() );
		Connection conn = null;
		try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    		String sql = "delete from CatalogoDiasInhabiles where fecha='"+ sdf.format(inhabil.getFecha()) +"'";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ps.execute();
			ps.close();
			//TODO: EIBISA - Implementa Bitacora de actividades 
			//bitacoraActividadesService.insertaBitacoraActividadDespues(9, "CatalogoDiasInhabiles", sql);
		}catch(Exception e){
			LOGGER.info("Error al actualizar el dia inhabil (borrar).");
			throw e;
		}finally{
			if(conn != null){
				try{
					conn.close();
				}catch (SQLException e){
					LOGGER.error("", e);
				}
			}
		}
		
		return true;
	}
	
	public boolean insertDiaInhabil(Inhabil inhabil) throws Exception{
		
		Connection conn = null;
		try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
//    		String sql = "insert into CatalogoDiasInhabiles(id, fecha, codigocalendario, pais, descripcion) values( (select max(id) from CatalogoDiasInhabiles)+1, '"+ sdf.format(inhabil.getFecha()) + "','MX','Mexico','" + inhabil.getDescripcion() + "')";
            String sql = "insert into CatalogoDiasInhabiles(fecha, codigocalendario, pais, descripcion) values('"+ sdf.format(inhabil.getFecha()) + "','MX','Mexico','" + inhabil.getDescripcion() + "')";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ps.execute();
			ps.close();
			
			//TODO: EIBISA - Implementa Bitacora de actividades 
			bitacoraActividadesService.insertaBitacoraActividadDespues(10, "CatalogoDiasInhabiles", sql);
		}catch(Exception e){
			LOGGER.info("Error al actualizar el dia inhabil (insertar).");
			throw e;
		}finally{
			if(conn != null){
				try{
					conn.close();
				}catch (SQLException e){
					LOGGER.error("", e);
				}
			}
		}
		
		return true;
	}
	
	public List<Inhabil> getAllDiasInhabilesEntreSemanaEntreFechas(Date fechaMenor, Date fechaMayor ) throws Exception{
		List<Inhabil> list = new ArrayList<Inhabil>();
		Connection conn = null;
		try{
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String f1 =  sdf.format(fechaMenor);
			String f2 =  sdf.format(fechaMayor);
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
    		String sql = "select fecha, descripcion from CatalogoDiasInhabiles where DATEPART(dw,fecha) not in (1,7) and fecha between '" + f1 + "' and '" + f2 + "'";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();
			
			while(rs.next()){
				Inhabil inhabil = new Inhabil();
				inhabil.setFecha(rs.getDate("fecha"));
				inhabil.setDescripcion(rs.getString("descripcion"));
				list.add(inhabil);
			}
			
			rs.close();
			ps.close();
			//TODO: EIBISA - Implementa Bitacora de actividades 
			//bitacoraActividadesService.insertaBitacoraActividadDespues(12, "CatalogoDiasInhabiles", sql);
		}catch(Exception e){
			LOGGER.info("Error al obtener las las fechas inhabiles.");
			throw e;
		}finally{
			if(conn != null){
				try{
					conn.close();
				}catch (SQLException e){
					LOGGER.error("", e);
				}
			}
		}
		
		return list;
	}

	@Override
	public Date getFechaHabilAnterior(Date fecha){
		Connection conn = null;
		try{

			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			String sql = "select top 1 fecha from fechas where fecha < '" + sdf.format(fecha) + "' and fecha not in (select fecha from catalogodiasInhabiles)  and not datepart(dw,fecha) in (1,7) order by fecha desc ";
			PreparedStatement ps = conn.prepareStatement(sql);
			ResultSet rs = ps.executeQuery();

			while(rs.next()){
				fecha = rs.getDate("fecha");
			}
			//TODO: EIBISA - Implementa Bitacora de actividades 
			bitacoraActividadesService.insertaBitacoraActividadDespues(12, "fechas", sql);
		}catch(Exception e){
			LOGGER.info("Error al obtener fecha habil anterior");
			e.printStackTrace();
		}finally{
			if(conn != null){
				try{
					conn.close();
				}catch (SQLException e){
					LOGGER.error("", e);
				}
			}
		}
		return fecha;
	}
	
	
	public void eliminarDiaInhabil(String diaInhabil) throws Exception{
		LOGGER.info("diaEliminar:" + diaInhabil );
		Connection conn = null;
		try{
    		
            DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
            conn = ds.getConnection();
    		
            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    		String sql = "delete from CatalogoDiasInhabiles where fecha='"+ diaInhabil +"'";
    		
    		PreparedStatement ps = conn.prepareStatement(sql);
			ps.execute();
			ps.close();
			//TODO: EIBISA - Implementa Bitacora de actividades 
			//bitacoraActividadesService.insertaBitacoraActividadDespues(9, "CatalogoDiasInhabiles", sql);
		}catch(Exception e){
			LOGGER.info("Error al eliminar el dia inhabil");
			throw e;
		}finally{
			if(conn != null){
				try{
					conn.close();
				}catch (SQLException e){
					LOGGER.error("", e);
				}
			}
		}
		
		
	}
	
	
	
	
	
}
