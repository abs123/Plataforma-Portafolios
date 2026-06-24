package com.pro.pap.ctrls.custodio;

import java.io.OutputStream;
import java.net.URL;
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
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.interfaces.ConsultaReporteOperacionesService;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.interfaces.ConsultaReporteOperacionesServicePortType;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.ArrayOfRepOpFechaValorPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.RepOpFechaValorPOJO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

/*
 **
 * @author Hugo Islas
 *
 */

@Controller
public class ReporteFechaValorCtrl {
	
	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private PortafolioService portafolioService;

	@Autowired
	private LoadProperties loadProperties;
	
	@Autowired
	private HeaderToken headerToken;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;

	private static final Logger LOGGER = LoggerFactory.getLogger(ReporteFechaValorCtrl.class);			

	@RequestMapping("/reporteFechaValor")
	public String reporteFechaValor() throws Exception {
		return "custodio/reporteFechaValor";
	}	
	
	@RequestMapping("/reporteFechaValorNew")
	public String reporteFechaValorNew() throws Exception {
		return "custodio/reporteFechaValorNew";
	}	

	@RequestMapping(value = "/getReporteFechaValor" )	
	public @ResponseBody Map<String, Object> getReporteFechaValor(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO,  HttpSession session) {
		Map<String, Object> respuesta = new HashMap<String, Object>();
		bitacoraActividadesService.insertaBitacoraActividadDespues(37, null, null);
		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
		
		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>() ;
		
		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);
		
		portafolioMovimientoVO.setPlazo(portafolioMovimientoVO.getPlazo() != null ? portafolioMovimientoVO.getPlazo() : -1);
		for(Portafolio p:portafolios){
			listaReporteOperacionVO.addAll(this.getReporte(portafolioMovimientoVO, p,usuarioCustodio  ));
		}

		respuesta.put("data", listaReporteOperacionVO);
		respuesta.put("total_count", listaReporteOperacionVO.size());

