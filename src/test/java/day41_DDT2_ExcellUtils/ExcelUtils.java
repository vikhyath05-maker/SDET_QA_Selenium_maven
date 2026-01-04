package day41_DDT2_ExcellUtils;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ExcelUtils {
    private String filePath;
    private Workbook workbook;
    private Sheet sheet;

    public ExcelUtils(String filePath, String sheetName) {
        try (FileInputStream fis = new FileInputStream(filePath)) {
            this.filePath = filePath;
            workbook = new XSSFWorkbook(fis);
            sheet = workbook.getSheet(sheetName);
            if (sheet == null) {
                throw new IllegalArgumentException("Sheet \"" + sheetName + "\" does not exist in " + filePath);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public int getRowCount() {
        return sheet.getLastRowNum();
    }

    public int getCellCount(int rowNum) {
        Row row = sheet.getRow(rowNum);
        return (row == null) ? 0 : row.getLastCellNum();
    }

    public String getCellData(int rowNum, int colNum) {
        try {
            Row row = sheet.getRow(rowNum);
            if (row == null) return "";
            Cell cell = row.getCell(colNum);
            if (cell == null) return "";
            DataFormatter formatter = new DataFormatter();
            return formatter.formatCellValue(cell);
        } catch (Exception e) {
            return "";
        }
    }

    public void setCellData(String data, int rowNum, int colNum) {
        try {
            Row row = sheet.getRow(rowNum);
            if (row == null) row = sheet.createRow(rowNum);
            Cell cell = row.getCell(colNum);
            if (cell == null) cell = row.createCell(colNum);

            cell.setCellValue(data);

            try (FileOutputStream fos = new FileOutputStream(filePath)) {
                workbook.write(fos);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public List<List<String>> readSheetData() {
        List<List<String>> data = new ArrayList<>();
        int rowCount = sheet.getLastRowNum();

        for (int i = 0; i <= rowCount; i++) {
            List<String> rowData = new ArrayList<>();
            Row row = sheet.getRow(i);
            if (row != null) {
                int colCount = row.getLastCellNum();
                for (int j = 0; j < colCount; j++) {
                    rowData.add(getCellData(i, j));
                }
            }
            data.add(rowData);
        }
        return data;
    }

    public void closeWorkbook() {
        try {
            workbook.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}