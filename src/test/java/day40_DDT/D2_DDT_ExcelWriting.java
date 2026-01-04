package day40_DDT;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class D2_DDT_ExcelWriting {

    public static void main(String[] args) throws IOException {
    	
        // Create the file output stream
        FileOutputStream file = new FileOutputStream(
                (System.getProperty("user.dir")) + "\\Testdata\\ExcelWriting3.xlsx");

        // Create a new workbook
        XSSFWorkbook workbook = new XSSFWorkbook();
        XSSFSheet sheet = workbook.createSheet("Sheet2");

        // Create the first row with headers
        XSSFRow row1 = sheet.createRow(0);
        row1.createCell(0).setCellValue("Sr.No");
        row1.createCell(1).setCellValue("Venues");
        row1.createCell(2).setCellValue("Match Type");

        System.out.println("Total Cells in row 1 are : " + sheet.getRow(0).getLastCellNum());

        // Create the second row with data
        XSSFRow row2 = sheet.createRow(1); // Change index from 0 to 1
        row2.createCell(0).setCellValue("1");
        row2.createCell(1).setCellValue("Hyderabad");
        row2.createCell(2).setCellValue("ODI");

        System.out.println("Total Cells in row 2 are : " + sheet.getRow(1).getLastCellNum());

        // Create the third row with data
        XSSFRow row3 = sheet.createRow(2); // Change index from 0 to 2
        row3.createCell(0).setCellValue("2");
        row3.createCell(1).setCellValue("Mumbai");
        row3.createCell(2).setCellValue("T20");

        System.out.println("Total Cells in row 3 are : " + sheet.getRow(2).getLastCellNum());

        // Write to the file
        workbook.write(file);

        // Close the file and workbook
        file.close();
        workbook.close();
    }
}