		return respuesta;
	}

	@RequestMapping(value="/getReporteFechaValorExcel", method = RequestMethod.POST)
	public void getReporteFechaValorExcel(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO, HttpServletResponse response,  HttpSession session) throws Exception{
		OutputStream os = response.getOutputStream();
		response.setContentType("application/octet-stream");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		response.setHeader("Content-Disposition", "attachment; filename=\"ReportePosicion-" + sdf.format(portafolioMovimientoVO.getFechaFinal()) + ".xlsx\"");

		
		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
				

		ExcelExportUtils exporter = new ExcelExportUtils();
		exporter.setHeaderColor((short)22);
		Workbook wb = new XSSFWorkbook();
		byte[] xlsfile = null;

		List<PortafolioMovimientoVO> operaciones =  null;
		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);
		
		portafolioMovimientoVO.setPlazo(portafolioMovimientoVO.getPlazo() != null ? portafolioMovimientoVO.getPlazo() : -1);

		for(Portafolio p:portafolios){
			operaciones =  new ArrayList<PortafolioMovimientoVO>();
			List<PortafolioMovimientoVO> todas =  this.getReporte(portafolioMovimientoVO, p,usuarioCustodio);
			operaciones.addAll(todas);
			xlsfile =  exporter.transformListOfObject2ExcelFile(
					wb, 
					new String[]{"Folio",         "Fecha Operacion", "Fecha Liquidacion", "Instruccion",           "Contrato", "Emisora", "Serie", "Isin", "Titulos", "Monto",    "Plazo", "Tasa",           "Contraparte", "Estatus" },  
					new String[]{"folioCustodio", "fechaOperacion",  "fechaLiquidacion",  "tipoOperacionCustodio", "contrato", "emisora", "serie", "isin", "titulos", "monto",    "plazo", "tasa",           "contraparte", "status"},
					new String[]{"",              "yyyy/MM/dd",      "yyyy/MM/dd",        "",                      "",         "",        "",      "",     "#,##0",   "#,##0.00", "",      "#,##0.0000", "",            ""},
					operaciones,
					p.getCveCustodio()
					);
		}

		wb.close();
		
		os.write(xlsfile);
		os.close();
	}


	@RequestMapping("/getIndicadorReporteFechaValor")
	public @ResponseBody List<PortafolioMovimientoVO> getIndicadorReporteFechaValor() throws Exception {

		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();


			PortafolioMovimientoVO movimientoVO = new PortafolioMovimientoVO();
			movimientoVO.setDescripcion("POSTERIOR");
			movimientoVO.setPlazo(-1);
			listaReporteOperacionVO.add(movimientoVO);
			
			movimientoVO = new PortafolioMovimientoVO();
			movimientoVO.setDescripcion("24 HRS");
			movimientoVO.setPlazo(1);
			listaReporteOperacionVO.add(movimientoVO);
			
			movimientoVO = new PortafolioMovimientoVO();
			movimientoVO.setDescripcion("48 HRS");
			movimientoVO.setPlazo(2);
			listaReporteOperacionVO.add(movimientoVO);
			
			movimientoVO = new PortafolioMovimientoVO();
			movimientoVO.setDescripcion("72 HRS");
			movimientoVO.setPlazo(3);
			listaReporteOperacionVO.add(movimientoVO);
			
			movimientoVO = new PortafolioMovimientoVO();
			movimientoVO.setDescripcion("96 HRS");
			movimientoVO.setPlazo(4);
			listaReporteOperacionVO.add(movimientoVO);
		

		return listaReporteOperacionVO;
	}	
	
	private List<PortafolioMovimientoVO> getReporte(PortafolioMovimientoVO portafolioMovimientoVO, Portafolio p, String usuarioCustodio){
		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		try {
			ConsultaReporteOperacionesServicePortType consultaReporteOperacionesServicePortType = new 
					ConsultaReporteOperacionesService(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.reporte.operaciones.valores")) )
					.getConsultaReporteOperacionesServiceHttpPort();

			headerToken.setToken(consultaReporteOperacionesServicePortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.reporte.operaciones.valores")),
					usuarioCustodio,
					p.getClienteCustodio(), //cliente 
					-1, //contrato
					-1, //contraparte
					portafolioMovimientoVO.getPlazo().toString(), //indicador
					usuarioCustodio // usuario custodio 
					);

			ArrayOfRepOpFechaValorPOJO arrayOfRepOpFechaValorPOJO = consultaReporteOperacionesServicePortType.getReporteFechaValor(
					p.getClienteCustodio(), //cliente 
					-1, //contrato
					-1, //contraparte
					portafolioMovimientoVO.getPlazo().toString(), //indicador
					usuarioCustodio // usuario custodio 
					);

			if(arrayOfRepOpFechaValorPOJO != null){
				List<RepOpFechaValorPOJO> listaRepOpFechaValorPOJO = arrayOfRepOpFechaValorPOJO.getRepOpFechaValorPOJO(); 
				for(RepOpFechaValorPOJO repOpFechaValorPOJO:listaRepOpFechaValorPOJO){

					PortafolioMovimientoVO pm = new PortafolioMovimientoVO();

					pm.setNombreFiscal(repOpFechaValorPOJO.getCONTRATO().getValue().toString());
					pm.setContraparte(repOpFechaValorPOJO.getCONTRAPARTE().getValue());
					pm.setContrato(repOpFechaValorPOJO.getCONTRATO().getValue());
					pm.setEmisora(repOpFechaValorPOJO.getEMISORA().getValue());

					pm.setStatus(repOpFechaValorPOJO.getESTATUS().getValue());
					
					pm.setFechaOperacion(sdf.parse(repOpFechaValorPOJO.getFECHADECONCERTACION().toString().substring(0, 10)));
					pm.setFechaLiquidacion(sdf.parse(repOpFechaValorPOJO.getFECHADELIQUIDACION().toString().substring(0, 10)));

					pm.setFolioCustodio(repOpFechaValorPOJO.getFOLIOCONTROL().getValue());

					pm.setIsin(repOpFechaValorPOJO.getISIN().getValue());
					pm.setMonto(repOpFechaValorPOJO.getMONTOEFECTIVO().getValue());
					pm.setPlazo(repOpFechaValorPOJO.getPLAZO().getValue());

					
					pm.setSerie(repOpFechaValorPOJO.getSERIE().getValue());
					pm.setTasa(repOpFechaValorPOJO.getTASA().getValue());
					pm.setTipoOperacionCustodio(repOpFechaValorPOJO.getTIPOOPERACION().getValue());
					pm.setTitulos(Double.valueOf(repOpFechaValorPOJO.getTITULOS().getValue().toString()));

					LOGGER.info( "Contrato = " + -1 + "Clienete = " + p.getClienteCustodio());
					


					listaReporteOperacionVO.add(pm);
				}
			}
		} catch (Exception e){
			e.printStackTrace();
		}
		LOGGER.info( "Registros de la lista: " +  listaReporteOperacionVO != null && !listaReporteOperacionVO.isEmpty()? "--Sin resultados-- " : " "+listaReporteOperacionVO.size());
		return listaReporteOperacionVO;
	}


}
