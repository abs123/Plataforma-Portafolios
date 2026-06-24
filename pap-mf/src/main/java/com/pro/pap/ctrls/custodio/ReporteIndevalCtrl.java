package com.pro.pap.ctrls.custodio;

import java.io.OutputStream;
import java.net.URL;
import java.text.ParseException;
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

import com.pro.base.LoadProperties;
import com.pro.base.service.BitacoraActividadService;
import com.pro.paneldeusuarios.service.UsuarioService;
import com.pro.pap.ctrls.utils.ExcelExportUtils;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.mercados.service.impl.HeaderToken;
import com.pro.pap.mercados.service.ws.reporte.indeval.servicios.interfaces.ReporteIndeval;
import com.pro.pap.mercados.service.ws.reporte.indeval.servicios.interfaces.ReporteIndevalPortType;
import com.pro.pap.mercados.service.ws.reporte.indeval.servicios.pojo.ArrayOfRepIndevalPOJO;
import com.pro.pap.mercados.service.ws.reporte.indeval.servicios.pojo.RepIndevalPOJO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

/*
 **
 * @author Hugo Islas
 *
 */

@Controller
public class ReporteIndevalCtrl {
	
	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private PortafolioService portafolioService;

	@Autowired
	private LoadProperties loadProperties;
	
	@Autowired
	private HeaderToken headerToken;
	
	@Autowired
	private BitacoraActividadService  bitacoraActividadesService;

	private static final Logger LOGGER = LoggerFactory.getLogger(ReporteIndevalCtrl.class);			

	@RequestMapping("/reporteIndeval")
	public String reporteOperacionesValores() throws Exception {
		return "custodio/reporteIndeval";
	}	
	
	@RequestMapping("/reporteIndevalNew")
	public String reporteOperacionesValoresNew() throws Exception {
		return "custodio/reporteIndevalNew";
	}

	@RequestMapping(value = "/getReporteIndeval" )	
	public @ResponseBody Map<String, Object> getReporteEstimados(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO,  HttpSession session) {
		Map<String, Object> respuesta = new HashMap<String, Object>();
		List<PortafolioMovimientoVO> listaReporteOperacionVO =  new ArrayList<PortafolioMovimientoVO>();
		bitacoraActividadesService.insertaBitacoraActividadDespues(37, null, null);
		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);
		
		
		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

		for(Portafolio p:portafolios){
			LOGGER.info(" consulta por cve custodio " + p.getCveCustodio());
			List<PortafolioMovimientoVO> lista = this.getReporte(portafolioMovimientoVO, p,usuarioCustodio);
			if(lista != null && lista.size() > 0){
				PortafolioMovimientoVO porta = new PortafolioMovimientoVO();
				porta.setCuenta(Integer.parseInt(p.getCveCustodio()));
				listaReporteOperacionVO.add(porta);
				listaReporteOperacionVO.addAll(lista);
			}
		}

		respuesta.put("data", listaReporteOperacionVO);
		respuesta.put("total_count", listaReporteOperacionVO.size());

