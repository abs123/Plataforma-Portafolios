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
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.interfaces.ConsultaReporteOperacionesService;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.interfaces.ConsultaReporteOperacionesServicePortType;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.ArrayOfRepOpValoresPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.ArrayOfRepValoresPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.RepOpValoresPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.RepValoresPOJO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

/*
 **
 * @author Hugo Islas
 *
 */

@Controller
public class ReporteOperacionesValoresCtrl {
	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private LoadProperties loadProperties;

	@Autowired
	private PortafolioService portafolioService;
	
	@Autowired
	private HeaderToken headerToken;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;

	private static final Logger LOGGER = LoggerFactory.getLogger(ReporteOperacionesValoresCtrl.class);			

	@RequestMapping("/reporteOperacionesValores")
	public String reporteOperacionesValores() throws Exception {
		return "custodio/reporteOperacionesValores";
	}		

	@RequestMapping("/reporteOperacionesValoresNew")
	public String reporteOperacionesValoresNew() throws Exception {
		return "custodio/reporteOperacionesValoresNew";
	}
	
	@RequestMapping(value = "/getReporteOperacionesValores" )	
	public @ResponseBody Map<String, Object> getReporteOperacionesValores(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO,  HttpSession session) {
		Map<String, Object> respuesta = new HashMap<String, Object>();
		bitacoraActividadesService.insertaBitacoraActividadDespues(37, null, null);
		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>() ;
		
		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);

		for(Portafolio p:portafolios){
			listaReporteOperacionVO.addAll(this.getReporte(portafolioMovimientoVO, p,usuarioCustodio));
		}

		respuesta.put("data", listaReporteOperacionVO);
		respuesta.put("total_count", listaReporteOperacionVO.size());

