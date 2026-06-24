
package com.pro.pap.mercados.service.impl;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.math.BigDecimal;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import org.apache.poi.hssf.util.HSSFColor;
import org.apache.poi.ss.usermodel.BorderStyle;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.CreationHelper;
import org.apache.poi.ss.usermodel.FillPatternType;
import org.apache.poi.ss.usermodel.Font;
import org.apache.poi.ss.usermodel.HorizontalAlignment;
import org.apache.poi.ss.usermodel.IndexedColors;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.VerticalAlignment;
import org.apache.poi.xssf.usermodel.XSSFCellStyle;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.pro.base.LoadProperties;
import com.pro.base.service.BitacoraActividadService;
import com.pro.pap.mercados.entity.Portafolio;
import com.pro.pap.mercados.service.ConciliacionCartera;
import com.pro.pap.mercados.util.CopyRow;
import com.pro.pap.mercados.vo.ConciliacionCarteraVO;

@Service
public class ConciliacionCarteraImpl implements ConciliacionCartera{

	private final static Logger LOGGER = LoggerFactory.getLogger(ConciliacionCarteraImpl.class);

	public final static boolean ALL_BORDERS = true;

	public final static HorizontalAlignment DEFAULT_ALIGN = null;
	public final static short DEFAULT_CELL_COLOR = 0;
	public final static Short DEFAULT_ROTATION = null;
	public final static VerticalAlignment DEFAULT_VALIGN = null;
	public final static boolean FONT_BOLD = true;
	public final static boolean BORDERS = true;
	public final static boolean BORDER_DELGADO = true;
	public final static boolean FONT_NORMAL = false;
	public final static Short GRIS_CELL_COLOR = (short)22;
	public final static boolean NO_BORDERS = false;

	@Autowired
	private LoadProperties loadProperties;
	
	@Autowired
	private BitacoraActividadService bitacoraActividadesService;
	
