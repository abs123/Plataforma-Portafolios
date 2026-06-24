package com.pro.pap.utils;

import org.apache.poi.ss.usermodel.IndexedColors;

public class ConciliacionCellFormater implements CellFormater {

	public Short getExpColor(String text) {
		Short val = null;
		if(text != null){
			switch( text ){
			case "ACTIVO":
				val = IndexedColors.LIGHT_GREEN.getIndex();
				break;
			case "PASIVO":
				val = IndexedColors.LIGHT_ORANGE.getIndex();
				break;
			case "CAPITAL":
				val = IndexedColors.LIGHT_BLUE.getIndex();
				break;
			case "CTAS RES INGRESOS":
				val = IndexedColors.LIGHT_YELLOW.getIndex();
				break;
			case "CTAS RES EGRESOS":
				val = IndexedColors.LAVENDER.getIndex();
				break;
			case "CTA RES INGRESOS":
				val = IndexedColors.TURQUOISE.getIndex();
				break;
			case "CTAS DE ORDEN":
				val = IndexedColors.PALE_BLUE.getIndex();
				break;
			}
		}
		return val;
	}

	public int getQueryColFmt() {
		return 2;
	}

}
