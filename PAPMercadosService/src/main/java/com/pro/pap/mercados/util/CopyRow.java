package com.pro.pap.mercados.util;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellStyle;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.util.CellRangeAddress;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import static com.pro.pap.mercados.util.ClonedStyleFactory.newStyleBasedOn;

public class CopyRow {

    /**
     * Copies a row from a row index on the given workbook and sheet to another row index. If the destination row is
     * already occupied, shift all rows down to make room.
     *
     */
    public static void copyRow(Workbook workbook, Sheet worksheet, Integer from, Integer to) {
        Row sourceRow = worksheet.getRow(from.intValue());
        Row newRow = worksheet.getRow(to.intValue());

        if (alreadyExists(newRow))
            worksheet.shiftRows(to.intValue(), worksheet.getLastRowNum(), 1);
        else
            newRow = worksheet.createRow(to.intValue());

        for (int i = 0; i < sourceRow.getLastCellNum(); i++) {
            Cell oldCell = sourceRow.getCell(i);
            Cell newCell = newRow.createCell(i);
            if (oldCell != null) {
                copyCellStyle(workbook, oldCell, newCell);
                copyCellComment(oldCell, newCell);
                copyCellHyperlink(oldCell, newCell);
                copyCellDataTypeAndValue(oldCell, newCell);
            }
        }

        copyAnyMergedRegions(worksheet, sourceRow, newRow);
    }
    
    public static void copyRow(XSSFWorkbook workbook, XSSFSheet worksheet, Integer from, Integer to) {
    	XSSFRow sourceRow = worksheet.getRow(from.intValue());
    	XSSFRow newRow = worksheet.getRow(to.intValue());

        if (alreadyExists(newRow))
            worksheet.shiftRows(to.intValue(), worksheet.getLastRowNum(), 1);
        else
            newRow = worksheet.createRow(to.intValue());

        for (int i = 0; i < sourceRow.getLastCellNum(); i++) {
            XSSFCell oldCell = sourceRow.getCell(i);
            XSSFCell newCell = newRow.createCell(i);
            if (oldCell != null) {
                copyCellStyle(workbook, oldCell, newCell);
                copyCellComment(oldCell, newCell);
                copyCellHyperlink(oldCell, newCell);
                copyCellDataTypeAndValue(oldCell, newCell);
            }
        }

        copyAnyMergedRegions(worksheet, sourceRow, newRow);
    }

    private static void copyCellStyle(Workbook workbook, Cell oldCell, Cell newCell) {
        newCell.setCellStyle(newStyleBasedOn(oldCell).create(workbook));

    }
    
    private static void copyCellStyle(XSSFWorkbook workbook, XSSFCell oldCell, XSSFCell newCell) {
        newCell.setCellStyle(newStyleBasedOn(oldCell).create(workbook));
    }

    private static void copyCellComment(Cell oldCell, Cell newCell) {
        if (newCell.getCellComment() != null)
            newCell.setCellComment(oldCell.getCellComment());
    }
    
    private static void copyCellComment(XSSFCell oldCell, XSSFCell newCell) {
        if (newCell.getCellComment() != null)
            newCell.setCellComment(oldCell.getCellComment());
    }

    private static void copyCellHyperlink(Cell oldCell, Cell newCell) {
        if (oldCell.getHyperlink() != null)
            newCell.setHyperlink(oldCell.getHyperlink());
    }
    
    private static void copyCellHyperlink(XSSFCell oldCell, XSSFCell newCell) {
        if (oldCell.getHyperlink() != null)
            newCell.setHyperlink(oldCell.getHyperlink());
    }

    private static void copyCellDataTypeAndValue(Cell oldCell, Cell newCell) {
        setCellDataType(oldCell, newCell);
        setCellDataValue(oldCell, newCell);
    }
    
    private static void copyCellDataTypeAndValue(XSSFCell oldCell, XSSFCell newCell) {
        setCellDataType(oldCell, newCell);
        setCellDataValue(oldCell, newCell);
    }

    private static void setCellDataType(Cell oldCell, Cell newCell) {
        newCell.setCellType(oldCell.getCellType());
    }

    private static void setCellDataValue(Cell oldCell, Cell newCell) {
    	
    	if(oldCell.getCachedFormulaResultType() == CellType.BLANK){
    		newCell.setBlank();
    	}else if(oldCell.getCachedFormulaResultType() == CellType.BOOLEAN){
    		newCell.setCellValue(oldCell.getBooleanCellValue());
    	}else if(oldCell.getCachedFormulaResultType() == CellType.ERROR){
    		newCell.setCellErrorValue(oldCell.getErrorCellValue());
    	}else if(oldCell.getCachedFormulaResultType() == CellType.FORMULA){
    		newCell.setCellFormula(oldCell.getCellFormula());
    	}else if(oldCell.getCachedFormulaResultType() == CellType.NUMERIC){
    		newCell.setCellValue(oldCell.getNumericCellValue());
    	}else if(oldCell.getCachedFormulaResultType() == CellType.STRING){
    		newCell.setCellValue(oldCell.getRichStringCellValue());
    	}
    }
    
private static void setCellDataValue(XSSFCell oldCell, XSSFCell newCell) {
    	
    	if(oldCell.getCellType() == CellType.BLANK){
    		newCell.setBlank();
    	}else if(oldCell.getCellType() == CellType.BOOLEAN){
    		newCell.setCellValue(oldCell.getBooleanCellValue());
    	}else if(oldCell.getCellType() == CellType.ERROR){
    		newCell.setCellErrorValue(oldCell.getErrorCellValue());
    	}else if(oldCell.getCellType() == CellType.FORMULA){
    		newCell.setCellFormula(oldCell.getCellFormula());
    	}else if(oldCell.getCellType() == CellType.NUMERIC){
    		newCell.setCellValue(oldCell.getNumericCellValue());
    	}else if(oldCell.getCellType() == CellType.STRING){
    		newCell.setCellValue(oldCell.getRichStringCellValue());
    	}
    }

    private static boolean alreadyExists(Row newRow) {
        return newRow != null;
    }

    private static void copyAnyMergedRegions(Sheet worksheet, Row sourceRow, Row newRow) {
        for (int i = 0; i < worksheet.getNumMergedRegions(); i++)
            copyMergeRegion(worksheet, sourceRow, newRow, worksheet.getMergedRegion(i));
    }

    private static void copyMergeRegion(Sheet worksheet, Row sourceRow, Row newRow, CellRangeAddress mergedRegion) {
        CellRangeAddress range = mergedRegion;
        if (range.getFirstRow() == sourceRow.getRowNum()) {
            int lastRow = newRow.getRowNum() + (range.getFirstRow() - range.getLastRow());
            CellRangeAddress newCellRangeAddress = new CellRangeAddress(newRow.getRowNum(), lastRow, range.getFirstColumn(), range.getLastColumn());
            worksheet.addMergedRegion(newCellRangeAddress);
        }
    }

}