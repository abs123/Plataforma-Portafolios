package com.pro.pap.mercados.util;

import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.Workbook;

public class NewStyleFactory implements CellStyleFactory {

    private NewStyleFactory() {
    }

    public static NewStyleFactory newStyle() {
        return new NewStyleFactory();
    }

    @Override
    public CellStyle create(Workbook workbook) {
        return workbook.createCellStyle();
    }
}
