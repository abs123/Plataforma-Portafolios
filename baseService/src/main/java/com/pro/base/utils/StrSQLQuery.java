package com.pro.base.utils;

public class StrSQLQuery { 
	
	   
	    
	    
	    public static final String QUERY_SECURITY_USER=
	    "select Username,nombre, IdRole, Id, HashedPassword, Salt, Iterations, status,"+
		 "(select top 1 portafolioID id  from portafolioUsuarioPermission pp, portafolio p  where p.id = pp.portafolioid and userid = (select  Id from SecurityUser where Username ='IEBISA01' ) order by id asc ) as IdAgrupacion,"+
		 "idPoliza, Vigencia, IntentosFallidos, TemporizadorBloqueo from SecurityUser where Username =? ";
	    
	    
	    
	    
	    public static final String QUERY_ROL = 
	            "SELECT cr.id_rol as idRol, cr.nombre as nombre, cr.descripcion as descripcion, cr.activo, " +
	            "CONVERT(bit, CASE WHEN ctr.id_rol is null THEN 0 ELSE 1 END) as seleccionado " +
	            "FROM cat_rol ctr " +
	            "JOIN usuario_rol ur on ctr.id_rol = ur.id_rol and ur.id_usuario = ? " +
	            "RIGHT JOIN cat_rol cr on cr.id_rol = ur.id_rol and cr.activo = 1 " +
	            ") x " +
	            "WHERE x.activo = 1 " +
	            "ORDER BY x.descripcion";
	    
	    public static final String QUERY_USUARIO = 
	    
	    		"SELECT usuario.*, "
	    				+ "(SELECT Count(*) "
	    				+ " FROM   usuario_tramite "
	    				+ " inner join tramite t on t.id_tramite = usuario_tramite.id_tramite "
	    				+ " WHERE  usuario_tramite.id_usuario = usuario.id_usuario  and t.activo = 1  "
	    				+ " AND usuario_tramite.activo = 1) AS tramites "
	    				+ "FROM   usuario "
	    				+ " INNER JOIN usuario_rol ur "
	    				+ " ON ur.id_usuario = usuario.id_usuario "
	    				+ "WHERE  ur.id_rol = ?1 "
	    				+ "AND estatus = 1" ;
	 
	    public static final String QUERY_ROL_USUARIO = 
	     " SELECT ctr.id_rol as idRol, ctr.nombre as nombre, ctr.descripcion as descripcion, ctr.activo, "+ 
		 " CONVERT(bit, CASE WHEN ctr.id_rol is null THEN 0 ELSE 1 END) as seleccionado    " +
		 " FROM cat_rol ctr"+
		 " JOIN usuario_rol ur on ctr.id_rol = ur.id_rol and ur.id_usuario = " +
		 " WHERE ctr.activo = 1 " ;

    
	    public static final String QUERY_PERFIL_USUARIO = 	    
	    "select Nombre, StartPage, esUsuario, esEmpresa, esAdmin from SecurityRole where Id = ?";

	    
	    public static final String  QUERY_CREADOS_HOY =   
	   
				  "select * from usuario where DATEADD(dd, DATEDIFF(dd,0,fecha_alta), 0)"
				+ "DATEADD(dd, DATEDIFF(dd,0,GETDATE()), 0)";
	    
	    
	   
	    public static final String  QUERY_USUARIO_CUSTODIO = 
	    
	     "select CAST(u.usuario_custodio AS varchar) from SecurityUser  su ,usuario_custodio u  where su.id =  u.id_usuario and su.status =  1 and su.username  =";  
	    
	    
	    
	    
	    public static final String  QUERY_UPDATE_CUSTODIO = 
	    "update portafoliomovimiento set status = ?  where folio_custodio = ? and id = ?";
	    
	    
	    
	    public static final String QUERY_EVENTO=  
	    		"select id_evento from cat_evento_correo where nombre = ?1 ";
	    
	    public static final String QUERY_UPDATE_PWD=  
	    "update SecurityUser set Iterations = ? ,HashedPassword = ? , Salt = ? , FechaCambioPwd = ?, Vigencia = 60 where Id = ?";
	    
	    
	    public static final String QUERY_FECHA_SISTEMA=  
	    "select top 1 fechasistema from papparametrossistema";
	    
	    
	    public static final String QUERY_USUARIOS=  
	    "SELECT su FROM SecurityUser AS su ORDER BY su.username ASC ";
	    
	    
	    public static final String QUERY_USER_ROL=  
	      "select sr.id, sr.nombre from SecurityRole sr inner join securityUser su on sr.id = su. IdRole "
	      +" where su.username =";
	    
	    
	    public static final String QUERY_INSERT_BITACORA_SQL = "insert into bitacora (id_archivo,id_estatus,id_usuario,fecha_carga,tamanio,fecha_modificacion_archivo)"
	    		                                      + "values (?,?,?,?,?,?)";
	    
	    
	    public static final String QUERY_CALENDAR_SQL_A = "select fecha, descripcion from "
	    		                                        + "CatalogoDiasInhabiles where DATEPART(dw,fecha) not in (1,7) AND YEAR(fecha) = YEAR(?) ORDER BY fecha ASC";
	  
	    public static final String QUERY_CALENDAR_SQL_B="select fecha, descripcion from CatalogoDiasInhabiles where DATEPART(dw,fecha) not in (1,7)";
	    
	    
	    public static final String QUERY_MEJORCONFIG_SQL = "update configuracion_mejor_ejecucion set tiempo = ? where id = ? ;";
	    
	    
	    public static final String QUERY_REGLAPWD_SQL= "update SecurityUser set Iterations = ? ,HashedPassword = ? , Salt = ? , FechaCambioPwd = ?, Vigencia = 60 where Id = ?";
	    
}
