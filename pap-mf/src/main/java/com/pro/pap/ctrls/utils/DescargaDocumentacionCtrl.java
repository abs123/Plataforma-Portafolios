package com.pro.pap.ctrls.utils;

import java.io.InputStream;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import com.pro.base.LoadProperties;
import com.pro.pap.mercados.service.FilesToCopyService;
import com.pro.pap.mercados.service.util.FormatUtil;
import com.pro.pap.mercados.vo.FilesToCopyVO;

/*
 **
 * @author Jose Luis Campillo Lopez
 *
 */
@Controller
public class DescargaDocumentacionCtrl {
	private static final Logger LOGGER = LoggerFactory.getLogger(DescargaDocumentacionCtrl.class);


	@Autowired
	private FilesToCopyService filesToCopyService;

	@Autowired
	private LoadProperties loadProperties;

	@RequestMapping("/reporteDiario")
	public String documentoDiario() throws Exception {
		return "documentos_pdf/reporteDiario";
	}

	@RequestMapping("/reportePortafolio")
	public String documentoReporteMensaul() throws Exception {
		return "documentos_pdf/reportePortafolio";
	}

	@RequestMapping("/reporteSemanal")
	public String documentoReporteSemanal() throws Exception {
		return "documentos_pdf/reporteSemanal";
	}

	@RequestMapping("/mBonos")
	public String reporteRentaFija() throws Exception {
		return "documentos_pdf/mBonos";
	}

	@RequestMapping("/uBonos")
	public String reporteRentaUbonos() throws Exception {
		return "documentos_pdf/uBonos";
	}

	@RequestMapping("/carryDecay")
	public String reporteRentacarryDecay() throws Exception {
		return "documentos_pdf/carryDecay";
	}

	@RequestMapping("/operacionesMercadoMexicano")
	public String reporteOperaciones_MercadoMexicano() throws Exception {
		return "documentos_pdf/operacionesMercadoMexicano";
	}

	@RequestMapping("/tendenciasGubernamental")
	public String tendenciaGubernamental() throws Exception {
		return "documentos_pdf/tendenciasGubernamental";
	}

	@RequestMapping("/zSpreads")
	public String zSpreads() throws Exception {
		return "documentos_pdf/zSpreads";
	}

	@RequestMapping("/spreadsCorporativos")
	public String spreadsCorporativos() throws Exception {
		return "documentos_pdf/spreadsCorporativos";
	}

	@RequestMapping("/rentaVariable")
	public String rentaVariable() throws Exception {
		return "documentos_pdf/rentaVariable";
	}

	@RequestMapping("/imm")
	public String imm() throws Exception {
		return "documentos_pdf/imm";
	}

	@RequestMapping("/tipCambio")
	public String tipCambio() throws Exception {
		return "documentos_pdf/tipCambio";
	}
	@RequestMapping("/ecoInflacion")
	public String ecoInflacion() throws Exception {
		return "documentos_pdf/ecoInflacion";
	}
	@RequestMapping("/ecoCrecimiento")
	public String ecoCrecimiento() throws Exception {
		return "documentos_pdf/ecoCrecimiento";
	}

	@RequestMapping("/ecoInflacionEsperad")
	public String ecoInflacionEsperada() throws Exception {
		return "documentos_pdf/ecoInflacionEsperad";
	}

	@RequestMapping("/ecoCrecimientoEsperad")
	public String ecoCrecimientoEsperado() throws Exception {
		return "documentos_pdf/ecoCrecimientoEsperad";
	}

	@RequestMapping("/ecoGlosario")
	public String ecoGlosario() throws Exception {
		return "documentos_pdf/ecoGlosario";
	}

	@RequestMapping("/ecoMonitor")
	public String ecoMonitor() throws Exception {
		return "documentos_pdf/ecoMonitor";
	}

	@RequestMapping("/ecoInternacionalCDS")
	public String ecoInternacionalCDS() throws Exception {
		return "documentos_pdf/ecoInternacionalCDS";
	}

	@RequestMapping("/ecoInternacionalGlosario")
	public String ecoInternacionalGlosario() throws Exception {
		return "documentos_pdf/ecoInternacionalGlosario";
	}

	@RequestMapping("/manualnversiones")
	public String manualnversiones() throws Exception {
		return "documentos_pdf/manualnversiones";
	}

	@RequestMapping("/regimenInversion")
	public String regimenInversion() throws Exception {
		return "documentos_pdf/regimenInversion";
	}

