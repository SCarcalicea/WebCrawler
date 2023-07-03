package com.example.webcrawler.export;

import com.example.webcrawler.Constants;
import com.example.webcrawler.search.engine.Util;
import com.example.webcrawler.service.BasicProductDataModel;
import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFFont;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileOutputStream;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class ExcelExporterLongRow {

    public static boolean exportToExcel(List<BasicProductDataModel> finalProducts, String fullPath) {

        Map<String, List<BasicProductDataModel>> longRows = finalProducts.stream().collect(Collectors.groupingBy(BasicProductDataModel::getCautare));

        try {
            Workbook workbook = new XSSFWorkbook();
            Sheet sheet = workbook.createSheet("Produse");
            Util.sortByPrice(finalProducts);
            generateHeader(sheet, workbook);

            writeRows(sheet, workbook, longRows);

            sheet.autoSizeColumn(0, true);
            sheet.autoSizeColumn(1, true);
            sheet.autoSizeColumn(2, true);
            sheet.autoSizeColumn(3, true);
            sheet.autoSizeColumn(4, true);
            sheet.autoSizeColumn(5, true);
            sheet.autoSizeColumn(6, true);
            sheet.autoSizeColumn(7, true);

            if (fullPath == null || fullPath.isEmpty()) {
                fullPath = "rezultat_procesat.xlsx";
            }

            if (!fullPath.endsWith(".xlsx")) {
                fullPath = fullPath + "\\rezultat_procesat.xlsx";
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

        List<String> providers = Constants.getAllProviders();
        List<String> excellHeaderValues = Arrays.asList("S TVA", "S FTVA", "P TVA", "P FTVA");
        String sodentColumnHeader = "Cod produs";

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
        headerCell.setCellValue("Cod");
        headerCell.setCellStyle(headerStyle);

        headerCell = header.createCell(1);
        headerCell.setCellValue("Denumire");
        headerCell.setCellStyle(headerStyle);

        int counter = 2;
        for (String provider : providers) {
            headerCell = header.createCell(counter);
            headerCell.setCellValue(provider);
            headerCell.setCellStyle(headerStyle);
            counter++;

            if (provider.equals("Sodent")) {
                headerCell = header.createCell(counter);
                headerCell.setCellValue(sodentColumnHeader);
                headerCell.setCellStyle(headerStyle);
                counter++;
            }

            for (String headers : excellHeaderValues) {
                headerCell = header.createCell(counter);
                headerCell.setCellValue(headers);
                headerCell.setCellStyle(headerStyle);
                counter++;
            }
        }
    }

    private static void writeRows(Sheet sheet, Workbook workbook, Map<String, List<BasicProductDataModel>> finalProducts) {

        List<String> providers = Constants.getAllProviders();

        CellStyle style = workbook.createCellStyle();
        style.setWrapText(true);

        int rowNumber = 1;
        for (String key : finalProducts.keySet()) {
            Row row = sheet.createRow(rowNumber);
            Cell headerCell = row.createCell(0);
            headerCell.setCellValue(key);
            headerCell.setCellStyle(style);

            BasicProductDataModel sodentProductRefference = getProductDataModel("Sodent", finalProducts.get(key)).orElse(null);

            headerCell = row.createCell(1);
            headerCell.setCellValue(sodentProductRefference == null ? finalProducts.get(key).get(0).getDenumire() : sodentProductRefference.getDenumire());
            headerCell.setCellStyle(style);

            int counter = 2;
            for (String provider : providers) {
                List<BasicProductDataModel> products = finalProducts.get(key);
                Optional<BasicProductDataModel> productDataModel = getProductDataModel(provider, products);

                headerCell = row.createCell(counter);
                headerCell.setCellValue(provider);
                headerCell.setCellStyle(style);
                counter++;

                if (provider.equals("Sodent")) {
                    headerCell = row.createCell(counter);
                    headerCell.setCellValue(productDataModel.isPresent() ? productDataModel.get().getCodProdus() : "");
                    headerCell.setCellStyle(style);
                    counter++;
                }

                BasicProductDataModel currentProduct = productDataModel.orElse(null);
                double defaultValue = 0.0;

                headerCell = row.createCell(counter);
                headerCell.setCellValue(productDataModel.isPresent() ? getFormattedPrice(currentProduct.getPretStandardCuTVA()) : defaultValue);
                headerCell.setCellStyle(style);
                counter++;

                headerCell = row.createCell(counter);
                headerCell.setCellValue(productDataModel.isPresent() ? getFormattedPrice(currentProduct.getPretStandardFaraTVA()) : defaultValue);
                headerCell.setCellStyle(style);
                counter++;

                headerCell = row.createCell(counter);
                headerCell.setCellValue(productDataModel.isPresent() ? getFormattedPrice(currentProduct.getPretCuTVA()) : defaultValue);
                headerCell.setCellStyle(style);
                counter++;

                headerCell = row.createCell(counter);
                headerCell.setCellValue(productDataModel.isPresent() ? getFormattedPrice(currentProduct.getPretFaraTVA()) : defaultValue);
                headerCell.setCellStyle(style);
                counter++;
            }
            rowNumber++;
        }

    }

    private static Optional<BasicProductDataModel> getProductDataModel(String provider, List<BasicProductDataModel> products) {
        Optional<BasicProductDataModel> productDataModel = Optional.empty();
        try {
            productDataModel = products.stream()
                    .filter(basicProductDataModel -> basicProductDataModel.getFurnizor().toLowerCase().contains(provider.toLowerCase()))
                    .filter(BasicProductDataModel::isCheapest)
                    .filter(filteredProduct -> !filteredProduct.getPretCuTVA().equals("0,00") && !filteredProduct.getPretStandardCuTVA().equals("0,00"))
                    .findFirst();
        } catch (Exception ex) {
            System.out.println("Nu se poate procesa rezultatul pentur provider-ul:" + provider);
        }
        return productDataModel;
    }

    private static double getFormattedPrice(String price) {

        String initialPrice = price;
        price = price.trim();
        if (price.startsWith(",")) {
            price = 0 + price;
        }

        String tempPrice = price;
        if (price.contains(",")) {
            price = price.replace(",", ".");
        }

        if (price.contains(" ")) {
            price = price.replace(" ", "");
        }

        try {
            return Double.parseDouble(price);
        } catch (Exception ex) {

            if (ex.getMessage().equals("multiple points")) {
                try {
                    tempPrice = tempPrice.replace(".", "")
                            .replace(",", ".");

                    return Double.parseDouble(tempPrice);
                } catch (Exception e) {
                    System.out.println("Nu se poate corecta pretul! Pret initial: " + initialPrice + "| Pret corectat: " + tempPrice);
                    return 0.0;
                }
            }

            System.out.println("Nu se poate corecta pretul! Pret initial: " + initialPrice + "| Pret corectat: " + price);
            return 0.0;
        }
    }
}