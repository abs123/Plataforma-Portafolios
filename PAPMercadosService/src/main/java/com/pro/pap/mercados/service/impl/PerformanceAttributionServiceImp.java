package com.pro.pap.mercados.service.impl;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.LoadProperties;
import com.pro.calculadoras.services.DerechosAplicadosService;
import com.pro.calculadoras.services.FondoCarteraService;
import com.pro.calculadoras.vo.Cartera24HVO;
import com.pro.calculadoras.vo.DerechosAplicadosVO;
import com.pro.pap.mercados.dao.PerformanceAttributionDAO;
import com.pro.pap.mercados.entity.PerformanceAttribution;
import com.pro.pap.mercados.service.CalculoRendimientoReportoService;
import com.pro.pap.mercados.service.PapParametrosSistemaService;
import com.pro.pap.mercados.service.PerformanceAttributionService;
import com.pro.pap.mercados.service.PortafolioMovimientoService;
import com.pro.pap.mercados.util.CalculoRendimientoReportoRules;
import com.pro.pap.mercados.util.PerformanceAttributionRules;
import com.pro.pap.mercados.vo.CalculoRendimientoReportoVO;
import com.pro.pap.mercados.vo.PerformanceAttributionVO;
import com.pro.pap.mercados.vo.PortafolioMovimientoVO;

@Service
public class PerformanceAttributionServiceImp implements PerformanceAttributionService {
	@Autowired
	private PerformanceAttributionDAO performanceAttributionDAO;
	@Autowired
	private PortafolioMovimientoService portafolioMovimientoService;
	@Autowired
	private DerechosAplicadosService derechosAplicadosService;
	@Autowired
	private FondoCarteraService fondoCarteraService;
	@Autowired
	private PapParametrosSistemaService papParametrosSistemaService;
	
	@Autowired
	private CalculoRendimientoReportoService  calculoRendimientoReportoService;

	@Autowired
	private LoadProperties loadProperties;
	
	SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
	
    public static Map<String,Boolean> OCUPADO  = new HashMap<String,Boolean>();

    private final static Logger LOGGER = LoggerFactory.getLogger(PerformanceAttributionServiceImp.class);

	@Override
	public void save(PerformanceAttributionVO performanceAttributionVO) {
		if (performanceAttributionVO != null) {
			PerformanceAttribution performanceAttribution = new PerformanceAttribution();
			performanceAttribution.setIdPerformanceAttribution(null);
			performanceAttribution.setInstrumento(performanceAttributionVO.getInstrumento());
			performanceAttribution.setTipoInver(performanceAttributionVO.getTipoInver());
			performanceAttribution.setEmisoraSerie(performanceAttributionVO.getEmisoraSerie());
			performanceAttribution.setValorMercadoT1(performanceAttributionVO.getValorMercadoT1());
			performanceAttribution.setValorMercadoCompra(performanceAttributionVO.getValorMercadoCompra());
			performanceAttribution.setValorMercadoDerechosCompra(performanceAttributionVO.getValorMercadoDerechosCompra());
			performanceAttribution.setValorMercadoInicial(performanceAttributionVO.getValorMercadoInicial());
			performanceAttribution.setValorMercadoVenta(performanceAttributionVO.getValorMercadoVenta());
			performanceAttribution.setValorMercadoDerechosVenta(performanceAttributionVO.getValorMercadoDerechosVenta());
			performanceAttribution.setValorMercadoFinal(performanceAttributionVO.getValorMercadoFinal());
			performanceAttribution.setFlujoDerechos(performanceAttributionVO.getFlujoDerechos());
			performanceAttribution.setNumerador(performanceAttributionVO.getNumerador());
			performanceAttribution.setDenominador(performanceAttributionVO.getDenominador());
			performanceAttribution.setRendimiento(performanceAttributionVO.getRendimiento());
			performanceAttribution.setValorIndice(performanceAttributionVO.getValorIndice());
			performanceAttribution.setFecha(performanceAttributionVO.getFecha());

			performanceAttributionDAO.save(performanceAttribution);
		}

	}

	@Override
	public void truncate(Date fecha) {
		performanceAttributionDAO.truncate(fecha);

	}

