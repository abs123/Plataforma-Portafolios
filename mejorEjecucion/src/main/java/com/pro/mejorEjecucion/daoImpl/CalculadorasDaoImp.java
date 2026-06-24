package com.pro.mejorEjecucion.daoImpl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.pro.mejorEjecucion.dao.CalculadorasDao;
import com.pro.mejorEjecucion.pojo.DesviacionEstandarCalculada;
import com.pro.mejorEjecucion.pojo.Portafolio;

@Service
public class CalculadorasDaoImp implements CalculadorasDao {
	
	@Autowired
	@Qualifier("calculadorasJdbcTemplate")
	JdbcTemplate jdbcTemplate ;
	@Override
	public List<DesviacionEstandarCalculada> listDesviacionEstandarCalculada(List<Portafolio> listPortafolio,final String fechaOperacion){
		StringBuilder query = new StringBuilder();
		
		
		int cont = 0;
		for (Portafolio portafolio : listPortafolio) {
			if(portafolio.getTipodeValor().trim().equalsIgnoreCase("M") || portafolio.getTipodeValor().trim().equalsIgnoreCase("S")){
				
				query.append( "select '").append(portafolio.getInversion()).append("' tipomovimiento, '").append(portafolio.getTipodeValor()).append("' tv, '").append(portafolio.getEmisora()).append("' emisora, '").append(portafolio.getSerie()).append("' serie, ").append(portafolio.getiDPort()).append(" id_port ,").append(portafolio.getIdCrims()).append(" id_crims ,").append(portafolio.getTasa()).append(" ps_act, ");
				query.append( "	STDEV(tasa_rendimiento) desv_ps, AVG(tasa_rendimiento) prom_ps, ");
				query.append( "	(select top 1 tasa_rendimiento from VECTORANALITICO24H where tv='").append(portafolio.getTipodeValor()).append("' and emisora='").append(portafolio.getEmisora()).append("' and serie='").append(portafolio.getSerie()).append("' and fecha_archivo < '").append(fechaOperacion).append("' order by fecha_archivo desc ) ps_ant ");
				query.append( "from ( ");
				query.append( "	select top 250 fecha_archivo, tasa_rendimiento ");
				query.append( "	from VECTORANALITICO24H ");
				query.append( "	where tv='").append(portafolio.getTipodeValor()).append("' and emisora='").append(portafolio.getEmisora()).append("' and serie='").append(portafolio.getSerie()).append("' and fecha_archivo < '").append(fechaOperacion).append("' order by fecha_archivo desc) vector");
				
			}else{
				query.append( "select '").append(portafolio.getInversion()).append("' tipomovimiento, '").append(portafolio.getTipodeValor()).append("' tv, '").append(portafolio.getEmisora()).append("' emisora, '").append(portafolio.getSerie()).append("' serie, ").append(portafolio.getiDPort()).append(" id_port ,").append(portafolio.getIdCrims()).append(" id_crims ,");
				query.append( "	").append(portafolio.getCostoPromUnitAdq()).append(" ps_act, STDEV(precio_limpio) desv_ps, AVG(precio_limpio) prom_ps,");
				query.append( "	(select top 1 precio_limpio from VECTORANALITICO24H where tv='").append(portafolio.getTipodeValor()).append("' and emisora='").append(portafolio.getEmisora()).append("' and serie='").append(portafolio.getSerie()).append("' and fecha_archivo < '").append(fechaOperacion).append("' order by fecha_archivo desc ) ps_ant ");
				query.append( "from ( ");
				query.append( "	select top 250 fecha_archivo, precio_limpio, precio_sucio ");
				query.append( "	from VECTORANALITICO24H ");
				query.append( "	where tv='").append(portafolio.getTipodeValor()).append("' and emisora='").append(portafolio.getEmisora()).append("' and serie='").append(portafolio.getSerie()).append("' and fecha_archivo < '").append(fechaOperacion).append("' order by fecha_archivo desc) vector");
			}
			
			/*query.append("select top 250 '").append(portafolio.getInversion()).append("' tipomovimiento, '").append(portafolio.getTipodeValor()).append("' tv, '").append(portafolio.getEmisora()).append("' emisora, '").append(portafolio.getSerie()).append("' serie, ").append(portafolio.getCostoPromUnitAdq()).append(" pl_act, ");
			query.append("STDEV(precio_limpio) desv_pl, AVG(precio_limpio) ");
			query.append("prom_pl, ").append(portafolio.getPrecioSucio()).append(" ps_act, STDEV(precio_sucio) ");
			query.append("desv_ps, AVG(precio_sucio) prom_ps from (select top 250 fecha_archivo, ");
			query.append("precio_limpio, precio_sucio ");
			query.append("from VECTORANALITICO24H where tv='").append(portafolio.getTipodeValor()).append("' and emisora='").append(portafolio.getEmisora()).append("' ");
			query.append("and serie='").append(portafolio.getSerie()).append("' and fecha_archivo < '").append(fechaOperacion).append("' order by fecha_archivo desc) vector");*/
			
			cont++;
			if(listPortafolio.size() > cont){
				query.append(" union ");
			}
			  
		}
		
		System.out.println(query.toString());

		List<DesviacionEstandarCalculada> listaDesviacionCalc = null;
		
		
		try{
			listaDesviacionCalc = jdbcTemplate.query(query.toString(), new Object[]{}, new RowMapper<DesviacionEstandarCalculada>(){
                @Override
                public DesviacionEstandarCalculada mapRow(ResultSet rs, int rowNum) throws SQLException {
                	DesviacionEstandarCalculada desvEstandarCal = new DesviacionEstandarCalculada();
                	//		
                	desvEstandarCal.setIdPortafolioMovimiento((rs.getObject("id_port")!=null ?   rs.getInt("id_port") : null ));
                	desvEstandarCal.setIdCrims((rs.getObject("id_crims")!=null ?  rs.getInt("id_crims") : null ));
                	desvEstandarCal.setTipoMovimiento((rs.getObject("tipomovimiento") != null) ? (String) rs.getObject("tipomovimiento") :"");
                	desvEstandarCal.setTipoValor((rs.getObject("tv") != null) ? (String) rs.getObject("tv") :"");
                	desvEstandarCal.setEmisora((rs.getObject("emisora") != null) ? (String) rs.getObject("emisora") :"");
                	desvEstandarCal.setSerie((rs.getObject("serie") != null) ? (String) rs.getObject("serie") :"");
  /*              	desvEstandarCal.setPlAc((rs.getObject("pl_act") != null) ? Double.toString(rs.getDouble("pl_act")) :"0");
                	desvEstandarCal.setDesvPl((rs.getObject("desv_pl") != null) ? Double.toString(rs.getDouble("desv_pl")) :"0");
                	desvEstandarCal.setPromPl((rs.getObject("prom_pl") != null) ? Double.toString(rs.getDouble("prom_pl")) :"0");*/
                	desvEstandarCal.setPsAc((rs.getObject("ps_act") != null) ? Double.toString(rs.getDouble("ps_act")) :"0");
                	desvEstandarCal.setDesvPs((rs.getObject("desv_ps") != null) ? Double.toString(rs.getDouble("desv_ps")) :"0");
                	desvEstandarCal.setPromPs((rs.getObject("prom_ps") != null) ? Double.toString(rs.getDouble("prom_ps")) :"0");
                	desvEstandarCal.setAntPs((rs.getObject("ps_ant") != null) ? Double.toString(rs.getDouble("ps_ant")) : "0");
                	
                	switch (desvEstandarCal.getTipoValor()) {
					case "M":
						desvEstandarCal.setDesvMult(1.5d);
						break;
                    case "S":
                    	desvEstandarCal.setDesvMult(2d);
						break;

					default:
						desvEstandarCal.setDesvMult(1d);
						break;
					}
                	
/*                	desvEstandarCal.setMaxPl();
                	desvEstandarCal.setMinPl();*/
                	desvEstandarCal.setMaxPs();
                	desvEstandarCal.setMinPS();
                	desvEstandarCal.setFecha(fechaOperacion);
                	
                	return desvEstandarCal;
                	
                }
            });
        }catch(Exception e){
        	listaDesviacionCalc = null;
            e.printStackTrace();
        }
        
		
		
		
		
		return listaDesviacionCalc;
		
	}
	

}






















