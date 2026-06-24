package com.pro.pap.ctrls.movimientos;

import java.io.IOException;
import java.io.OutputStream;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.pro.pap.mercados.entity.PrestamoValores;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PrestamoValoresService;

@Controller
public class PrestamoValoresCtrl {

	private final static Logger LOGGER = LoggerFactory.getLogger(PrestamoValoresCtrl.class);
	
	@Autowired
	PapParametrosSistemaService papParametrosSistemaService;
	
	@Autowired
	PrestamoValoresService prestamoValoresService;
	
	@RequestMapping("/prestamovaloresconfirmar")
	public ModelAndView prestamoValoresConfirmar() throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		return new ModelAndView("movimientos/prestamo_valores_confirmar", "fechaSistema", sdf.format(papParametrosSistemaService.getFechaSistema()));
	}
	
	@RequestMapping("/prestamovalorescustodio")
	public ModelAndView prestamoValoresCustodio() throws Exception {
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		return new ModelAndView("movimientos/prestamo_valores_custodio", "fechaSistema", sdf.format(papParametrosSistemaService.getFechaSistema()));
	}
	
	@RequestMapping("/obtener/lista/prestamos")
	public @ResponseBody List<PrestamoValores> getListPrestamos(@RequestParam(value = "status") String status, @RequestParam(value = "fecha") String fecha) throws Exception{
		SimpleDateFormat sdf = new SimpleDateFormat("yyyyMMdd");
		return prestamoValoresService.findByFechaOperacionAndStatus(sdf.parse(fecha), status);
	}
	
	@RequestMapping("/confirm/prestamos")
	public @ResponseBody int confirmPrestamos(@RequestBody List<Long> ids){
		List<PrestamoValores> prestamos = prestamoValoresService.updateStatus(ids, "CONFIRMADA");
		return prestamos.size();
	}
	
	@RequestMapping("/custodio/prestamos")
	public @ResponseBody int custodioPrestamos(@RequestBody List<Long> ids){
		List<PrestamoValores> prestamos = prestamoValoresService.updateStatus(ids, "CUSTODIO");
		return prestamos.size();
	}
	
    @RequestMapping("/download/prestamo/valores/custodio/file")
	public void downloadNafinProcessFile(@RequestParam(value="ids") String ids,  HttpServletResponse response) throws ServletException, IOException {

		OutputStream os = response.getOutputStream();
		try{
			response.setContentType("application/octet-stream");
			response.setHeader("Content-Disposition", "attachment; filename=\"archivo_custodio.txt\"");
			os.write(prestamoValoresService.createCustodioFile(ids));
			os.close();
		
		}catch(Exception e){
			response.setStatus(HttpServletResponse.SC_INTERNAL_SERVER_ERROR);
			os.write("Hubo un error en la operacion. Contacte al area de soporte.".getBytes());
			LOGGER.error("", e);
		}

	}
	
}
