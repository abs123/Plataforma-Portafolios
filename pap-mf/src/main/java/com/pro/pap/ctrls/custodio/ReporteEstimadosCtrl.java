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
import com.pro.pap.mercados.service.ws.reporte.estimados.servicios.interfaces.ReporteEstimados;
import com.pro.pap.mercados.service.ws.reporte.estimados.servicios.interfaces.ReporteEstimadosPortType;
import com.pro.pap.mercados.service.ws.reporte.estimados.servicios.pojo.ArrayOfRepEstimadosPOJO;
import com.pro.pap.mercados.service.ws.reporte.estimados.servicios.pojo.RepEstimadosPOJO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

/*
 **
 * @author Hugo Islas
 *
 */

@Controller
public class ReporteEstimadosCtrl {


	@Autowired
	private UsuarioService usuarioService;

	@Autowired
	private LoadProperties loadProperties;
	
	@Autowired
	private PortafolioService portafolioService;
	
	@Autowired
	private HeaderToken headerToken;

	private static final Logger LOGGER = LoggerFactory.getLogger(ReporteEstimadosCtrl.class);			

	@RequestMapping("/reporteEstimados")
	public String reporteOperacionesValores() throws Exception {
		return "custodio/reporteEstimados";
	}		
	
	@RequestMapping("/reporteEstimadosNew")
	public String reporteOperacionesValoresNew() throws Exception {
		return "custodio/reporteEstimadosNew";
	}		


