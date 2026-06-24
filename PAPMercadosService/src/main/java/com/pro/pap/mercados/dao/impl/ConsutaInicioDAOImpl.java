package com.pro.pap.mercados.dao.impl;

import java.math.BigDecimal;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;

import com.pro.pap.mercados.dao.ConsultaInicioDAO;
import com.pro.pap.mercados.entity.MatrizIndicador;
import com.pro.pap.mercados.entity.TasasDiezAnios;
import com.pro.pap.mercados.entity.TipoDeCambio;

@Repository
public class ConsutaInicioDAOImpl implements ConsultaInicioDAO {

	@PersistenceContext(unitName="pap")
	private EntityManager entityManager;


	private final static Logger LOGGER = LoggerFactory.getLogger(ConsutaInicioDAOImpl.class);

	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public List<MatrizIndicador> getResumenInicio() {
		List<MatrizIndicador>  lista = new ArrayList<MatrizIndicador>();
		try {

			StringBuffer sql = new StringBuffer();
			sql.append("select NombreIndicador, ValorIndicador, Variacion, TipoVariacion from MatrizIndicador where TipoIndicador =1 order by posicion");
			Query query = entityManager.createNativeQuery(sql.toString());

			LOGGER.info(sql.toString());
			List<Object[]> temp = query.getResultList();
			
			if(temp != null && temp.size() > 0){
				//lista=
				for(Object[] obj:temp){
					
					MatrizIndicador matrizIndicador = new MatrizIndicador();
					matrizIndicador.setNombreIndicador((obj[0] != null ? (String)obj[0] : null));
					matrizIndicador.setValorIndicador((obj[1] != null ? (BigDecimal)obj[1] : null));
					matrizIndicador.setVariacion((obj[2] != null ? (BigDecimal)obj[2] : null));
					matrizIndicador.setTipoVariacion((obj[3] != null ? (Integer)obj[3] : null));
					lista.add(matrizIndicador);
				}
			}



		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.info(e.getLocalizedMessage() + "+++ " + e.getMessage());
		}

		return lista;
	}

