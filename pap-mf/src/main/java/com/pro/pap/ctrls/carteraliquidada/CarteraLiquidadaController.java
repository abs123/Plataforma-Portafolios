package com.pro.pap.ctrls.carteraliquidada;

import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.multipart.MultipartFile;

import com.pro.base.LoadProperties;
import com.pro.calculadoras.service.Cartera24HService;
import com.pro.pap.mercados.dao.PapParametrosSistemaDAO;
import com.pro.pap.mercados.service.CarteraLiquidadaService;
import com.pro.pap.mercados.service.PortafolioMovimientoDerivadosService;
import com.pro.pap.mercados.service.TipoCambioService;
import com.pro.pap.mercados.vo.CarteraLiquidadaVO;
import com.pro.pap.mercados.vo.TipoCambioVO;
import com.pro.pap.utils.PDFUtils;


@Controller
public class CarteraLiquidadaController {

	private static final Logger LOGGER = LoggerFactory.getLogger(CarteraLiquidadaController.class);

	@Autowired
	private Cartera24HService cartera24HService;

	@Autowired
	private CarteraLiquidadaService carteraLiquidadaService;

	@Autowired
	private PapParametrosSistemaDAO papParametrosSistemaDAO;
	
	@Autowired
	private PortafolioMovimientoDerivadosService portafolioMovimientoDerivadosService;

	@Autowired
	private TipoCambioService tipoCambioService;

	@Autowired
	private LoadProperties loadProperties;

