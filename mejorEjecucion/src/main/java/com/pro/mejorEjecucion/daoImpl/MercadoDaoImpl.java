package com.pro.mejorEjecucion.daoImpl;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.SimpleDateFormat;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Qualifier;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Service;

import com.pro.mejorEjecucion.dao.MercadoDao;
import com.pro.mejorEjecucion.pojo.Portafolio;




@Service
public class MercadoDaoImpl implements MercadoDao {
	@Autowired
	@Qualifier("mercadosJdbcTemplate")
	JdbcTemplate jdbcTemplate ;
	
	 SimpleDateFormat formato = 
			    new SimpleDateFormat("yyyyMMdd", new Locale("es","ES"));
	
	@Override
	public List<Portafolio> getPortafolio(String fecha){
	
		
      String qry = ""
        		+ "select * from PortafolioMovimiento pf "
        		+ "where  pf.FechaOperacion = ? and pf.TipoMovimiento in ('CD','VD') and  not pf.TipoValor = 'CHD' ";

        List<Portafolio> tgPortCartera = null;
        try{
        	tgPortCartera = jdbcTemplate.query(qry, new Object[]{fecha}, new RowMapper<Portafolio>(){
                @Override
                public Portafolio mapRow(ResultSet rs, int rowNum) throws SQLException {
                	Portafolio portCartera = new Portafolio();
                	portCartera.setiDPort((rs.getObject("id"))!=null ? (Integer) rs.getInt("id"):null );
                	portCartera.setIdCrims((rs.getObject("idCRIMS"))!=null ? (Integer) rs.getInt("idCRIMS"):null );
                	portCartera.setInversion((rs.getObject("TipoMovimiento") != null) ? (String) rs.getObject("TipoMovimiento") :"");
                	portCartera.setTipodeValor((rs.getObject("TipoValor") != null) ? (String) rs.getObject("TipoValor") :"");
                	portCartera.setEmisora((rs.getObject("Emisora") != null) ? (String) rs.getObject("Emisora") :"");
                	portCartera.setSerie((rs.getObject("Serie") != null) ? rs.getString("Serie") :"");
                	portCartera.setCostoPromUnitAdq((rs.getObject("PrecioLimpio") != null) ? Double.toString(rs.getDouble("PrecioLimpio")) :"0");

                	portCartera.setPrecioSucio((rs.getObject("PrecioSucio") != null) ? Double.toString(rs.getDouble("PrecioSucio")) :"0");
                	portCartera.setTasa((rs.getObject("tasa")!=null)? Double.toString(rs.getDouble("tasa")):"0");
                	
                    return portCartera;
                }
            });
        }catch(Exception e){
        	tgPortCartera = null;
            e.printStackTrace();
        }
        
        return tgPortCartera;
    }

}
