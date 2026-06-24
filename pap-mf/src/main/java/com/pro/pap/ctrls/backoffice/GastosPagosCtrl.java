package com.pro.pap.ctrls.backoffice;
 
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet; 
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date; 
import java.util.List; 
 
import javax.sql.DataSource;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller; 
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody; 
 
import com.fasterxml.jackson.databind.ObjectMapper; 
import com.pro.pap.mercados.entity.AliasQuery; 
import com.pro.pap.mercados.service.AliasQueryService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;



@Controller
public class GastosPagosCtrl {
	@Autowired
	DataSource dataSource;
	
	@Autowired
	AliasQueryService aliasQueryService;


	@Autowired
	private PapParametrosSistemaService papParametrosSistemaService;

	
	@RequestMapping("/gastospagos")
	public String gastosPagos(){
		
		return "backoffice/gastospagos";
	}
	
	@RequestMapping(value = "/obtener/list/gastospagos", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
	public @ResponseBody String  getGenericList(@RequestParam("fecha") Date fecha,@RequestParam("cveportafolio") String cveportafolio) throws Exception{
		List<PortafolioMovimientoVO> listaPortafolio = new ArrayList<PortafolioMovimientoVO>();
		 
		AliasQuery aliasQuery = aliasQueryService.findByAlias("GASTOS_PAGOS");
		SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
		String fechaconsulta ;
 
		 fechaconsulta =formato.format(fecha);
 
	 
		
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		dbConnection = dataSource.getConnection();
		 
		preparedStatement = dbConnection.prepareStatement(aliasQuery.getQuery());
		preparedStatement.setString(1, fechaconsulta);

		preparedStatement.setString(2, cveportafolio);
		ResultSet rs = preparedStatement.executeQuery();
	 


		while(rs.next()){

			PortafolioMovimientoVO portafolio = new PortafolioMovimientoVO();

			portafolio.setCvePortafolio(rs.getString("cvePortafolio"));
			portafolio.setFechaOperacion(rs.getDate("fechaOperacion"));
			portafolio.setMonto(rs.getDouble("monto"));
			portafolio.setStatus(rs.getString("Status"));
			listaPortafolio.add(portafolio);
		}


		try{
			dbConnection.close();
			preparedStatement.close();
		}catch(Exception e){
			e.printStackTrace();
		}
	
		
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(listaPortafolio);


	}  
	


	@RequestMapping(value = "/obtener/list", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
	public @ResponseBody String  getList() throws Exception{
		List<PortafolioMovimientoVO> listaPortafolio = new ArrayList<PortafolioMovimientoVO>();
		 
		AliasQuery aliasQuery = aliasQueryService.findByAlias("GASTOS_PAGOS");
		SimpleDateFormat formato = new SimpleDateFormat("yyyy-MM-dd");
		papParametrosSistemaService.getFechaSistema();
		String fechaconsulta =formato.format(papParametrosSistemaService.getFechaSistema());
 
		PreparedStatement preparedStatement = null;
		Connection dbConnection = null;
		dbConnection = dataSource.getConnection();
		 
		preparedStatement = dbConnection.prepareStatement(aliasQuery.getQuery());
		preparedStatement.setString(1, fechaconsulta);
		preparedStatement.setString(2, "FINVIT");
		ResultSet rs = preparedStatement.executeQuery();
		 
		while(rs.next()){

			PortafolioMovimientoVO portafolio = new PortafolioMovimientoVO();
			portafolio.setCvePortafolio(rs.getString("cvePortafolio"));
			portafolio.setFechaOperacion(rs.getDate("fechaOperacion"));
			portafolio.setMonto(rs.getDouble("monto"));
			portafolio.setStatus(rs.getString("Status"));
			listaPortafolio.add(portafolio);
		}


		try{
			dbConnection.close();
			preparedStatement.close();
		}catch(Exception e){
			e.printStackTrace();
		}
	
		
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(listaPortafolio);


	}  

}