		return respuesta;
	}

	@RequestMapping(value="/getReporteIndevalExcel", method = RequestMethod.POST)
	public void getReporteIndevalExcel(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO, HttpServletResponse response,  HttpSession session) throws Exception{
		OutputStream os = response.getOutputStream();
		response.setContentType("application/octet-stream");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		response.setHeader("Content-Disposition", "attachment; filename=\"ReportePosicion-" + sdf.format(portafolioMovimientoVO.getFechaFinal()) + ".xlsx\"");

		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);
		

		ExcelExportUtils exporter = new ExcelExportUtils();
		exporter.setHeaderColor((short)22);
		Workbook wb = new XSSFWorkbook();
		byte[] xlsfile = null;

		for(Portafolio p:portafolios){
			List<PortafolioMovimientoVO> operaciones =  this.getReporte(portafolioMovimientoVO, p,usuarioCustodio);
			xlsfile =  exporter.transformListOfObject2ExcelFile(wb,
					new String[]{"Cuenta", "T.V",       "Emisora", "Serie", "Cupon", "Isin", "Boveda", "Posicion",  "Disponible",  "No Disponoble", "Valor Nominal", "Valuacion", "Fecha Reporte"},  
					new String[]{"cuenta", "tipoValor", "emisora", "serie", "cupon", "isin", "boveda", "posicion",  "disponible",  "noDisponoble",  "valorNominal",  "valuacion", "fechaReporte"},
					new String[]{"",       "",          "",        "",      "",      "",     "",       "#,##0",     "#,##0",       "#,##0",         "#,##0.00",      "#,##0.00",  "yyyy/MM/dd"},
					operaciones,
					p.getCveCustodio()
					);
		}
		wb.close();

		os.write(xlsfile);
		os.close();
	}

	private List<PortafolioMovimientoVO> getReporte(PortafolioMovimientoVO portafolioMovimientoVO, Portafolio p, String usuarioCustodio){
		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		try {
			ReporteIndevalPortType reportesPortType = new 
					ReporteIndeval(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.reporte.indeval")) )
					.getReporteIndevalHttpPort();

			headerToken.setToken(reportesPortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.reporte.indeval")),
					usuarioCustodio,
					p.getCveCustodio(), //cliente 
					sdf.format(portafolioMovimientoVO.getFechaInicial()), 
					usuarioCustodio // usuario custodio  
					);

			ArrayOfRepIndevalPOJO reporte = reportesPortType.getReporteIndeval(
					p.getCveCustodio(), //cliente 
					sdf.format(portafolioMovimientoVO.getFechaInicial()), 
					usuarioCustodio // usuario custodio 
					);

			if(reporte != null){
				listaReporteOperacionVO.addAll(this.getOperaciones(reporte));

			}
		} catch (Exception e){
			e.printStackTrace();
		}
		return listaReporteOperacionVO;
	}

	private List<PortafolioMovimientoVO> getOperaciones(ArrayOfRepIndevalPOJO operaciones) throws ParseException{
		List<PortafolioMovimientoVO> lista = new ArrayList<PortafolioMovimientoVO>();
		List<RepIndevalPOJO> listaRepOpValoresPOJO = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		if(operaciones != null && operaciones.getRepIndevalPOJO() != null && !operaciones.getRepIndevalPOJO().isEmpty()){
			listaRepOpValoresPOJO = operaciones.getRepIndevalPOJO();
			for(RepIndevalPOJO rrepOpOperacionPOJO : listaRepOpValoresPOJO){
				PortafolioMovimientoVO pm = new PortafolioMovimientoVO();

				pm.setCuenta(Integer.valueOf(rrepOpOperacionPOJO.getCUENTA().getValue()));
				pm.setTipoValor(rrepOpOperacionPOJO.getTIPOVALOR().getValue());
				pm.setEmisora(rrepOpOperacionPOJO.getEMISORA().getValue());
				pm.setSerie(rrepOpOperacionPOJO.getSERIE().getValue());
				pm.setCupon(rrepOpOperacionPOJO.getCUPON().getValue());
				pm.setIsin(rrepOpOperacionPOJO.getISIN().getValue());
				pm.setBoveda(rrepOpOperacionPOJO.getBOVEDA().getValue());
				pm.setPosicion(rrepOpOperacionPOJO.getPOSICION().getValue());
				pm.setDisponible(rrepOpOperacionPOJO.getDISPONIBLE().getValue());
				pm.setNoDisponoble(rrepOpOperacionPOJO.getNODISPONIBLE().getValue());
				pm.setValorNominal(rrepOpOperacionPOJO.getVALORNOMINAL().getValue());
				pm.setValuacion(rrepOpOperacionPOJO.getVALUACION().getValue());
				pm.setFechaReporte(sdf.parse(rrepOpOperacionPOJO.getFECHAREPORTE().toString().substring(0, 10)));

				lista.add(pm);
			}
		}
		return lista;
	}


}