	@RequestMapping("/carteraLiquidada")
	public String bitacoraPolizas() throws Exception {
		return "carteraliquidada/carteraLiquidada";
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtenerFecha", method = RequestMethod.POST)
	public @ResponseBody CarteraLiquidadaVO obtenerFecha() throws Exception{

		CarteraLiquidadaVO carteraLiquidadaVO = new CarteraLiquidadaVO();
		Date fechaCarteraLiquidada = papParametrosSistemaDAO.getFechaHabilAnterior();
		carteraLiquidadaVO.setFechaCarteraLiquidada(new Date(fechaCarteraLiquidada.getTime()));
		Date fechaOperacion = papParametrosSistemaDAO.getFechaHabilSiguiente(fechaCarteraLiquidada);
		carteraLiquidadaVO.setFechaOperacion(new Date(fechaOperacion.getTime()));
		String divisa =  "MXN";
		TipoCambioVO tipoCambioVO = tipoCambioService.buscaPorFechaTipoCambioYDivisa(carteraLiquidadaVO.getFechaCarteraLiquidada(), divisa);
		carteraLiquidadaVO.setTipoCambioVO(tipoCambioVO);
		
		return carteraLiquidadaVO;
	}

	@ResponseStatus(HttpStatus.OK)
	@RequestMapping(value="/obtenerCarteraLiquidada", method = RequestMethod.POST)
	public @ResponseBody CarteraLiquidadaVO buscaPorFechaCarteraLquidada(@RequestBody CarteraLiquidadaVO carteraLiquidadaVO) throws Exception{
		CarteraLiquidadaVO temCarteraLiquidadaVO;
		String divisa =  carteraLiquidadaVO.getBolsa().equalsIgnoreCase("CHICAGO") ? "USD" : "MXN";
		TipoCambioVO tipoCambioVO = tipoCambioService.buscaPorFechaTipoCambioYDivisa(carteraLiquidadaVO.getFechaCarteraLiquidada(), divisa);
		if(carteraLiquidadaVO.getFechaCarteraLiquidada() == null ){
			Date fechaCarteraLiquidada = papParametrosSistemaDAO.getFechaHabilAnterior();
			carteraLiquidadaVO.setFechaCarteraLiquidada(new Date(fechaCarteraLiquidada.getTime()));
		}
		temCarteraLiquidadaVO  = carteraLiquidadaService.buscarPorFechaCarteraAndBolsa(carteraLiquidadaVO.getFechaCarteraLiquidada(), carteraLiquidadaVO.getBolsa());
		Double valor = 0d;
		if(temCarteraLiquidadaVO == null){
			if(carteraLiquidadaVO.getBolsa().equals("MEXDER")){
				valor = cartera24HService.getCostoTotalAquisicion(carteraLiquidadaVO.getFechaCarteraLiquidada(), "'FD', 'FI'");
				carteraLiquidadaVO.setMontoCartera(valor);
			}else if(carteraLiquidadaVO.getBolsa().equals("CHICAGO")){
				valor = cartera24HService.getCostoTotalAquisicion(carteraLiquidadaVO.getFechaCarteraLiquidada(), "'FC'");
				valor = valor != 0 ? ( valor )/ tipoCambioVO.getValor() : valor;
				carteraLiquidadaVO.setMontoCartera(valor);
			}else {
				carteraLiquidadaVO.setMontoCartera(0d);
			}
			carteraLiquidadaVO.setMontoPDF(0d);
		}else{
			carteraLiquidadaVO = temCarteraLiquidadaVO;
			carteraLiquidadaVO.setFechaCarteraLiquidada(new Date(carteraLiquidadaVO.getFechaCarteraLiquidada().getTime()));
		}
		Date fechaOperacion = papParametrosSistemaDAO.getFechaHabilSiguiente(carteraLiquidadaVO.getFechaCarteraLiquidada());
		carteraLiquidadaVO.setFechaOperacion(new Date(fechaOperacion.getTime()));
		carteraLiquidadaVO.setTipoCambioVO(tipoCambioVO);
		
		return carteraLiquidadaVO;
	}

	@RequestMapping(value = "/guardarCarteraLiquidada")
	public ResponseEntity < CarteraLiquidadaVO > guardarCartera(@RequestBody CarteraLiquidadaVO cartera,  HttpSession session){
		Integer idUsuario = (Integer) session.getAttribute("AttrUserId");
		String divisa =  cartera.getBolsa().equalsIgnoreCase("CHICAGO") ? "USD" : "MXN";
		TipoCambioVO tipoCambioVO = tipoCambioService.buscaPorFechaTipoCambioYDivisa(cartera.getFechaCarteraLiquidada(), divisa);
		cartera.setTipoCambioVO(tipoCambioVO);
		CarteraLiquidadaVO carteraTemp = carteraLiquidadaService.buscarPorFechaCarteraAndBolsa(cartera.getFechaCarteraLiquidada(), cartera.getBolsa());
		
		portafolioMovimientoDerivadosService.generarOperacionesComision(cartera.getFechaCarteraLiquidada(), cartera.getFechaOperacion());

		cartera.setIdUsuario(idUsuario);
		cartera.setFecha(new Date());
		if(carteraTemp != null)
			cartera.setIdCarteraLiquidada(carteraTemp.getIdCarteraLiquidada());

		carteraLiquidadaService.guardar(cartera);	

		return new ResponseEntity < CarteraLiquidadaVO > (cartera, HttpStatus.OK);
	}

	@RequestMapping(value="/leerPDF", method = RequestMethod.POST)
	public ResponseEntity <CarteraLiquidadaVO> obtenerMontoPDF(@RequestParam("File") MultipartFile archivo
			, @RequestParam("cartera") String strFechaCarteraLiquidada
			, @RequestParam("bolsa") String bolsa) throws Exception{
		CarteraLiquidadaVO carteraLiquidadaVO = null;
		Date fechaCarteraLiquidada = null;
		if(strFechaCarteraLiquidada == null || strFechaCarteraLiquidada.equals("") || strFechaCarteraLiquidada.equals("undefined") ){
			fechaCarteraLiquidada = papParametrosSistemaDAO.getFechaHabilAnterior();
		}else{
			SimpleDateFormat df = new SimpleDateFormat("yyyy-MM-dd", new Locale("es","MX"));
			fechaCarteraLiquidada = df.parse(df.format(new Date(new Long(strFechaCarteraLiquidada))));
		}
		//		Obtiene el valor a buscar del archivo de properties
		String campoStr = loadProperties.getProperty("tipocambio","cartera.liquidada.findtext");

		InputStream file = archivo.getInputStream();

		Double valorActual = PDFUtils.getDoubleValue(file, campoStr);

		Date fechaCarteraMenos1 = papParametrosSistemaDAO.getFechaHabilAnterior(fechaCarteraLiquidada);
		carteraLiquidadaVO = carteraLiquidadaService.buscarPorFechaCarteraAndBolsa(fechaCarteraMenos1, bolsa);
		if(carteraLiquidadaVO == null){
			carteraLiquidadaVO = new CarteraLiquidadaVO();
		}

		Double valorMenos = null;
		
		if(carteraLiquidadaVO.getMontoPDFOriginal() != null )
			valorMenos = valorActual - carteraLiquidadaVO.getMontoPDFOriginal();
		else
			valorMenos = valorActual;
		carteraLiquidadaVO.setMontoPDFOriginal(valorActual);
		carteraLiquidadaVO.setMontoPDF(valorMenos);

		LOGGER.info("Valor obtenido del PDF" + valorActual.floatValue());

		if(valorActual == -1) 		
			return new ResponseEntity <CarteraLiquidadaVO> (carteraLiquidadaVO, HttpStatus.NO_CONTENT);
		else
			return new ResponseEntity <CarteraLiquidadaVO> (carteraLiquidadaVO, HttpStatus.OK);
	}

}