	public byte[] crearConciliacion( 
			List<ConciliacionCarteraVO> concil1, List<ConciliacionCarteraVO> concil2, List<ConciliacionCarteraVO> concil3, List<ConciliacionCarteraVO> concil4, 
			Date fechaTe, Date fechaTeMenosUno,
			List<ConciliacionCarteraVO> carteraCovafTeMenosUnoDesagrupado_1, List<ConciliacionCarteraVO> derechosCustodioTe_1, List<ConciliacionCarteraVO> movimieCovafTeMenosUno_1, List<ConciliacionCarteraVO> movimientosPlataformTeDesagrupado_1, List<ConciliacionCarteraVO> carteraCovafTe_1,
			List<ConciliacionCarteraVO> carteraCovafTe_2, List<ConciliacionCarteraVO> movimieCovafTeMenosUno_2, List<ConciliacionCarteraVO> positionCovafTeMasUno_2, 
			List<ConciliacionCarteraVO> carteraLiquidadaCustodioTe_3, List<ConciliacionCarteraVO> carteraLiquidadaCovafTe_3,			
			List<ConciliacionCarteraVO> movimieCovafTeMenosUno_4, List<ConciliacionCarteraVO> movimientosCustodioTe_4,
			Map<String, String> mapaParametros, List<Portafolio> portafolios) throws Exception{
		
		ByteArrayOutputStream baos = new ByteArrayOutputStream();

		XSSFWorkbook wb = null;
		File myFile = null;
		FileInputStream fis = null;
		try{
			LOGGER.info("plantillaConciliacionCarteras = " + loadProperties.getProperty("rutas", "plantillaConciliacionCarteras"));
			String ruta  = loadProperties.getRuta() + loadProperties.getProperty("rutas", "plantillaConciliacionCarteras");
			LOGGER.info("ruta = " + ruta);
			myFile= new File(ruta);
			fis = new FileInputStream(myFile);

			wb = new XSSFWorkbook(fis);
			LOGGER.info("paso 1 y 2 de 18" );
			if(mapaParametros != null && !mapaParametros.isEmpty() ){
				this.crearResumen(wb, mapaParametros, fechaTe, "resumen");
				LOGGER.info("================================================" );
				LOGGER.info("MAPA FINAL ANTES DE EXCEL = {}", mapaParametros);
				LOGGER.info("================================================" );
				this.crearResumenXFondo(wb, mapaParametros, fechaTe, "resumenXfondo",portafolios);
				this.crearResumenCovaf(wb, mapaParametros, fechaTe, "custodio");
			}

			LOGGER.info("paso 3 de 18" );
			if(concil1 != null && !concil1.isEmpty() )
				this.crearConciliacion(wb, concil1, fechaTe, fechaTeMenosUno, "1 covaf vs covaf");

			LOGGER.info("paso 4  de 18" );
			if(concil2 != null && !concil2.isEmpty() )
				this.crearConciliacion(wb, concil2, fechaTe, fechaTeMenosUno, "2 covaf vs crims");

			LOGGER.info("paso 5 de 18" );
			if(concil3 != null && !concil3.isEmpty() )
				this.crearConciliacionTres(wb, concil3, fechaTe, fechaTeMenosUno, "3 cust vs covaf liq");

			LOGGER.info("paso 6 de 18" );
			if(concil4 != null && !concil4.isEmpty() )
				this.crearConciliacionTres(wb, concil4, fechaTe, fechaTeMenosUno, "4 covaf vs cus (der)");

			LOGGER.info("paso 7 de 18" );
			if(carteraCovafTeMenosUnoDesagrupado_1 != null && !carteraCovafTeMenosUnoDesagrupado_1.isEmpty() )
				this.crearConciliacionDatos(wb, carteraCovafTeMenosUnoDesagrupado_1, fechaTe, "1 cart covaf t-1");

			LOGGER.info("paso 8 de 18" );
			if(derechosCustodioTe_1 != null && !derechosCustodioTe_1.isEmpty() )
				this.crearConciliacionDatos(wb, derechosCustodioTe_1, fechaTe, "1 covaf aplicacion der t");

			LOGGER.info("paso 9 de 18" );
			if(movimieCovafTeMenosUno_1 != null && !movimieCovafTeMenosUno_1.isEmpty() )
				this.crearConciliacionDatos(wb, movimieCovafTeMenosUno_1, fechaTe, "1 mov covaf  t-1");

			LOGGER.info("paso 10 de 18" );
			if(movimientosPlataformTeDesagrupado_1 != null && !movimientosPlataformTeDesagrupado_1.isEmpty() )
				this.crearConciliacionDatos(wb, movimientosPlataformTeDesagrupado_1, fechaTe, "1 mov pap t");

			LOGGER.info("paso 11 de 18" );
			if(carteraCovafTe_1 != null && !carteraCovafTe_1.isEmpty() )
				this.crearConciliacionDatos(wb, carteraCovafTe_1, fechaTe, "1 cart covaf t");

			LOGGER.info("paso 12 de 18" );
			if(carteraCovafTe_2 != null && !carteraCovafTe_2.isEmpty() )
				this.crearConciliacionDatos(wb, carteraCovafTe_2, fechaTe, "2 cart covaf t");

			LOGGER.info("paso 13 de 18" );
			if(movimieCovafTeMenosUno_2 != null && !movimieCovafTeMenosUno_2.isEmpty() )
				this.crearConciliacionDatos(wb, movimieCovafTeMenosUno_2, fechaTe, "2 mov covaf t");

			LOGGER.info("paso 14 de 18" );
			if(positionCovafTeMasUno_2 != null && !positionCovafTeMasUno_2.isEmpty() )
				this.crearConciliacionDatos(wb, positionCovafTeMasUno_2, fechaTe, "2 position covaf t");

			LOGGER.info("paso 15 de 18" );
			if(carteraLiquidadaCustodioTe_3 != null && !carteraLiquidadaCustodioTe_3.isEmpty() )
				this.crearConciliacionDatos(wb, carteraLiquidadaCustodioTe_3, fechaTe, "3 cartera liq custodio t");

			LOGGER.info("paso 16 de 18" );
			if(carteraLiquidadaCovafTe_3 != null && !carteraLiquidadaCovafTe_3.isEmpty() )
				this.crearConciliacionDatos(wb, carteraLiquidadaCovafTe_3, fechaTe, "3 cartera liq covaf t");

			LOGGER.info("paso 17 de 18" );
			if(movimieCovafTeMenosUno_4 != null && !movimieCovafTeMenosUno_4.isEmpty() )
				this.crearConciliacionDatos(wb, movimieCovafTeMenosUno_4, fechaTe, "4 mov covaf t-1");

			LOGGER.info("paso 18 de 18" );
			if(movimientosCustodioTe_4 != null && !movimientosCustodioTe_4.isEmpty() )
				this.crearConciliacionDatos(wb, movimientosCustodioTe_4, fechaTe, "4 mov custodio t");

			LOGGER.info("se cierra archivo." );

			wb.write(baos);
			wb.close();
			//TODO IEBISA BitacoaActividades   * corregir nombre de archivo null 
			bitacoraActividadesService.insertaBitacoraActividadDespues(27, null, null);
			LOGGER.info("Termino.------------------");
	
			return baos.toByteArray();
		}catch(Exception e){
			LOGGER.error("", e);

			XSSFSheet resumenXfondo =  wb.getSheet("resumenXfondo");

			SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, d MMMM yyyy ", new Locale("es", "ES"));
			String fechaTeF = dateFormat.format(fechaTe);

			ImprimirExcelServiceImpl.findAndReplace(resumenXfondo, "fecha_op", fechaTeF);

			
			for(Portafolio portafolio: portafolios) {
				LOGGER.info(portafolio.getCvePortafolio());
	            ImprimirExcelServiceImpl.findAndReplace(resumenXfondo, portafolio.getCvePortafolio() + "_concil1", "ERROR");
	            ImprimirExcelServiceImpl.findAndReplace(resumenXfondo, portafolio.getCvePortafolio()  + "_concil2", "ERROR");
	            ImprimirExcelServiceImpl.findAndReplace(resumenXfondo, portafolio.getCvePortafolio()  + "_concil3", "ERROR");
	        }
			
			   

			throw e;
		}finally {
			if(fis != null) {
				fis.close();
			}
		}

	}