		return respuesta;
	}

	@RequestMapping(value="/getReporteOperacionValoresExcel", method = RequestMethod.POST)
	public void getReporteOperacionValoresExcel(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO, HttpServletResponse response,  HttpSession session) throws Exception{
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
		

		for(Portafolio p:portafolios){
			operaciones =  new ArrayList<PortafolioMovimientoVO>();
			List<PortafolioMovimientoVO> todas =  this.getReporte(portafolioMovimientoVO, p,usuarioCustodio);
			for(PortafolioMovimientoVO porta:todas){
				operaciones.addAll(porta.getOperaciones());
			}
			xlsfile =  exporter.transformListOfObject2ExcelFile(
					wb, 
					new String[]{"Fecha Liquidacion", "Operacion", "T.V",       "Emisora", "Serie", "Cupon", "Titulos", "Isin", "Precio",         "Importe",  "Plazo", "Vencimiento",      "Tasa",     "Contraparte", "Folio",         "Referencia", "Transaccion", "Usuario Captura",          "Fecha Captura",  "Usuario Autoriza",          "Fecha Autoriza", "Folio Indeval"},  
					new String[]{"fechaLiquidacion",  "operacion", "tipoValor", "emisora", "serie", "cupon", "titulos", "isin", "precioLimpio",   "monto",    "plazo", "fechaVencimiento", "tasa",     "contraparte", "folioCustodio", "referencia", "movimiento",  "nombreUsuarioSolicitante", "fechaOperacion", "nombreUsuarioModificacion", "fechaAutoriza",  "folioIndeval"},
					new String[]{"yyyy/MM/dd",        "",          "",          "",        "",      "#,##0", "#,##0",   "",     "#,##0.00000000", "#,##0.00", "#,##0", "yyyy/MM/dd",       "#,##0.00", "",            "",              "",           "",            "",                         "yyyy/MM/dd",     "",                          "yyyy/MM/dd",     ""},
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
			ConsultaReporteOperacionesServicePortType consultaReporteOperacionesServicePortType = new 
					ConsultaReporteOperacionesService(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.reporte.operaciones.valores")) )
					.getConsultaReporteOperacionesServiceHttpPort();

			headerToken.setToken(consultaReporteOperacionesServicePortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.reporte.operaciones.valores")),
					usuarioCustodio,
					p.getClienteCustodio(), //cliente 
					"-1", 
					sdf.format(portafolioMovimientoVO.getFechaInicial()), //fechaInicial
					sdf.format(portafolioMovimientoVO.getFechaFinal()), //fechaFinal
					usuarioCustodio // usuario custodio 
					);

			ArrayOfRepValoresPOJO arrayOfRepValoresPOJO = consultaReporteOperacionesServicePortType.getReporteOperacionesValores(
					p.getClienteCustodio(), //cliente 
					-1, 
					sdf.format(portafolioMovimientoVO.getFechaInicial()), //fechaInicial
					sdf.format(portafolioMovimientoVO.getFechaFinal()), //fechaFinal
					usuarioCustodio // usuario custodio 
					);

			if(arrayOfRepValoresPOJO != null){
				List<RepValoresPOJO> listaRepOperacionPOJO = arrayOfRepValoresPOJO.getRepValoresPOJO(); 
				for(RepValoresPOJO repEfectivoPOJO:listaRepOperacionPOJO){
					PortafolioMovimientoVO rm = new PortafolioMovimientoVO();

					rm.setNombreFiscal(repEfectivoPOJO.getNOMBREFISCAL().getValue());
					rm.setContrato(repEfectivoPOJO.getCONTRATO().getValue());
					rm.setOperaciones(this.getOperaciones(repEfectivoPOJO.getOperaciones().getValue()));


					LOGGER.info( "Contrato = " + -1 + "Clienete = " + p.getClienteCustodio());
					listaReporteOperacionVO.add(rm);
				}
			}
		} catch (Exception e){
			e.printStackTrace();
		}

		return listaReporteOperacionVO;
	}

	private List<PortafolioMovimientoVO> getOperaciones(ArrayOfRepOpValoresPOJO operaciones) throws ParseException{
		List<PortafolioMovimientoVO> lista = new ArrayList<PortafolioMovimientoVO>();
		List<RepOpValoresPOJO> listaRepOpValoresPOJO = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		if(operaciones != null && operaciones.getRepOpValoresPOJO() != null && !operaciones.getRepOpValoresPOJO().isEmpty()){
			listaRepOpValoresPOJO = operaciones.getRepOpValoresPOJO();
			for(RepOpValoresPOJO rrepOpOperacionPOJO : listaRepOpValoresPOJO){
				PortafolioMovimientoVO pm = new PortafolioMovimientoVO();

				pm.setContraparte(rrepOpOperacionPOJO.getCONTRAPARTE().getValue());
				pm.setClaveContraparte(rrepOpOperacionPOJO.getCLAVECONTRAPARTE().getValue());
				pm.setTasaCupon(Double.valueOf(rrepOpOperacionPOJO.getCUPON().getValue().toString()));
				pm.setCupon(rrepOpOperacionPOJO.getCUPON().getValue());
				pm.setOperacion(rrepOpOperacionPOJO.getDESCOPERACION().getValue());
				pm.setEmisora(rrepOpOperacionPOJO.getEMISORA().getValue());

				pm.setFechaLiquidacion(sdf.parse(rrepOpOperacionPOJO.getFECHADELIQUIDACION().toString().substring(0, 10)));
				pm.setFechaVencimiento(sdf.parse(rrepOpOperacionPOJO.getFECHADEVENCIMIENTO().toString().substring(0, 10)));
				pm.setFechaOperacion(sdf.parse(rrepOpOperacionPOJO.getFECHACAPTURA().toString().substring(0, 10)));

				pm.setMovimiento(rrepOpOperacionPOJO.getINDICADOR().getValue());
				pm.setMonto(rrepOpOperacionPOJO.getIMPORTE().getValue());
				pm.setFolioCustodio(rrepOpOperacionPOJO.getFOLIOCONTROL().getValue());

				pm.setIndicador(rrepOpOperacionPOJO.getINDICADOR().getValue());
				pm.setIsin(rrepOpOperacionPOJO.getISIN().getValue());
				pm.setNombreFiscal(rrepOpOperacionPOJO.getNOMBREFISCAL().getValue());
				pm.setPlazo(rrepOpOperacionPOJO.getPLAZO().getValue());

				pm.setPrecioLimpio(rrepOpOperacionPOJO.getPRECIOTITULO().getValue());
				
				pm.setReferencia(rrepOpOperacionPOJO.getREFERENCIA().getValue());
				pm.setSerie(rrepOpOperacionPOJO.getSERIE().getValue());
				pm.setTasa(rrepOpOperacionPOJO.getTASA().getValue());
				pm.setTipoValor(rrepOpOperacionPOJO.getTIPOVALOR().getValue());
				pm.setTitulos(Double.valueOf(rrepOpOperacionPOJO.getTITULOS().getValue().toString()));
				pm.setNombreUsuarioModificacion(rrepOpOperacionPOJO.getUSUARIOAUTORIZA().getValue());
				pm.setNombreUsuarioSolicitante(rrepOpOperacionPOJO.getUSUARIOCAPTURA().getValue());

				pm.setFolioIndeval(rrepOpOperacionPOJO.getFOLIOINDEVAL().getValue());
				pm.setContrato(rrepOpOperacionPOJO.getCONTRATO().getValue());
				pm.setCuentaEfectivo(rrepOpOperacionPOJO.getCONTRATO().getValue());
				pm.setNombreFiscal(rrepOpOperacionPOJO.getNOMBREFISCAL().getValue());
				if(rrepOpOperacionPOJO.getFECHAAUTORIZA() != null) 
					pm.setFechaAutoriza(sdf.parse(rrepOpOperacionPOJO.getFECHAAUTORIZA().toString().substring(0, 10)));
				pm.setDescripcionIng(rrepOpOperacionPOJO.getDESCOPERACIONING().getValue());

				lista.add(pm);
			}
		}
		return lista;
	}



}