	@RequestMapping(value = "/getReporteEstimados" )	
	public @ResponseBody Map<String, Object> getReporteEstimados(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO,  HttpSession session) {
		Map<String, Object> respuesta = new HashMap<String, Object>();

		List<PortafolioMovimientoVO> listaReporteOperacionVO =  new ArrayList<PortafolioMovimientoVO>();
		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);
		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);

		for(Portafolio p:portafolios){
			List<PortafolioMovimientoVO> lista = this.getReporte(portafolioMovimientoVO, p,usuarioCustodio);
			if(lista != null && lista.size() > 0){
				PortafolioMovimientoVO porta = new PortafolioMovimientoVO();
				porta.setEvento(p.getCveCustodio());
				listaReporteOperacionVO.add(porta);
				listaReporteOperacionVO.addAll(lista);
			}
		}

		respuesta.put("data", listaReporteOperacionVO);
		respuesta.put("total_count", listaReporteOperacionVO.size());

		return respuesta;
	}


	@RequestMapping(value="/getReporteEstimadosExcel", method = RequestMethod.POST)
	public void getReporteEstimadosExcel(@RequestBody PortafolioMovimientoVO portafolioMovimientoVO, HttpServletResponse response,  HttpSession session) throws Exception{
		OutputStream os = response.getOutputStream();
		response.setContentType("application/octet-stream");
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		response.setHeader("Content-Disposition", "attachment; filename=\"ReportePosicion-" + sdf.format(portafolioMovimientoVO.getFechaFinal()) + ".xlsx\"");

		List<Portafolio> portafolios = portafolioService.findByActivoPortafolio(true);
		
		String username = (String) session.getAttribute("AttrUserName");
		String usuarioCustodio  = usuarioService.buscarUsuarioCustodioXUsuarioSistema(username);
				
		
		ExcelExportUtils exporter = new ExcelExportUtils();
		exporter.setHeaderColor((short)22);
		Workbook wb = new XSSFWorkbook();
		byte[] xlsfile = null;

		for(Portafolio p:portafolios){
			List<PortafolioMovimientoVO> operaciones =  this.getReporte(portafolioMovimientoVO, p, usuarioCustodio);
			xlsfile =  exporter.transformListOfObject2ExcelFile(wb, 
					new String[]{"Evento", "Cliente", "Cuenta", "Nombre Cta", "T.V",       "Emisora Serie", "Isin", "Posicion", "Precio Merc",    "Valor Nominal", "Nvo Valor Nom",  "Tasa Interes", "Inicio Cupon", "Fin Cupon", "Plazo", "Razon Pago", "Pago Divisa", "Tipo Cambio",  "Udi",          "Impuesto Mer Ori", "Factor Amort", "Titulos Amortizar", "Estimado Bruto", "Impuesto", "Estimado Neto", "Fecha Pago"},  
					new String[]{"evento", "cliente", "cuenta", "nombreCta",  "tipoValor", "emisoraSerie",  "isin", "posicion", "precioMerc",     "valorNominal",  "nvoValorNom",    "tasaInteres",  "inicioCupon",  "finCupon",  "plazo", "razonPago",  "pagoDivisa",  "tipoCambio",   "udi",          "impuestoMerOri",   "factorAmort",  "titulosAmortizar",  "estimadoBruto",  "impuesto", "estimadoNeto",  "fechaPago"},
					new String[]{"",       "",        "",       "",           "",          "",              "",     "#,##0",    "#,##0.00000000", "#,##0.00",      "#,##0.00000000", "#,##0.0000",     "yyyy/MM/dd",   "yyyy/MM/dd", "",     "#,##0.0000", "#,##0.00",    "#,##0.000000", "#,##0.000000", "#,##0.00",         "#,##0.000000", "#,##0",             "#,##0.00",       "#,##0.00", "#,##0.00",      "yyyy/MM/dd"},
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
		List<PortafolioMovimientoVO> listaReporteOperacionTasaVO = new ArrayList<PortafolioMovimientoVO>();

		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		try {
			ReporteEstimadosPortType reportesPortType = new 
					ReporteEstimados(new URL(loadProperties.getProperty("custodio_v2", "custodio.wsdl.reporte.estimados")) )
					.getReporteEstimadosHttpPort();

			headerToken.setToken(reportesPortType, 
					Boolean.parseBoolean(loadProperties.getProperty("custodio_v2", "custodio.enviar.header.reporte.estimados")),
					usuarioCustodio,
					p.getCveCustodio(), //cuenta 
					sdf.format(portafolioMovimientoVO.getFechaInicial()), 
					usuarioCustodio // usuario custodio 
					);

			LOGGER.info("consulta por cveCustodio = " + p.getCveCustodio() + " fecha = " + sdf.format(portafolioMovimientoVO.getFechaInicial()) + " usuario = " +  usuarioCustodio);
			ArrayOfRepEstimadosPOJO reporte = reportesPortType.getReporteEstimados(
					Integer.parseInt(p.getCveCustodio()), //cuenta 
					sdf.format(portafolioMovimientoVO.getFechaInicial()), 
					usuarioCustodio // usuario custodio 
					);

			if(reporte != null){
				listaReporteOperacionVO.addAll(this.getOperaciones(reporte));
			}

		} catch (Exception e){
			e.printStackTrace();
		}
		if (listaReporteOperacionVO.size()>0){
			   for (PortafolioMovimientoVO lista: listaReporteOperacionVO) {
				   
				      lista.setTasaInteres(lista.getTasaInteres()*100);
				      listaReporteOperacionTasaVO.add(lista);
				    }
			   listaReporteOperacionVO=listaReporteOperacionTasaVO;	
		}
		return listaReporteOperacionVO;
	}

	private List<PortafolioMovimientoVO> getOperaciones(ArrayOfRepEstimadosPOJO operaciones) throws ParseException{
		List<PortafolioMovimientoVO> lista = new ArrayList<PortafolioMovimientoVO>();
		List<RepEstimadosPOJO> listaRepOpValoresPOJO = null;
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

		if(operaciones != null && operaciones.getRepEstimadosPOJO() != null && !operaciones.getRepEstimadosPOJO().isEmpty()){
			listaRepOpValoresPOJO = operaciones.getRepEstimadosPOJO();
			for(RepEstimadosPOJO rrepOpOperacionPOJO : listaRepOpValoresPOJO){
				PortafolioMovimientoVO pm = new PortafolioMovimientoVO();

				pm.setEvento(rrepOpOperacionPOJO.getEVENTO().getValue());
				pm.setCliente(rrepOpOperacionPOJO.getCLIENTE().getValue());

				pm.setCuenta(rrepOpOperacionPOJO.getCUENTA().getValue());
				pm.setNombreCta(rrepOpOperacionPOJO.getNOMBRECTA().getValue());

				pm.setTipoValor(rrepOpOperacionPOJO.getTIPOVALOR().getValue());
				pm.setEmisoraSerie(rrepOpOperacionPOJO.getEMISORASERIE().getValue());

				pm.setIsin(rrepOpOperacionPOJO.getISIN().getValue());
				pm.setPosicion(rrepOpOperacionPOJO.getPOSICION().getValue());

				pm.setPrecioMerc(rrepOpOperacionPOJO.getPRECIOMERC().getValue());
				pm.setValorNominal(rrepOpOperacionPOJO.getVALORNOMINAL().getValue());

				pm.setNvoValorNom(rrepOpOperacionPOJO.getNVOVALORNOM().getValue());
				pm.setTasaInteres(rrepOpOperacionPOJO.getTASAINTERES().getValue());

				if(rrepOpOperacionPOJO.getINICIOCUPON() != null)	
				pm.setInicioCupon(sdf.parse(rrepOpOperacionPOJO.getINICIOCUPON().toString().substring(0, 10)));
				if(rrepOpOperacionPOJO.getFINCUPON() != null)	
				pm.setFinCupon(sdf.parse(rrepOpOperacionPOJO.getFINCUPON().toString().substring(0, 10)));

				pm.setPlazo(rrepOpOperacionPOJO.getPLAZO().getValue());
				pm.setRazonPago(rrepOpOperacionPOJO.getRAZONPAGO().getValue());

				pm.setPagoDivisa(rrepOpOperacionPOJO.getPAGODIVISA().getValue());
				pm.setTipoCambio(rrepOpOperacionPOJO.getTIPOCAMBIO().getValue());

				pm.setUdi(rrepOpOperacionPOJO.getUDI().getValue());
				pm.setImpuestoMerOri(rrepOpOperacionPOJO.getIMPUESTOMERORI().getValue());

				pm.setFactorAmort(rrepOpOperacionPOJO.getFACTORAMORT().getValue());
				pm.setTitulosAmortizar(rrepOpOperacionPOJO.getTITULOSAMORTIZAR().getValue());

				pm.setEstimadoBruto(rrepOpOperacionPOJO.getESTIMADOBRUTO().getValue());
				pm.setImpuesto(rrepOpOperacionPOJO.getIMPUESTO().getValue());

				pm.setEstimadoNeto(rrepOpOperacionPOJO.getESTIMADONETO().getValue());
				pm.setFechaPago(sdf.parse(rrepOpOperacionPOJO.getFECHAPAGO().toString().substring(0, 10)));

				lista.add(pm);
			}
		}
		return lista;
	}

}
