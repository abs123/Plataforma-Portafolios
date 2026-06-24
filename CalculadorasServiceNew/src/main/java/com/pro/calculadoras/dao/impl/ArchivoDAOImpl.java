package com.pro.calculadoras.dao.impl;

import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.web.multipart.MultipartFile;

import com.pro.base.vo.ArchivoVO;
import com.pro.calculadoras.dao.ArchivoDAO;
import com.pro.calculadoras.dao.ArchivoJPA;
import com.pro.calculadoras.model.Archivo;
import com.pro.calculadoras.model.BaseDeDatos;
import com.pro.calculadoras.utils.Constantes;


@Repository
public class ArchivoDAOImpl implements ArchivoDAO {

	private final static Logger LOGGER = LoggerFactory.getLogger(ArchivoDAOImpl.class);

	@PersistenceContext(unitName="calc")
	private EntityManager entityManager;


	SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", new Locale("es", "MX"));

	@Autowired
	private ArchivoJPA archivoJPA;


	@Override
	public ArchivoVO obtenerArchivoVO(Integer claveArchivo) {
		ArchivoVO achivoVO = null; 
		try{	
			Archivo archivo = archivoJPA.findByClaveArchivo(claveArchivo);

			achivoVO = new ArchivoVO();
			BeanUtils.copyProperties(archivo, achivoVO);
			achivoVO.setActivo(archivo != null && archivo.getActivo()>0? true: false);

		}catch(Exception e){
			LOGGER.error("",e);
		}
		return achivoVO;
	}



