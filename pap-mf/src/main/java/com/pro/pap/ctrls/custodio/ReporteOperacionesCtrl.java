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
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.ArrayOfRepOpOperacionPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.ArrayOfRepOperacionPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.RepOpOperacionPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.RepOperacionPOJO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

/*
 **
 * @author Hugo Islas
 *
 */

@Controller
public class ReporteOperacionesCtrl {
	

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

	private static final Logger LOGGER = LoggerFactory.getLogger(ReporteOperacionesCtrl.class);			

	@RequestMapping("/reporteOperaciones")
	public String reporteOperaciones() throws Exception {
		return "custodio/reporteOperaciones";
	}		

	@RequestMapping("/reporteOperacionesNew")
	public String reporteOperacionesNew() throws Exception {
		return "custodio/reporteOperacionesNew";
	}		

	
	@RequestMapping(value = "/getReporteOperaciones" )	
	public @ResponseBody Map<String, Object> getReporteOperaciones(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO,  HttpSession session) {
		Map<String, Object> respuesta = new HashMap<String, Object>();
		bitacoraActividadesService.insertaBitacoraActividadDespues(37, null, null);
		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();
		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);

		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
		
		
		for(Portafolio p:portafolios){
			List<PortafolioMovimientoVO> todas =  this.getReporte(portafolioMovimientoVO, p,usuarioCustodio);
			for(PortafolioMovimientoVO porta:todas){
				if(porta.getOperaciones() != null && porta.getOperaciones().size() > 2){
					porta.getOperaciones().remove(porta.getOperaciones().size()-1);
					porta.getOperaciones().remove(porta.getOperaciones().size()-1);
					listaReporteOperacionVO.addAll(todas);
				}
			}
		}

		respuesta.put("data", listaReporteOperacionVO);
		respuesta.put("total_count", listaReporteOperacionVO.size());

