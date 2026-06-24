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
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.ArrayOfRepEfectivoPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.ArrayOfRepOpEfectivoPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.RepEfectivoPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.RepOpEfectivoPOJO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

/*
 **
 * @author Hugo Islas
 *
 */

@Controller
public class ReporteOperacionesEfectivoCtrl {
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
	
	private static final Logger LOGGER = LoggerFactory.getLogger(ReporteOperacionesEfectivoCtrl.class);			

	@RequestMapping("/reporteOperacionesEfectivo")
	public String reporteOperacioneEfectivo() throws Exception {
		return "custodio/reporteOperacionesEfectivo";
	}	
	
	@RequestMapping("/reporteOperacionesEfectivoNew")
	public String reporteOperacioneEfectivoNew() throws Exception {
		return "custodio/reporteOperacionesEfectivoNew";
	}	

	@RequestMapping(value = "/getReporteOperacionesEfectivo" )	
	public @ResponseBody Map<String, Object> getReporteOperacionesEfectivo(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO,  HttpSession session) {
		
		bitacoraActividadesService.insertaBitacoraActividadDespues(37,null,null);
		
		Map<String, Object> respuesta = new HashMap<String, Object>();

		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();
		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);
		
		for(Portafolio p:portafolios){
			LOGGER.info(" Consulta por " + p.getPortafolio());
			listaReporteOperacionVO.addAll(this.getReporte(portafolioMovimientoVO, p,usuarioCustodio));
		}

		respuesta.put("data", listaReporteOperacionVO);
		respuesta.put("total_count", listaReporteOperacionVO.size());

