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
import com.pro.paneldeusuarios.service.UsuarioService;
import com.pro.pap.ctrls.utils.ExcelExportUtils;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.PortafolioService;
import com.pro.pap.mercados.service.impl.HeaderToken;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.interfaces.ConsultaReporteOperacionesService;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.interfaces.ConsultaReporteOperacionesServicePortType;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.ArrayOfOpPosicionPOJO;
import com.pro.pap.mercados.service.ws.reporte.operaciones.servicios.pojo.OpPosicionPOJO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

/*
 **
 * @author Hugo Islas
 *
 */

@Controller
public class ReportePosicionCarteraCtrl {
	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private LoadProperties loadProperties;

	@Autowired
	private PortafolioService portafolioService;

	@Autowired
	private HeaderToken headerToken;

	private static final Logger LOGGER = LoggerFactory.getLogger(ReportePosicionCarteraCtrl.class);			


	@RequestMapping(value = "/getReportePosicion" )	
	public @ResponseBody Map<String, Object> getReportePosicion(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO,  HttpSession session) {
		Map<String, Object> respuesta = new HashMap<String, Object>();
		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();

		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

		Portafolio p = portafolioService.findByCveCustodio(portafolioMovimientoVO.getClaveCustodio().toString());

		List<PortafolioMovimientoVO> lista = this.getReporte(portafolioMovimientoVO, p,usuarioCustodio );
		if(lista != null && lista.size() > 0){
			listaReporteOperacionVO.addAll(lista);
		}

		respuesta.put("data", listaReporteOperacionVO);
		respuesta.put("total_count", listaReporteOperacionVO.size());

		return respuesta;
	}


	@RequestMapping(value="/getReportePosicionExcel", method = RequestMethod.POST)
	public void getReportePosicionExcel(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO, HttpServletResponse response,  HttpSession session) throws Exception{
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
			List<PortafolioMovimientoVO> posiciones  = this.getReporte(portafolioMovimientoVO, p, usuarioCustodio);
			xlsfile =  exporter.transformListOfObject2ExcelFile(wb,
					new String[]{"Tipo de Tenencia", "Detalle de tipo valor", "T.V",       "Emisora", "Serie", "Cupon", "Isin", "Fecha Amortizacion", "Titulos", "Precio",         "Fecha Precio", "Valuacion MXN", "Valuacion USD"},  
					new String[]{"tipoTenencia",     "tipoValorDescripcion",  "tipoValor", "emisora", "serie", "cupon", "isin", "fechaAmortizacion",  "titulos", "precioLimpio",   "fechaPrecio",  "valuacionMXN",  "valuacionUSD"},
					new String[]{"",                 "",                      "",          "",        "",      "",      "",     "yyyy/MM/dd",         "#,##0",   "#,##0.00000000", "yyyy/MM/dd",   "#,##0.00",      "#,##0.00"},
					posiciones,
					p.getCveCustodio()
					);
		}

		wb.close();

