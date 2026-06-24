package pro.pt.log;

import java.math.BigDecimal;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import javax.naming.InitialContext;
import javax.naming.NamingException;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import com.pro.pap.mercados.service.util.SpringContextUtil;

import pro.sap.model.TipoAgrupacionesConta;

public class InsertaError {
	
	private final static Logger LOGGER = LoggerFactory.getLogger(InsertaError.class);
	
public static void InsertarError(String carta, Exception e, Connection conn){
	
	Calendar fecha = new GregorianCalendar();
	int anio = fecha.get(Calendar.YEAR);
	int mes = fecha.get(Calendar.MONTH);
	int dia = fecha.get(Calendar.DAY_OF_MONTH);
		
	String insert = "INSERT INTO ErroresWS(Cadena, Mensaje, FechaRegistro) VALUES ('" + carta +"', '"+ e.getMessage() + "', '" + anio + "-" + (mes+1) + "-" + dia +"');";
	Statement psInsert;
	try {
		psInsert = conn.createStatement();
		psInsert.executeUpdate(insert);
		psInsert.close();
	} catch (SQLException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}
		
}

public static void InsertarExito(String carta, String cor, Connection conn){
	
	Calendar fecha = new GregorianCalendar();
	int anio = fecha.get(Calendar.YEAR);
	int mes = fecha.get(Calendar.MONTH);
	int dia = fecha.get(Calendar.DAY_OF_MONTH);
	
	String insert = "INSERT INTO ErroresWS(Cadena, Mensaje, FechaRegistro) VALUES ('" + carta +"', '"+ cor + "', '" + anio + "-" + (mes+1) + "-" + dia +"');";
	Statement psInsert;
	try {
		psInsert = conn.createStatement();
		psInsert.executeUpdate(insert);
		psInsert.close();
	} catch (SQLException e1) {
		// TODO Auto-generated catch block
		e1.printStackTrace();
	}
}

public static void TruncateTableSumaAgrupaciones() throws SQLException{
	Connection conn=null;
	
	//conexion
    
	try {
		DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
		conn = ds.getConnection();
		
		String truncate = "truncate table SumaAgrupaciones;"; 
		
		Statement psTruncate;
		try {
			psTruncate = conn.createStatement();
			psTruncate.executeUpdate(truncate);
			psTruncate.close();
		} catch (SQLException e1) {
			e1.printStackTrace();
		}
		
	} catch (Exception e) {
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
}

	public static void InsertTabTempAgrupacionesF(BigDecimal cargo,
			int registroCargo, BigDecimal abono, int registroAbono, 
			int totalRegistroCargo, int totalRegistroAbono, BigDecimal saldo, 
			BigDecimal sumaTotalCargo, BigDecimal sumaTotalAbono, 
			int registroTotalAbono, int registroTotalCargo) throws SQLException {

		Connection conn = null;

		try {
			// conexion
			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String insert = "INSERT INTO SumaAgrupaciones(Cargo,RegistroCargo,Abono,RegistroAbono,TotalRegistrosCargo,TotalRegistrosAbono,Saldo,SumaTotalCargo,SumaTotalAbono,RegistroTotalAbono,RegistroTotalCargo) "
					+ "VALUES (" + cargo + ", " + registroCargo + ", " + abono + ", " + registroAbono + ", " + totalRegistroCargo + ", " + totalRegistroAbono + ", " + saldo + ", " + sumaTotalCargo + ", " + sumaTotalAbono + ", " 
					+ registroTotalAbono + ", " + registroTotalCargo + ");";
			Statement psInsert;
			try {
				psInsert = conn.createStatement();
				// psInsert.executeUpdate(create);
				psInsert.executeUpdate(insert);
				psInsert.close();
			} catch (SQLException e1) {
				e1.printStackTrace();
			}

		} catch (Exception e) {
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
	}
	
	public static boolean insertRegistroContabilidadWs2(Date fechaSeleccionada ) throws SQLException {
		LOGGER.info("FechaSeleccionada: " + fechaSeleccionada.toString());
		
		Connection conn=null;
		try {
			//conexion
	        
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();
			
			String insert = "insert into RegistroContabilidadWs(FechaProceso, Usuario) VALUES (?,?);";
			PreparedStatement ps = conn.prepareStatement(insert);
			try {
				
				ps.setDate(1, utilToSql(fechaSeleccionada));
				ps.setString(2, "PAP");
				 
				ps.executeUpdate();
				ps.close();
				return true;
			} catch (SQLException e1) {
				e1.printStackTrace();
				return false;
			}
			
		} catch (Exception e) {
			LOGGER.error("", e);
			return false;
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
	
	
	public List<TipoAgrupacionesConta> obtenerAgrupacionesF() {

		Connection conn = null;

		List<TipoAgrupacionesConta> tipoAgrupacionesConta = new ArrayList<TipoAgrupacionesConta>();

		try {
			
			DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
			conn = ds.getConnection();

			String sql = "SELECT * FROM TipoAgrupacionesConta;";
			PreparedStatement st = conn.prepareStatement(sql);
			ResultSet rs = st.executeQuery();

			TipoAgrupacionesConta tipAgrupConta = null;
			while (rs.next()) {
				
				tipAgrupConta = new TipoAgrupacionesConta();
				tipAgrupConta.setNombreClasificacion(rs.getString("NombreClasificacion"));
				tipAgrupConta.setTipoClasificacion(rs.getString("TipoClasificacion"));

				tipoAgrupacionesConta.add(tipAgrupConta);
			}
			conn.close();
		} catch (Exception e) {
			LOGGER.error("", e);
		} finally {
			try {
				if (conn != null) {
					conn.close();
				}
			} catch (Exception e) {
				LOGGER.error("", e);
			}

		}

		return (tipoAgrupacionesConta);
	}
	
	public static java.sql.Date utilToSql(Date fecha){
		java.util.Date fechaActual =fecha;
		java.sql.Date fechaActualSql = new java.sql.Date(fechaActual.getTime());
		return fechaActualSql;
	}
}
