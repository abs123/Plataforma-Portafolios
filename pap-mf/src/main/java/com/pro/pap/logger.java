package com.pro.pap;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class logger {

	private final static Logger LOGGER = LoggerFactory.getLogger(logger.class);

	public static void log(Connection conn, String tipoEvento, String descEvento, String usuario, String nivel){
		try{
			Date date = new Date();
			PreparedStatement ps = conn.prepareStatement("insert into log(tipoEvento,descEvento,usuario,nivel,fecha) values (?,?,?,?,?)");
			ps.setString(1, tipoEvento);
			ps.setString(2, descEvento);
			ps.setString(3, usuario);
			ps.setString(4, nivel);
			ps.setTimestamp(5, new java.sql.Timestamp(date.getTime()));
			ps.execute();
		}catch(Exception e){
			LOGGER.error("", e);
		}
		
	}

	public static String getUser (Connection conn, int id){
		try{
			PreparedStatement ps = conn.prepareStatement("select username from securityuser where id = ?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()){
				return rs.getString("username");
			}
			rs.close();
			ps.close();
		}catch (Exception e){
			LOGGER.error("", e);
		}
		return "";
	}

	public static String getRole (Connection conn, int id){
		try{
			PreparedStatement ps = conn.prepareStatement("select Nombre from securityrole where id = ?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()){
				return rs.getString("Nombre");
			}
			rs.close();
			ps.close();
		}catch (Exception e){
			LOGGER.error("", e);
		}
		return "";
	}
	
	public static String getFunc (Connection conn, int id){
		try{
			PreparedStatement ps = conn.prepareStatement("select Nombre from securityrole where id = ?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()){
				return rs.getString("Nombre");
			}
			rs.close();
			ps.close();
		}catch (Exception e){
			LOGGER.error("", e);
		}
		return "";
	}

	public static String getPage (Connection conn, int id){
		try{
			PreparedStatement ps = conn.prepareStatement("select Nombre from securitypermission where id = ?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()){
				return rs.getString("Nombre");
			}
			rs.close();
			ps.close();
		}catch (Exception e){
			LOGGER.error("", e);
		}
		return "";
	}
	
	public static String getPort (Connection conn, int id){
		try{
			PreparedStatement ps = conn.prepareStatement("select cvePortafolio from portafolio where id = ?");
			ps.setInt(1, id);
			ResultSet rs = ps.executeQuery();
			if (rs.next()){
				return rs.getString("cveportafolio");
			}
			rs.close();
			ps.close();
		}catch (Exception e){
			LOGGER.error("", e);
		}
		return "";
	}
	
	
}
