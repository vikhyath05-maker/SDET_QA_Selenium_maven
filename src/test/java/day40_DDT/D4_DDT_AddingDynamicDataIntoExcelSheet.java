package day40_DDT;

import java.io.FileOutputStream;
import java.io.IOException;
import java.util.Scanner;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class D4_DDT_AddingDynamicDataIntoExcelSheet {

	public static void main(String[] args) throws IOException {
		// TODO Auto-generated method stub

		FileOutputStream file = new FileOutputStream(
				System.getProperty("user.dir") + "/Testdata/DynamicdataFromUser.xlsx");
		XSSFWorkbook workbook = new XSSFWorkbook();
		XSSFSheet sheet = workbook.createSheet("Dynamic data");
		Scanner sc = new Scanner(System.in);

		System.out.println("How many Rows you want you create");
		int rows = sc.nextInt();

		System.out.println("How many Columns you want you create");
		int cols = sc.nextInt();

		for (int i = 0; i < rows; i++) {

			XSSFRow currentRow = sheet.createRow(i);

			for (int j = 0; j <=cols; j++) {
				XSSFCell cell = currentRow.createCell(j);
				cell.setCellValue(sc.next());

			}
		}

		workbook.write(file);
		workbook.close();
		file.close();

	}

}
