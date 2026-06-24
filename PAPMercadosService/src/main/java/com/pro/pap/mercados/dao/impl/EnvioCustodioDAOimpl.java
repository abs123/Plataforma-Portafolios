package com.pro.pap.mercados.dao.impl;

import java.math.BigInteger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.persistence.TemporalType;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.EnvioCustodioDAO;
import com.pro.pap.mercados.dao.PortafolioMovimientoDAO;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.entity.PortafolioMovimiento;

@Repository
public class EnvioCustodioDAOimpl implements EnvioCustodioDAO{

	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;

	private final static Logger LOGGER = LoggerFactory.getLogger(EnvioCustodioDAOimpl.class);

	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getEnvioCustodio(String idPortafolio){
		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		StringBuffer sql = new StringBuffer();

		LOGGER.debug("### arranca query");	
		sql.append("	select Id, 0 'check',cvePortafolio, Status, TipoMovimiento, TipoValor, Emisora, Serie, TasaCupon, FechaVencimiento, ");
		sql.append("	FechaOperacion, FechaLiquidacion,Contraparte, Titulos, PrecioLimpio, Monto, Tasa, PrecioSucio, Comision, Impuesto, MontoSucio, Usuario ");
		sql.append("	from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = ?)  AND fechaoperacion = (select fechaSistema from PAPParametrosSistema ) ");
		sql.append("	and status = 'CONFIRMADA' AND tipoMovimiento in ('CR','CD','VR','VD') ");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter(1, idPortafolio);

		LOGGER.debug(sql.toString());


		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){
				PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();
				portafolioMovimiento.setIdPortafolio(obj[0] != null ? (BigInteger)obj[0] : null);
				//(obj[0] != null ? (BigInteger)obj[0] : null);
				//portafolioMovimiento.setCheked(obj[1] != null ? (Integer)obj[1] : null);
				portafolioMovimiento.setCvePortafolio(obj[2] != null ? (String)obj[2] : null);
				portafolioMovimiento.setStatus(obj[3] != null ? (String)obj[3] : null);
				portafolioMovimiento.setTipoMovimiento(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setTipoValor(obj[5] != null ? (String)obj[5] : null);
				portafolioMovimiento.setEmisora(obj[6] != null ? (String)obj[6] : null);
				portafolioMovimiento.setSerie(obj[7] != null ? (String)obj[7] : null);
				//portafolioMovimiento.setTasaCupon(obj[8] != null ? (BigDecimal)obj[8] : null);
				portafolioMovimiento.setFechaVencimiento(obj[9] != null ? (Date)obj[9] : null);
				portafolioMovimiento.setFechaOperacion(obj[10] != null ? (Date)obj[10] : null);
				portafolioMovimiento.setFechaLiquidacion(obj[11] != null ? (Date)obj[11] : null);
				portafolioMovimiento.setContraparte(obj[12] != null ? (String)obj[12] : null);
				portafolioMovimiento.setTitulos(obj[13] != null ? ((Number)obj[13]).doubleValue() : null);
				portafolioMovimiento.setPrecioLimpio(obj[14] != null ? ((Number)obj[14]).doubleValue() : null);
				portafolioMovimiento.setMonto(obj[15] != null ? ((Number)obj[15]).doubleValue() : null);
				portafolioMovimiento.setTasa(obj[16] != null ? ((Number)obj[16]).doubleValue() : null);
				portafolioMovimiento.setPrecioSucio(obj[17] != null ? ((Number)obj[17]).doubleValue() : null);
				portafolioMovimiento.setComision(obj[18] != null ? ((Number)obj[18]).doubleValue() : null);
				portafolioMovimiento.setImpuesto(obj[19] != null ? ((Number)obj[19]).doubleValue() : null);
				portafolioMovimiento.setMontoSucio(obj[20] != null ? ((Number)obj[20]).doubleValue() : null);
				portafolioMovimiento.setUsuario(obj[21] != null ? ((String)obj[21]) : null);
				listaCustodio.add(portafolioMovimiento);

			}
		}