	@Override
	public List<ArchivoVO> obteneHijosArchivoVO(Integer cveArchPadre) {
		StringBuilder sb = new StringBuilder();
		List<ArchivoVO> listaArchivoVO = null;
		BaseDeDatos baseDatos = new BaseDeDatos();
		Statement msj = null;
		ResultSet res;

		try {
			msj = baseDatos.getStatement();
			sb.append(" select a.ct_arch_cve, a.nombrearchivo, a.nombrettabla, a.numerofilas, a.extension, a.diasdiferencia, a.activoWar,a.sftp_proveedor, ");
			sb.append("	 a.hora_inicio, a.hora_fin, a.fondo, a.activo_def, a.archivopadre, a.clase_activo,a.ftp_origen, a.ruta_descarga, ");
			sb.append("	 (select count(*) from ct_archivos ct where ct.activo_def =  1 and ct.cve_padre != ct.ct_arch_cve and ct.cve_padre = a.ct_arch_cve) numero_hijos  ");
			sb.append("	 , coalesce(a.activo,0) activo ,a.columnasnum,a.historico, a.indicador, a.columnastabla, a.cve_padre from ct_archivos a  ");
			
			sb.append("  where a.activo_def =1");
			sb.append("	 AND cve_padre = ").append(cveArchPadre);
			sb.append("	 AND cve_padre != ct_arch_cve");

			LOGGER.debug(sb.toString());

			res = msj.executeQuery(sb.toString());

			if(res != null){
				listaArchivoVO = new ArrayList<ArchivoVO>();

				while (res.next()) {
					ArchivoVO archivoVO = new ArchivoVO();
					archivoVO.setClaveArchivo(res.getInt(1));
					archivoVO.setNombreArchivo(res.getString(2));
					archivoVO.setNombreTabla(res.getString(3));
					archivoVO.setNumeroFilas(res.getFloat(4));
					archivoVO.setExtension(res.getString(5));				
					archivoVO.setDiferenciaDias(res.getInt(6));
					archivoVO.setActivoWar(res.getBoolean(7));
					archivoVO.setFtpNombre(res.getString(8));
					archivoVO.setHoraInicio(res.getTime(9));
					archivoVO.setHoraFin(res.getTime(10));
					archivoVO.setFondo(res.getString(11));
					archivoVO.setActivoDef(res.getBoolean(12));
					archivoVO.setArchivoPadre(res.getString(13));
					archivoVO.setClaseActivo(res.getString(14));
					archivoVO.setFtpOrigen(res.getInt(15));
					archivoVO.setRutaDescarga(res.getString(16));
					archivoVO.setExisteOrigen(0);
					archivoVO.setEstatusCarga(0);
					archivoVO.setTieneHijos(res.getInt(17)>0?true:false);
					archivoVO.setActivo(res.getInt(18)>0?true:false);
					archivoVO.setColumnasNum(res.getInt(19));
					archivoVO.setHistorico(res.getString(20));
					archivoVO.setIndicador(res.getString(21));
					archivoVO.setColumnasTabla(res.getString(22));
					archivoVO.setCvePadre(res.getInt(23));

					listaArchivoVO.add(archivoVO);
				}
			}
		} catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla ct_archivos", ex);
		}finally{
			baseDatos.cerrarConexion();
			baseDatos = null;
		}
		return listaArchivoVO;		
	}

	public List<ArchivoVO> obteneHijosArchivoVOGmail(Integer cveArchPadre) {
		StringBuilder sb = new StringBuilder();
		List<ArchivoVO> listaArchivoVO = null;
		BaseDeDatos baseDatos = new BaseDeDatos();

		Statement msj = null;
		ResultSet res;

		try {
			msj = baseDatos.getStatement();
			sb.append(" select a.ct_arch_cve, a.nombrearchivo, a.nombrettabla, a.numerofilas, a.extension, a.diasdiferencia, a.activoWar,a.sftp_proveedor, ");
			sb.append("	 a.hora_inicio, a.hora_fin, a.fondo, a.activo_def, a.archivopadre, a.clase_activo,a.ftp_origen, a.ruta_descarga, ");
			sb.append("	 (select count(*) from ct_archivos ct where ct.activo_def =  0 and  ct.activo =  1 and ct.cve_padre != ct.ct_arch_cve and ct.cve_padre = a.ct_arch_cve) numero_hijos  ");
			sb.append("	 , coalesce(a.activo,0) ,a.columnasnum,a.historico, a.comentario from ct_archivos a  ");
			
			sb.append("  where a.activo_def =0 and a.activo  = 1 ");
			sb.append("	 AND cve_padre = ").append(cveArchPadre);
			sb.append("	 AND cve_padre != ct_arch_cve");

			res = msj.executeQuery(sb.toString());

			if(res != null){
				listaArchivoVO = new ArrayList<ArchivoVO>();

				while (res.next()) {
					ArchivoVO archivoVO = new ArchivoVO();
					archivoVO.setClaveArchivo(res.getInt(1));
					archivoVO.setNombreArchivo(res.getString(2));
					archivoVO.setNombreTabla(res.getString(3));
					archivoVO.setNumeroFilas(res.getFloat(4));
					archivoVO.setExtension(res.getString(5));				
					archivoVO.setDiferenciaDias(res.getInt(6));
					archivoVO.setActivoWar(res.getBoolean(7));
					archivoVO.setFtpNombre(res.getString(8));
					archivoVO.setHoraInicio(res.getTime(9));
					archivoVO.setHoraFin(res.getTime(10));
					archivoVO.setFondo(res.getString(11));
					archivoVO.setActivoDef(res.getBoolean(12));
					archivoVO.setArchivoPadre(res.getString(13));
					archivoVO.setClaseActivo(res.getString(14));
					archivoVO.setFtpOrigen(res.getInt(15));
					archivoVO.setRutaDescarga(res.getString(16));
					archivoVO.setExisteOrigen(0);
					archivoVO.setEstatusCarga(0);
					archivoVO.setTieneHijos(res.getInt(17)>0?true:false);
					archivoVO.setActivo(res.getInt(18)>0?true:false);
					archivoVO.setColumnasNum(res.getInt(19));
					archivoVO.setHistorico(res.getString(20));
					archivoVO.setComentario(res.getString(21));

					listaArchivoVO.add(archivoVO);
				}
			}
		} catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla ct_archivos", ex);
		}finally{
			baseDatos.cerrarConexion();
			baseDatos = null;
		}
		return listaArchivoVO;		
	}


	@Override
	public List<ArchivoVO> obteneHijosArchivoVOCurvas(Integer cveArchPadre, String claveArchivos, Date fechaEjecucion) {
		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		ArchivoVO archivoVO = null;
		List<ArchivoVO> procesosCurvas = null;

		Statement msjs = null;
		ResultSet result;
		SimpleDateFormat formatSql = new SimpleDateFormat("yyyy-MM-dd");

		try {
			msjs = dataBase.getStatement();
			sb.append("select a.ct_arch_cve, a.nombrearchivo, a.nombrettabla, a.numerofilas, a.extension, a.diasdiferencia, a.activoWar, a.ftp_origen");
			sb.append(" from ct_archivos a  ");
			sb.append(" where a.activo_def = 1 and a.cve_padre = 1 AND a.ct_arch_cve <> 1 and a.ct_arch_cve not in ");
			sb.append("(select ct_arch_cve from ct_estado_transfer where ct_arch_fecha = '").append(formatSql.format(fechaEjecucion) + "'");
			sb.append(" and ct_arch_cve > 1 and ct_arch_cve <= 999 and (ct_catedo_cve = 1 or ct_catedo_cve = 16) group by ct_arch_cve )");

			result = msjs.executeQuery(sb.toString());

			if(result != null){
				procesosCurvas = new ArrayList<ArchivoVO>();

				while (result.next()) {
					archivoVO = new ArchivoVO();
					archivoVO.setClaveArchivo(result.getInt(1));
					archivoVO.setNombreArchivo(result.getString(2));
					archivoVO.setNombreTabla(result.getString(3));
					archivoVO.setNumeroFilas(result.getFloat(4));
					archivoVO.setExtension(result.getString(5));				
					archivoVO.setDiferenciaDias(result.getInt(6));
					archivoVO.setActivoWar(result.getBoolean(7));
					archivoVO.setFtpOrigen(result.getInt(8));

					procesosCurvas.add(archivoVO);
				}
			}

		} catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla ct_archivos", ex);
		}finally{
			dataBase.cerrarConexion();
			dataBase = null;
		}
		return procesosCurvas;		
	}

	/**
	 * TODO IEMARB01
	 */
	@Override
	public Integer  obtenerEstatusCargaArchivoVO(ArchivoVO archivoVO) {
		LOGGER.info("CveArchivo:" + archivoVO.getClaveArchivo() +  " StrFechaArchivo: "+ archivoVO.getStrFechaArchivo() + " ActivoDef: " + archivoVO.getActivoDef());
		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		Statement msjs = null;
		ResultSet result;
		Integer resultado =  0;

		try {
			msjs = dataBase.getStatement();
			sb.append("	select top 1  coalesce(ct_catedo_cve,0) ct_catedo_cve from ct_estado_transfer estado , ct_archivos archivo  ");
			sb.append("	where archivo.ct_arch_cve = estado.ct_arch_cve and archivo.activo_def ="+ (archivoVO.getActivoDef()!= null && archivoVO.getActivoDef()?1:0) );
			sb.append(" and estado.ct_arch_cve = "+ archivoVO.getClaveArchivo() +" and estado.ct_arch_fecha = '"+ archivoVO.getStrFechaArchivo() +"' ");
			sb.append("	order by estado.ct_edotran_fecha desc;  ");

			result = msjs.executeQuery(sb.toString());

			if(result != null){

				while (result.next()) {
					resultado  =  result.getInt(1);
					LOGGER.info("idArchivo: " +archivoVO.getClaveArchivo()+ " termina con resulatdo query:" + resultado );
				}
			}

		} catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla ct_archivos", ex);
		}finally{
			dataBase.cerrarConexion();
			dataBase = null;
		}
		return resultado;
	}


	//TODO IETORK01 IETAEC01
	@Override
	public List<ArchivoVO> obtenerTodosArchivoVO(String fecha) {
		LOGGER.info("fecha de consulta" + fecha);
		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		ArchivoVO archivoVO = null;
		List<ArchivoVO> allCurvas = null;
		Statement msjs = null;
		ResultSet result;
		
		try {

			msjs = dataBase.getStatement();

			sb.append(" select a.ct_arch_cve, a.nombrearchivo, a.nombrettabla, a.numerofilas, a.extension, a.diasdiferencia, a.activoWar,a.sftp_proveedor, ");
			sb.append(" a.hora_inicio, a.hora_fin, a.fondo, a.activo_def, a.archivopadre, a.clase_activo,a.ftp_origen, a.ruta_descarga, ");
			sb.append(" (select count(*) from ct_archivos ct ");
			sb.append(" where ct.activo_def =  1 ");
			sb.append(" and ct.cve_padre != ct.ct_arch_cve ");
			sb.append(" and ct.cve_padre = a.ct_arch_cve) numero_hijos ,a.columnasnum,a.historico, coalesce(a.activo,0) activo, ");
			sb.append(" coalesce ((select  max (ct_catedo_cve)  from ct_estado_transfer estado where estado.ct_arch_fecha = '"+fecha+"' "); 
			sb.append(" and estado.ct_arch_cve = a.ct_arch_cve), 25)  , ");
			sb.append(" a.cve_padre from ct_archivos a  ");
			
			sb.append(" where a.activo_def =1 and a.cve_padre = a.ct_arch_cve ; ");
			
			result = msjs.executeQuery(sb.toString());

			if(result != null){
				allCurvas = new ArrayList<ArchivoVO>();

				while (result.next()) {
					archivoVO = new ArchivoVO();
					archivoVO.setClaveArchivo(result.getInt(1));
					archivoVO.setNombreArchivo(result.getString(2));
					archivoVO.setNombreTabla(result.getString(3));
					archivoVO.setNumeroFilas(result.getFloat(4));
					archivoVO.setExtension(result.getString(5));				
					archivoVO.setDiferenciaDias(result.getInt(6));
					archivoVO.setActivoWar(result.getBoolean(7));
					archivoVO.setFtpNombre(result.getString(8));
					archivoVO.setHoraInicio(result.getTime(9));
					archivoVO.setHoraFin(result.getTime(10));
					archivoVO.setFondo(result.getString(11));
					archivoVO.setActivoDef(result.getBoolean(12));
					archivoVO.setArchivoPadre(result.getString(13));
					archivoVO.setClaseActivo(result.getString(14));
					archivoVO.setFtpOrigen(result.getInt(15));
					archivoVO.setRutaDescarga(result.getString(16));
					archivoVO.setExisteOrigen(-1);
					archivoVO.setEstatusCarga(-1);
					archivoVO.setTieneHijos(result.getInt(17)>0?true:false);
					archivoVO.setColumnasNum(result.getInt(18));
					archivoVO.setHistorico(result.getString(19));
					archivoVO.setActivo(result.getInt(20)>0?true:false);
					archivoVO.setEstatusCarga(result.getInt(21));
					archivoVO.setCvePadre(result.getInt(22));

					allCurvas.add(archivoVO);
				}
			}
		} catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla ct_archivos", ex);
		}finally{
			dataBase.cerrarConexion();
			dataBase = null;
		}
		return allCurvas;		
	}


	@Override
	public List<ArchivoVO> getProcesoAutomatico() {
		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss.SSSSSSSS");
		ArchivoVO archivoVO = null;
		List<ArchivoVO> archioVoList = new ArrayList<ArchivoVO>();
		Statement msjs = null;
		ResultSet result;

		try {

			msjs = dataBase.getStatement();

			sb.append("SELECT archivopadre, extension, indicador, nombrettabla, columnasnum, ct_arch_cve, ");
			sb.append("nombrearchivo, historico, activoWar, columnastabla, diasdiferencia, ftp_origen,sftp_proveedor, cve_padre, fondo,clase_activo, activo_def, ");
			sb.append("	 (select count(*) from ct_archivos ct where ct.activo_def =  1 and ct.cve_padre != ct.ct_arch_cve and ct.cve_padre = a.ct_arch_cve) numero_hijos, ruta_descarga , coalesce(a.activo,0) activo ");
			sb.append("FROM ct_archivos a ");
			sb.append("WHERE activo_def = 1  and a.cve_padre = a.ct_arch_cve ");
			sb.append(" AND CAST(CONVERT(VARCHAR, '");
			sb.append(sdf.format(new Date()));
			sb.append("') AS TIME)  BETWEEN hora_inicio AND hora_fin");

			result = msjs.executeQuery(sb.toString());
			LOGGER.info("query obtener los archivos activos " + sb);
			if(result != null){	

				while (result.next()) {
					archivoVO = new ArchivoVO();
					archivoVO.setArchivoPadre(result.getString(1));
					archivoVO.setExtension(result.getString(2));
					archivoVO.setIndicador(result.getString(3));
					archivoVO.setNombreTabla(result.getString(4));
					archivoVO.setColumnasNum(result.getInt(5));
					archivoVO.setClaveArchivo(result.getInt(6));
					archivoVO.setNombreArchivo(result.getString(7));
					archivoVO.setHistorico(result.getString(8));				
					archivoVO.setActivoWar(result.getBoolean(9));	
					archivoVO.setColumnasTabla(result.getString(10));
					archivoVO.setDiferenciaDias(result.getInt(11));
					archivoVO.setFtpOrigen(result.getInt(12));
					archivoVO.setFtpNombre(result.getString(13));
					archivoVO.setCvePadre(result.getInt(14));
					archivoVO.setFondo(result.getString(15));
					archivoVO.setClaseActivo(result.getString(16));
					archivoVO.setActivoDef(result.getBoolean(17));
					archivoVO.setExisteOrigen(0);
					archivoVO.setEstatusCarga(0);
					archivoVO.setTieneHijos(result.getInt(18)>0?true:false);
					archivoVO.setRutaDescarga(result.getString(19));
					archivoVO.setActivo(result.getInt(20)>0?true:false);
					archivoVO.setReProceso(false);


					archioVoList.add(archivoVO);
				}
			}
		} catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla ct_archivos", ex);
		}finally{
			dataBase.cerrarConexion();
			dataBase = null;
		}
		return archioVoList;
	}


	@Override
	public List<String> obtenergruposSFTP() {
		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		List<String> listaGrupoFtpOrigen = null;
		Statement msjs = null;
		ResultSet result;
		try {
			msjs = dataBase.getStatement();
			sb.append(" select distinct a.sftp_proveedor from ct_archivos a where a.activo_def =1  ");
			result = msjs.executeQuery(sb.toString());

			if(result != null){
				listaGrupoFtpOrigen = new ArrayList<>();

				while (result.next()) {
					listaGrupoFtpOrigen.add(result.getString(1));
				}
			}
		} catch (SQLException ex) {
			LOGGER.error("error al importar lista de FTPOrigen de ct_archivos activos", ex);
		}finally{
			dataBase.cerrarConexion();
			dataBase = null;
		}
		return listaGrupoFtpOrigen;		
	}

	@Override
	public List<ArchivoVO> obtenerArchivoVOPorProveedor(String sftpProveedor) {
		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		ArchivoVO archivoVO = null;
		List<ArchivoVO> listaFtpOrigen = null;
		Statement msjs = dataBase.getStatement();
		ResultSet result;
		try {
			msjs = dataBase.getStatement();
			sb.append(" select a.ct_arch_cve, a.nombrearchivo, a.nombrettabla, a.numerofilas, a.extension, a.diasdiferencia, a.activoWar,a.sftp_proveedor,");
			sb.append("	 a.hora_inicio, a.hora_fin, a.fondo, a.activo_def, a.archivopadre, a.clase_activo,a.ftp_origen, a.ruta_descarga, ");
			sb.append("	 (select count(*) from ct_archivos ct where ct.activo_def =1  and ct.cve_padre != ct.ct_arch_cve and ct.cve_padre = a.ct_arch_cve) numero_hijos  ");
			sb.append("	 , a.activo_def ,a.columnasnum,a.historico, a.activo,a.cve_padre from ct_archivos a  ");
			
			sb.append("  where a.activo_def =1  and a.cve_padre = a.ct_arch_cve and a.sftp_proveedor = '" + sftpProveedor + "' ");
			sb.append("  order by a.ruta_descarga ");

			result = msjs.executeQuery(sb.toString());

			if(result != null){
				listaFtpOrigen = new ArrayList<ArchivoVO>();

				while (result.next()) {
					archivoVO = new ArchivoVO();
					archivoVO.setClaveArchivo(result.getInt(1));
					archivoVO.setNombreArchivo(result.getString(2));
					archivoVO.setNombreTabla(result.getString(3));
					archivoVO.setNumeroFilas(result.getFloat(4));
					archivoVO.setExtension(result.getString(5));				
					archivoVO.setDiferenciaDias(result.getInt(6));
					archivoVO.setActivoWar(result.getBoolean(7));
					archivoVO.setFtpNombre(result.getString(8));
					archivoVO.setHoraInicio(result.getTime(9));
					archivoVO.setHoraFin(result.getTime(10));
					archivoVO.setFondo(result.getString(11));
					archivoVO.setActivoDef(result.getBoolean(12));
					archivoVO.setArchivoPadre(result.getString(13));
					archivoVO.setClaseActivo(result.getString(14));
					archivoVO.setFtpOrigen(result.getInt(15));
					archivoVO.setRutaDescarga(result.getString(16));
					archivoVO.setExisteOrigen(-1);
					archivoVO.setEstatusCarga(-1);
					archivoVO.setTieneHijos(result.getInt(17)>0?true:false);
					archivoVO.setActivoDef(result.getBoolean(18));
					archivoVO.setColumnasNum(result.getInt(19));
					archivoVO.setHistorico(result.getString(20));
					archivoVO.setActivo(result.getInt(21)>0?true:false);
					archivoVO.setCvePadre(result.getInt(22));
					archivoVO.setReProceso(true);

					listaFtpOrigen.add(archivoVO);
				}
			}
		} catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla ct_archivos activos por un SFTPOrigen ", ex);
		}finally{
			dataBase.cerrarConexion();
			dataBase = null;
		}
		return listaFtpOrigen;		
	}


	@Override
	public void fileSave(MultipartFile file, Path root) {

		try {
			Files.copy(file.getInputStream(), root.resolve(file.getOriginalFilename()));
		} catch (Exception e) {
			throw new RuntimeException("Could not store the file. Error: " + e.getMessage());
		}
	}

	@Override
	public ArchivoVO obteneHijosArchivoVOIndeval(Integer claveArchivos, Boolean reproceso, String fechaSistema) {
		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		ArchivoVO archivoVO = null;
		Statement msjs = null;
		ResultSet result;
		
		
		try {
			msjs = dataBase.getStatement();
			sb.append(" select a.ct_arch_cve, a.nombrearchivo, a.nombrettabla, a.numerofilas, a.extension, a.diasdiferencia, a.activoWar,a.sftp_proveedor,");
			sb.append("	 a.hora_inicio, a.hora_fin, a.fondo, a.activo_def, a.archivopadre, a.clase_activo,a.ftp_origen, a.ruta_descarga, ");
			sb.append("	 (select count(*) from ct_archivos ct where ct.activo_def =  0 and a.activo  = 1 and ct.cve_padre = ct.ct_arch_cve and ct.cve_padre = a.ct_arch_cve) numero_hijos  ");
			sb.append("	  ,a.columnasnum,a.historico, coalesce(a.activo,0) activo , ");
			
			sb.append("coalesce ( (select top 1  coalesce(ct_catedo_cve,0) ct_catedo_cve from ct_estado_transfer estado , ct_archivos archivo ");
			sb.append("where archivo.ct_arch_cve = a.ct_arch_cve and archivo.ct_arch_cve = estado.ct_arch_cve ");
			sb.append("and estado.ct_arch_fecha = '"+fechaSistema+"' ");
			sb.append("order by estado.ct_edotran_fecha desc),0) as ct_estado_transfer ");
			sb.append("	 from ct_archivos a  ");
			
			sb.append("  where a.activo_def =0 and a.activo  = 1 and a.cve_padre = a.ct_arch_cve ");
			sb.append("AND ct_arch_cve= ").append(claveArchivos.toString()).append(" ");
			if(!reproceso){
				sb.append(" and CAST(CONVERT(VARCHAR, '");
				sb.append(sdf.format(new Date()));
				sb.append("') AS TIME)  BETWEEN hora_inicio AND hora_fin  ");
			}
			
			result = msjs.executeQuery(sb.toString());

			if(result != null){

				while (result.next()) {
					archivoVO = new ArchivoVO();
					archivoVO.setClaveArchivo(result.getInt(1));
					archivoVO.setNombreArchivo(result.getString(2));
					archivoVO.setNombreTabla(result.getString(3));
					archivoVO.setNumeroFilas(result.getFloat(4));
					archivoVO.setExtension(result.getString(5));				
					archivoVO.setDiferenciaDias(result.getInt(6));
					archivoVO.setActivoWar(result.getBoolean(7));
					archivoVO.setFtpNombre(result.getString(8));
					archivoVO.setHoraInicio(result.getTime(9));
					archivoVO.setHoraFin(result.getTime(10));
					archivoVO.setFondo(result.getString(11));
					archivoVO.setActivoDef(result.getBoolean(12));
					archivoVO.setArchivoPadre(result.getString(13));
					archivoVO.setClaseActivo(result.getString(14));
					archivoVO.setFtpOrigen(result.getInt(15));
					archivoVO.setRutaDescarga(result.getString(16));
					archivoVO.setExisteOrigen(-1);
					archivoVO.setEstatusCarga(-1);
					archivoVO.setErrorDesc("");
					archivoVO.setIdError(Constantes.EDOTRAN_NO_ACTIVO);
					archivoVO.setTieneHijos(result.getInt(17)>0?true:false);
					archivoVO.setColumnasNum(result.getInt(18));
					archivoVO.setHistorico(result.getString(19));
					archivoVO.setActivo(result.getInt(20)>0?true:false);
					archivoVO.setEstatusCarga(result.getInt(21));

				}
			}
		} catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla ct_archivos", ex);
		}finally{
			dataBase.cerrarConexion();
			dataBase = null;
		}
		return archivoVO;		
	}
	@Override
	public List<ArchivoVO> obteneHijosArchivoVOConciliacion(String procesos) {
		StringBuilder sb = new StringBuilder();
		BaseDeDatos dataBase = new BaseDeDatos();
		ArchivoVO archivoVO = null;
		List<ArchivoVO> archioVoList = new ArrayList<ArchivoVO>();

		Statement msjs = null;
		ResultSet result;

		try {

			msjs = dataBase.getStatement();

			sb.append("SELECT archivopadre, extension, indicador, nombrettabla, columnasnum, ct_arch_cve, ");
			sb.append("nombrearchivo, historico, activoWar, columnastabla, diasdiferencia, ftp_origen,sftp_proveedor, cve_padre, fondo,clase_activo, activo_def, ");
			sb.append("	 (select count(*) from ct_archivos ct where ct.activo_def =  1 and ct.cve_padre != ct.ct_arch_cve and ct.cve_padre = a.ct_arch_cve) numero_hijos, ruta_descarga , coalesce(a.activo,0) activo ");
			sb.append("FROM ct_archivos a ");
			sb.append("WHERE activo_def = 1  and a.cve_padre = a.ct_arch_cve ");
			sb.append(" AND  a.ct_arch_cve in ("+ procesos +") ");

			LOGGER.info("Contulta **** "+sb.toString());
			result = msjs.executeQuery(sb.toString());

			if(result != null){	

				while (result.next()) {
					archivoVO = new ArchivoVO();
					archivoVO.setArchivoPadre(result.getString(1));
					archivoVO.setExtension(result.getString(2));
					archivoVO.setIndicador(result.getString(3));
					archivoVO.setNombreTabla(result.getString(4));
					archivoVO.setColumnasNum(result.getInt(5));
					archivoVO.setClaveArchivo(result.getInt(6));
					archivoVO.setNombreArchivo(result.getString(7));
					archivoVO.setHistorico(result.getString(8));				
					archivoVO.setActivoWar(result.getBoolean(9));	
					archivoVO.setColumnasTabla(result.getString(10));
					archivoVO.setDiferenciaDias(result.getInt(11));
					archivoVO.setFtpOrigen(result.getInt(12));
					archivoVO.setFtpNombre(result.getString(13));
					archivoVO.setCvePadre(result.getInt(14));
					archivoVO.setFondo(result.getString(15));
					archivoVO.setClaseActivo(result.getString(16));
					archivoVO.setActivoDef(result.getBoolean(17));
					archivoVO.setExisteOrigen(0);
					archivoVO.setEstatusCarga(0);
					archivoVO.setTieneHijos(result.getInt(18)>0?true:false);
					archivoVO.setRutaDescarga(result.getString(19));
					archivoVO.setActivo(result.getInt(20)>0?true:false);
					archivoVO.setReProceso(false);


					archioVoList.add(archivoVO);
				}
			}
		} catch (SQLException ex) {
			LOGGER.error("error al importar arreglo para tabla ct_archivos", ex);
		}finally{
			dataBase.cerrarConexion();
			dataBase = null;
		}
		return archioVoList;
	}






}
