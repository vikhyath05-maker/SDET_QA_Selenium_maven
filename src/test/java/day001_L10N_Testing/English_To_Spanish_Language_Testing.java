package day001_L10N_Testing;

import org.apache.poi.ss.usermodel.*;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.*;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.io.FileOutputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class English_To_Spanish_Language_Testing {
    public static void main(String[] args) {
        WebDriver driver = new ChromeDriver(); // No need to set driver path in Selenium 4
        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
        driver.manage().window().maximize();

        try {
            String baseUrl = "https://enrollmedicare.aetna.com/s/shop?tfn=&ZipCode=10001&CountyFIPS=36061&PlanYear=2025&step=PlanList";
            driver.get(baseUrl);

            // Read all content in English
            System.out.println("Extracting English content...");
            Map<String, String> englishContent = extractFullPageContent(driver);

            // Switch to Spanish
            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
            WebElement langButton = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@class='langLink'])[1]")));
            langButton.click();
            Thread.sleep(3000); // Wait for language switch

            // Read all content in Spanish
            System.out.println("Extracting Spanish content...");
            Map<String, String> spanishContent = extractFullPageContent(driver);

            // Generate Excel report
            generateExcelReport(englishContent, spanishContent);

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            driver.quit();
        }
    }

    // Extracts all visible text from the full page using smooth scrolling
    public static Map<String, String> extractFullPageContent(WebDriver driver) {
        Map<String, String> pageContent = new HashMap<>();
        JavascriptExecutor js = (JavascriptExecutor) driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        // Scroll to the top first
        js.executeScript("window.scrollTo(0, 0);");

        long lastHeight = (long) js.executeScript("return document.body.scrollHeight");
        boolean reachedBottom = false;
        int count = 1;

        while (!reachedBottom) {
            // **Smooth scrolling animation**
            for (int i = 0; i < lastHeight; i += 500) {
                js.executeScript("window.scrollBy(0, 500);");
                try { Thread.sleep(500); } catch (InterruptedException ignored) {}
            }

            long newHeight = (long) js.executeScript("return document.body.scrollHeight");
            if (newHeight == lastHeight) {
                reachedBottom = true;
            }
            lastHeight = newHeight;
        }

        // Ensure all dynamic content is loaded
        try { Thread.sleep(2000); } catch (InterruptedException ignored) {}

        // **Extract visible text after scrolling is complete**
        List<WebElement> elements = wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath("//*[not(self::script) and not(self::style)]")));
        for (WebElement element : elements) {
            try {
                String text = element.getText().trim();
                if (!text.isEmpty()) {
                    pageContent.put("Element_" + count, text);
                    count++;
                }
            } catch (StaleElementReferenceException e) {
                // **Handle stale elements by re-fetching them**
                elements = driver.findElements(By.xpath("//*[not(self::script) and not(self::style)]"));
                count = 1; // Restart count in case of page refresh
            }
        }
        return pageContent;
    }

    // Creates an Excel report for language comparison
    public static void generateExcelReport(Map<String, String> english, Map<String, String> spanish) {
        String filePath = "C:\\Users\\ADC\\eclipse-workspace\\SDET_QA_Selenium_maven\\Testdata\\L10N_Testing_Results.xlsx";

        Workbook workbook = new XSSFWorkbook();
        Sheet sheet = workbook.createSheet("Language Comparison");

        // Create header row with bold styling
        Row headerRow = sheet.createRow(0);
        String[] headers = {"Element No.", "English Text", "Spanish Text", "Match Status"};
        CellStyle headerStyle = workbook.createCellStyle();
        Font font = workbook.createFont();
        font.setBold(true);
        headerStyle.setFont(font);

        for (int i = 0; i < headers.length; i++) {
            Cell cell = headerRow.createCell(i);
            cell.setCellValue(headers[i]);
            cell.setCellStyle(headerStyle);
        }

        // Fill data
        int totalElements = Math.max(english.size(), spanish.size());
        for (int i = 1; i <= totalElements; i++) {
            Row row = sheet.createRow(i);
            row.createCell(0).setCellValue(i);

            String englishText = english.getOrDefault("Element_" + i, "N/A");
            String spanishText = spanish.getOrDefault("Element_" + i, "N/A");

            row.createCell(1).setCellValue(englishText);
            row.createCell(2).setCellValue(spanishText);

            // Compare translations
            String status = englishText.equalsIgnoreCase(spanishText) ? "✅ Match" : "❌ Mismatch";
            row.createCell(3).setCellValue(status);
        }

        // Auto-size columns for better readability
        for (int i = 0; i < headers.length; i++) {
            sheet.autoSizeColumn(i);
        }

        // Save Excel file
        try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
            workbook.write(fileOut);
            System.out.println("Comparison report saved: " + filePath);
        } catch (IOException e) {
            System.out.println("Error writing Excel report: " + e.getMessage());
        }
    }
}
