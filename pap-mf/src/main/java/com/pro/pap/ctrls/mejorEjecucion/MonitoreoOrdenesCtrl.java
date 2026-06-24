package com.pro.pap.ctrls.mejorEjecucion;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;
import javax.sql.DataSource;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.pro.pap.mercados.dao.CatalogoEstatusMejorEjecucionJPA;
import com.pro.pap.mercados.service.MonitoreoOrdenesService;
import com.pro.pap.mercados.service.util.SpringContextUtil;
import com.pro.pap.mercados.vo.BitacoraOperacionesVO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

import pro.pt.web.rolesBean;


@Controller
public class MonitoreoOrdenesCtrl {
	
	
	@Autowired
	MonitoreoOrdenesService monitoreoOrdenesService;
	
	@Autowired
	CatalogoEstatusMejorEjecucionJPA catalogoEstatusMejorEjecucionJPA;
	
	private static final Logger LOGGER = LoggerFactory.getLogger(BitacoraOperacionesCtrl.class);
	
	
	@RequestMapping("/monitoreoOrdenes")
	public String monitoreoOrdenes() throws Exception {
		return "monitoreoOrdenes";
	}
	
	
	
	
	
	
	/**
	 * Metodo lista de operaciones en tiempo
	 * @return
	 * @throws IOException 
	 * @throws ServletException 
	 */
	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerListaOrdenes", method = RequestMethod.POST)
	public @ResponseBody List<BitacoraOperacionesVO> obtenerListaOrdenes(HttpServletRequest request,HttpServletResponse response,HttpSession session) throws ServletException, IOException{
		
		String username = (String) session.getAttribute("AttrUserName");
		Boolean existe = false;
		Boolean existeRolCompliance = false ;
		Boolean existeRolFront = false ;
		
		List <BitacoraOperacionesVO> lista = monitoreoOrdenesService.obtenerMonitoreoOrdenes();
		
		BitacoraOperacionesVO obj = new BitacoraOperacionesVO();
		
		LOGGER.info("entra obtener lista de ordenes --> "  );
		Map<String, String> roles = new HashMap<String, String>();
		this.obtenerRoles(request,roles,username);
		
		if (roles.containsValue("ConsultaBitacora")) {
		 existe = true;
		 obj.setExisteRolConsulta(existe);
		 lista.add(obj);
		}
		
		if (roles.containsValue("ComplianceBitacora")) {
			existeRolCompliance = true;
			obj.setExisteRolCompliance(existeRolCompliance);
			lista.add(obj);
		}
		
		if (roles.containsValue("FrontOfficeBitacora")) {
			existeRolFront = true;
			obj.setExisteRolFront(existeRolFront);
			lista.add(obj);
		}
		
		
		
		return lista;
		
	}
	
	
	//
	protected void obtenerRoles (HttpServletRequest request,Map<String, String> roles,String username) throws ServletException, IOException {
		
		LOGGER.info("entro consultar rol usuario: " + username);
		Connection connst = null;
		try{
			HttpSession session = request.getSession();
	    	
	        DataSource ds = (DataSource) SpringContextUtil.getApplicationContext().getBean("dataSource");
	        connst= ds.getConnection();
	     
	        String sql = "select sr.id, sr.nombre from SecurityRole sr inner join securityUser su on sr.id = su. IdRole where su.username =  '"+username+"'  ";
	        PreparedStatement ps = connst.prepareStatement(sql);
	        ResultSet rs = ps.executeQuery();
	        
	        while (rs.next()){
	        	roles.put(rs.getString("Nombre"),rs.getString("Nombre"));
	        	
	        	
	        }
	        session.setAttribute("Roles", roles);
	        LOGGER.info("rol: " + session.getAttribute("Roles"));
	       
		}catch(Exception e){
			LOGGER.error("", e);
		}finally{
			try{
				if(connst!=null){
					connst.close();
				}
			}catch(Exception e){
				LOGGER.error("", e);
			}
		}
	}
	
	
	
	
	
	
	
	
	
	
}