		os.write(xlsfile);
		os.close();
	}

	private List<PortafolioMovimientoVO> getReporte(PortafolioMovimientoVO portafolioMovimientoVO, Portafolio p,String usuarioCustodio){
		List<PortafolioMovimientoVO> listaReporteOperacionVO = new ArrayList<PortafolioMovimientoVO>();

		try {
			ConsultaReporteOperacionesServicePortType consultaReporteOperacionesServicePortType = new 
					ConsultaReporteOperacionesService(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.reporte.operaciones")) )
					.getConsultaReporteOperacionesServiceHttpPort();

			headerToken.setToken(consultaReporteOperacionesServicePortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.reporte.operaciones")),
					usuarioCustodio,
					loadProperties.getProperty("custodio_v2", "custodio.token"),
					Integer.parseInt(p.getCveCustodio()) + //contrato 
					portafolioMovimientoVO.getPlazo(), //dias hacia atras
					"", //dias hacia atras
					usuarioCustodio // usuario custodio 
					);

			ArrayOfOpPosicionPOJO arrayOfRepOperacionPOJO = consultaReporteOperacionesServicePortType.getReportePosicionCartera(
					Integer.parseInt(p.getCveCustodio()), //contrato 
					portafolioMovimientoVO.getPlazo(), //dias hacia atras
					usuarioCustodio // usuario custodio 
					);

			if(arrayOfRepOperacionPOJO != null){
				List<OpPosicionPOJO> listaRepOperacionPOJO = arrayOfRepOperacionPOJO.getOpPosicionPOJO(); 
				PortafolioMovimientoVO rm = new PortafolioMovimientoVO();

				listaReporteOperacionVO.addAll(this.getOperaciones(listaRepOperacionPOJO, rm));

			}
		} catch (Exception e){
			e.printStackTrace();
		}
		return listaReporteOperacionVO;
	}

	private List<PortafolioMovimientoVO> getOperaciones(List<OpPosicionPOJO> listaRepOperacionPOJO, PortafolioMovimientoVO porta) throws ParseException{
		List<PortafolioMovimientoVO> lista = new ArrayList<PortafolioMovimientoVO>();
		List<PortafolioMovimientoVO> listaR = new ArrayList<PortafolioMovimientoVO>();
		List<PortafolioMovimientoVO> listaD = new ArrayList<PortafolioMovimientoVO>();
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		Double posicionesReporto = 0d;
		Double posicionesDirecto = 0d;
		Double posicionesReportoUSD = 0d;
		Double posicionesDirectoUSD = 0d;
		Double porcentajePortafolioReporto = 0d;
		Double porcentajePortafolioDirecto = 0d;

		for(OpPosicionPOJO rrepOpOperacionPOJO : listaRepOperacionPOJO){
			if(rrepOpOperacionPOJO.getTIPOTENENCIA().getValue().trim().equalsIgnoreCase("D")){
				posicionesDirecto = posicionesDirecto + rrepOpOperacionPOJO.getVALUACIONMXN().getValue();
				posicionesDirectoUSD = posicionesDirectoUSD + rrepOpOperacionPOJO.getVALUACIONUSD().getValue();
			}else{
				posicionesReporto = posicionesReporto + rrepOpOperacionPOJO.getVALUACIONMXN().getValue();
				posicionesReportoUSD = posicionesReportoUSD + rrepOpOperacionPOJO.getVALUACIONUSD().getValue();
			}
		}

		for(OpPosicionPOJO rrepOpOperacionPOJO : listaRepOperacionPOJO){
			PortafolioMovimientoVO pm = new PortafolioMovimientoVO();

			pm.setContrato(Integer.parseInt(rrepOpOperacionPOJO.getCONTRATO().getValue()));

			pm.setTipoTenencia(rrepOpOperacionPOJO.getTIPOTENENCIA().getValue().trim());
			pm.setTipoValorDescripcion(rrepOpOperacionPOJO.getTIPOVALORDESCRIPCION().getValue());
			pm.setTipoValor(rrepOpOperacionPOJO.getTIPOVALOR().getValue());

			pm.setEmisora(rrepOpOperacionPOJO.getEMISORA().getValue());
			pm.setSerie(rrepOpOperacionPOJO.getSERIE().getValue());
			pm.setCupon(rrepOpOperacionPOJO.getCUPON().getValue());

			pm.setIsin(rrepOpOperacionPOJO.getISIN().getValue());
			if(rrepOpOperacionPOJO.getFECHAAMORTIZACION() != null)
				pm.setFechaAmortizacion(sdf.parse(rrepOpOperacionPOJO.getFECHAAMORTIZACION().toString().substring(0, 10)));

			LOGGER.info("" + rrepOpOperacionPOJO + " titulos: " + rrepOpOperacionPOJO.getTITULOS()+ " valor "+ rrepOpOperacionPOJO.getTITULOS().getValue());
			if(rrepOpOperacionPOJO.getTITULOS() != null && rrepOpOperacionPOJO.getTITULOS().getValue() != null ) {
				pm.setTitulos(rrepOpOperacionPOJO.getTITULOS().getValue().doubleValue());
			}


			pm.setPrecioLimpio(rrepOpOperacionPOJO.getPRECIO().getValue());
			if(rrepOpOperacionPOJO.getFECHAPRECIO() != null)
				pm.setFechaPrecio(sdf.parse(rrepOpOperacionPOJO.getFECHAPRECIO().toString().substring(0, 10)));

			pm.setValuacionMXN(rrepOpOperacionPOJO.getVALUACIONMXN().getValue());
			pm.setValuacionUSD(rrepOpOperacionPOJO.getVALUACIONUSD().getValue());

			if(pm.getTipoTenencia().equalsIgnoreCase("D")){
				pm.setPorcentajePortafolio((rrepOpOperacionPOJO.getVALUACIONMXN().getValue()/(posicionesDirecto+posicionesReporto))*100);
				porcentajePortafolioDirecto = porcentajePortafolioDirecto + pm.getPorcentajePortafolio();
				listaD.add(pm);
			}else{
				pm.setPorcentajePortafolio((rrepOpOperacionPOJO.getVALUACIONMXN().getValue()/(posicionesDirecto+posicionesReporto))*100);
				porcentajePortafolioReporto = porcentajePortafolioReporto + pm.getPorcentajePortafolio();
				listaR.add(pm);
			}
		}
		if(listaR.size() > 0 || listaD.size() > 0){

			PortafolioMovimientoVO pm = null;

			pm = new PortafolioMovimientoVO();
			pm.setTipoValorDescripcion("POSICIONES EN DIRECTO / DIRECT POSITIONS");
			lista.add(pm);
			lista.addAll(listaD);

			pm = new PortafolioMovimientoVO();
			pm.setTipoValorDescripcion("SUBTOTAL POSICIONES EN DIRECTO");
			pm.setValuacionMXN(posicionesDirecto);
			pm.setValuacionUSD(posicionesDirectoUSD);
			pm.setPorcentajePortafolio(porcentajePortafolioDirecto);
			lista.add(pm);

			pm = new PortafolioMovimientoVO();
			pm.setTipoValorDescripcion("");
			lista.add(pm);

			pm = new PortafolioMovimientoVO();
			pm.setTipoValorDescripcion("POSICIONES EN REPORTO / REPO POSITIONS");
			lista.add(pm);
			lista.addAll(listaR);

			pm = new PortafolioMovimientoVO();
			pm.setTipoValorDescripcion("SUBTOTAL POSICIONES EN REPORTO");
			pm.setValuacionMXN(posicionesReporto);
			pm.setValuacionUSD(posicionesReportoUSD);
			pm.setPorcentajePortafolio(porcentajePortafolioReporto);
			lista.add(pm);

			pm = new PortafolioMovimientoVO();
			pm.setTipoValorDescripcion("TOTAL DEL PORTAFOLIO");
			pm.setValuacionMXN(posicionesReporto + posicionesDirecto);
			pm.setValuacionUSD(posicionesReportoUSD + posicionesDirectoUSD);
			pm.setPorcentajePortafolio(porcentajePortafolioReporto + porcentajePortafolioDirecto);
			lista.add(pm);
		}

		return lista;
	}



}
