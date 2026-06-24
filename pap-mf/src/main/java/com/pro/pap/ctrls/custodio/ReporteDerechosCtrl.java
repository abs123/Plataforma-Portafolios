package com.pro.pap.ctrls.custodio;

import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.base.service.BitacoraActividadService;
import com.pro.calculadoras.service.CustodioService;
import com.pro.calculadoras.vo.DerechosAplicadosVO;
import com.pro.paneldeusuarios.service.UsuarioService;
import com.pro.pap.ctrls.utils.ExcelExportUtils;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

/*
 **
 * @author Hugo Islas
 *
 */

@Controller
public class ReporteDerechosCtrl {
	
	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private PortafolioService portafolioService;
	
	@Autowired
	private CustodioService custodioService;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;

	private static final Logger LOGGER = LoggerFactory.getLogger(ReporteDerechosCtrl.class);			

	@RequestMapping("/reporteDerechos")
	public String reporteDerechos() throws Exception {
		return "custodio/reporteDerechos";
	}	
	
	@RequestMapping("/reporteDerechosNew")
	public String reporteDerechosNew() throws Exception {
		return "custodio/reporteDerechosNew";
	}	

	@RequestMapping(value = "/getReporteDerechos" )	
	public @ResponseBody Map<String, Object> getReporteDerechos(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO,  HttpSession session) {
		Map<String, Object> respuesta = new HashMap<String, Object>();
		LOGGER.info("fechaInicial:" + portafolioMovimientoVO.getFechaInicial());
		LOGGER.info("fechaFinal:" + portafolioMovimientoVO.getFechaFinal());
		
		//TODO 
		bitacoraActividadesService.insertaBitacoraActividadDespues(37, null, null);
		
		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
		LOGGER.info("usuarioCustodio: " + 	usuarioCustodio ); 

		List<DerechosAplicadosVO> portafolioCustodio  = new ArrayList<DerechosAplicadosVO>();

		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);
		
		for(Portafolio portafolio:portafolios){
			
			List<DerechosAplicadosVO> lista = custodioService.getListaDerechos(portafolioMovimientoVO.getFechaInicial(), portafolioMovimientoVO.getFechaFinal(), portafolio, usuarioCustodio);
			if(lista != null && lista.size() > 0){
				DerechosAplicadosVO derechosAplicadosVO = new DerechosAplicadosVO();
				derechosAplicadosVO.setDerecho(portafolio.getCveCustodio());
				portafolioCustodio.add(derechosAplicadosVO);
				portafolioCustodio.addAll(lista);
			
			}
		}


		respuesta.put("data", portafolioCustodio);
		respuesta.put("total_count", portafolioCustodio.size());

		return respuesta;
	}


	@RequestMapping(value="/getReporteDerechosExcel", method = RequestMethod.POST)
	public void getReporteDerechosExcel(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO, HttpServletResponse response,  HttpSession session) throws Exception{
		OutputStream os = response.getOutputStream();
		response.setContentType("application/octet-stream");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		response.setHeader("Content-Disposition", "attachment; filename=\"ReporteDerechos-" + sdf.format(portafolioMovimientoVO.getFechaInicial())
		+ "-" + sdf.format(portafolioMovimientoVO.getFechaFinal()) + ".xlsx\"");

		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);

		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
		LOGGER.info("usuarioCustodio" + 	usuarioCustodio ); 	

		
		ExcelExportUtils exporter = new ExcelExportUtils();
		exporter.setHeaderColor((short)22);
		Workbook wb = new XSSFWorkbook();
		byte[] xlsfile = null;

		for(Portafolio portafolio:portafolios){
			LOGGER.info("Consulta por cve custodio " + portafolio.getCveCustodio());
			List<DerechosAplicadosVO> derechos  = custodioService.getListaDerechos(portafolioMovimientoVO.getFechaInicial(), portafolioMovimientoVO.getFechaFinal(), portafolio, usuarioCustodio);
			xlsfile =  exporter.transformListOfObject2ExcelFile(wb, 
					
					new String[]{"Derecho","Cuenta","Emisora - Serie","Nva Emisora - Serie","Cupon","Nvo Cupon", "Posicion",      "Nva Posicion",  "Precio",       "Razon",    "Importe Bruto", "Premio",   "Importe Neto", "Impuesto", "% Posicion",        "Acci Nuevas", "Ex Cupon",     "Liquidacion"},  
					new String[]{"derecho","cuenta","emisoraSerie",   "nuevaEmisoraSerie",  "cupon","nuevoCupon","posicion",      "nuevaPosicion", "precio",       "razon",    "importeBruto",  "premio",   "importeNeto",  "impuesto", "porcientoPosicion", "acciones",    "fechaArchivo", "liquidacion"},
					new String[]{"",       "",      "",               "",                   "",     "",          "#,##0",         "#,##0",         "#,##0.000000", "#,##0.00", "#,##0.00",      "#,##0.00", "#,##0.00",     "#,##0.00", "#,##0.00",          "",             "yyyy/MM/dd",  "yyyy/MM/dd"},
					derechos,
					portafolio.getCveCustodio()
					);	
		}
		wb.close();

		os.write(xlsfile);
		os.close();
	}


}