/*package com.pro.mejorEjecucion.daoImpl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.pro.mejorEjecucion.dao.CalculadorasDao;
import com.pro.mejorEjecucion.pojo.DesviacionEstandarCalculada;
import com.pro.mejorEjecucion.pojo.Portafolio;

@Service
public class CalculadorasDaoImp implements CalculadorasDao {
	
	@Autowired
	@Qualifier("calculadorasJdbcTemplate")
	JdbcTemplate jdbcTemplate ;
	@Override
	public List<DesviacionEstandarCalculada> listDesviacionEstandarCalculada(List<Portafolio> listPortafolio,final String fechaOperacion){
		StringBuilder query = new StringBuilder();
		
		
		int cont = 0;
		for (Portafolio portafolio : listPortafolio) {
			if(portafolio.getTipodeValor().trim().equalsIgnoreCase("M") || portafolio.getTipodeValor().trim().equalsIgnoreCase("S")){
				
				query.append( "select '").append(portafolio.getInversion()).append("' tipomovimiento, '").append(portafolio.getTipodeValor()).append("' tv, '").append(portafolio.getEmisora()).append("' emisora, '").append(portafolio.getSerie()).append("' serie, ").append(portafolio.getiDPort()).append(" id_port ,").append(portafolio.getIdCrims()).append(" id_crims ,").append(portafolio.getTasa()).append(" ps_act, ");
				query.append( "	STDEV(tasa_rendimiento) desv_ps, AVG(tasa_rendimiento) prom_ps, ");
				query.append( "	(select top 1 tasa_rendimiento from VECTORANALITICO24H where tv='").append(portafolio.getTipodeValor()).append("' and emisora='").append(portafolio.getEmisora()).append("' and serie='").append(portafolio.getSerie()).append("' and fecha_archivo < '").append(fechaOperacion).append("' order by fecha_archivo desc ) ps_ant ");
				query.append( "from ( ");
				query.append( "	select top 250 fecha_archivo, tasa_rendimiento ");
				query.append( "	from VECTORANALITICO24H ");
				query.append( "	where tv='").append(portafolio.getTipodeValor()).append("' and emisora='").append(portafolio.getEmisora()).append("' and serie='").append(portafolio.getSerie()).append("' and fecha_archivo < '").append(fechaOperacion).append("' order by fecha_archivo desc) vector");
				
			}else{
				query.append( "select '").append(portafolio.getInversion()).append("' tipomovimiento, '").append(portafolio.getTipodeValor()).append("' tv, '").append(portafolio.getEmisora()).append("' emisora, '").append(portafolio.getSerie()).append("' serie, ").append(portafolio.getiDPort()).append(" id_port ,").append(portafolio.getIdCrims()).append(" id_crims ,");
				query.append( "	").append(portafolio.getPrecioSucio()).append(" ps_act, STDEV(precio_sucio) desv_ps, AVG(precio_sucio) prom_ps,");
				query.append( "	(select top 1 precio_sucio from VECTORANALITICO24H where tv='").append(portafolio.getTipodeValor()).append("' and emisora='").append(portafolio.getEmisora()).append("' and serie='").append(portafolio.getSerie()).append("' and fecha_archivo < '").append(fechaOperacion).append("' order by fecha_archivo desc ) ps_ant ");
				query.append( "from ( ");
				query.append( "	select top 250 fecha_archivo, precio_limpio, precio_sucio ");
				query.append( "	from VECTORANALITICO24H ");
				query.append( "	where tv='").append(portafolio.getTipodeValor()).append("' and emisora='").append(portafolio.getEmisora()).append("' and serie='").append(portafolio.getSerie()).append("' and fecha_archivo < '").append(fechaOperacion).append("' order by fecha_archivo desc) vector");
			}
			

			
			cont++;
			if(listPortafolio.size() > cont){
				query.append(" union ");
			}
			  
		}
		
		System.out.println(query.toString());

		List<DesviacionEstandarCalculada> listaDesviacionCalc = null;
		
		
		try{
			listaDesviacionCalc = jdbcTemplate.query(query.toString(), new Object[]{}, new RowMapper<DesviacionEstandarCalculada>(){
                @Override
                public DesviacionEstandarCalculada mapRow(ResultSet rs, int rowNum) throws SQLException {
                	DesviacionEstandarCalculada desvEstandarCal = new DesviacionEstandarCalculada();
                	//		
                	desvEstandarCal.setIdPortafolioMovimiento((rs.getObject("id_port")!=null ?   rs.getInt("id_port") : null ));
                	desvEstandarCal.setIdCrims((rs.getObject("id_crims")!=null ?  rs.getInt("id_crims") : null ));
                	desvEstandarCal.setTipoMovimiento((rs.getObject("tipomovimiento") != null) ? (String) rs.getObject("tipomovimiento") :"");
                	desvEstandarCal.setTipoValor((rs.getObject("tv") != null) ? (String) rs.getObject("tv") :"");
                	desvEstandarCal.setEmisora((rs.getObject("emisora") != null) ? (String) rs.getObject("emisora") :"");
                	desvEstandarCal.setSerie((rs.getObject("serie") != null) ? (String) rs.getObject("serie") :"");
                	desvEstandarCal.setPsAc((rs.getObject("ps_act") != null) ? Double.toString(rs.getDouble("ps_act")) :"0");
                	desvEstandarCal.setDesvPs((rs.getObject("desv_ps") != null) ? Double.toString(rs.getDouble("desv_ps")) :"0");
                	desvEstandarCal.setPromPs((rs.getObject("prom_ps") != null) ? Double.toString(rs.getDouble("prom_ps")) :"0");
                	desvEstandarCal.setAntPs((rs.getObject("ps_ant") != null) ? Double.toString(rs.getDouble("ps_ant")) : "0");
                	
                	switch (desvEstandarCal.getTipoValor()) {
					case "M":
						desvEstandarCal.setDesvMult(1.5d);
						break;
                    case "S":
                    	desvEstandarCal.setDesvMult(2d);
						break;

					default:
						desvEstandarCal.setDesvMult(1d);
						break;
					}
                	

                	desvEstandarCal.setMaxPs();
                	desvEstandarCal.setMinPS();
                	desvEstandarCal.setFecha(fechaOperacion);
                	
                	return desvEstandarCal;
                	
                }
            });
        }catch(Exception e){
        	listaDesviacionCalc = null;
            e.printStackTrace();
        }
        
		
		
		
		
		return listaDesviacionCalc;
		
	}
	

}

*/