	@Override
	public List<PerformanceAttributionVO> getAllByDate(Date fecha) {
		List<PerformanceAttributionVO> listPerformanceAttributionVO = null;
		List<PerformanceAttribution> listPerformanceAttribution = performanceAttributionDAO.getAllByDate(fecha);

		if (listPerformanceAttribution != null) {
			listPerformanceAttributionVO = new ArrayList<PerformanceAttributionVO>();
			for (PerformanceAttribution performanceAttribution : listPerformanceAttribution) {

				PerformanceAttributionVO performanceAttributionVO = new PerformanceAttributionVO();

				performanceAttributionVO.setInstrumento(performanceAttribution.getInstrumento());
				performanceAttributionVO.setTipoInver(performanceAttribution.getTipoInver());
				performanceAttributionVO.setEmisoraSerie(performanceAttribution.getEmisoraSerie());
				performanceAttributionVO.setValorMercadoT1(performanceAttribution.getValorMercadoT1());
				performanceAttributionVO.setValorMercadoCompra(performanceAttribution.getValorMercadoCompra());
				performanceAttributionVO.setValorMercadoDerechosCompra(performanceAttribution.getValorMercadoDerechosCompra());
				performanceAttributionVO.setValorMercadoInicial(performanceAttribution.getValorMercadoInicial());
				performanceAttributionVO.setValorMercadoVenta(performanceAttribution.getValorMercadoVenta());
				performanceAttributionVO.setValorMercadoDerechosVenta(performanceAttribution.getValorMercadoDerechosVenta());
				performanceAttributionVO.setValorMercadoFinal(performanceAttribution.getValorMercadoFinal());
				performanceAttributionVO.setFlujoDerechos(performanceAttribution.getFlujoDerechos());
				performanceAttributionVO.setNumerador(performanceAttribution.getNumerador());
				performanceAttributionVO.setDenominador(performanceAttribution.getDenominador());
				performanceAttributionVO.setRendimiento(performanceAttribution.getRendimiento());
				performanceAttributionVO.setValorIndice(performanceAttribution.getValorIndice());
				performanceAttributionVO.setFecha(performanceAttribution.getFecha());

				listPerformanceAttributionVO.add(performanceAttributionVO);

			}
		}

		return listPerformanceAttributionVO;
	}
	
	@Override
	public Map<String,Object> init(java.util.Date fecha, String fondo,boolean reproceso) {
		   Map<String,Object> datos  = new HashMap<String,Object>(); 
		boolean continuar = OCUPADO.containsKey(formatter.format(fecha)) ? OCUPADO.get(formatter.format(fecha)) : true;
		
		if(continuar){
			
			if(reproceso){
				this.truncate(fecha);
				calculoRendimientoReportoService.truncate(fecha);
				this.calcular(fecha, fondo);
				datos.put("performanAttributionList", this.getAllByDate(fecha));
				datos.put("calculoRendimientoReporto", calculoRendimientoReportoService.getAll(fecha));
				return datos;
			}

			if (this.getAllByDate(fecha) != null && this.getAllByDate(fecha).size() > 0) {
	            
				datos.put("performanAttributionList", this.getAllByDate(fecha));
				datos.put("calculoRendimientoReporto", calculoRendimientoReportoService.getAll(fecha));
				return datos;
				
			}else {
				
				
				this.calcular(fecha, fondo);
				datos.put("performanAttributionList", this.getAllByDate(fecha));
				datos.put("calculoRendimientoReporto", calculoRendimientoReportoService.getAll(fecha));
				
				
			}
			
		}
		
	
		
		return datos;

	}