	private void crearResumen(XSSFWorkbook wb,  Map<String, String> mapaParametros, Date fechaOperacion, String hoja ) throws Exception{

		Sheet sheet = wb.getSheet(hoja);

		this.escribeFecha(wb, sheet, 2, 3, fechaOperacion);

		int rowIndex = 9;

		Row row = null;
		String generoError1 = mapaParametros.get("concilUnoTieneError");
		String generoError2 = mapaParametros.get("concilDosTieneError");
		String generoError3 = mapaParametros.get("concilTresTieneError");

		row = sheet.getRow(rowIndex);
		writeCell4Object(wb, row, 3, generoError1);

		rowIndex += 1;
		row = sheet.getRow(rowIndex);
		writeCell4Object(wb, row, 3, generoError2);

		rowIndex += 1;
		row = sheet.getRow(rowIndex);
		writeCell4Object(wb, row, 3, generoError3);

	}

	private void crearResumenXFondo(XSSFWorkbook wb,  Map<String, String> mapaParametros, Date fechaOperacion, String hoja, List<Portafolio> portafolios) throws Exception{

		XSSFSheet resumenXfondo =  wb.getSheet("resumenXfondo");

		SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, d MMMM yyyy ", new Locale("es", "ES"));
		String fechaTeF = dateFormat.format(fechaOperacion);

		ImprimirExcelServiceImpl.findAndReplace(resumenXfondo, "fecha_op", fechaTeF);
		LOGGER.info("=========================================");
		LOGGER.info("MAPA COMPLETO: {}", mapaParametros);
		for(Portafolio p : portafolios){
		    LOGGER.info("FONDO={} C1={} C2={} C3={}", p.getCvePortafolio(),
		        mapaParametros.get(p.getCvePortafolio() + "_concil1"),
		        mapaParametros.get(p.getCvePortafolio() + "_concil2"),
		        mapaParametros.get(p.getCvePortafolio() + "_concil3")
		    );
		}
		LOGGER.info("==========================================");
		for (Portafolio p : portafolios) {
		    LOGGER.error(
		        "PORTAFOLIO=[{}]",
		        p.getCvePortafolio()
		    );
		}
		
		LOGGER.debug(mapaParametros.toString());
		for(Portafolio portafolio: portafolios) {
			String valorConcil1 =
				    mapaParametros.get(portafolio.getCvePortafolio() + "_concil1");

				if(valorConcil1 == null){
				    valorConcil1 = mapaParametros.get("concilUnoTieneError");
				}

				String valorConcil2 =
				    mapaParametros.get(portafolio.getCvePortafolio() + "_concil2");

				if(valorConcil2 == null){
				    valorConcil2 = mapaParametros.get("concilDosTieneError");
				}

				String valorConcil3 =
				    mapaParametros.get(portafolio.getCvePortafolio() + "_concil3");

				if(valorConcil3 == null){
				    valorConcil3 = mapaParametros.get("concilTresTieneError");
				}
			
			
			
			
			
			
			LOGGER.debug(portafolio.getCvePortafolio() + "  " + mapaParametros.get("_concil3")+  "   "  +   portafolio.getCvePortafolio() + "_concil3");
            
			ImprimirExcelServiceImpl.findAndReplace(resumenXfondo, portafolio.getCvePortafolio() + "_concil1", valorConcil1);
            ImprimirExcelServiceImpl.findAndReplace(resumenXfondo, portafolio.getCvePortafolio() + "_concil2",valorConcil2);  
            ImprimirExcelServiceImpl.findAndReplace(resumenXfondo, portafolio.getCvePortafolio() + "_concil3", valorConcil3);
         // ImprimirExcelServiceImpl.findAndReplace(resumenXfondo, portafolio.getCvePortafolio() + "_concil3", mapaParametros.get("_concil3"));
        }

	}


