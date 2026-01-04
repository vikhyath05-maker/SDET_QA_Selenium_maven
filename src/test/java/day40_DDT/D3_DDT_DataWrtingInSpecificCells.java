package day40_DDT;

import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class D3_DDT_DataWrtingInSpecificCells {

	public static void main(String[] args) throws IOException {

		FileOutputStream file = new FileOutputStream(System.getProperty("user.dir") + "/Testdata/specificCell.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("sheet1");
		XSSFRow row = sheet.createRow(3);
		XSSFCell cell = row.createCell(7);
		cell.setCellValue("wecome to java");
		
		workbook.write(file);
		workbook.close();
		file.close();
		System.out.println("File is created ");
	}
	
}