	@RequestMapping("/manualCompliance")
	public String manualCompliance() throws Exception {
		return "documentos_pdf/manualCompliance";
	}
	@RequestMapping("/riesgosMercado")
	public String riesgosMercado() throws Exception {
		return "documentos_pdf/riesgosMercado";
	}
	@RequestMapping("/riesgosContraparte")
	public String riesgosContraparte() throws Exception {
		return "documentos_pdf/riesgosContraparte";
	}
	@RequestMapping("/riesgoLiquidez")
	public String riesgosLiquidez() throws Exception {
		return "documentos_pdf/riesgoLiquidez";
	}
	@RequestMapping("/manualRiesgos")
	public String manualRiesgos() throws Exception {
		return "documentos_pdf/manualRiesgos";
	}
	@RequestMapping("/rankings")
	public String ranking() throws Exception {
		return "documentos_pdf/rankings";
	}

	@RequestMapping("/gyp")
	public String gyp() throws Exception {
		return "documentos_pdf/gyp";
	}
	@RequestMapping("/attribution")
	public String attribution() throws Exception {
		return "documentos_pdf/attribution";
	}
	@RequestMapping("/plazos")
	public String plazos() throws Exception {
		return "documentos_pdf/plazos";
	}
	@RequestMapping("/ecoPolitica")
	public String ecoPolitica() throws Exception {
		return "documentos_pdf/ecoPolitica";
	}

	@RequestMapping("/getPropertiesPap")
	public @ResponseBody Object pdfProperties() throws Exception {
		Map <String,String> properties= new HashMap<String,String>();
		properties.put("uBonos", loadProperties.getProperty("documentacion", "documentacion.renta.uBonosHojaInit"));
		properties.put("carryDecay", loadProperties.getProperty("documentacion", "documentacion.renta.carryDecayHojaInit"));
		properties.put("OperacionesMercadoMexicano", loadProperties.getProperty("documentacion", "documentacion.renta.OperacionesMercadoMexicanoHojaInit"));
		properties.put("TendenciaGubernamental", loadProperties.getProperty("documentacion", "documentacion.renta.TendenciaGubernamentaHojaInit"));
		properties.put("zSPreads", loadProperties.getProperty("documentacion", "documentacion.renta.zSPreadsHojaInit"));
		properties.put("EcoCrecimiento", loadProperties.getProperty("documentacion", "documentacion.economia.EcoCrecimientoHojaInit"));
		properties.put("EcoPolitica", loadProperties.getProperty("documentacion", "documentacion.economia.EcoPoliticaHojaInit"));
		return properties;
	}

	@RequestMapping(value = "/descarga/pap/documentacion", method = RequestMethod.POST)
	public @ResponseBody void descargaDocumentoPlataforma(@RequestBody Object[] parametros ,HttpServletResponse response)throws Exception{
		InputStream downloadFile = null;
		ServletOutputStream responseOut = null;
		FilesToCopyVO documento = null;

		String propertyDoc = (String) parametros[0];
		Date fechaSistema = new Date((Long) parametros[2]);
		//String tipoCorporativo = (String) parametros[1];
		//Integer idDocumento = null;
		String idDocumento = null;
		InputStream bytesFile = null;

		//idDocumento = Integer.parseInt(loadProperties.getProperty("documentacion", propertyDoc));
		idDocumento = (loadProperties.getProperty("documentacion", propertyDoc));


		if(idDocumento != null){
			//documento = filesToCopyService.buscarPorId(idDocumento);
			documento = filesToCopyService.buscarPorClave(idDocumento);
			String scrFile = FormatUtil.preProcessDateProperty(documento.getSrcFile(), fechaSistema);
			String scrPath = FormatUtil.preProcessDateProperty(documento.getSrcPath(), fechaSistema);
			String destPath = loadProperties.getProperty("documentacion", "documentacion.directorio.local");
			String destFilename = documento.getDestFile(); 
			if(documento != null && documento.getCredentials() != null)
				if(documento.getCredentials().getIdSftp().equals("DRPBX_PRO"))
					LOGGER.info("El archivo de encuentra en Dropbox");

				else{
//					downloadFile = sftpService.descargaArchivoActual(documento.getCredentials(), scrPath, destPath , scrFile,destFilename,documento.getscanPattern());
				}			
		}

		if(downloadFile != null){	
			byte[] buffer = new byte[1024];
			int len;
			while ((len = downloadFile.read(buffer)) > -1 ) {
				response.getOutputStream().write(buffer, 0, len);
			}
			responseOut = (ServletOutputStream) response.getOutputStream();
			responseOut.close();
			//			sftpService.desconectaSftp();
		}
	}		

}