	private void crearResumenCovaf(XSSFWorkbook wb,  Map<String, String> mapaParametros, Date fechaOperacion, String hoja ) throws Exception{

		Sheet sheet = wb.getSheet(hoja);

		this.escribeFecha(wb, sheet, 2, 3, fechaOperacion);

		int rowIndex = 8;

		Row row = null;
		String generoError4 = mapaParametros.get("concilCuatroTieneError");
		row = sheet.getRow(rowIndex);
		writeCell4Object(wb, row, 3, generoError4);

	}



	private void crearConciliacion( XSSFWorkbook wb,  List<ConciliacionCarteraVO> list, Date fechaTe, Date fechaTeMenosUno, String hoja ) throws Exception{

		XSSFSheet sheet = wb.getSheet(hoja);

		this.escribeFecha(wb, sheet, 1, 15, fechaTe);

		if(hoja.equals("1 covaf vs covaf"))
			this.escribeFecha(wb, sheet, 7, 6, fechaTeMenosUno);
		int rowIndex = 9;

		short rowColor = DEFAULT_CELL_COLOR;
		CellStyle cellStyle = null;
		CellStyle cellStyleNormal = null;
		boolean firstIsPar = rowIndex % 2 == 0 ? false : true ;


		for(int xy = 0; xy < list.size(); xy++ ) {

			ConciliacionCarteraVO conciliacionSiguiente = list.get(xy);
			ConciliacionCarteraVO conciliacion = list.get(xy);
			if( (xy + 1) <  list.size())
				conciliacionSiguiente = list.get(xy + 1);

			if(firstIsPar){
				rowColor = rowIndex % 2 == 0 ? DEFAULT_CELL_COLOR : GRIS_CELL_COLOR ;
				if(conciliacion.getBackGroundColor() != (short)0)
					rowColor = conciliacion.getBackGroundColor();
				cellStyle = this.createCellStyle(wb, rowColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, true, true, conciliacion.getColor());
			}else{
				rowColor = rowIndex % 2 == 0 ? GRIS_CELL_COLOR : DEFAULT_CELL_COLOR ;
				if(conciliacion.getBackGroundColor() != (short)0)
					rowColor = conciliacion.getBackGroundColor();
				cellStyle = this.createCellStyle(wb, rowColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, true, true, conciliacion.getColor());
			}

			cellStyleNormal = this.createCellStyle(wb, HSSFColor.HSSFColorPredefined.WHITE.getIndex(), DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, conciliacion.getColor(), 
					null, 
					null, null, BorderStyle.NONE, BorderStyle.NONE);


			this.createRowConcilUno(wb, rowIndex, sheet, conciliacion, cellStyle, cellStyleNormal);

			rowIndex += 1;


			String fondo = conciliacion.getFondo()  == null ? "" : conciliacion.getFondo();
			String concilFondo = conciliacion.getConcilFondo()  == null ? "" : conciliacion.getConcilFondo();
			String fondoSig = conciliacionSiguiente.getFondo()  == null ? "" : conciliacionSiguiente.getFondo();
			String concilFondoSig = conciliacionSiguiente.getConcilFondo()  == null ? "" : conciliacionSiguiente.getConcilFondo();
			String fondoActual = "";
			String fondoSiguiente = "";


			if(conciliacion != null ){

				if(fondo.equals(concilFondo) ){
					if(fondo.length() > concilFondo.length())
						fondoActual = fondo;
					else
						fondoActual = concilFondo;
				}else{
					fondoActual = fondo + concilFondo;
				}

				if(fondoSig.equals(concilFondoSig) ){
					if(fondoSig.length() > concilFondoSig.length())
						fondoSiguiente = fondoSig;
					else
						fondoSiguiente = concilFondoSig;
				}else{
					fondoSiguiente = fondoSig + concilFondoSig;
				}

				if(!fondoActual.startsWith("NO HAY") && !fondoActual.equals(fondoSiguiente) ){
					CopyRow.copyRow(wb, sheet, 7, rowIndex);
					rowIndex += 1;
					CopyRow.copyRow(wb, sheet, 8, rowIndex);
					rowIndex += 1;
				}
			}

		}

		autoAdjustColsWitdth(sheet, new int[]{1,2,3,4,5,6,7,8,9,10,11,13,14,15,16,17,18,19});

	}


