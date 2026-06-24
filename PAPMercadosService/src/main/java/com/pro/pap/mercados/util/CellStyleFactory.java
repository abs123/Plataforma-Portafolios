package com.pro.pap.mercados.util;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Workbook;

public interface CellStyleFactory {
    CellStyle create(Workbook workbook);
}