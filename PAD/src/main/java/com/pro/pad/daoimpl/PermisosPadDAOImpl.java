package com.pro.pad.daoimpl;


import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.pad.constants.ConstantesPAD;
import com.pro.pad.ctrl.BitacoraPADCtrl;
import com.pro.pad.dao.PermisosPadDAO;
import com.pro.pad.entity.PermisosPad;
import com.pro.pap.mercados.dao.impl.BaseDAOImpl;

@Repository
public class PermisosPadDAOImpl extends BaseDAOImpl implements PermisosPadDAO {

	public PermisosPadDAOImpl() {
		super(PermisosPad.class);
	}
	
	@PersistenceContext(unitName = "pap")
	private EntityManager entityManager;
	
	@Override
	protected EntityManager getEntityManager() {
		// TODO Auto-generated method stub
		return this.entityManager;
	}
	
	private static final Logger logger = (Logger) LoggerFactory.getLogger(BitacoraPADCtrl.class);
	
	public List<PermisosPad> obtenerUsuarioPermisos(Integer estatus) {

		List<PermisosPad> listaPermisosPAD = new ArrayList<PermisosPad>();
		try {
			StringBuilder CONSULTA_OBTENER_PERMISOS = new StringBuilder()
					.append("select userName, 1 from  ")
					.append("securityUSer  ")
					.append("where status = ? ")
					.append("UNION  ")
					.append("select userName,2 from proveedores");
			Query query = entityManager.createNativeQuery(CONSULTA_OBTENER_PERMISOS.toString())
					.setParameter(1, estatus);
					
			logger.info("Query usuarios permisos: " + query.toString());
			List<Object[]> temporal = query.getResultList();
			
			if (temporal != null && temporal.size() > 0) {
				for (Object[] objects : temporal) {
					PermisosPad obtenerUsuarios = new PermisosPad();
					obtenerUsuarios.setUserName(objects[0] != null ? (String) objects[0] : null);
					listaPermisosPAD.add(obtenerUsuarios);
				}

			}
			logger.info("LISTA USUARIOS: " + listaPermisosPAD.size());
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return listaPermisosPAD;
	}
	
	
	public List<PermisosPad> obtenerArchivosUsuarioPermisos(String userName) {

		List<PermisosPad> listaArchivosPermisosPAD = new ArrayList<PermisosPad>();
		try {
			StringBuilder CONSULTA_OBTENER_ARCHIVOS = new StringBuilder()
					.append(" select  userName,id_archivo,nombre_Archivo_origen,  ") 
					.append ("MAX (carga) carga,  ")
						.append("MAX(descarga) descarga, ")
						.append("MAX (idCarga) idCarga , ")
						.append("MAX (idDescarga) idDescarga ")
						.append("from ( " )
						.append("select arc.id_archivo, per.userName,nombre_Archivo_origen, ")
						.append("iif( CHARINDEX('1',per.id_permiso) != 0, 1,0  ) as carga , ")
						.append("iif( CHARINDEX('2',per.id_permiso) != 0, 1,0  ) as descarga, ")
						.append("iif(per.id_permiso = 1, per.id_usuario_permisos , 0)  as idCarga, ")
						.append("iif(per.id_permiso = 2, per.id_usuario_permisos , 0)  as idDesCarga ")
						.append("from archivo arc ")
						.append("left join permisos per on arc.id_archivo = per.id_archivo  and per.userName = ?  ")
						.append("where arc.activo = ? ")
						.append(") ")
						.append("AS A ")
						.append("group by  userName,id_archivo,nombre_Archivo_origen ;");
			Query query = entityManager.createNativeQuery(CONSULTA_OBTENER_ARCHIVOS.toString())
					.setParameter(1, userName)
					.setParameter(2, ConstantesPAD.EstatusActivo);
					
			logger.info("Query archivos usuarios permisos: " + query.toString());
			List<Object[]> temporal = query.getResultList();
			
			if (temporal != null && temporal.size() > 0) {
				for (Object[] objects : temporal) {
					PermisosPad obtenerArchivosUsuarios = new PermisosPad();
					
					obtenerArchivosUsuarios.setUserName(objects[0] != null ? (String) objects[0] : null);
					obtenerArchivosUsuarios.setIdArchivo(objects[1] != null ? (BigInteger) objects[1] : null);
					obtenerArchivosUsuarios.setNombeArchivo(objects[2] != null ? (String) objects[2] : null);
					obtenerArchivosUsuarios.setPermisoCarga((Integer) objects[3] == 1  ? true : false);
					obtenerArchivosUsuarios.setPermisoDescarga((Integer) objects[4] == 2  ? true : false);
					obtenerArchivosUsuarios.setIdPermiso(objects[5] != null ? (Integer) objects[5] : null);
					obtenerArchivosUsuarios.setIdPermisoDescarga(objects[6] != null ? (Integer) objects[6] : null);
					
					
					
					listaArchivosPermisosPAD.add(obtenerArchivosUsuarios);
				}

			}
			logger.info("LISTA ARCHIVOS POR USUARIO: " + listaArchivosPermisosPAD.size());
		}

		catch (Exception e) {
			e.printStackTrace();
		}
		return listaArchivosPermisosPAD;
	}
	
	
	
	
	
}
	