	private void crearConciliacionTres( XSSFWorkbook wb,  List<ConciliacionCarteraVO> list, Date fechaOperacion, Date fechaTeMenosUno, String hoja ) throws Exception{

		XSSFSheet sheet = wb.getSheet(hoja);

		this.escribeFecha(wb, sheet, 1, 10, fechaOperacion);

		if(hoja.equals("4 covaf vs cus (der)"))
			this.escribeFecha(wb, sheet, 6, 6, fechaTeMenosUno);

		int rowIndex = 9;

		short rowColor = DEFAULT_CELL_COLOR;
		XSSFCellStyle cellStyle = null;
		boolean firstIsPar = rowIndex % 2 == 0 ? false : true ;

		for(int xy = 0; xy < list.size(); xy++ ) {

			ConciliacionCarteraVO conciliacion = list.get(xy);

			if(firstIsPar){
				rowColor = rowIndex % 2 == 0 ? DEFAULT_CELL_COLOR : GRIS_CELL_COLOR ;
				if(conciliacion.getBackGroundColor() != (short)0)
					rowColor = conciliacion.getBackGroundColor();
				cellStyle = this.createCellStyle(wb, rowColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, true, true, conciliacion.getColor());
			}else{
				rowColor = rowIndex % 2 == 0 ? GRIS_CELL_COLOR : DEFAULT_CELL_COLOR ;
				if(conciliacion.getBackGroundColor() != (short)0)
					rowColor = conciliacion.getBackGroundColor();
				cellStyle = this.createCellStyle(wb, rowColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, true, true, conciliacion.getColor());
			}


			this.createRowConcilTres(wb, rowIndex, sheet, conciliacion, cellStyle);

			rowIndex += 1;

		}

		autoAdjustColsWitdth(sheet, new int[]{1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17,18,19});

	}


