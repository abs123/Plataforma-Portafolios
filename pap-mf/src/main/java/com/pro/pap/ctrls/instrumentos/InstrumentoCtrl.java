package com.pro.pap.ctrls.instrumentos;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.util.List;

import javax.servlet.http.HttpServletResponse;

import org.apache.commons.io.IOUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.pro.calculadoras.service.InstrumentosService;
import com.pro.calculadoras.vo.InstrumentosVO;
import com.pro.calculadoras.vo.PledgeDetailVO;

@Controller
public class InstrumentoCtrl {
	private static final Logger logger = LoggerFactory.getLogger(InstrumentoCtrl.class);

	@Autowired
	InstrumentosService instrumentosService;

	@RequestMapping("/catInstru")
	public String catInstrum() {

		return "instrumentosCK/catInstru";
	}

	@RequestMapping(value = "/obtener/getInstrumentos", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
	public @ResponseBody String getInstrumentos() throws Exception {
		logger.info("obtenerInst");

		List<InstrumentosVO> instr = instrumentosService.getInstrumentos();
		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(instr);

	}

	@RequestMapping(value = "/obtener/list/tipovalor", method = RequestMethod.GET)
	public @ResponseBody List<String> getTiposValor() throws Exception {
		 
		List<String> instr = instrumentosService.getListTipoValor();

		return instr;

	}

	@RequestMapping(value = "/obtener/list/emisora", method = RequestMethod.GET)
	public @ResponseBody List<String> getEmisora(@RequestParam("tv") String tv) throws Exception {
		
		List<String> instr = instrumentosService.getListEmisora(tv);

		return instr;

	}

	@RequestMapping(value = "/obtener/list/serie", method = RequestMethod.GET)
	public @ResponseBody List<String> getSerie(@RequestParam("tv") String tv, @RequestParam("emisora") String emisora)
			throws Exception {
		
		List<String> instr = instrumentosService.getListSerie(tv, emisora);

		return instr;

	}

	@RequestMapping(value = "/obtener/fecha", method = RequestMethod.GET)
	public @ResponseBody Date getFecha(@RequestParam("tv") String tv, @RequestParam("emisora") String emisora,
			@RequestParam("serie") String serie) throws Exception {
		logger.info("obtenerSerie");

		SimpleDateFormat sdf = new SimpleDateFormat("dd-MM-yyyy");
		Date instr = instrumentosService.getFecha(tv, emisora, serie);
		String fechaFin = instr == null ? null : sdf.format(instr);
		logger.info("fecha--" + fechaFin);
		Date requestDate = fechaFin == null ? null : sdf.parse(fechaFin);
		return requestDate;

	}

	@RequestMapping(value = "/obtener/emisoras", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
	public @ResponseBody String getEmisoras(@RequestParam String tv) throws Exception {
		 
		List<InstrumentosVO> instr = instrumentosService.getEmisoras(tv);

		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(instr);

	}

	@RequestMapping(value = "/obtener/series", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
	public @ResponseBody String getSeries(@RequestParam("tv") String tv, @RequestParam("emisora") String emisora)
			throws Exception { 

		List<InstrumentosVO> instr = instrumentosService.getSeries(tv, emisora);

		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(instr);

	}

	@RequestMapping(value = "/obtener/instrumentos", method = RequestMethod.GET, produces = "text/html; charset=utf-8")
	public @ResponseBody String obtenerInstrumentos() throws Exception {

		List<InstrumentosVO> mapeos = instrumentosService.getInstrumentosSum();

		ObjectMapper mapper = new ObjectMapper();
		return mapper.writeValueAsString(mapeos);

	}

	@RequestMapping(value = "/instrumento/inserInstrs", method = RequestMethod.POST)
	public @ResponseBody InstrumentosVO inserInstr(@RequestBody InstrumentosVO instrumentosVO) {

		logger.info("entra metodo Insert");
		logger.info("metodo inserInstr" + instrumentosVO.getTipoValor() + instrumentosVO.getEmisora()
				+ instrumentosVO.getSerie() + instrumentosVO.getFechaVenc()+ instrumentosVO.getFechaPeriodoInversion());
		try {
			instrumentosService.insertInstPledge(instrumentosVO);
		} catch (Exception e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return instrumentosVO;
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/instrumento/inserBono", method = RequestMethod.POST)
	public @ResponseBody String insertInstrumento(@RequestBody PledgeDetailVO instrumentosVO) {

		String tvalor = instrumentosVO.getTipoValor2();
		String emisora = instrumentosVO.getEmisora2();
		String serie = instrumentosVO.getSerie2();

		int titulos = instrumentosService.getTitulosCartera24H(tvalor, emisora, serie);
		int titulosPD = instrumentosService.getTitulosPledgeDet(tvalor, emisora, serie);
		int totaltitulosAinsertar = titulosPD + instrumentosVO.getQry();
		logger.info("lo que tenemos en la cartera : " + titulos);
		if (totaltitulosAinsertar <= titulos) {
			logger.info("El total es : " + totaltitulosAinsertar);
			logger.info("id istrumnto" + instrumentosVO.getIdInstrumento());
			try {
				instrumentosService.insertPledgeDetail(instrumentosVO);
			} catch (Exception e) {
				logger.error("", e);
			}
			return "{\"status\":\"OK\"}";
		}

		else {
			logger.info("la cantidad de titulos a insertarsobrepasa los titulos en carteras");
			return "{\"status\":\"ERROR AL GUARDAR EL BONO\"}";

		}

	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/instrumento/modifBono", method = RequestMethod.POST)
	public @ResponseBody String modfiBono(@RequestBody PledgeDetailVO instrumentosVO) {

		String tvalor = instrumentosVO.getTipoValor2();
		String emisora = instrumentosVO.getEmisora2();
		String serie = instrumentosVO.getSerie2();

		
		int titulos = instrumentosService.getTitulosCartera24H(tvalor, emisora, serie);
		int titulosPD = instrumentosService.getTitulosPledgeDet(tvalor, emisora, serie);
		int totaltitulosAinsertar = titulosPD + instrumentosVO.getQry();
		logger.info("lo que tenemos en la cartera : " + titulos);

		if (totaltitulosAinsertar <= titulos) {
			logger.info("El total es : " + totaltitulosAinsertar);
			logger.info("id istrumnto" + instrumentosVO.getIdInstrumento());

			try {
				instrumentosService.modificar(instrumentosVO);
			} catch (Exception e) {
				logger.error("", e);
			}
			return "{\"status\":\"OK\"}";
		}

		else {
			logger.info("la cantidad de titulos a insertar sobrepasa los titulos en carteras");
			return "{\"status\":\"ERROR AL GUARDAR EL BONO\"}";

		}
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/instrumento/modifInstr", method = RequestMethod.POST)
	public @ResponseBody InstrumentosVO modfiInstr(@RequestBody InstrumentosVO instrumentosVO) {
				
		try {
			instrumentosService.modificarInstr(instrumentosVO);
		} catch (Exception e) {
			logger.error("", e);
		}

		return instrumentosVO;
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/instrumento/eliminarBono", method = RequestMethod.POST)
	public @ResponseBody PledgeDetailVO eliminarBono(@RequestBody PledgeDetailVO instrumentosVO) {
 
		try {
			instrumentosService.eliminar(instrumentosVO);
		} catch (Exception e) {
			logger.error("", e);
		}

		return instrumentosVO;
	}

	@RequestMapping(value = "/instrumento/enviaraCovaf", method = RequestMethod.POST)
	public @ResponseBody void enviarACovaf() throws IOException {
		instrumentosService.enviarDatosACovaf();
	}

	@RequestMapping(value = "/instrumento/descargarExcel", method = RequestMethod.POST)
	public @ResponseBody void descargardetalles(HttpServletResponse response) throws IOException {

		OutputStream out;
		try {
			out = response.getOutputStream();
			byte[] excel = instrumentosService.exportAsExcel();
			ByteArrayInputStream bis = new ByteArrayInputStream(excel);

			IOUtils.copy(bis, out);
			bis.close();
			out.close();

		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value = "/instrumento/eliminarInstr", method = RequestMethod.POST)
	public @ResponseBody InstrumentosVO eliminarInst(@RequestBody InstrumentosVO instrumentosVO) {

 
		try {
			instrumentosService.eliminarIns(instrumentosVO);
		} catch (Exception e) {
			logger.error("", e);
		}

		return instrumentosVO;
	}
}