		return respuesta;
	}


	@RequestMapping(value="/getReporteOperacionExcel", method = RequestMethod.POST)
	public void getReporteOperacionExcel(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO, HttpServletResponse response,  HttpSession session) throws Exception{
		OutputStream os = response.getOutputStream();
		response.setContentType("application/octet-stream");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		response.setHeader("Content-Disposition", "attachment; filename=\"ReportePosicion-" + sdf.format(portafolioMovimientoVO.getFechaFinal()) + ".xlsx\"");

		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
		
		List<PortafolioMovimientoVO> operaciones =  new ArrayList<PortafolioMovimientoVO>();

		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);
		

		ExcelExportUtils exporter = new ExcelExportUtils();
		exporter.setHeaderColor((short)22);
		Workbook wb = new XSSFWorkbook();
		byte[] xlsfile = null;

		for(Portafolio p:portafolios){
			List<PortafolioMovimientoVO> todas =  this.getReporte(portafolioMovimientoVO, p,usuarioCustodio);
			operaciones =  new ArrayList<PortafolioMovimientoVO>();
			for(PortafolioMovimientoVO porta:todas){
				operaciones.addAll(porta.getOperaciones());
			}

			xlsfile =  exporter.transformListOfObject2ExcelFile(wb,
					new String[]{"Nombre Fiscal", "Cuenta",         "Liquidacion",      "Instruccion", "T.V",       "Emisora", "Serie", "Cupon",     "Titulos", "Isin", "Precio",         "Cargo",        "Abono",        "Saldo",    "Plazo", "Vencimiento",      "Tasa",     "Contraparte", "Folio",         "Referencia", "Movimiento", "Capturo",                  "Envio"},  
					new String[]{"nombreFiscal",  "cuentaEfectivo", "fechaLiquidacion", "operacion",   "tipoValor", "emisora", "serie", "tasaCupon", "titulos", "isin", "precioLimpio",   "importeCargo", "importeAbono", "saldo",    "plazo", "fechaVencimiento", "tasa",     "contraparte", "folioCustodio", "referencia", "movimiento", "nombreUsuarioSolicitante", "nombreUsuarioModificacion"},
					new String[]{"",              "",               "yyyy/MM/dd",       "",            "",          "",        "",      "#,##0",     "#,##0",   "",     "#,##0.00000000", "#,##0.00",     "#,##0.00",     "#,##0.00", "",      "yyyy/MM/dd",       "#,##0.00", "",            "",              "",           "",           "",                         ""},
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
					ConsultaReporteOperacionesService(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.reporte.operaciones")) )
					.getConsultaReporteOperacionesServiceHttpPort();

			headerToken.setToken(consultaReporteOperacionesServicePortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.reporte.operaciones")),
					usuarioCustodio,
					p.getClienteCustodio(), //cliente 
					"-1", 
					sdf.format(portafolioMovimientoVO.getFechaInicial()), //fechaInicial
					sdf.format(portafolioMovimientoVO.getFechaFinal()), //fechaFinal
					usuarioCustodio // usuario custodio 
					);

			ArrayOfRepOperacionPOJO arrayOfRepOperacionPOJO = consultaReporteOperacionesServicePortType.getReporteOperaciones(
					p.getClienteCustodio(), //cliente 
					-1, 
					sdf.format(portafolioMovimientoVO.getFechaInicial()), //fechaInicial
					sdf.format(portafolioMovimientoVO.getFechaFinal()), //fechaFinal
					usuarioCustodio// usuario custodio 
					);

			if(arrayOfRepOperacionPOJO != null){
				List<RepOperacionPOJO> listaRepOperacionPOJO = arrayOfRepOperacionPOJO.getRepOperacionPOJO(); 
				for(RepOperacionPOJO repOperacionPOJO:listaRepOperacionPOJO){
					PortafolioMovimientoVO rm = new PortafolioMovimientoVO();
					rm.setAdeudoTotal(repOperacionPOJO.getAdeudoTotal().getValue());
					rm.setCobranza(repOperacionPOJO.getCobranza().getValue());
					rm.setCuentaEfectivo(repOperacionPOJO.getCUENTAEFECTIVO().getValue());
					rm.setNombreFiscal(repOperacionPOJO.getNOMBREFISCAL().getValue());
					rm.setSaldoInicial(repOperacionPOJO.getSaldoInicial().getValue());
					rm.setSaldoMesActual(repOperacionPOJO.getSaldoMesActual().getValue());
					rm.setSaldoMesAnterior(repOperacionPOJO.getSaldoMesAnterior().getValue());
					rm.setTotalAbonos(repOperacionPOJO.getTotalAbonos().getValue());
					rm.setTotalCargos(repOperacionPOJO.getTotalCargos().getValue());
					rm.setTotalSaldoBalance(repOperacionPOJO.getTotalSaldoBalance().getValue());

					if(repOperacionPOJO.getOperaciones().getValue().getRepOpOperacionPOJO().size() > 0 ){
						rm.setOperaciones(this.getOperaciones(repOperacionPOJO.getOperaciones().getValue(), rm));

						LOGGER.info( "Contrato = " + -1 + "Clienete = " + p.getClienteCustodio());
						listaReporteOperacionVO.add(rm);
					}
				}
			}
		} catch (Exception e){
			e.printStackTrace();
		}
		return listaReporteOperacionVO;
	}

	private List<PortafolioMovimientoVO> getOperaciones(ArrayOfRepOpOperacionPOJO operaciones, PortafolioMovimientoVO porta) throws ParseException{
		List<PortafolioMovimientoVO> lista = new ArrayList<PortafolioMovimientoVO>();
		List<RepOpOperacionPOJO> repOpOperacionPOJO = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Double saldo = porta.getSaldoInicial() == null ? 0 : porta.getSaldoInicial();
		Double saldoInicial = porta.getSaldoInicial() == null ? 0 : porta.getSaldoInicial();

		if(operaciones != null && operaciones.getRepOpOperacionPOJO() != null && !operaciones.getRepOpOperacionPOJO().isEmpty()){
			repOpOperacionPOJO = operaciones.getRepOpOperacionPOJO();
			for(RepOpOperacionPOJO rrepOpOperacionPOJO : repOpOperacionPOJO){
				PortafolioMovimientoVO pm = new PortafolioMovimientoVO();

				pm.setContraparte(rrepOpOperacionPOJO.getCONTRAPARTE().getValue());
				pm.setCuentaEfectivo(rrepOpOperacionPOJO.getCUENTAEFECTIVO().getValue());
				pm.setTasaCupon(Double.valueOf(rrepOpOperacionPOJO.getCUPON().getValue().toString()));
				pm.setOperacion(rrepOpOperacionPOJO.getDESCOPERACION().getValue());
				pm.setEmisora(rrepOpOperacionPOJO.getEMISORA().getValue());

				pm.setFechaLiquidacion(sdf.parse(rrepOpOperacionPOJO.getFECHADELIQUIDACION().toString().substring(0, 10)));
				pm.setFechaVencimiento(sdf.parse(rrepOpOperacionPOJO.getFECHADEVENCIMIENTO().toString().substring(0, 10)));

				pm.setFolioCustodio(rrepOpOperacionPOJO.getFOLIOCONTROL().getValue());

				pm.setImporteAbono(rrepOpOperacionPOJO.getIMPORTEABONO().getValue());
				pm.setImporteCargo(rrepOpOperacionPOJO.getIMPORTECARGO().getValue());
				pm.setMovimiento(pm.getImporteAbono() == null ? "CARGO" : "ABONO");
				pm.setSaldo(pm.getImporteAbono() == null ? saldo - pm.getImporteCargo() : saldo + pm.getImporteAbono());
				saldo = pm.getSaldo();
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

				lista.add(pm);
			}
			porta.setSaldoFinal(saldo);
			if(lista.size() > 0){
				PortafolioMovimientoVO pm = new PortafolioMovimientoVO();
				pm.setOperacion("");
				lista.add(pm);

				pm = new PortafolioMovimientoVO();
				pm.setOperacion("Saldo inicial");
				pm.setSaldo(saldoInicial);
				lista.add(pm);
				pm = new PortafolioMovimientoVO();
				pm.setOperacion("Saldo final");
				pm.setSaldo(saldo);
				lista.add(pm);
			}
		}
		return lista;
	}



}
