package com.pro.pap.ctrls.movimientos;

import java.math.BigInteger;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.util.Date;
import java.util.Enumeration;
import java.util.List;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.dhtmlx.connector.DBType;
import com.dhtmlx.connector.GridConnector;
import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.logger;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;
 

@Controller
public class PortafolioMovimientosCtrl {

	private final static Logger LOGGER = LoggerFactory.getLogger(PortafolioMovimientosCtrl.class);

	@Autowired
	DataSource dataSource;
	@Autowired
	private PortafolioMovimientoService portafolioMovimientoService;
	
	 @Autowired
	  private HttpServletRequest request;
     
	 @Autowired
	 private BitacoraActividadService bitacoraActividadesService;

	@RequestMapping("/mov_efectivo")
	public String movEfectivo() throws Exception {
		return "movimientos/mov_efectivo";
	}

	@RequestMapping("/obtener/lista/movimientos/efectivo")
	public void getListaMovimientosEfectivo(HttpServletRequest request, HttpServletResponse response)  {
		Connection conn=null;
		try {
			String query = "select Id, 0 \"check\",cvePortafolio,Status,FechaOperacion,FechaLiquidacion,TipoMovimiento,TipoValor,Emisora,Serie,PrecioSucio,Titulos,MontoSucio,Tasa,Contraparte,Usuario,TasaCupon,FechaVencimiento,PrecioLimpio,Monto,Comision,Impuesto from PortafolioMovimiento where fechaoperacion = (select fechaSistema from PAPParametrosSistema ) and tipomovimiento='FTC' and status in ('CONTRAPARTE', 'COMPLETAR') and modulo=1001";
			conn = dataSource.getConnection();  
			GridConnector c = new GridConnector(conn, DBType.MSSQL);
			//TODO HIV JAKARTA
			//c.servlet(request, response);
			c.render_complex_sql(query, "Id", "check,cvePortafolio,Status,FechaOperacion,FechaLiquidacion,TipoMovimiento,TipoValor,Emisora,Serie,PrecioSucio,Titulos,MontoSucio,Tasa,Contraparte,Usuario,TasaCupon,FechaVencimiento,PrecioLimpio,Monto,Comision,Impuesto");
		}catch (Exception e){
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

	@SuppressWarnings("rawtypes")
	@RequestMapping("/confirmar/movimientos/efectivo")
	public void confirmarMovimientosEfectivo(HttpServletRequest request, HttpServletResponse response) throws Exception  {
		Connection conn=null;
		try {
			HttpSession session = request.getSession();
			LOGGER.info("Empiezo");
			Enumeration attributeNames = request.getParameterNames();
			int i = 0;
			conn = dataSource.getConnection();      
			while(attributeNames.hasMoreElements()) {
				String current = (String) attributeNames.nextElement();
				LOGGER.info(current + "=" + request.getParameter(current));
				String[] updater = current.split("_");
				if (request.getParameter(current).equalsIgnoreCase("1")){
					i++;            
					String update  = "update portafoliomovimiento set status = 'CUSTODIO' where id = ?";
					logger.log(conn, "ConfOP", "Se confirma la orden con id =" + ""+updater[1]+" Usuario: " + (String)session.getAttribute("AttrUserName")+ " | Session: "+session.getId()+" | IP:" + request.getRemoteAddr(), (String)session.getAttribute("AttrUserName"), "OK");
					PreparedStatement psUpdate = conn.prepareStatement(update);
					psUpdate.setInt(1, Integer.parseInt(updater[1]));
					psUpdate.execute();
					psUpdate.close();
				}  
			}
			session.setAttribute("msg", i + " movimientos fueron confirmados.");
		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			response.sendRedirect(request.getContextPath() + "/mov_efectivo");
			try{
				if(conn!=null){
					conn.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}
		}
	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerListaMovimientosFV", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO> obtenerMovimientosVOFV(@RequestBody String cvePortafolio,@RequestParam  Date fechaVencimiento,HttpSession session){
		LOGGER.info("Entro --> cvePortafolio:" + cvePortafolio);
		
		return portafolioMovimientoService.obtenerListaMovimientosFV(cvePortafolio,fechaVencimiento); 
	}
	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerListaMovimientosFO", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO> obtenerMovimientosVOFO(@RequestBody String cvePortafolio,@RequestParam  Date fechaOperacion,HttpSession session){
		LOGGER.info("Entro --> cvePortafolio:" + cvePortafolio);
		bitacoraActividadesService.insertaBitacoraActividadDespues(38, "PortafolioMovimiento", "confirma movimiento");
		return portafolioMovimientoService.obtenerListaMovimientosFO(cvePortafolio,fechaOperacion); 
	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerListaMovimientosFL", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO> obtenerMovimientosVOFL(@RequestBody String cvePortafolio,@RequestParam  Date fechaLiq,HttpSession session){
		LOGGER.info("Entro --> cvePortafolio:" + cvePortafolio);
		
		return portafolioMovimientoService.obtenerListaMovimientosFL(cvePortafolio,fechaLiq); 
	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerListaMovimientos", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO> obtenerMovimientosVO(@RequestBody String cvePortafolio,HttpSession session){
		LOGGER.info("Entro --> cvePortafolio:" + cvePortafolio);
		 String url = request.getRequestURL().toString();
	        LOGGER.info("URL de la página consultada: " + url);
		
		return portafolioMovimientoService.obtenerListaMovimientos(cvePortafolio); 
	}
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/actualizarMovimientos", method = RequestMethod.POST)
	public @ResponseBody int actualizarMovimientos(@RequestBody List<PortafolioMovimientoVO> lstPortafolioMovimiento,HttpSession session){
		LOGGER.info("Entro --> cvePortafolio:" + lstPortafolioMovimiento.size());
		
		return portafolioMovimientoService.actualizarMovimientos(lstPortafolioMovimiento);
	}
	
	
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerBlotter", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO> obtenerBlotterVO(@RequestBody String cvePortafolio,HttpSession session){
		LOGGER.info("Entro --> cvePortafolio:" + cvePortafolio);
		
		return portafolioMovimientoService.obtenerBlotter(cvePortafolio); 
	}
	
	/**
	 * Consulta fecha vencimiento
	 * @param cvePortafolio
	 * @param fechaOperacion
	 * @param session
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerBlotterFV", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO> obtenerBlotterVO(@RequestParam ("cvePortafolio") String cvePortafolio,@RequestParam ("fechaVencimiento") Date fechaVencimiento,HttpSession session){
		
		LOGGER.info("Entro Blotter --> cvePortafolio:" + cvePortafolio + "fechaVencimiento:" + fechaVencimiento);
		
		return portafolioMovimientoService.obtenerBlotterFV(cvePortafolio,fechaVencimiento); 
	}
	
	/**
	 * Obtener fecha liquidacion
	 * @param cvePortafolio
	 * @param fechaVencimiento
	 * @param session
	 * @return
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerBlotterFL", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO> obtenerBlotterFLVO(@RequestParam ("cvePortafolio") String cvePortafolio,@RequestParam ("fechaLiquidacion") Date fechaLiquidacion,HttpSession session){
		
		LOGGER.info("Entro Blotter --> cvePortafolio:" + cvePortafolio + "fechaLiquidacion:" + fechaLiquidacion);
		
		return portafolioMovimientoService.obtenerBlotterFL(cvePortafolio,fechaLiquidacion); 
	}
	
	
	/**
	 * Obtener blotter fecha operacion
	 * @param cvePortafolio
	 * @param fechaOperacion
	 * @param session
	 * @return
	 */
	@RequestMapping(value = "/obtenerBlotterFO", method = RequestMethod.POST)
	public @ResponseBody List<PortafolioMovimientoVO> obtenerBlotterFOVO(
			@RequestParam("cvePortafolio") String cvePortafolio, @RequestParam("fechaOperacion") Date fechaOperacion,
			HttpSession session) {

		LOGGER.info("Entro Blotter --> cvePortafolio:" + cvePortafolio + "fechaOperacion:" + fechaOperacion);

		return portafolioMovimientoService.obtenerBlotterFO(cvePortafolio, fechaOperacion);
	}
	
	
}
