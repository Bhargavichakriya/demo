package com.medworld.utils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.FileInputStream;

public class ExcelUtils {

    public static Object[][] getExcelData(String filePath, String sheetName) {

        Object[][] data = null;

        try {
            System.out.println("\n=========== EXCEL DEBUG START ===========");
            System.out.println("Trying to load file: " + filePath);

            FileInputStream fis = new FileInputStream(filePath);
            Workbook workbook = new XSSFWorkbook(fis);

            Sheet sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                System.out.println("❌ ERROR: Sheet '" + sheetName + "' NOT FOUND!");
                workbook.close();
                fis.close();
                return null;
            }

            System.out.println("✔ File loaded successfully");
            System.out.println("✔ Sheet found: " + sheetName);

            int rows = sheet.getPhysicalNumberOfRows();
            int cols = sheet.getRow(0).getLastCellNum();

            System.out.println("Rows detected = " + rows);
            System.out.println("Cols detected = " + cols);

            data = new Object[rows - 1][cols];

            // Read rows starting from row 1 (skip header)
            for (int i = 1; i < rows; i++) {
                Row row = sheet.getRow(i);

                for (int j = 0; j < cols; j++) {
                    Cell cell = row.getCell(j);
                    data[i - 1][j] = (cell == null) ? "" : cell.toString().trim();

                    System.out.println("Read Cell[" + i + "][" + j + "] = " + data[i - 1][j]);
                }
            }

            workbook.close();
            fis.close();

            System.out.println("=========== EXCEL DEBUG END ===========\n");

        } catch (Exception e) {
            System.out.println("❌ EXCEPTION WHILE READING EXCEL:");
            e.printStackTrace();
        }

        return data;
    }
}
