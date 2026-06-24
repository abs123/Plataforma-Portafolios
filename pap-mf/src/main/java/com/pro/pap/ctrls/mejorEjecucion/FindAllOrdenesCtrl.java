package com.pro.pap.ctrls.mejorEjecucion;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.pro.pap.mercados.service.BitacoraOperacionesService;
import com.pro.pap.mercados.service.FindAllOrdenesService;
import com.pro.pap.mercados.service.util.SpringContextUtil;
import com.pro.pap.mercados.vo.ArchivoMejorEjecucionVO;
import com.pro.pap.mercados.vo.BitacoraOperacionesVO;
import com.pro.pap.mercados.vo.ComentariosMejorEjecucionVO;
@Controller
public class FindAllOrdenesCtrl {



	@Autowired 
	FindAllOrdenesService findAllOrdenesService;
	
	@Autowired
	BitacoraOperacionesService bitacoraOperacionesService;
	



	private static final Logger LOGGER = LoggerFactory.getLogger(BitacoraOperacionesCtrl.class);

	@RequestMapping("/FindAllOrdenes")
	public String monitoreoOrdenes() throws Exception {
		return "FindAllOrdenes";
	}




	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/obtenerOrdenesEstatus", method = RequestMethod.POST)
	public @ResponseBody List<BitacoraOperacionesVO> obtenerOrdenesEstatus(HttpServletRequest request,HttpServletResponse response,HttpSession session,@RequestBody BitacoraOperacionesVO bitacoraOperacionesVO) throws ServletException, IOException{

		String username = (String) session.getAttribute("AttrUserName");
		Boolean existe = false;	
		Boolean existeRolCompliance = false;
		Boolean existeRolFront = false ;
		
		LOGGER.info("entra obtener ordenes por estatus --> " + bitacoraOperacionesVO.getIdEstatus() );
		
		List <BitacoraOperacionesVO> lista = findAllOrdenesService.findAllOrdenes(bitacoraOperacionesVO);
		
				BitacoraOperacionesVO obj = new BitacoraOperacionesVO();

			
				Map<String, String> roles = new HashMap<String, String>();
				this.obtenerRoles(request,roles,username);
				
				
				if (roles.containsValue("ConsultaBitacora")) {
					existe = true;
					obj.setExisteRolConsulta(existe);
					lista.add(obj);
				}

				if(roles.containsValue("ComplianceBitacora")) {
					existeRolCompliance = true;
					obj.setExisteRolCompliance (existeRolCompliance);
					lista.add(obj);
				}

				if (roles.containsValue("FrontOfficeBitacora")) {
					existeRolFront = true;
					obj.setExisteRolFront(existeRolFront);
					lista.add(obj);
				}

		return lista ;	

	}
	
	

	
	@RequestMapping(value = "/habilitarOrden", method = RequestMethod.POST)
	public @ResponseBody Boolean habilitarOrden(@RequestBody List<BitacoraOperacionesVO> lstBitacoraVO,
			HttpSession session) {

		LOGGER.info("habilitar orden: ");
		String username = (String) session.getAttribute("AttrUserName");

		return findAllOrdenesService.habilitarOrden(lstBitacoraVO, username);

	}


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
	
	
	
	
	@RequestMapping(value = "/obtenerLog", method = RequestMethod.POST)
	public @ResponseBody List<BitacoraOperacionesVO> obtenerLog(@RequestParam("idOrdenCrims") Long idOrdenCrims) {
		return findAllOrdenesService.obtenerLog(idOrdenCrims);

	}
	
	@RequestMapping(value = "/obtenerListaComentarios", method = RequestMethod.POST)
	public @ResponseBody List<ComentariosMejorEjecucionVO> obtenerListaComentarios(@RequestBody  Long idOrdenCrims) {

		LOGGER.info("obtenerListaComentarios orden: "+ idOrdenCrims);

		return findAllOrdenesService.obtenerListaComentarioMejorEjecucion(idOrdenCrims);

	}
	
	@RequestMapping(value = "/obtenerListaArchivos", method = RequestMethod.POST)
	public @ResponseBody List<ArchivoMejorEjecucionVO> obtenerListaArchivos(@RequestBody   Long idOrdenCrims) {

		LOGGER.info("obtenerListaArchivos orden: " + idOrdenCrims);

		return findAllOrdenesService.obtenerListaArchivosMejorEjecucion(idOrdenCrims);

	}
	
	@RequestMapping(value = "/obtenerListaLogs", method = RequestMethod.POST)
	public @ResponseBody List<BitacoraOperacionesVO> obtenerListaLogs(@RequestBody   Long idOrdenCrims) {

		LOGGER.info("obtenerListaLogs orden: " + idOrdenCrims);

		return findAllOrdenesService.obtenerLog(idOrdenCrims);

	}

}
