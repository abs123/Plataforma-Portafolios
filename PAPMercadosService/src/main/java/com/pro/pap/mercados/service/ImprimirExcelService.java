package com.pro.pap.mercados.service;




import java.io.IOException;
import java.io.InputStream;
import org.apache.poi.ss.usermodel.Workbook;


public interface ImprimirExcelService {
	public static Integer JSON = 1;
	public static Integer TXT = 2;
	public StringBuilder ExcelToDocument(InputStream in,Integer type) throws IOException;
	public String getDocument();

	void formatearFechas(boolean formatear);
	void formatearFechas(boolean formatear, String formatoFecha);

}