	private void crearConciliacionDatos( XSSFWorkbook wb,  List<ConciliacionCarteraVO> list, Date fechaOperacion, String hoja ) throws Exception{

		Sheet sheet = wb.getSheet(hoja);

		this.escribeFecha(wb, sheet, 1, 6, fechaOperacion);

		int rowIndex = 9;

		short rowColor = DEFAULT_CELL_COLOR;
		CellStyle cellStyle = null;
		boolean firstIsPar = rowIndex % 2 == 0 ? false : true ;

		for(int xy = 0; xy < list.size(); xy++ ) {

			ConciliacionCarteraVO conciliacion = list.get(xy);

			if(firstIsPar){
				rowColor = rowIndex % 2 == 0 ? DEFAULT_CELL_COLOR : GRIS_CELL_COLOR ;
				cellStyle = this.createCellStyle(wb, rowColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, true, true, conciliacion.getColor());
			}else{
				rowColor = rowIndex % 2 == 0 ? GRIS_CELL_COLOR : DEFAULT_CELL_COLOR ;
				cellStyle = this.createCellStyle(wb, rowColor, DEFAULT_ALIGN, DEFAULT_VALIGN, DEFAULT_ROTATION, FONT_NORMAL, true, true, conciliacion.getColor());
			}


			this.crearRowConciliacionDatos(wb, rowIndex, sheet, conciliacion, cellStyle);

			rowIndex += 1;

		}

		autoAdjustColsWitdth(sheet, new int[]{1,2,3,4,5,6,7,8,9,10,11,12,13,14,15,16,17});

	}

	private void createRowConcilUno(XSSFWorkbook wb, int rowIndex, Sheet sheet, ConciliacionCarteraVO conciliacion, CellStyle cellStyle, CellStyle cellStyleNormal){

		LOGGER.debug("conciliacion = " + conciliacion);
		Row row = sheet.createRow(rowIndex);

		createCell4Object(wb, row, 1, conciliacion.getFondo(), 					 	cellStyle);
		createCell4Object(wb, row, 2, conciliacion.getTipoInversion(), 			 	cellStyle);
		createCell4Object(wb, row, 3, conciliacion.getTipoValor(), 				 	cellStyle);
		createCell4Object(wb, row, 4, conciliacion.getEmisora(), 				 	cellStyle);
		createCell4Object(wb, row, 5, conciliacion.getSerie(), 					 	cellStyle);
		createCell4Object(wb, row, 6, conciliacion.getTitulos(), 				 	cellStyle);
		createCell4Object(wb, row, 7, conciliacion.getPapCompras(), 			 	cellStyle);
		createCell4Object(wb, row, 8, conciliacion.getPapVentas(), 				 	cellStyle);
		createCell4Object(wb, row, 9, conciliacion.getDescripcionMovimentoCovaf(),	cellStyle);
		createCell4Object(wb, row, 10, conciliacion.getDescripcionDerecho(), 	 	cellStyle);
		createCell4Object(wb, row, 11, conciliacion.getTitulosTotal(), 			 	cellStyle);

		createCell4Object(wb, row, 12, "", 			 cellStyleNormal);

		createCell4Object(wb, row, 13, conciliacion.getConcilFondo(), 			 cellStyle);
		createCell4Object(wb, row, 14, conciliacion.getConcilTipoInversion(), 	 cellStyle);
		createCell4Object(wb, row, 15, conciliacion.getConcilTipoValor(), 		 cellStyle);
		createCell4Object(wb, row, 16, conciliacion.getConcilEmisora(), 		 cellStyle);
		createCell4Object(wb, row, 17, conciliacion.getConcilSerie(), 			 cellStyle);
		createCell4Object(wb, row, 18, conciliacion.getConcilTitulos(), 		 cellStyle);
		createCell4Object(wb, row, 19, conciliacion.getObservacion(), 		     cellStyle);

	}

