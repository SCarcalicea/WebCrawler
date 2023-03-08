package com.example.webcrawler.export;

import com.example.webcrawler.search.engine.Util;
import com.example.webcrawler.service.BasicProductDataModel;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.util.List;

public class ExportToExcel {

    private ExportToExcel(){}

    public static boolean exportToExcel(List<BasicProductDataModel> finalProducts, String fullPath) {

        try {
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Produse");
            Util.sortByPrice(finalProducts);
            generateHeader(sheet, workbook);
            for (int i = 0; i < finalProducts.size(); i++) {
                writeRows(sheet, workbook, i + 1, finalProducts.get(i));
            }

            sheet.autoSizeColumn(0, true);
            sheet.autoSizeColumn(1, true);
            sheet.autoSizeColumn(2, true);
            sheet.autoSizeColumn(3, true);
            sheet.autoSizeColumn(4, true);
            sheet.autoSizeColumn(5, true);
            sheet.autoSizeColumn(6, true);
            sheet.autoSizeColumn(7, true);

            if (fullPath == null || fullPath.isEmpty()) {
                fullPath = "temp.xlsx";
            }

            if (!fullPath.endsWith(".xlsx")) {
                fullPath = fullPath + "\\temp.xlsx";
            }

            FileOutputStream outputStream = new FileOutputStream(fullPath);
            workbook.write(outputStream);
            try {
                workbook.close();
                outputStream.close();
            } catch (Exception e) {
                workbook.close();
                outputStream.close();
            }

        } catch (Exception e) {
            return false;
        }

        return true;
    }

    private static void generateHeader(Sheet sheet, Workbook workbook) {
        Row header = sheet.createRow(0);

        CellStyle headerStyle = workbook.createCellStyle();
        headerStyle.setFillForegroundColor(IndexedColors.LIGHT_BLUE.getIndex());
        headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        XSSFFont font = ((XSSFWorkbook) workbook).createFont();
        font.setFontName("Arial");
        font.setFontHeightInPoints((short) 16);
        font.setBold(true);
        headerStyle.setFont(font);

        Cell headerCell = header.createCell(0);
        headerCell.setCellValue("Nume furnizor");
        headerCell.setCellStyle(headerStyle);

        headerCell = header.createCell(1);
        headerCell.setCellValue("Website");
        headerCell.setCellStyle(headerStyle);

        headerCell = header.createCell(2);
        headerCell.setCellValue("Denumire produs");
        headerCell.setCellStyle(headerStyle);

        headerCell = header.createCell(3);
        headerCell.setCellValue("Nume scurt cautare");
        headerCell.setCellStyle(headerStyle);

        headerCell = header.createCell(4);
        headerCell.setCellValue("Pret standard cu TVA");
        headerCell.setCellStyle(headerStyle);

        headerCell = header.createCell(5);
        headerCell.setCellValue("Pret standard fara TVA");
        headerCell.setCellStyle(headerStyle);

        headerCell = header.createCell(6);
        headerCell.setCellValue("Pret cu TVA");
        headerCell.setCellStyle(headerStyle);

        headerCell = header.createCell(7);
        headerCell.setCellValue("Pret fara TVA");
        headerCell.setCellStyle(headerStyle);
    }

    private static void writeRows(Sheet sheet, Workbook workbook, int rowNumber, BasicProductDataModel finalProducts) {

        CellStyle style = workbook.createCellStyle();
        style.setWrapText(true);

        Row row = sheet.createRow(rowNumber);
        Cell cell = row.createCell(0);
        cell.setCellValue(finalProducts.getFurnizor());
        updateCellStyle(workbook, cell, finalProducts.isCheapest());

        cell = row.createCell(1);
        cell.setCellValue(finalProducts.getWebsite());
        updateCellStyle(workbook, cell, finalProducts.isCheapest());

        cell = row.createCell(2);
        cell.setCellValue(finalProducts.getDenumire());
        updateCellStyle(workbook, cell, finalProducts.isCheapest());

        cell = row.createCell(3);
        cell.setCellValue(finalProducts.getCautare());
        updateCellStyle(workbook, cell, finalProducts.isCheapest());

        cell = row.createCell(4);
        cell.setCellValue(finalProducts.getPretStandardCuTVA());
        updateCellStyle(workbook, cell, finalProducts.isCheapest());

        cell = row.createCell(5);
        cell.setCellValue(finalProducts.getPretStandardFaraTVA());
        updateCellStyle(workbook, cell, finalProducts.isCheapest());

        cell = row.createCell(6);
        cell.setCellValue(finalProducts.getPretCuTVA());
        updateCellStyle(workbook, cell, finalProducts.isCheapest());

        cell = row.createCell(7);
        cell.setCellValue(finalProducts.getPretFaraTVA());
        updateCellStyle(workbook, cell, finalProducts.isCheapest());
    }

    private static void updateCellStyle(Workbook workbook, Cell cell, boolean isCheap) {

        CellStyle cheapStyle = workbook.createCellStyle();
        cheapStyle.setFillForegroundColor(IndexedColors.ORANGE.getIndex());
        cheapStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

        cell.setCellStyle(isCheap ? cheapStyle : null);
    }


}
