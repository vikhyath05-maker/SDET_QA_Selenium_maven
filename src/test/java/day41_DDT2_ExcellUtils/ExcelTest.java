package day41_DDT2_ExcellUtils;

public class ExcelTest {
    public static void main(String[] args) {
        ExcelUtils excel = new ExcelUtils("C:\\Users\\ADC\\eclipse-workspace\\SDET_QA_Selenium_maven\\Testdata\\ExcelReading.xlsx", "Sheet1");

        String data = excel.getCellData(2, 0);
        System.out.println("Cell Data: " + data);

        excel.setCellData("Passed", 1, 4);

        excel.closeWorkbook();
    }
}