	@Override
	public void calcular(java.util.Date fecha, String fondo) {
		
		OCUPADO.put(formatter.format(fecha), true);
		
		try{

		
		List<PortafolioMovimientoVO> listPortafolioMovimiento = portafolioMovimientoService
				.findByFechaOperacionAndFondo(fecha,fondo);

		List<DerechosAplicadosVO> listaDerechosAplicados = derechosAplicadosService.consultaRegistros(fecha, fondo);
		
		List<Cartera24HVO> listaCarteraT = fondoCarteraService.consultaRegistros(fecha, fondo);

		java.util.Date tMenos1  = null;
		tMenos1 =papParametrosSistemaService.getFechaHabilAnterior(fecha);
	

		List<Cartera24HVO> listaCarteraTMenos1 = fondoCarteraService.consultaRegistros(tMenos1, fondo);
		int cn = 1;
		for (Cartera24HVO cartera24hvo : listaCarteraT) {
			
			
			
			PerformanceAttributionVO performaceVO = new PerformanceAttributionVO();
			PerformanceAttributionRules performanceAttributionRules = new PerformanceAttributionRules(listaCarteraT,listaCarteraTMenos1,listaDerechosAplicados,listPortafolioMovimiento,cartera24hvo);
			
			performaceVO.setInstrumento(cartera24hvo.getInstrumento());
			performaceVO.setTipoInver(cartera24hvo.getTipoInver());
			performaceVO.setEmisoraSerie(cartera24hvo.getEmisora());
			performaceVO.setValorMercadoT1(performanceAttributionRules.valorMercadoT1());
			performaceVO.setValorMercadoCompra(performanceAttributionRules.valorMercadoCompra());
			performaceVO.setValorMercadoDerechosCompra(performanceAttributionRules.valorMercadoDerechosCompra());
			performaceVO.setValorMercadoInicial(performanceAttributionRules.valorMercadoInicial());
			performaceVO.setValorMercadoVenta(performanceAttributionRules.valorMercadoVenta());
			performaceVO.setValorMercadoDerechosVenta(performanceAttributionRules.valorMercadoDerechosVenta());
			performaceVO.setValorMercadoFinal(performanceAttributionRules.valorMercadoFinal());
			performaceVO.setFlujoDerechos(performanceAttributionRules.flujoDerechos());
			performaceVO.setNumerador(performanceAttributionRules.numerador());
			performaceVO.setDenominador(performanceAttributionRules.denominador());
			performaceVO.setRendimiento(performanceAttributionRules.rendimiento());
			performaceVO.setValorIndice(performanceAttributionRules.valorIndice());
			performaceVO.setFecha(fecha);
			
			
			//performanceList.add(performaceVO);
			this.save(performaceVO);
			
			

		}
		
		
		CalculoRendimientoReportoRules calculoRendimientoReportoRules = new CalculoRendimientoReportoRules(listaCarteraT,listaCarteraTMenos1,listaDerechosAplicados,listPortafolioMovimiento);
		
		CalculoRendimientoReportoVO calculoRendimientoReportoVO  = new CalculoRendimientoReportoVO();
		
		calculoRendimientoReportoVO.setValorRazonableTMenosUno(calculoRendimientoReportoRules.calcularValorRazonableTmenos1());
		calculoRendimientoReportoVO.setCrT1(calculoRendimientoReportoRules.calcularCRT1());
		calculoRendimientoReportoVO.setValorRazonableT1(calculoRendimientoReportoRules.calcularValorRazonableT());
		calculoRendimientoReportoVO.setVencimientoT1(calculoRendimientoReportoRules.calcularVencimientoT1());
		calculoRendimientoReportoVO.setNumerador(calculoRendimientoReportoRules.calcularNumerador());
		calculoRendimientoReportoVO.setDenominador(calculoRendimientoReportoRules.calcularDenominador());
		calculoRendimientoReportoVO.setRendimiento(calculoRendimientoReportoRules.calcularRendimiento());
		calculoRendimientoReportoVO.setFecha(fecha);
		
		calculoRendimientoReportoService.guardar(calculoRendimientoReportoVO);
		
		}catch(Exception e){
			LOGGER.info(e.toString());
		}finally {
			
			OCUPADO.remove(formatter.format(fecha));
		}
		
		
		
		
		

	}
	
	
	//exportamos los datos a excel 
	@Override
	public Workbook exportarAexcel(java.util.Date fecha) {
		String template = System.getenv("CATALINA_HOME") + File.separator + "conf" + File.separator+loadProperties.getProperty("rutas", "rutaTemplatePerformanceAttribution");
		InputStream archivo = null;
		Workbook workbook = null;
		
		
		
		try {
			 archivo = new FileInputStream(new File(template));
		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		try {
			 workbook =  WorkbookFactory.create(archivo);
		} catch ( IOException e) {
			LOGGER.error(e.toString());
			e.printStackTrace();
		}
		
		List<PerformanceAttributionVO> datos  = this.getAllByDate(fecha);
		List<CalculoRendimientoReportoVO> calculoRendimiento = calculoRendimientoReportoService.getAll(fecha);
		int rowIndex = 1;
		
		
		Sheet sheet = workbook.getSheetAt(0);
		
		Sheet sheet2 = workbook.getSheetAt(1);
		
		for (PerformanceAttributionVO performanceAttributionVO : datos) {
			  
			Row row = sheet.createRow(rowIndex);
			 row.createCell(0).setCellValue(performanceAttributionVO.getInstrumento()!=null?performanceAttributionVO.getInstrumento():"N/A");
			    row.createCell(1).setCellValue(performanceAttributionVO.getTipoInver()!=null?performanceAttributionVO.getTipoInver():"N/A");
			    row.createCell(2).setCellValue(performanceAttributionVO.getEmisoraSerie()!=null?performanceAttributionVO.getEmisoraSerie():"N/A");
			    row.createCell(3).setCellValue((performanceAttributionVO.getValorMercadoT1()!=null?Double.parseDouble(performanceAttributionVO.getValorMercadoT1().toString()):0));
			    row.createCell(4).setCellValue((performanceAttributionVO.getValorMercadoCompra()!=null?Double.parseDouble(performanceAttributionVO.getValorMercadoCompra().toString()):0));
			    row.createCell(5).setCellValue((performanceAttributionVO.getValorMercadoDerechosCompra()!=null?Double.parseDouble(performanceAttributionVO.getValorMercadoDerechosCompra().toString()):0)); 
			    row.createCell(6).setCellValue((performanceAttributionVO.getValorMercadoInicial()!=null?Double.parseDouble(performanceAttributionVO.getValorMercadoInicial().toString()):0));
			    row.createCell(7).setCellValue((performanceAttributionVO.getValorMercadoVenta()!=null?Double.parseDouble(performanceAttributionVO.getValorMercadoVenta().toString()):0));
			    row.createCell(8).setCellValue((performanceAttributionVO.getValorMercadoDerechosVenta()!=null?Double.parseDouble(performanceAttributionVO.getValorMercadoDerechosVenta().toString()):0));
			    row.createCell(9).setCellValue((performanceAttributionVO.getValorMercadoFinal()!=null?Double.parseDouble(performanceAttributionVO.getValorMercadoFinal().toString()):0));
			    row.createCell(10).setCellValue((performanceAttributionVO.getFlujoDerechos()!=null?Double.parseDouble(performanceAttributionVO.getFlujoDerechos().toString()):0));
			    row.createCell(11).setCellValue((performanceAttributionVO.getNumerador()!=null?Double.parseDouble(performanceAttributionVO.getNumerador().toString()):0));
			    row.createCell(12).setCellValue((performanceAttributionVO.getDenominador()!=null?Double.parseDouble(performanceAttributionVO.getDenominador().toString()):0));
			    row.createCell(13).setCellValue((performanceAttributionVO.getRendimiento()!=null?Double.parseDouble(performanceAttributionVO.getRendimiento().toString()):0));
			    row.createCell(14).setCellValue((performanceAttributionVO.getValorIndice()!=null?Double.parseDouble(performanceAttributionVO.getValorIndice().toString()):0));
			rowIndex++;
			
		} 
		
		for(CalculoRendimientoReportoVO arg0: calculoRendimiento){
			 
			sheet2.getRow(0).createCell(1).setCellValue(Double.parseDouble(arg0.getValorRazonableTMenosUno().toString()));
			sheet2.getRow(1).createCell(1).setCellValue(Double.parseDouble(arg0.getCrT1().toString()));
			sheet2.getRow(2).createCell(1).setCellValue(Double.parseDouble(arg0.getValorRazonableT1().toString()));
			sheet2.getRow(3).createCell(1).setCellValue(Double.parseDouble(arg0.getVencimientoT1().toString()));
			sheet2.getRow(4).createCell(1).setCellValue(Double.parseDouble(arg0.getNumerador().toString()));
			sheet2.getRow(5).createCell(1).setCellValue(Double.parseDouble(arg0.getDenominador().toString()));
			sheet2.getRow(6).createCell(1).setCellValue(Double.parseDouble(arg0.getRendimiento().toString())+"%");
			
		}
		
		
		
	
		
		return workbook;
		
		
	}
	
	

}
