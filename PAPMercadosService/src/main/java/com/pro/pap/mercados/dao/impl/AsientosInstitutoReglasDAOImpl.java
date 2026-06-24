package com.pro.pap.mercados.dao.impl;


import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.AsientosInstitutoReglasDAO;
import com.pro.pap.mercados.dao.AsientosInstitutoReglasJPA;
import com.pro.pap.mercados.entity.AsientosInstitutoReglas;

@Repository
public class AsientosInstitutoReglasDAOImpl extends BaseDAOImpl<AsientosInstitutoReglas>  
implements AsientosInstitutoReglasDAO  {

	private final static Logger LOGGER = LoggerFactory.getLogger(AsientoBitacoraDAOImpl.class);

	public AsientosInstitutoReglasDAOImpl() {
		super(AsientosInstitutoReglas.class);
	}

	/**
	 * Atributo utilizado para el manejo del contexto de la persistencia.
	 */
	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;
	

	@Autowired
	private AsientosInstitutoReglasJPA asientosInstitutoReglasJPA;

	protected EntityManager getEntityManager() {
		return this.entityManager;
	}

	@SuppressWarnings({ "unchecked" })
	public List<AsientosInstitutoReglas> buscarTodos() {
		List<AsientosInstitutoReglas> lista = null;
		Query query = getEntityManager().createQuery("SELECT su FROM AsientosInstitutoReglas AS su");
		query.setMaxResults(100);
		lista = query.getResultList();

		LOGGER.info("termina");

		return lista;
	}

	@SuppressWarnings("unchecked")
	public List<AsientosInstitutoReglas> buscar(Map<String, Object> parametros) {
		List<AsientosInstitutoReglas> lista = null;
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT b FROM AsientosInstitutoReglas AS b ");
		sb.append(this.getWhere(parametros));

		Long firstResult = 0L;
		Long itemsPerPage = 0L;
		Long pageNumber = 0L;

		if(parametros != null){
			if(parametros.containsKey("itemsPerPage")){
				itemsPerPage = (Long)parametros.get("itemsPerPage");
				LOGGER.info("itemsPerPage"+itemsPerPage);
			}
			if(parametros.containsKey("pageNumber")){
				pageNumber = (Long)parametros.get("pageNumber");
				LOGGER.info("pageNumber"+pageNumber);
			}
			firstResult = (pageNumber-1)*itemsPerPage;


		}
		LOGGER.info("firstResult"+firstResult);
		LOGGER.info("itemsPerPage"+itemsPerPage);
		sb.append(" ORDER BY b.mayorF, b.s1, b.s2, b.s3, b.s4 ");
		Query query = getEntityManager().createQuery(sb.toString());
		if(firstResult > 0l)
			query.setFirstResult(firstResult.intValue());
		if(itemsPerPage > 0l)
			query.setMaxResults(itemsPerPage.intValue());
		lista = query.getResultList();

		LOGGER.info("termina");

		return lista;
	}




	@Override
	@SuppressWarnings("unchecked")
	public List<AsientosInstitutoReglas> buscarAll() {
		List<AsientosInstitutoReglas> lista = null;
		StringBuilder sb = new StringBuilder();
		sb.append(" select air.id as id, air.CargoAbono as CargoAbono, air.Descripcion as Descripcion,  ");
		sb.append(" air.FechaActualizacion as FechaActualizacion, air.FechaAlta as FechaAlta, air.Mvto as Mvto,  ");
		sb.append(" air.OpcnF as OpcnF, air.Poliza as Poliza, air.Regla as Regla,  ");
		sb.append(" air.Sts as Sts, air.TipoValor as TipoValor, air.bConciliacionCovaf as bConciliacionCovaf,  ");
		sb.append(" air.Mayor as Mayor, air.N2 as N2, air.N3 as N3, air.N4 as N4, air.N5 as N5, air.N6 as N6,  ");
		sb.append(" air.MayorF as MayorF, air.S1 as S1, air.S2 as S2, air.S3 as S3, air.S4 as S4, air.clave_portafolio  ");
		sb.append(" from AsientosInstitutoReglas air  ");
		sb.append(" where 1=1  ");
		sb.append(" order by air.MayorF  ");

		Query query = getEntityManager().createNativeQuery(sb.toString());

		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			lista = new ArrayList<AsientosInstitutoReglas>();

			for(Object[] obj:temp){
				AsientosInstitutoReglas asientosInstitutoReglas = new AsientosInstitutoReglas();
				asientosInstitutoReglas.setId(obj[0] != null ? ((Number)obj[0]).longValue() : null);
				asientosInstitutoReglas.setCargoAbono(obj[1] != null ? (String)obj[1] : null);
				asientosInstitutoReglas.setDescripcion(obj[2] != null ? (String)obj[2] : null);
				asientosInstitutoReglas.setFechaActualizacion(obj[3] != null ? (Date)obj[3] : null);
				asientosInstitutoReglas.setFechaAlta(obj[4] != null ? (Date)obj[4] : null);
				asientosInstitutoReglas.setMvto(obj[5] != null ? (String)obj[5] : null);
				asientosInstitutoReglas.setOpcnF(obj[6] != null ? (String)obj[6] : null);
				asientosInstitutoReglas.setPoliza(obj[7] != null ? (String)obj[7] : null);
				asientosInstitutoReglas.setRegla(obj[8] != null ? (String)obj[8] : null);
				asientosInstitutoReglas.setSts(obj[9] != null ? (String)obj[9]: null);
				asientosInstitutoReglas.setTipoValor(obj[10] != null ? (String)obj[10] : null);
				asientosInstitutoReglas.setbConciliacionCovaf(obj[11] != null ? ((boolean)obj[11]) : null);

				asientosInstitutoReglas.setMayor(obj[12] != null ? (String)obj[12] : null);
				asientosInstitutoReglas.setN2(obj[13] != null ? (String)obj[13] : null);
				asientosInstitutoReglas.setN3(obj[14] != null ? (String)obj[14] : null);
				asientosInstitutoReglas.setN4(obj[15] != null ? (String)obj[15] : null);
				asientosInstitutoReglas.setN5(obj[16] != null ? (String)obj[16] : null);
				asientosInstitutoReglas.setN6(obj[17] != null ? (String)obj[17] : null);

				asientosInstitutoReglas.setMayorF(obj[18] != null ? (String)obj[18] : null);
				asientosInstitutoReglas.setS1(obj[19] != null ? (String)obj[19] : null);
				asientosInstitutoReglas.setS2(obj[20] != null ? (String)obj[20] : null);
				asientosInstitutoReglas.setS3(obj[21] != null ? (String)obj[21] : null);
				asientosInstitutoReglas.setS4(obj[22] != null ? (String)obj[22] : null);
				
				asientosInstitutoReglas.setClavePortafolio(obj[23] != null ? (String)obj[23] : null);

				lista.add(asientosInstitutoReglas);
			}
		}

		return lista;
	}



	public int contar(Map<String, Object> parametros) {
		StringBuffer sb = new StringBuffer();
		sb.append("SELECT count(*) FROM AsientosInstitutoReglas b ");
		sb.append(this.getWhere(parametros));

		Query query = getEntityManager().createQuery(sb.toString());

		Long lresultado = (Long)query.getSingleResult();

		return lresultado.intValue();
	}

	@Override
	public AsientosInstitutoReglas buscarByCuenta(String Mayor, 
			String N2,
			String N3,
			String N4,
			String N5,
			String N6) {
		AsientosInstitutoReglas 
		asientosInstitutoReglas = asientosInstitutoReglasJPA.findByMayorAndN2AndN3AndN4AndN5AndN6(Mayor, N2, N3, N4, N5, N6);

		return asientosInstitutoReglas;
	}

	public void guardar(AsientosInstitutoReglas ssientosInstitutoReglas){
		asientosInstitutoReglasJPA.save(ssientosInstitutoReglas);
	}

	private String getWhere(Map<String, Object> parametros){
		StringBuilder sb = new StringBuilder(" WHERE 1 = 1 ");
		if(parametros != null){
			sb.append(parametros.get("fecha") != null ? " AND REPLACE(CONVERT (char(10), b.fechaAlta, 111), '/', '-') = '" + parametros.get("fecha") + "'" : "");

			sb.append(parametros.get("descripcion") != null ? " AND b.Descripcion like '%" + parametros.get("descripcion") + "%'" : "");
			
			sb.append(parametros.get("opcnF") != null ? " AND b.OpcnF like '%" + parametros.get("opcnF") + "%'" : "");

			sb.append(parametros.get("mayorCovaf") != null && !parametros.get("mayorCovaf").equals("")  ? " AND b.mayor = '" + parametros.get("mayorCovaf") + "'" : "");
			sb.append(parametros.get("n2") != null && !parametros.get("n2").equals("") ? " AND b.n2 = '" + parametros.get("n2") + "'" : "");
			sb.append(parametros.get("n3") != null && !parametros.get("n3").equals("") ? " AND b.n3 = '" + parametros.get("n3") + "'" : "");
			sb.append(parametros.get("n4") != null && !parametros.get("n4").equals("") ? " AND b.n4 = '" + parametros.get("n4") + "'" : "");
			sb.append(parametros.get("n5") != null && !parametros.get("n5").equals("") ? " AND b.n5 = '" + parametros.get("n5") + "'" : "");
			sb.append(parametros.get("n6") != null && !parametros.get("n6").equals("") ? " AND b.n6 = '" + parametros.get("n6") + "'" : "");

			sb.append(parametros.get("mayorInfonavit") != null && !parametros.get("mayorInfonavit").equals("")  ? " AND b.mayorF = '" + parametros.get("mayorInfonavit") + "'" : "");
			sb.append(parametros.get("s1") != null && !parametros.get("s1").equals("")  ? " AND b.s1 = '" + parametros.get("s1") + "'" : "");
			sb.append(parametros.get("s2") != null && !parametros.get("s2").equals("")  ? " AND b.s2 = '" + parametros.get("s2") + "'" : "");
			sb.append(parametros.get("s3") != null && !parametros.get("s3").equals("")  ? " AND b.s3 = '" + parametros.get("s3") + "'" : "");
			sb.append(parametros.get("s4") != null && !parametros.get("s4").equals("")  ? " AND b.s4 = '" + parametros.get("s4") + "'" : "");
		}
		return sb.toString();
	}

}
