package com.pro.pap.ctrls.custodio;

import java.io.OutputStream;
import java.net.URL;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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
import com.pro.paneldeusuarios.service.UsuarioService;
import com.pro.pap.ctrls.utils.ExcelExportUtils;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.mercados.service.impl.HeaderToken;
import com.pro.pap.mercados.service.ws.reporte.posicion.servicios.Reportes;
import com.pro.pap.mercados.service.ws.reporte.posicion.servicios.ReportesPortType;
import com.pro.pap.mercados.util.FechaUtils;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

/*
 **
 * @author Hugo Islas
 *
 */

@Controller
public class ReportePosicionCtrl {
	
	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private LoadProperties loadProperties;

	@Autowired
	private PortafolioService portafolioService;
	
	@Autowired
	private HeaderToken headerToken;

	private static final Logger LOGGER = LoggerFactory.getLogger(ReportePosicionCtrl.class);			

	@Autowired
	private PapParametrosSistemaService papParametrosSistemaService;

	@RequestMapping("/reportePosicion")
	public String reporteOperacionesValores() throws Exception {
		return "custodio/reportePosicion";
	}	
	
	@RequestMapping("/reportePosicionNew")
	public String reporteOperacionesValoresNew() throws Exception {
		return "custodio/reportePosicionNew";
	}	


	@RequestMapping("/getFechasPosicion")
	public @ResponseBody List<PortafolioMovimientoVO> getFechasPosicion() throws Exception {

		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();

		Date fechaSistema = papParametrosSistemaService.getFechaSistema();
		for(int i=0; i<5; i++){
			PortafolioMovimientoVO movimientoVO = new PortafolioMovimientoVO();
			movimientoVO.setFechaInicial(fechaSistema);
			movimientoVO.setPlazo(i);
			SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
			LOGGER.info(i + " - " + sdf.format(fechaSistema));
			listaReporteOperacionVO.add(movimientoVO);
			fechaSistema = FechaUtils.getFechaDiaAnterior(fechaSistema);
		}

		return listaReporteOperacionVO;
	}		

	@RequestMapping(value = "/getReportePosicionAnt" )	
	public @ResponseBody Map<String, Object> getReportePosicionAnt(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO,  HttpSession session) {
		Map<String, Object> respuesta = new HashMap<String, Object>();
		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();

		
		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
				
		Portafolio p = new Portafolio();
		p.setCveCustodio(portafolioMovimientoVO.getClaveCustodio().toString());

		List<PortafolioMovimientoVO> lista = this.getLitaPosiciones(portafolioMovimientoVO, p,usuarioCustodio);
		if(lista != null && lista.size() > 0){
			listaReporteOperacionVO.addAll(lista);
		}

		respuesta.put("data", listaReporteOperacionVO);
		respuesta.put("total_count", listaReporteOperacionVO.size());

		return respuesta;
	}

	@RequestMapping(value="/getReportePosicionExcelAnt", method = RequestMethod.POST)
	public void getReportePosicionExcelAnt(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO, HttpServletResponse response,  HttpSession session) throws Exception{
		OutputStream os = response.getOutputStream();
		response.setContentType("application/octet-stream");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		response.setHeader("Content-Disposition", "attachment; filename=\"ReportePosicion-" + sdf.format(portafolioMovimientoVO.getFechaFinal()) + ".xlsx\"");

		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);
		

		ExcelExportUtils exporter = new ExcelExportUtils();
		exporter.setHeaderColor((short)22);
		Workbook wb = new XSSFWorkbook();
		byte[] xlsfile = null;

		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

		for(Portafolio p:portafolios){
			List<PortafolioMovimientoVO> posiciones  = this.getLitaPosiciones(portafolioMovimientoVO, p,usuarioCustodio);
			xlsfile =  exporter.transformListOfObject2ExcelFile(wb, 
					new String[]{"Contrato", "T.V",       "Emisora", "Serie", "Cupon",     "Isin", "Fecha Amortizacion", "Titulos", "Precio",         "Fecha Liquidacion", "Valuacion"},  
					new String[]{"contrato", "tipoValor", "emisora", "serie", "tasaCupon", "isin", "fechaOperacion",     "titulos", "precioLimpio",   "fechaLiquidacion",  "monto"},
					new String[]{"",         "",          "",        "",      "",          "",     "yyyy/MM/dd",         "#,##0",   "#,##0.00000000", "yyyy/MM/dd",        "#,##0.00"},
					posiciones,
					p.getCveCustodio()
					);
		}
		wb.close();