		return listaCustodio;

	}

	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getEnvioCustodioFV(String idPortafolio, Date fechaVenciminto){
		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		StringBuffer sql = new StringBuffer();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		LOGGER.debug("### arranca query");	
		sql.append("	select Id, 0 'check',cvePortafolio, Status, TipoMovimiento, TipoValor, Emisora, Serie, TasaCupon, FechaVencimiento, ");
		sql.append("	FechaOperacion, FechaLiquidacion,Contraparte, Titulos, PrecioLimpio, Monto, Tasa, PrecioSucio, Comision, Impuesto, MontoSucio, Usuario ");
		sql.append("	from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = ?)  AND fechaVencimiento = ? ");
		sql.append("	and status = 'CONFIRMADA' AND tipoMovimiento in ('CR','CD','VR','VD') ");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter(1, idPortafolio);
		query.setParameter(2,formatter.format(fechaVenciminto));

		LOGGER.debug(sql.toString());


		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){
				PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();
				portafolioMovimiento.setIdPortafolio(obj[0] != null ? (BigInteger)obj[0] : null);
				//(obj[0] != null ? (BigInteger)obj[0] : null);
				//portafolioMovimiento.setCheked(obj[1] != null ? (Integer)obj[1] : null);
				portafolioMovimiento.setCvePortafolio(obj[2] != null ? (String)obj[2] : null);
				portafolioMovimiento.setStatus(obj[3] != null ? (String)obj[3] : null);
				portafolioMovimiento.setTipoMovimiento(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setTipoValor(obj[5] != null ? (String)obj[5] : null);
				portafolioMovimiento.setEmisora(obj[6] != null ? (String)obj[6] : null);
				portafolioMovimiento.setSerie(obj[7] != null ? (String)obj[7] : null);
				//portafolioMovimiento.setTasaCupon(obj[8] != null ? (BigDecimal)obj[8] : null);
				portafolioMovimiento.setFechaVencimiento(obj[9] != null ? (Date)obj[9] : null);
				portafolioMovimiento.setFechaOperacion(obj[10] != null ? (Date)obj[10] : null);
				portafolioMovimiento.setFechaLiquidacion(obj[11] != null ? (Date)obj[11] : null);
				portafolioMovimiento.setContraparte(obj[12] != null ? (String)obj[12] : null);
				portafolioMovimiento.setTitulos(obj[13] != null ? ((Number)obj[13]).doubleValue() : null);
				portafolioMovimiento.setPrecioLimpio(obj[14] != null ? ((Number)obj[14]).doubleValue() : null);
				portafolioMovimiento.setMonto(obj[15] != null ? ((Number)obj[15]).doubleValue() : null);
				portafolioMovimiento.setTasa(obj[16] != null ? ((Number)obj[16]).doubleValue() : null);
				portafolioMovimiento.setPrecioSucio(obj[17] != null ? ((Number)obj[17]).doubleValue() : null);
				portafolioMovimiento.setComision(obj[18] != null ? ((Number)obj[18]).doubleValue() : null);
				portafolioMovimiento.setImpuesto(obj[19] != null ? ((Number)obj[19]).doubleValue() : null);
				portafolioMovimiento.setMontoSucio(obj[20] != null ? ((Number)obj[20]).doubleValue() : null);
				portafolioMovimiento.setUsuario(obj[21] != null ? ((String)obj[21]) : null);
				listaCustodio.add(portafolioMovimiento);

			}
		}

		return listaCustodio;

	}




	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getEnvioCustodioFO(String idPortafolio, Date fechaOperacion){
		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		StringBuffer sql = new StringBuffer();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		LOGGER.debug("### arranca query");	
		sql.append("	select Id, 0 'check',cvePortafolio, Status, TipoMovimiento, TipoValor, Emisora, Serie, TasaCupon, FechaVencimiento, ");
		sql.append("	FechaOperacion, FechaLiquidacion,Contraparte, Titulos, PrecioLimpio, Monto, Tasa, PrecioSucio, Comision, Impuesto, MontoSucio, Usuario ");
		sql.append("	from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = ?)  AND fechaOperacion = ? ");
		sql.append("	and status = 'CONFIRMADA' AND tipoMovimiento in ('CR','CD','VR','VD') ");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter(1, idPortafolio);
		query.setParameter(2,formatter.format(fechaOperacion));

		LOGGER.debug(sql.toString());


		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){
				PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();
				portafolioMovimiento.setIdPortafolio(obj[0] != null ? (BigInteger)obj[0] : null);
				//(obj[0] != null ? (BigInteger)obj[0] : null);
				//portafolioMovimiento.setCheked(obj[1] != null ? (Integer)obj[1] : null);
				portafolioMovimiento.setCvePortafolio(obj[2] != null ? (String)obj[2] : null);
				portafolioMovimiento.setStatus(obj[3] != null ? (String)obj[3] : null);
				portafolioMovimiento.setTipoMovimiento(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setTipoValor(obj[5] != null ? (String)obj[5] : null);
				portafolioMovimiento.setEmisora(obj[6] != null ? (String)obj[6] : null);
				portafolioMovimiento.setSerie(obj[7] != null ? (String)obj[7] : null);
				//portafolioMovimiento.setTasaCupon(obj[8] != null ? (BigDecimal)obj[8] : null);
				portafolioMovimiento.setFechaVencimiento(obj[9] != null ? (Date)obj[9] : null);
				portafolioMovimiento.setFechaOperacion(obj[10] != null ? (Date)obj[10] : null);
				portafolioMovimiento.setFechaLiquidacion(obj[11] != null ? (Date)obj[11] : null);
				portafolioMovimiento.setContraparte(obj[12] != null ? (String)obj[12] : null);
				portafolioMovimiento.setTitulos(obj[13] != null ? ((Number)obj[13]).doubleValue() : null);
				portafolioMovimiento.setPrecioLimpio(obj[14] != null ? ((Number)obj[14]).doubleValue() : null);
				portafolioMovimiento.setMonto(obj[15] != null ? ((Number)obj[15]).doubleValue() : null);
				portafolioMovimiento.setTasa(obj[16] != null ? ((Number)obj[16]).doubleValue() : null);
				portafolioMovimiento.setPrecioSucio(obj[17] != null ? ((Number)obj[17]).doubleValue() : null);
				portafolioMovimiento.setComision(obj[18] != null ? ((Number)obj[18]).doubleValue() : null);
				portafolioMovimiento.setImpuesto(obj[19] != null ? ((Number)obj[19]).doubleValue() : null);
				portafolioMovimiento.setMontoSucio(obj[20] != null ? ((Number)obj[20]).doubleValue() : null);
				portafolioMovimiento.setUsuario(obj[21] != null ? ((String)obj[21]) : null);
				listaCustodio.add(portafolioMovimiento);

			}
		}

		return listaCustodio;

	}




	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getEnvioCustodioFL(String idPortafolio, Date fechaLiq){
		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		StringBuffer sql = new StringBuffer();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
		LOGGER.debug("### arranca query");	
		sql.append("	select Id, 0 'check',cvePortafolio, Status, TipoMovimiento, TipoValor, Emisora, Serie, TasaCupon, FechaVencimiento, ");
		sql.append("	FechaOperacion, FechaLiquidacion,Contraparte, Titulos, PrecioLimpio, Monto, Tasa, PrecioSucio, Comision, Impuesto, MontoSucio, Usuario ");
		sql.append("	from PortafolioMovimiento where cveportafolio = (select cveportafolio from portafolio where id = ?)  AND FechaLiquidacion = ? ");
		sql.append("	and status = 'CONFIRMADA' AND tipoMovimiento in ('CR','CD','VR','VD') ");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter(1, idPortafolio);
		query.setParameter(2,formatter.format(fechaLiq));

		LOGGER.debug(sql.toString());


		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){
				PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();
				portafolioMovimiento.setIdPortafolio(obj[0] != null ? (BigInteger)obj[0] : null);
				//(obj[0] != null ? (BigInteger)obj[0] : null);
				//portafolioMovimiento.setCheked(obj[1] != null ? (Integer)obj[1] : null);
				portafolioMovimiento.setCvePortafolio(obj[2] != null ? (String)obj[2] : null);
				portafolioMovimiento.setStatus(obj[3] != null ? (String)obj[3] : null);
				portafolioMovimiento.setTipoMovimiento(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setTipoValor(obj[5] != null ? (String)obj[5] : null);
				portafolioMovimiento.setEmisora(obj[6] != null ? (String)obj[6] : null);
				portafolioMovimiento.setSerie(obj[7] != null ? (String)obj[7] : null);
				//portafolioMovimiento.setTasaCupon(obj[8] != null ? (BigDecimal)obj[8] : null);
				portafolioMovimiento.setFechaVencimiento(obj[9] != null ? (Date)obj[9] : null);
				portafolioMovimiento.setFechaOperacion(obj[10] != null ? (Date)obj[10] : null);
				portafolioMovimiento.setFechaLiquidacion(obj[11] != null ? (Date)obj[11] : null);
				portafolioMovimiento.setContraparte(obj[12] != null ? (String)obj[12] : null);
				portafolioMovimiento.setTitulos(obj[13] != null ? ((Number)obj[13]).doubleValue() : null);
				portafolioMovimiento.setPrecioLimpio(obj[14] != null ? ((Number)obj[14]).doubleValue() : null);
				portafolioMovimiento.setMonto(obj[15] != null ? ((Number)obj[15]).doubleValue() : null);
				portafolioMovimiento.setTasa(obj[16] != null ? ((Number)obj[16]).doubleValue() : null);
				portafolioMovimiento.setPrecioSucio(obj[17] != null ? ((Number)obj[17]).doubleValue() : null);
				portafolioMovimiento.setComision(obj[18] != null ? ((Number)obj[18]).doubleValue() : null);
				portafolioMovimiento.setImpuesto(obj[19] != null ? ((Number)obj[19]).doubleValue() : null);
				portafolioMovimiento.setMontoSucio(obj[20] != null ? ((Number)obj[20]).doubleValue() : null);
				portafolioMovimiento.setUsuario(obj[21] != null ? ((String)obj[21]) : null);
				listaCustodio.add(portafolioMovimiento);

			}
		}

		return listaCustodio;

	}


	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getEnvioCustodioTodos(){
		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		StringBuffer sql = new StringBuffer();

		LOGGER.debug("### arranca query");	
		sql.append("	select Id, 0 'check',cvePortafolio, Status, TipoMovimiento, TipoValor,iif(tipoValor  =  'MS'  AND Emisora like '%BONOS%' ,'BONOSMS',Emisora ) Emisora, Serie, TasaCupon, FechaVencimiento, ");
		sql.append("	FechaOperacion, FechaLiquidacion,Contraparte, Titulos, PrecioLimpio, Monto, Tasa, PrecioSucio, Comision, Impuesto, MontoSucio, Usuario ");
		sql.append("	from PortafolioMovimiento where  fechaoperacion = (select fechaSistema from PAPParametrosSistema ) ");
		sql.append("	and status = 'CONFIRMADA' AND tipoMovimiento in ('CR','CD','VR','VD') ");
		Query query = entityManager.createNativeQuery(sql.toString());

		LOGGER.debug(sql.toString());


		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){
				PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();
				portafolioMovimiento.setIdPortafolio(obj[0] != null ? (BigInteger)obj[0] : null);
				//portafolioMovimiento.setCheked(obj[1] != null ? (Integer)obj[1] : null);
				portafolioMovimiento.setCvePortafolio(obj[2] != null ? (String)obj[2] : null);
				portafolioMovimiento.setStatus(obj[3] != null ? (String)obj[3] : null);
				portafolioMovimiento.setTipoMovimiento(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setTipoValor(obj[5] != null ? (String)obj[5] : null);
				portafolioMovimiento.setEmisora(obj[6] != null ? (String)obj[6] : null);
				portafolioMovimiento.setSerie(obj[7] != null ? (String)obj[7] : null);
				//portafolioMovimiento.setTasaCupon(obj[8] != null ? (BigDecimal)obj[8] : null);
				portafolioMovimiento.setFechaVencimiento(obj[9] != null ? (Date)obj[9] : null);
				portafolioMovimiento.setFechaOperacion(obj[10] != null ? (Date)obj[10] : null);
				portafolioMovimiento.setFechaLiquidacion(obj[11] != null ? (Date)obj[11] : null);
				portafolioMovimiento.setContraparte(obj[12] != null ? (String)obj[12] : null);
				portafolioMovimiento.setTitulos(obj[13] != null ? ((Number)obj[13]).doubleValue() : null);
				portafolioMovimiento.setPrecioLimpio(obj[14] != null ? ((Number)obj[14]).doubleValue() : null);
				portafolioMovimiento.setMonto(obj[15] != null ? ((Number)obj[15]).doubleValue() : null);
				portafolioMovimiento.setTasa(obj[16] != null ? ((Number)obj[16]).doubleValue() : null);
				portafolioMovimiento.setPrecioSucio(obj[17] != null ? ((Number)obj[17]).doubleValue() : null);
				portafolioMovimiento.setComision(obj[18] != null ? ((Number)obj[18]).doubleValue() : null);
				portafolioMovimiento.setImpuesto(obj[19] != null ? ((Number)obj[19]).doubleValue() : null);
				portafolioMovimiento.setMontoSucio(obj[20] != null ? ((Number)obj[20]).doubleValue() : null);
				portafolioMovimiento.setUsuario(obj[21] != null ? ((String)obj[21]) : null);
				listaCustodio.add(portafolioMovimiento);

			}
		}

		return listaCustodio;

	}



	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getEnvioCustodioTodosFV(Date fechaVenciminto){
		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		StringBuffer sql = new StringBuffer();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");	
		LOGGER.debug("### arranca query");	
		sql.append("	select Id, 0 'check',cvePortafolio, Status, TipoMovimiento, TipoValor, Emisora, Serie, TasaCupon, FechaVencimiento, ");
		sql.append("	FechaOperacion, FechaLiquidacion,Contraparte, Titulos, PrecioLimpio, Monto, Tasa, PrecioSucio, Comision, Impuesto, MontoSucio, Usuario ");
		sql.append("	from PortafolioMovimiento where  fechaVencimiento = ? ");
		sql.append("	and status = 'CONFIRMADA' AND tipoMovimiento in ('CR','CD','VR','VD') ");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter(1, formatter.format(fechaVenciminto));
		LOGGER.debug(sql.toString());


		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){
				PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();
				portafolioMovimiento.setIdPortafolio(obj[0] != null ? (BigInteger)obj[0] : null);
				//portafolioMovimiento.setCheked(obj[1] != null ? (Integer)obj[1] : null);
				portafolioMovimiento.setCvePortafolio(obj[2] != null ? (String)obj[2] : null);
				portafolioMovimiento.setStatus(obj[3] != null ? (String)obj[3] : null);
				portafolioMovimiento.setTipoMovimiento(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setTipoValor(obj[5] != null ? (String)obj[5] : null);
				portafolioMovimiento.setEmisora(obj[6] != null ? (String)obj[6] : null);
				portafolioMovimiento.setSerie(obj[7] != null ? (String)obj[7] : null);
				//portafolioMovimiento.setTasaCupon(obj[8] != null ? (BigDecimal)obj[8] : null);
				portafolioMovimiento.setFechaVencimiento(obj[9] != null ? (Date)obj[9] : null);
				portafolioMovimiento.setFechaOperacion(obj[10] != null ? (Date)obj[10] : null);
				portafolioMovimiento.setFechaLiquidacion(obj[11] != null ? (Date)obj[11] : null);
				portafolioMovimiento.setContraparte(obj[12] != null ? (String)obj[12] : null);
				portafolioMovimiento.setTitulos(obj[13] != null ? ((Number)obj[13]).doubleValue() : null);
				portafolioMovimiento.setPrecioLimpio(obj[14] != null ? ((Number)obj[14]).doubleValue() : null);
				portafolioMovimiento.setMonto(obj[15] != null ? ((Number)obj[15]).doubleValue() : null);
				portafolioMovimiento.setTasa(obj[16] != null ? ((Number)obj[16]).doubleValue() : null);
				portafolioMovimiento.setPrecioSucio(obj[17] != null ? ((Number)obj[17]).doubleValue() : null);
				portafolioMovimiento.setComision(obj[18] != null ? ((Number)obj[18]).doubleValue() : null);
				portafolioMovimiento.setImpuesto(obj[19] != null ? ((Number)obj[19]).doubleValue() : null);
				portafolioMovimiento.setMontoSucio(obj[20] != null ? ((Number)obj[20]).doubleValue() : null);
				portafolioMovimiento.setUsuario(obj[21] != null ? ((String)obj[21]) : null);
				listaCustodio.add(portafolioMovimiento);

			}
		}

		return listaCustodio;

	}



	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getEnvioCustodioTodosFO(Date fechaOperacion){
		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		StringBuffer sql = new StringBuffer();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");	
		LOGGER.debug("### arranca query");	
		sql.append("	select Id, 0 'check',cvePortafolio, Status, TipoMovimiento, TipoValor, Emisora, Serie, TasaCupon, FechaVencimiento, ");
		sql.append("	FechaOperacion, FechaLiquidacion,Contraparte, Titulos, PrecioLimpio, Monto, Tasa, PrecioSucio, Comision, Impuesto, MontoSucio, Usuario ");
		sql.append("	from PortafolioMovimiento where  fechaOperacion = ? ");
		sql.append("	and status = 'CONFIRMADA' AND tipoMovimiento in ('CR','CD','VR','VD') ");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter(1, formatter.format(fechaOperacion));
		LOGGER.debug(sql.toString());


		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){
				PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();
				portafolioMovimiento.setIdPortafolio(obj[0] != null ? (BigInteger)obj[0] : null);
				//portafolioMovimiento.setCheked(obj[1] != null ? (Integer)obj[1] : null);
				portafolioMovimiento.setCvePortafolio(obj[2] != null ? (String)obj[2] : null);
				portafolioMovimiento.setStatus(obj[3] != null ? (String)obj[3] : null);
				portafolioMovimiento.setTipoMovimiento(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setTipoValor(obj[5] != null ? (String)obj[5] : null);
				portafolioMovimiento.setEmisora(obj[6] != null ? (String)obj[6] : null);
				portafolioMovimiento.setSerie(obj[7] != null ? (String)obj[7] : null);
				//portafolioMovimiento.setTasaCupon(obj[8] != null ? (BigDecimal)obj[8] : null);
				portafolioMovimiento.setFechaVencimiento(obj[9] != null ? (Date)obj[9] : null);
				portafolioMovimiento.setFechaOperacion(obj[10] != null ? (Date)obj[10] : null);
				portafolioMovimiento.setFechaLiquidacion(obj[11] != null ? (Date)obj[11] : null);
				portafolioMovimiento.setContraparte(obj[12] != null ? (String)obj[12] : null);
				portafolioMovimiento.setTitulos(obj[13] != null ? ((Number)obj[13]).doubleValue() : null);
				portafolioMovimiento.setPrecioLimpio(obj[14] != null ? ((Number)obj[14]).doubleValue() : null);
				portafolioMovimiento.setMonto(obj[15] != null ? ((Number)obj[15]).doubleValue() : null);
				portafolioMovimiento.setTasa(obj[16] != null ? ((Number)obj[16]).doubleValue() : null);
				portafolioMovimiento.setPrecioSucio(obj[17] != null ? ((Number)obj[17]).doubleValue() : null);
				portafolioMovimiento.setComision(obj[18] != null ? ((Number)obj[18]).doubleValue() : null);
				portafolioMovimiento.setImpuesto(obj[19] != null ? ((Number)obj[19]).doubleValue() : null);
				portafolioMovimiento.setMontoSucio(obj[20] != null ? ((Number)obj[20]).doubleValue() : null);
				portafolioMovimiento.setUsuario(obj[21] != null ? ((String)obj[21]) : null);
				listaCustodio.add(portafolioMovimiento);

			}
		}

		return listaCustodio;

	}


	@SuppressWarnings("unchecked")
	@Override
	public List<PortafolioMovimiento> getEnvioCustodioTodosFL(Date fechaLiq){
		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		StringBuffer sql = new StringBuffer();
		SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");	
		LOGGER.debug("### arranca query");	
		sql.append("	select Id, 0 'check',cvePortafolio, Status, TipoMovimiento, TipoValor, Emisora, Serie, TasaCupon, FechaVencimiento, ");
		sql.append("	FechaOperacion, FechaLiquidacion,Contraparte, Titulos, PrecioLimpio, Monto, Tasa, PrecioSucio, Comision, Impuesto, MontoSucio, Usuario ");
		sql.append("	from PortafolioMovimiento where  FechaLiquidacion = ? ");
		sql.append("	and status = 'CONFIRMADA' AND tipoMovimiento in ('CR','CD','VR','VD') ");
		Query query = entityManager.createNativeQuery(sql.toString());
		query.setParameter(1, formatter.format(fechaLiq));
		LOGGER.debug(sql.toString());


		List<Object[]> temp = query.getResultList();

		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){
				PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();
				portafolioMovimiento.setIdPortafolio(obj[0] != null ? (BigInteger)obj[0] : null);
				//portafolioMovimiento.setCheked(obj[1] != null ? (Integer)obj[1] : null);
				portafolioMovimiento.setCvePortafolio(obj[2] != null ? (String)obj[2] : null);
				portafolioMovimiento.setStatus(obj[3] != null ? (String)obj[3] : null);
				portafolioMovimiento.setTipoMovimiento(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setTipoValor(obj[5] != null ? (String)obj[5] : null);
				portafolioMovimiento.setEmisora(obj[6] != null ? (String)obj[6] : null);
				portafolioMovimiento.setSerie(obj[7] != null ? (String)obj[7] : null);
				//portafolioMovimiento.setTasaCupon(obj[8] != null ? (BigDecimal)obj[8] : null);
				portafolioMovimiento.setFechaVencimiento(obj[9] != null ? (Date)obj[9] : null);
				portafolioMovimiento.setFechaOperacion(obj[10] != null ? (Date)obj[10] : null);
				portafolioMovimiento.setFechaLiquidacion(obj[11] != null ? (Date)obj[11] : null);
				portafolioMovimiento.setContraparte(obj[12] != null ? (String)obj[12] : null);
				portafolioMovimiento.setTitulos(obj[13] != null ? ((Number)obj[13]).doubleValue() : null);
				portafolioMovimiento.setPrecioLimpio(obj[14] != null ? ((Number)obj[14]).doubleValue() : null);
				portafolioMovimiento.setMonto(obj[15] != null ? ((Number)obj[15]).doubleValue() : null);
				portafolioMovimiento.setTasa(obj[16] != null ? ((Number)obj[16]).doubleValue() : null);
				portafolioMovimiento.setPrecioSucio(obj[17] != null ? ((Number)obj[17]).doubleValue() : null);
				portafolioMovimiento.setComision(obj[18] != null ? ((Number)obj[18]).doubleValue() : null);
				portafolioMovimiento.setImpuesto(obj[19] != null ? ((Number)obj[19]).doubleValue() : null);
				portafolioMovimiento.setMontoSucio(obj[20] != null ? ((Number)obj[20]).doubleValue() : null);
				portafolioMovimiento.setUsuario(obj[21] != null ? ((String)obj[21]) : null);
				listaCustodio.add(portafolioMovimiento);

			}
		}

		return listaCustodio;

	}




	@SuppressWarnings("unchecked")
	@Override
	public PortafolioMovimiento getEnvioCustodio1(String id){
		List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
		StringBuffer sql = new StringBuffer();
		sql.append(" SELECT p.Id ,p.cvePortafolio ,p.Status ,p.TipoMovimiento  ,case when p.tipoValor =  '1ISP' then '1I' else p.tipoValor end as");
		sql.append(" tipoValor  ,case when p.tipoValor =  'MS' and p.Emisora like '%BONOS%' then 'BONOSMS' else p.Emisora end as Emisora ,p.Serie ,p.TasaCupon ,p.FechaVencimiento  ,p.FechaOperacion ,FechaLiquidacion ,Contraparte ,Titulos ,");
		sql.append(" PrecioLimpio ,Monto  ,p.Tasa ,p.PrecioSucio ,p.Comision ,p.Impuesto ,p.MontoSucio ,p.Usuario ,p.IdCRIMS ");
		sql.append(" ,p.URLCartaConfirmacion ,p.MatutinoVespertino ,p.Modulo,p.MonedaOperacion ,p.MonedaInstrumento  ,p.TipoCambio ,p.TipoLiquidacion ,p.subtipo ,");
		sql.append(" p.ClasificacionInstrumento ,p.consecutivo ,p.referencia  ,p.folio_custodio ,p.cajon_origen ,p.cajon_destino ,");
		sql.append(" p.TipoMovimientoCustodio ,p.tipo_operacion_custodio  ,p.cliente_custodio ,p.contrato_origen ,p.contrato_destino ,p.cuenta_origen");
		sql.append(" ,p.cuenta_destino  ,p.chequera_origen  ,p.chequera_destino ,p.beneficiario  ,p.comentarios, c.id as idc,c.NombreContraparte, ");
		sql.append(" c.IDCRIMS as IDCRIMSC,c.IDCustodio,c.NumeroContrato,c.ContratoIndeval,c.cvePortafolio as cvePortafolioC,c.email,c.cveCovaf ,");
		sql.append(" port.cveCustodio, datediff(d, p.fechaliquidacion, p.fechavencimiento) difdias FROM PortafolioMovimiento p ");
		sql.append(" LEFT JOIN PortafolioContrapartes c on p.contraparte = c.idcrims and p.cvePortafolio = c.cvePortafolio ");
		sql.append(" LEFT JOIN portafolio port ON p.cvePortafolio = port.cveportafolio WHERE p.status = 'CONFIRMADA' AND p.id =" + id);
		LOGGER.debug(sql.toString());
		Query query = entityManager.createNativeQuery(sql.toString());

		List<Object[]> temp = query.getResultList();
		PortafolioMovimiento portafolioMovimiento = new PortafolioMovimiento();
		if(temp != null && temp.size() > 0){
			for(Object[] obj:temp){

				portafolioMovimiento.setIdPortafolio(obj[0] != null ? (BigInteger)obj[0] : null);
				portafolioMovimiento.setCvePortafolio(obj[1] != null ? (String)obj[1] : null);
				portafolioMovimiento.setStatus(obj[2] != null ? (String)obj[2] : null);
				portafolioMovimiento.setTipoMovimiento(obj[3] != null ? (String)obj[3] : null);
				portafolioMovimiento.setTipoValor(obj[4] != null ? (String)obj[4] : null);
				portafolioMovimiento.setEmisora(obj[5] != null ? (String)obj[5] : null);
				portafolioMovimiento.setSerie(obj[6] != null ? (String)obj[6] : null);
				portafolioMovimiento.setTasaCupon(obj[7] != null ? ((Number)obj[7]).doubleValue() : null);
				portafolioMovimiento.setFechaVencimiento(obj[8] != null ? (Date)obj[8] : null);
				portafolioMovimiento.setFechaOperacion(obj[9] != null ? (Date)obj[9] : null);
				portafolioMovimiento.setFechaLiquidacion(obj[10] != null ? (Date)obj[10] : null);
				portafolioMovimiento.setContraparte(obj[11] != null ? (String)obj[11] : null);
				portafolioMovimiento.setTitulos(obj[12] != null ? ((Number)obj[12]).doubleValue() : null);
				portafolioMovimiento.setPrecioLimpio(obj[13] != null ? ((Number)obj[13]).doubleValue() : null);
				portafolioMovimiento.setMonto(obj[14] != null ? ((Number)obj[14]).doubleValue() : null);
				portafolioMovimiento.setTasa(obj[15] != null ? ((Number)obj[15]).doubleValue() : null);
				portafolioMovimiento.setPrecioSucio(obj[16] != null ? ((Number)obj[16]).doubleValue() : null);
				portafolioMovimiento.setComision(obj[17] != null ? ((Number)obj[17]).doubleValue() : null);
				portafolioMovimiento.setImpuesto(obj[18] != null ? ((Number)obj[18]).doubleValue() : null);
				portafolioMovimiento.setMontoSucio(obj[19] != null ? ((Number)obj[19]).doubleValue() : null);
				portafolioMovimiento.setUsuario(obj[20] != null ? ((String)obj[20]) : null);
				portafolioMovimiento.setIdCRIMS(obj[21] != null ? ( (BigInteger)obj[21]).longValue() : null);
				portafolioMovimiento.setUrlCartaConfirmacion(obj[22] != null ? ((String)obj[22]) : null);
				portafolioMovimiento.setMatutinoVespertino(obj[23] != null ? ((String)obj[23]) : null);
				portafolioMovimiento.setModulo(obj[24] != null ? ((Integer)obj[24]) : null);

				portafolioMovimiento.setMonedaOperacion(obj[25] != null ? ((String)obj[25]) : null);
				portafolioMovimiento.setMonedaInstrumento(obj[26] != null ? ((String)obj[26]) : null);
				portafolioMovimiento.setTipoCambio(obj[27] != null ? ((Number)obj[27]).doubleValue() : null);
				portafolioMovimiento.setTipoLiquidacion(obj[28] != null ? ((String)obj[28]) : null);
				portafolioMovimiento.setSubtipo(obj[29] != null ? ((String)obj[29]) : null);
				portafolioMovimiento.setClasificacionInstrumento(obj[30] != null ? ((String)obj[30]) : null);
				portafolioMovimiento.setConsecutivo(obj[31] != null ? (BigInteger)obj[31] : null);
				portafolioMovimiento.setReferencia(obj[32] != null ? ((String)obj[32]) : null);
				portafolioMovimiento.setFolioCustodio(obj[33] != null ? ((String)obj[33]) : null);
				portafolioMovimiento.setCajonOrigen(obj[34] != null ? ((String)obj[34]) : null);
				portafolioMovimiento.setCajonDestino(obj[35] != null ? ((String)obj[35]) : null);
				portafolioMovimiento.setTipoMovimientoCustodio(obj[36] != null ? ((String)obj[36]) : null);
				portafolioMovimiento.setTipoOperacionCustodio(obj[37] != null ? ((String)obj[37]) : null);

				portafolioMovimiento.setClienteCustodio(obj[38] != null ? ((String)obj[38]) : null);

				portafolioMovimiento.setContratoOrigen(obj[39] != null ? ((String)obj[39]) : null);
				portafolioMovimiento.setContratoDestino(obj[40] != null ? ((String)obj[40]) : null);
				portafolioMovimiento.setCuentaOrigen(obj[41] != null ? ((String)obj[41]) : null);
				portafolioMovimiento.setCuentaDestino(obj[42] != null ? ((String)obj[42]) : null);

				portafolioMovimiento.setChequeraOrigen(obj[43] != null ? ((String)obj[43]) : null);
				portafolioMovimiento.setChequeraDestino(obj[44] != null ? ((String)obj[44]) : null);
				portafolioMovimiento.setBeneficiario(obj[45] != null ? ((String)obj[45]) : null);
				portafolioMovimiento.setComentarios(obj[46] != null ? ((String)obj[46]) : null);

				//Contraparte

				portafolioMovimiento.setIdC(obj[47] != null ? ( (BigInteger)obj[47]).longValue() : null);
				portafolioMovimiento.setNombreContraparte(obj[48] != null ? ((String)obj[48]) : null);
			//	portafolioMovimiento.setIdCrimsC(obj[49] != null ? (Sting)obj[49]: null);
				portafolioMovimiento.setIdCustodio(obj[50] != null ? ((String)obj[50]) : null);
				portafolioMovimiento.setNumeroContrato(obj[51] != null ? ((String)obj[51]) : null);
				portafolioMovimiento.setContratoIndeval(obj[52] != null ? ((String)obj[52]) : null);
				portafolioMovimiento.setCvePortafolioC(obj[53] != null ? ((String)obj[53]) : null);
				portafolioMovimiento.setEmail(obj[54] != null ? ((String)obj[54]) : null);

				portafolioMovimiento.setCveCovaf(obj[55] != null ? ((String)obj[55]) : null);
				portafolioMovimiento.setCveCustodio(obj[56] != null ? ((String)obj[56]) : null);
				portafolioMovimiento.setDifDias(obj[57] != null ? ((Integer)obj[57]) : null);



			}

		}


		return portafolioMovimiento;
	}

	@Override
	public boolean esChequeraEnDolares(String id) {
		try {
			List<PortafolioMovimiento> listaCustodio = new ArrayList<PortafolioMovimiento>();
			StringBuffer sql = new StringBuffer();
			sql.append(" SELECT p.id, c.idcrims, port.cveCustodio, datediff(d, p.fechaliquidacion, p.fechavencimiento) difdias FROM PortafolioMovimiento p ");
			sql.append("  LEFT JOIN PortafolioContrapartes c on p.contraparte = c.idcrims and p.cvePortafolio = c.cvePortafolio ");
			sql.append("  LEFT JOIN portafolio port ON p.cvePortafolio = port.cveportafolio WHERE p.tipovalor = 'CHD' AND p.status = 'CONFIRMADA' AND p.id = " + id );
			LOGGER.debug(sql.toString());
			Query query = entityManager.createNativeQuery(sql.toString());
			List<Object[]> temp = query.getResultList();


			if (temp != null && temp.size() > 0) {
				return true;
			}
		} catch (Exception exception) {
			exception.printStackTrace();
		}
		return false;
	}



	@Override
	public Boolean confirmaCustodio(String id) {
		StringBuffer sql = new StringBuffer();
		Boolean esInsertado = false;

		sql.append(" update portafoliomovimiento set status = 'CUSTODIO' where id = ?");//consulta a ejecutar

		LOGGER.debug(sql.toString());

		Integer resp = (Integer)entityManager.createNativeQuery(sql.toString())
				.setParameter(1, id)
				.executeUpdate();
		return esInsertado = resp==1? true:false;



	}


	@Override
	public boolean updateCustodio(String status, String referencia, String id) {

		StringBuffer sql = new StringBuffer();
		sql.append("update portafoliomovimiento set status = ? , referencia = ?  where id = ? ");//consulta a ejecutar

		LOGGER.debug(sql.toString());

		Integer resp = (Integer)entityManager.createNativeQuery(sql.toString())
				.setParameter(1, status)
				.setParameter(2, referencia)
				.setParameter(3, id)

				.executeUpdate();
		return resp==1? true:false;
	}

	@Override
	public  void insertar(String carta, String e){

		StringBuffer sql = new StringBuffer();

		Calendar fecha = new GregorianCalendar();
		try {
			int anio = fecha.get(Calendar.YEAR);
			int mes = fecha.get(Calendar.MONTH);
			int dia = fecha.get(Calendar.DAY_OF_MONTH);

			sql.append("INSERT INTO ErroresWS(Cadena, Mensaje, FechaRegistro) VALUES ('?', '?', '?-?-?');");
			LOGGER.debug(sql.toString());
			Integer resp = (Integer)entityManager.createNativeQuery(sql.toString())
					.setParameter(1, carta)
					.setParameter(2, e)
					.setParameter(3, anio)
					.setParameter(4, mes+1)
					.setParameter(5, dia)
					.executeUpdate();


		} catch (Exception e1) {
			// TODO Auto-generated catch block
			LOGGER.error(e1.toString());
		}

	}




}