	private void createRowConcilTres(XSSFWorkbook wb, int rowIndex, Sheet sheet, ConciliacionCarteraVO conciliacion, CellStyle cellStyle){

		LOGGER.debug("conciliacion = " + conciliacion + " estilo" + cellStyle.getFillBackgroundColor() + "  " + cellStyle.getFillBackgroundColorColor() );
		Row row = sheet.createRow(rowIndex);

		createCell4Object(wb, row, 1, conciliacion.getFondo(), 					 cellStyle);
		createCell4Object(wb, row, 2, conciliacion.getTipoInversion(), 			 cellStyle);
		createCell4Object(wb, row, 3, conciliacion.getTipoValor(), 				 cellStyle);
		createCell4Object(wb, row, 4, conciliacion.getEmisora(), 				 cellStyle);
		createCell4Object(wb, row, 5, conciliacion.getSerie(), 					 cellStyle);
		createCell4Object(wb, row, 6, conciliacion.getTitulos(), 				 cellStyle);

		createCell4Object(wb, row, 7, conciliacion.getConcilFondo(), 			 cellStyle);
		createCell4Object(wb, row, 8, conciliacion.getConcilTipoInversion(), 	 cellStyle);
		createCell4Object(wb, row, 9, conciliacion.getConcilTipoValor(), 		 cellStyle);
		createCell4Object(wb, row, 10, conciliacion.getConcilEmisora(), 		 cellStyle);
		createCell4Object(wb, row, 11, conciliacion.getConcilSerie(), 			 cellStyle);
		createCell4Object(wb, row, 12, conciliacion.getConcilTitulos(), 		 cellStyle);
		createCell4Object(wb, row, 13, conciliacion.getObservacion(),	 		 cellStyle);

	}

	private void crearRowConciliacionDatos(XSSFWorkbook wb, int rowIndex, Sheet sheet, ConciliacionCarteraVO conciliacion, CellStyle cellStyle){

		LOGGER.debug("conciliacion = " + conciliacion);
		Row row = sheet.createRow(rowIndex);

		createCell4Object(wb, row, 1, conciliacion.getFondo(), 					 cellStyle);
		createCell4Object(wb, row, 2, conciliacion.getTipoInversion(), 			 cellStyle);
		createCell4Object(wb, row, 3, conciliacion.getTipoValor(), 				 cellStyle);
		createCell4Object(wb, row, 4, conciliacion.getEmisora(), 				 cellStyle);
		createCell4Object(wb, row, 5, conciliacion.getSerie(), 					 cellStyle);
		createCell4Object(wb, row, 6, conciliacion.getTitulos(), 				 cellStyle);
		if(conciliacion.getOperacion() != null && !conciliacion.getOperacion().equals(""))
			createCell4Object(wb, row, 7, conciliacion.getOperacion(), 			 cellStyle);

	}

	private Cell createCell4Object(XSSFWorkbook wb, Row row, int col, Object obj, CellStyle cellStyle ){

		Cell cell = row.createCell(col);

		this.setValue(wb, cell, cellStyle, obj);

		cell.setCellStyle(cellStyle);

		return cell;
	}

	private XSSFCellStyle createCellStyle( XSSFWorkbook wb, short fillColor, HorizontalAlignment align ,VerticalAlignment verticalAlign, Short rotation, boolean bold, boolean borders, boolean delgado, short color ){

		XSSFCellStyle cellStyle = wb.createCellStyle();
		Font font = wb.createFont();
		font.setColor(color);

		cellStyle.setFont(font);

		if(fillColor > 0){
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			if(HSSFColor.HSSFColorPredefined.RED.getIndex()== fillColor) {
				cellStyle.setFillForegroundColor(HSSFColor.HSSFColorPredefined.YELLOW.getIndex());
			}else {
				cellStyle.setFillForegroundColor(fillColor);
			}
		}

		if(rotation != null){
			cellStyle.setRotation(rotation);
		}

		if(align != null){
			cellStyle.setAlignment(align);
		}

		if(verticalAlign != null){
			cellStyle.setVerticalAlignment(verticalAlign);
		}

		if(bold){
			font.setBold(true);
			cellStyle.setFont(font);
		}


		if(borders && !delgado){
			cellStyle.setBorderBottom(BorderStyle.THICK);
			cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderLeft(BorderStyle.THICK);
			cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderRight(BorderStyle.THICK);
			cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderTop(BorderStyle.THICK);
			cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		}

		if(borders && delgado){
			cellStyle.setBorderBottom(BorderStyle.THIN);
			cellStyle.setBottomBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderLeft(BorderStyle.THIN);
			cellStyle.setLeftBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderRight(BorderStyle.THIN);
			cellStyle.setRightBorderColor(IndexedColors.BLACK.getIndex());
			cellStyle.setBorderTop(BorderStyle.THIN);
			cellStyle.setTopBorderColor(IndexedColors.BLACK.getIndex());
		}

		return cellStyle;
	}

