package com.pro.mejorEjecucion.service;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

import org.apache.poi.ss.usermodel.Workbook;

import com.pro.mejorEjecucion.pojo.DesviacionEstandarCalculada;

public interface ExcelService {

	byte[] generarExcel(List<DesviacionEstandarCalculada> listDesviacion) throws IOException;

}