		return respuesta;
	}

	@RequestMapping(value="/getReporteOperacionesEfectivoExcel", method = RequestMethod.POST)
	public void getReporteOperacionesEfectivoExcel(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO, HttpServletResponse response,  HttpSession session) throws Exception{
		OutputStream os = response.getOutputStream();
		response.setContentType("application/octet-stream");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		response.setHeader("Content-Disposition", "attachment; filename=\"ReportePosicion-" + sdf.format(portafolioMovimientoVO.getFechaFinal()) + ".xlsx\"");

		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

		List<PortafolioMovimientoVO> opera =  null;
		PortafolioMovimientoVO portafolio = null;

		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);
		

		ExcelExportUtils exporter = new ExcelExportUtils();
		exporter.setHeaderColor((short)22);
		Workbook wb = new XSSFWorkbook();
		byte[] xlsfile = null;

		for(Portafolio p:portafolios){
			List<PortafolioMovimientoVO> todas =  this.getReporte(portafolioMovimientoVO, p,usuarioCustodio);
			opera =  new ArrayList<PortafolioMovimientoVO>();
			for(PortafolioMovimientoVO porta:todas){

				portafolio = new PortafolioMovimientoVO();
				portafolio.setOperacion("OPERACIONES");
				List<PortafolioMovimientoVO>  operacion = porta.getOperaciones();
				if(operacion != null && operacion.size() > 0){
					opera.add(portafolio);
					opera.addAll(operacion);
				}

				portafolio = new PortafolioMovimientoVO();
				portafolio.setOperacion("DERECHOS");
				List<PortafolioMovimientoVO>  derechos = porta.getDerechos();
				if(derechos != null && derechos.size() > 0){
					opera.add(portafolio);
					opera.addAll(derechos);
				}

				portafolio = new PortafolioMovimientoVO();
				portafolio.setOperacion("RETENCIONES");

				List<PortafolioMovimientoVO>  retenciones = porta.getRetenciones();
				if(retenciones != null && retenciones.size() > 0){
					opera.add(portafolio);
					opera.addAll(retenciones);
				}

				opera.addAll(porta.getSaldos());

			}

			xlsfile =  exporter.transformListOfObject2ExcelFile(wb,
					new String[]{"Instrucciones", "Cargos",       "Abonos",       "Saldo", "Contraparte", "Codigo Isin", "Emisora", "Serie", "Cupon", "Folio",         "Referencia", "Fecha Registro", "Fecha Liquidación"},  
					new String[]{"operacion",     "importeCargo", "importeAbono", "saldo", "contraparte", "isin",        "emisora", "serie", "cupon", "folioCustodio", "referencia", "fechaOperacion", "fechaLiquidacion"},
					new String[]{"",              "#,##0",        "#,##0",        "#,##0", "",            "",            "",        "",      "#,##0", "",              "",           "yyyy/MM/dd",     "yyyy/MM/dd"},
					opera,
					p.getCveCustodio()
					);
		}

		wb.close();

		os.write(xlsfile);
		os.close();
	}

	private List<PortafolioMovimientoVO> getReporte(PortafolioMovimientoVO portafolioMovimientoVO, Portafolio p,String usuarioCustodio  ){
		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		LOGGER.info("load " + loadProperties);
		try {
			LOGGER.info(" getReporteOperacionesEfectivo  - cuenta " + p.getCuenta() + " - cve custodio " +  p.getCveCustodio());
			ConsultaReporteOperacionesServicePortType consultaReporteOperacionesServicePortType = new 
					ConsultaReporteOperacionesService(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.reporte.operaciones.efectivo")) )
					.getConsultaReporteOperacionesServiceHttpPort();

			headerToken.setToken(consultaReporteOperacionesServicePortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.reporte.operaciones.efectivo")),
					usuarioCustodio,
					p.getClienteCustodio(), //cliente 
					"-1", 
					sdf.format(portafolioMovimientoVO.getFechaInicial()), //fechaInicial
					sdf.format(portafolioMovimientoVO.getFechaFinal()), //fechaFinal
					usuarioCustodio // usuario custodio 
					);

			ArrayOfRepEfectivoPOJO arrayOfRepEfectivoPOJO = consultaReporteOperacionesServicePortType.getReporteOperacionesEfectivo(
					p.getClienteCustodio(), //cliente 
					-1, 
					sdf.format(portafolioMovimientoVO.getFechaInicial()), //fechaInicial
					sdf.format(portafolioMovimientoVO.getFechaFinal()), //fechaFinal
					usuarioCustodio // usuario custodio 
					);

			if(arrayOfRepEfectivoPOJO != null){
				
				List<RepEfectivoPOJO> listaRepOperacionPOJO = arrayOfRepEfectivoPOJO.getRepEfectivoPOJO(); 
				for(RepEfectivoPOJO repEfectivoPOJO:listaRepOperacionPOJO){
					PortafolioMovimientoVO rm = new PortafolioMovimientoVO();

					rm.setCuentaEfectivo(repEfectivoPOJO.getCUENTAEFECTIVO().getValue());
					rm.setNombreFiscal(repEfectivoPOJO.getNOMBREFISCAL().getValue());

					rm.setSaldoFinal(repEfectivoPOJO.getSaldoFinal().getValue());
					rm.setSaldoInicial(repEfectivoPOJO.getSaldoInicial().getValue());
					portafolioMovimientoVO.setSaldoInicial(repEfectivoPOJO.getSaldoInicial().getValue());

					rm.setTotalAbonos(repEfectivoPOJO.getTotalAbonos().getValue());
					rm.setTotalCargos(repEfectivoPOJO.getTotalCargos().getValue());

					rm.setTotalSaldoBalance(repEfectivoPOJO.getTotalSaldoBalance().getValue());

					if(repEfectivoPOJO.getDerechos().getValue().getRepOpEfectivoPOJO().size() > 0 
							|| repEfectivoPOJO.getOperaciones().getValue().getRepOpEfectivoPOJO().size() > 0 
							|| repEfectivoPOJO.getRetenciones().getValue().getRepOpEfectivoPOJO().size() > 0 ){
						rm.setOperaciones(this.getOperaciones(repEfectivoPOJO.getOperaciones().getValue(), portafolioMovimientoVO));
						rm.setDerechos(this.getDerechos(repEfectivoPOJO.getDerechos().getValue(), portafolioMovimientoVO));
						rm.setRetenciones(this.getRetenciones(repEfectivoPOJO.getRetenciones().getValue(), portafolioMovimientoVO));

						if(rm.getOperaciones().size() > 0 || rm.getDerechos().size() > 0 || rm.getRetenciones().size() > 0 ){
							List<PortafolioMovimientoVO> lista = new ArrayList<PortafolioMovimientoVO>();
							PortafolioMovimientoVO pm = new PortafolioMovimientoVO();
							pm.setOperacion("");
							lista.add(pm);

							pm = new PortafolioMovimientoVO();
							pm.setOperacion("Saldo inicial");
							pm.setSaldo(repEfectivoPOJO.getSaldoInicial().getValue());
							lista.add(pm);
							pm = new PortafolioMovimientoVO();
							pm.setOperacion("Saldo final");
							pm.setSaldo(repEfectivoPOJO.getSaldoFinal().getValue());
							lista.add(pm);
							rm.setSaldos(lista);
						}

						listaReporteOperacionVO.add(rm);
					}
				}
			}

		} catch (Exception e){
			e.printStackTrace();
		}

		return listaReporteOperacionVO;
	}

	private List<PortafolioMovimientoVO> getOperaciones(ArrayOfRepOpEfectivoPOJO operaciones, PortafolioMovimientoVO porta) throws ParseException{
		List<PortafolioMovimientoVO> lista = new ArrayList<PortafolioMovimientoVO>();
		List<RepOpEfectivoPOJO> listaRepOpEfectivoPOJO = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Double saldo = porta.getSaldoInicial() == null ? 0 : porta.getSaldoInicial();

		if(operaciones != null && operaciones.getRepOpEfectivoPOJO() != null && !operaciones.getRepOpEfectivoPOJO().isEmpty()){
			listaRepOpEfectivoPOJO = operaciones.getRepOpEfectivoPOJO();
			for(RepOpEfectivoPOJO repOpEfectivoPOJO : listaRepOpEfectivoPOJO){
				PortafolioMovimientoVO pm = new PortafolioMovimientoVO();
				pm.setContraparte(repOpEfectivoPOJO.getCONTRAPARTE().getValue());
				pm.setCuentaEfectivo(repOpEfectivoPOJO.getCUENTAEFECTIVO().getValue());
				pm.setCupon(repOpEfectivoPOJO.getCUPON().getValue());
				pm.setOperacion(repOpEfectivoPOJO.getDESCOPERACION().getValue());
				pm.setEmisora(repOpEfectivoPOJO.getEMISORA().getValue());

				pm.setDescripcionIng(repOpEfectivoPOJO.getDESCOPERACIONING().getValue());
				pm.setFechaLiquidacion(sdf.parse(repOpEfectivoPOJO.getFECHADELIQUIDACION().toString().substring(0, 10)));
				pm.setFechaOperacion(sdf.parse(repOpEfectivoPOJO.getFECHACAPTURA().toString().substring(0, 10)));

				pm.setFolioCustodio(repOpEfectivoPOJO.getFOLIOCONTROL().getValue());

				pm.setImporteAbono(repOpEfectivoPOJO.getIMPORTEABONO().getValue());
				pm.setImporteCargo(repOpEfectivoPOJO.getIMPORTECARGO().getValue());

				pm.setSaldo(pm.getImporteAbono() == null ? saldo - pm.getImporteCargo() : saldo + pm.getImporteAbono());
				saldo = pm.getSaldo();
				porta.setSaldoInicial(saldo);

				pm.setIndicador(repOpEfectivoPOJO.getINDICADOR().getValue());
				pm.setIsin(repOpEfectivoPOJO.getISIN().getValue());
				pm.setNombreFiscal(repOpEfectivoPOJO.getNOMBREFISCAL().getValue());

				pm.setReferencia(repOpEfectivoPOJO.getREFERENCIA().getValue());
				pm.setSerie(repOpEfectivoPOJO.getSERIE().getValue());

				lista.add(pm);
			}			
		}
		return lista;
	}

	private List<PortafolioMovimientoVO> getDerechos(ArrayOfRepOpEfectivoPOJO derechos, PortafolioMovimientoVO porta) throws ParseException{
		List<PortafolioMovimientoVO> lista = new ArrayList<PortafolioMovimientoVO>();
		List<RepOpEfectivoPOJO> listaRepOpEfectivoPOJO = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Double saldo = porta.getSaldoInicial() == null ? 0 : porta.getSaldoInicial();

		if(derechos != null && derechos.getRepOpEfectivoPOJO() != null && !derechos.getRepOpEfectivoPOJO().isEmpty()){
			listaRepOpEfectivoPOJO = derechos.getRepOpEfectivoPOJO();
			for(RepOpEfectivoPOJO repOpEfectivoPOJO : listaRepOpEfectivoPOJO){
				PortafolioMovimientoVO pm = new PortafolioMovimientoVO();
				pm.setContraparte(repOpEfectivoPOJO.getCONTRAPARTE().getValue());
				pm.setCuentaEfectivo(repOpEfectivoPOJO.getCUENTAEFECTIVO().getValue());
				pm.setCupon(repOpEfectivoPOJO.getCUPON().getValue());
				pm.setOperacion(repOpEfectivoPOJO.getDESCOPERACION().getValue());
				pm.setEmisora(repOpEfectivoPOJO.getEMISORA().getValue());

				pm.setDescripcionIng(repOpEfectivoPOJO.getDESCOPERACIONING().getValue());
				pm.setFechaLiquidacion(sdf.parse(repOpEfectivoPOJO.getFECHADELIQUIDACION().toString().substring(0, 10)));
				pm.setFechaOperacion(sdf.parse(repOpEfectivoPOJO.getFECHACAPTURA().toString().substring(0, 10)));

				pm.setFolioCustodio(repOpEfectivoPOJO.getFOLIOCONTROL().getValue());

				pm.setImporteAbono(repOpEfectivoPOJO.getIMPORTEABONO().getValue());
				pm.setImporteCargo(repOpEfectivoPOJO.getIMPORTECARGO().getValue());

				pm.setSaldo(pm.getImporteAbono() == null ? saldo - pm.getImporteCargo() : saldo + pm.getImporteAbono());
				saldo = pm.getSaldo();
				porta.setSaldoInicial(saldo);

				pm.setIndicador(repOpEfectivoPOJO.getINDICADOR().getValue());
				pm.setIsin(repOpEfectivoPOJO.getISIN().getValue());
				pm.setNombreFiscal(repOpEfectivoPOJO.getNOMBREFISCAL().getValue());

				pm.setReferencia(repOpEfectivoPOJO.getREFERENCIA().getValue());
				pm.setSerie(repOpEfectivoPOJO.getSERIE().getValue());

				lista.add(pm);
			}
		}
		return lista;
	}



	private List<PortafolioMovimientoVO> getRetenciones(ArrayOfRepOpEfectivoPOJO retenciones, PortafolioMovimientoVO porta) throws ParseException{
		List<PortafolioMovimientoVO> lista = new ArrayList<PortafolioMovimientoVO>();
		List<RepOpEfectivoPOJO> listaRepOpEfectivoPOJO = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Double saldo = porta.getSaldoInicial() == null ? 0 : porta.getSaldoInicial();

		if(retenciones != null && retenciones.getRepOpEfectivoPOJO() != null && !retenciones.getRepOpEfectivoPOJO().isEmpty()){
			listaRepOpEfectivoPOJO = retenciones.getRepOpEfectivoPOJO();
			for(RepOpEfectivoPOJO repOpEfectivoPOJO : listaRepOpEfectivoPOJO){
				PortafolioMovimientoVO pm = new PortafolioMovimientoVO();
				pm.setContraparte(repOpEfectivoPOJO.getCONTRAPARTE().getValue());
				pm.setCuentaEfectivo(repOpEfectivoPOJO.getCUENTAEFECTIVO().getValue());
				pm.setCupon(repOpEfectivoPOJO.getCUPON().getValue());
				pm.setOperacion(repOpEfectivoPOJO.getDESCOPERACION().getValue());
				pm.setEmisora(repOpEfectivoPOJO.getEMISORA().getValue());

				pm.setDescripcionIng(repOpEfectivoPOJO.getDESCOPERACIONING().getValue());
				pm.setFechaLiquidacion(sdf.parse(repOpEfectivoPOJO.getFECHADELIQUIDACION().toString().substring(0, 10)));
				pm.setFechaOperacion(sdf.parse(repOpEfectivoPOJO.getFECHACAPTURA().toString().substring(0, 10)));

				pm.setFolioCustodio(repOpEfectivoPOJO.getFOLIOCONTROL().getValue());

				pm.setImporteAbono(repOpEfectivoPOJO.getIMPORTEABONO().getValue());
				pm.setImporteCargo(repOpEfectivoPOJO.getIMPORTECARGO().getValue());

				pm.setSaldo(pm.getImporteAbono() == null ? saldo - pm.getImporteCargo() : saldo + pm.getImporteAbono());
				saldo = pm.getSaldo();
				porta.setSaldoInicial(saldo);

				pm.setIndicador(repOpEfectivoPOJO.getINDICADOR().getValue());
				pm.setIsin(repOpEfectivoPOJO.getISIN().getValue());
				pm.setNombreFiscal(repOpEfectivoPOJO.getNOMBREFISCAL().getValue());

				pm.setReferencia(repOpEfectivoPOJO.getREFERENCIA().getValue());
				pm.setSerie(repOpEfectivoPOJO.getSERIE().getValue());

				lista.add(pm);
			}
		}
		return lista;
	}

}