	private CellStyle createCellStyle(XSSFWorkbook wb, short fillColor, HorizontalAlignment align ,VerticalAlignment verticalAlign, Short rotation, 
			Short fontColor, Boolean boldWeight,
			BorderStyle borderLeft, BorderStyle borderRight, BorderStyle borderBottom, BorderStyle borderTop
			){

		XSSFCellStyle cellStyle = wb.createCellStyle();
		Font font = wb.createFont();
		if(fontColor != null)
			font.setColor(fontColor);

		if(fillColor > 0){
			cellStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);
			cellStyle.setFillForegroundColor(fillColor);
		}

		if(rotation != null){
			cellStyle.setRotation(rotation);
		}

		if(align != null){
			cellStyle.setAlignment(align);
		}

		if(verticalAlign != null){
			cellStyle.setVerticalAlignment(verticalAlign);
		}

		if(boldWeight != null)
			font.setBold(boldWeight);

		cellStyle.setFont(font);

		if(boldWeight != null)
			cellStyle.setBorderLeft(borderLeft);

		if(boldWeight != null)
			cellStyle.setBorderRight(borderRight);

		if(boldWeight != null)
			cellStyle.setBorderBottom(borderBottom);

		if(boldWeight != null)
			cellStyle.setBorderTop(borderTop);


		return cellStyle;
	}

	private void escribeFecha(XSSFWorkbook wb, Sheet sheetMapeo, int fila, int columna, Date fecha){
		SimpleDateFormat dateFormat = new SimpleDateFormat("EEEE, d MMMM yyyy ", new Locale("es", "ES"));
		Row row = sheetMapeo.getRow(fila);
		writeCell4Object(wb, row, columna, dateFormat.format(fecha));
	}

	private void setValue(XSSFWorkbook wb, Cell cell, CellStyle cellStyle, Object obj){

		if(obj instanceof String){
			cell.setCellValue((String) obj);
			cell.setCellType(CellType.STRING);
		}else if(obj instanceof BigDecimal){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0;\\-#,##0"));
			cell.setCellValue( ((BigDecimal) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Integer){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0;\\-#,##0"));
			cell.setCellValue( ((Integer) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Long){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0;\\-#,##0"));
			cell.setCellValue( ((Long) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Float){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0;\\-#,##0"));
			cell.setCellValue( ((Float) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Double){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("#,##0;\\-#,##0"));
			cell.setCellValue( ((Double) obj).doubleValue() );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof java.sql.Date){
			CreationHelper createHelper = wb.getCreationHelper();
			cellStyle.setDataFormat(createHelper.createDataFormat().getFormat("dd/MM/yyyy"));
			cell.setCellValue( new Date(((java.sql.Date) obj).getTime()) );
			cell.setCellType(CellType.NUMERIC);
		}else if(obj instanceof Boolean){
			cell.setCellValue( ((Boolean) obj).booleanValue() );
			cell.setCellType(CellType.BOOLEAN);
		}else{
			cell.setCellType(CellType.BLANK);
		}

	}

	private Cell writeCell4Object(XSSFWorkbook wb, Row row, int col, Object obj){

		Cell cell = row.getCell(col);

		if(cell != null){
			CellStyle cellStyle = cell.getCellStyle();

			this.setValue(wb, cell, cellStyle, obj);

			cell.setCellStyle(cellStyle);
		}
		return cell;
	}

	private void autoAdjustColsWitdth(Sheet sheet, int[] cols){
		for(int x=0; x<cols.length; x++){
			sheet.autoSizeColumn(cols[x]);
		}
	}
}
