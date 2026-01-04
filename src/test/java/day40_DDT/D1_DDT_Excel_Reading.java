package day40_DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class D1_DDT_Excel_Reading {

	public static void main(String[] args) throws IOException {

		// String filepath = System.getProperty("user.dir") +
		// "\\Testdata\\ExcelReading.xlsx";
		FileInputStream file = new FileInputStream((System.getProperty("user.dir")) + "\\Testdata\\ExcelReading.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook(file);
		XSSFSheet sheet = workbook.getSheet("Sheet1");
		int totalRows = sheet.getLastRowNum();
		int totalColumns = sheet.getRow(0).getLastCellNum();

		for (int i = 0; i <= totalRows; i++) {

			XSSFRow currentRow = sheet.getRow(i);

			for (int j = 0; j < totalColumns; j++) {

				XSSFCell cell = currentRow.getCell(j);
				// String data =cell.toString();

				System.out.print(cell.toString() + "     ");
			}
			System.out.println();
		}

		workbook.close();
		file.close();
	}

}