		os.write(xlsfile);
		os.close();
	}

	private List<PortafolioMovimientoVO> getLitaPosiciones(PortafolioMovimientoVO portafolioMovimientoVO, Portafolio p,String usuarioCustodio){
		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();

		try {
			ReportesPortType reportesPortType = new 
					Reportes(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.reporte.posicion")) )
					.getReportesHttpPort();

			headerToken.setToken(reportesPortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.reporte.posicion")),
					usuarioCustodio,
					p.getCveCustodio(), //cliente 
					String.valueOf(portafolioMovimientoVO.getPlazo()), //dias hacia atras
					usuarioCustodio // usuario custodio 
					);

			String operaciones = reportesPortType.reportePosicion(
					p.getCveCustodio(), //cliente 
					portafolioMovimientoVO.getPlazo(), //dias hacia atras
					usuarioCustodio // usuario custodio 
					);
			if(operaciones != null && operaciones.length() > 0)
				listaReporteOperacionVO.addAll(this.getOperaciones(operaciones, Integer.parseInt(p.getCveCustodio())));

		} catch (Exception e){
			e.printStackTrace();
		}

		return listaReporteOperacionVO;
	}

	private List<PortafolioMovimientoVO> getOperaciones(String operaciones, Integer contrato) throws ParseException{
		List<PortafolioMovimientoVO> lista = new ArrayList<PortafolioMovimientoVO>();
		SimpleDateFormat sdf = new SimpleDateFormat("ddMMyy");
		String[] lineas = operaciones.split("\\r"); 
		for(int x = 1; x < lineas.length - 1; x++){
			String linea = lineas[x];
			String[] datos = linea.replaceAll("\\{", "").replaceAll("\\}", ":").split(":");

			PortafolioMovimientoVO pm = new PortafolioMovimientoVO();

			pm.setContrato(contrato);

			pm.setTipoValor(datos[1]);
			pm.setEmisora(datos[2]);
			pm.setSerie(datos[3]);
			pm.setTasaCupon(datos[4] != null ? Double.parseDouble(datos[4]) : 0d);
			pm.setIsin(datos[5]);
			pm.setTitulos(datos[6] != null ? Double.parseDouble(datos[6]) : 0d);
			pm.setPrecioLimpio(datos[7] != null ? Double.parseDouble(datos[7]) : 0d);

			pm.setFechaLiquidacion(datos[9] != null && !datos[9].equals("") ? sdf.parse(datos[9]) : null);
			pm.setFechaOperacion(datos[10] != null && !datos[10].equals("") ? sdf.parse(datos[10]) : null);
			pm.setMonto(datos[11] != null ? Double.parseDouble(datos[11]) : 0d);

			lista.add(pm);
		}
		//		for(String linea:lineas){
		//			if(linea != null){
		//				String[] cadenas = linea.replaceAll("\\{", "").split("\\}");
		//				if(cadenas != null && cadenas.length == 2){	
		//					String[] datos1 = cadenas[0].split(":");
		//					String[] datos2 = cadenas[1].split(":");
		//
		//					PortafolioMovimientoVO pm = new PortafolioMovimientoVO();
		//
		//					pm.setContrato(contrato);
		//					if(datos1[0] != null && datos1[0].equals("3A")){
		//						pm.setTipoValor(datos1[1]);
		//						pm.setEmisora(datos1[2]);
		//						pm.setSerie(datos1[3]);
		//						pm.setTasaCupon(datos1[4] != null ? Double.parseDouble(datos1[4]) : 0d);
		//						pm.setIsin(datos1[5]);
		//						pm.setTitulos(datos1[6] != null ? Double.parseDouble(datos1[6]) : 0d);
		//						pm.setPrecioLimpio(datos1[7] != null ? Double.parseDouble(datos1[7]) : 0d);
		//					}
		//					if(datos2[0] != null && datos2[0].equals("3CP")){
		//						pm.setFechaLiquidacion(datos2[1] != null && !datos2[1].equals("") ? sdf.parse(datos2[1]) : null);
		//						pm.setFechaOperacion(datos2[2] != null && !datos2[2].equals("") ? sdf.parse(datos2[2]) : null);
		//						pm.setMonto(datos2[3] != null ? Double.parseDouble(datos2[3]) : 0d);
		//					}
		//					lista.add(pm);
		//				}
		//			}
		//		}

		return lista;
	}



}