	@SuppressWarnings({ "unchecked", "null" })
	@Override
	public List<TasasDiezAnios> getTasasDiezAnios() throws SQLException{
		List<TasasDiezAnios>  lista = null;
		
		
		try {

			StringBuffer sql = new StringBuffer();
			sql.append("  SELECT id,cast(Tasas as varchar) as tablas,cast(Ticker as varchar) as Ticker ,UltimaTasa , ");
			sql.append(" VolatilidadAnualizada ,Momentum ,cast(ScSv as varchar) as ScSv, MACD,");
			sql.append(" cast((CASE Diff WHEN '-1' THEN './images/icon_flechaRoja.png' WHEN '1' THEN './images/icon_flechaVerde.png'  END) as varchar)as Diff,  ");
			sql.append(" BandaBollingerA , BandaBollingerB ");
			sql.append(" FROM TasasDiezAnios  ");
			sql.append(" where fechaOperacion =( select max(fechaOperacion) from TasasDiezAnios)");
			Query query = entityManager.createNativeQuery(sql.toString());


			LOGGER.info(sql.toString());
			List<Object[]> temp = query.getResultList();

			if(temp != null && temp.size() > 0){
				lista=new ArrayList<TasasDiezAnios>();
				for(Object[] obj:temp){
					TasasDiezAnios tasasDiezAnios = new TasasDiezAnios();
					tasasDiezAnios.setId(obj[0] != null ? (Integer)obj[0] : null);
					tasasDiezAnios.setTasas(obj[1] != null ? (String)obj[1] : null);
					tasasDiezAnios.setTicker(obj[2] != null ? (String)obj[2] : null);
					tasasDiezAnios.setUltimaTasa(obj[3] != null ? (BigDecimal)obj[3] : null);
					tasasDiezAnios.setVolatilidadAnualizada(obj[4] != null ? (Integer)obj[4] : null);
					tasasDiezAnios.setMomentum(obj[5] != null ? (BigDecimal)obj[5] : null);
					tasasDiezAnios.setScSv(obj[6] != null ? (String )obj[6] : null);
					tasasDiezAnios.setMACD(obj[7] != null ? (BigDecimal)obj[7] : null);
					tasasDiezAnios.setDiff(obj[8] != null ? (String)obj[8] : null);
					tasasDiezAnios.setBandaBollingerA(obj[9] != null ? (BigDecimal)obj[9] : null);
					tasasDiezAnios.setBandaBollingerB(obj[10] != null ? (BigDecimal)obj[10] : null);
					lista.add(tasasDiezAnios);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.info(e.getLocalizedMessage() + "+++ " + e.getMessage());
		}
		return lista;
	}


	@SuppressWarnings("unchecked")
	@Override
	public List<TipoDeCambio> getTipoDeCambio() throws SQLException{
		List<TipoDeCambio> lista = new ArrayList<TipoDeCambio>();
		
		try {


			StringBuffer sql = new StringBuffer();
			sql.append("SELECT id,cast( TipoCambio as varchar)as TipoCambio, cast(Ticker as varchar) as Ticker, UltimoPrecio, VolatilidadAnualizada, Momentum,cast(ScSv as varchar) as ScSv, ");
			sql.append(" MACD, cast((CASE Diff WHEN '-1' THEN './images/icon_flechaRoja.png' WHEN '1' THEN './images/icon_flechaVerde.png'  END )as varchar) as Diff , ");
			sql.append(" BandaBollingerA,BandaBollingerB,DMI, cast(IIF(Dmiff <'0', './images/icon_flechaRoja.png','./images/icon_flechaVerde.png')as varchar) AS Dmiff , ");
			sql.append(" FechaOperacion FROM TipoDeCambio where fechaOperacion =( select max(fechaOperacion) from TipoDeCambio)");

		
			Query query = entityManager.createNativeQuery(sql.toString());

			LOGGER.info(sql.toString());
			List<Object[]> temp = query.getResultList();

			if(temp != null && temp.size() > 0){

				for(Object[] obj:temp){
					TipoDeCambio tipoDeCambio = new TipoDeCambio();
					tipoDeCambio.setId(obj[0] != null ? (Integer)obj[0] : null);
					tipoDeCambio.setTipoCambio(obj[1] != null ? (String)obj[1] : null);
					tipoDeCambio.setTicker(obj[2] != null ? (String)obj[2] : null);
					tipoDeCambio.setUltimoPrecio(obj[3] != null ? (BigDecimal)obj[3] : null);
					tipoDeCambio.setVolatilidadAnualizada(obj[4] != null ? (Integer)obj[4] : null);
					tipoDeCambio.setMomentum(obj[5] != null ? (BigDecimal)obj[5] : null);
					tipoDeCambio.setScSv(obj[6] != null ? (String )obj[6] : null);
					tipoDeCambio.setMACD(obj[7] != null ? (BigDecimal)obj[7] : null);
					tipoDeCambio.setDiff(obj[8] != null ? (String)obj[8] : null);
					tipoDeCambio.setBandaBollingerA(obj[9] != null ? (BigDecimal)obj[9] : null);
					tipoDeCambio.setBandaBollingerB(obj[10] != null ? (BigDecimal)obj[10] : null);
					tipoDeCambio.setDMI(obj[11] != null ? (BigDecimal)obj[11] : null);
					tipoDeCambio.setDmiff(obj[12] != null ? (String)obj[12] : null);
					tipoDeCambio.setFechaOperacion(obj[13] != null ? (Date)obj[13] : null);
					lista.add(tipoDeCambio);
				}
			}
		} catch (Exception e) {
			e.printStackTrace();
			LOGGER.info(e.getLocalizedMessage() + "+++ " + e.getMessage());
		}
		return lista;

	}

}
