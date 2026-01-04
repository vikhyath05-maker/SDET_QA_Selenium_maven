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
import java.time.Instant;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class English_To_Spanish_Language_Testing2 {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();

		System.out.println("Execution started :-");

		try {
			String baseUrl = "https://enrollmedicare.aetna.com/s/shop?tfn=&ZipCode=10001&CountyFIPS=36061&PlanYear=2025&step=PlanList&PlanID=H5521-537-2025";
			driver.get(baseUrl);

			// Extract English content
			System.out.println("Extracting English content...");
			Instant startEnglish = Instant.now();
			Map<String, String> englishContent = extractFullPageContent(driver, "English");
			Instant endEnglish = Instant.now();
			double timeEnglish = Duration.between(startEnglish, endEnglish).toMillis() / 1000.0;

			int totalEnglish = englishContent.size();
			System.out.println("\nEnglish language content completed");
			System.out.println("Time taken to complete page scan: " + timeEnglish + " seconds");
			System.out.println("==================================");

			// Switch to Spanish
			WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement langbtn = driver.findElement(By.xpath("(//a[@class='langLink'])[1]"));
			js.executeScript("arguments[0].click()", langbtn);

			// WebElement langButton =
			// wait.until(ExpectedConditions.elementToBeClickable(By.xpath("(//a[@class='langLink'])[1]")));
			// langButton.click();
			Thread.sleep(3000); // Wait for language switch

			// Extract Spanish content
			System.out.println("Extracting Spanish content...");
			Instant startSpanish = Instant.now();
			Map<String, String> spanishContent = extractFullPageContent(driver, "Spanish");
			Instant endSpanish = Instant.now();
			double timeSpanish = Duration.between(startSpanish, endSpanish).toMillis() / 1000.0;

			int totalSpanish = spanishContent.size();
			System.out.println("\nSpanish language content completed");
			System.out.println("Time taken to complete page scan: " + timeSpanish + " seconds");

			// Generate Excel report and print summary
			generateExcelReport(englishContent, spanishContent);
			System.out.println("\nTotal element scanned: " + totalEnglish);
			int matchingElements = countMatchingElements(englishContent, spanishContent);
			System.out.println("Total Elements are matching: " + matchingElements);
			System.out.println("Total Elements are not matching: " + (totalEnglish - matchingElements));

		} catch (Exception e) {
			e.printStackTrace();
		} finally {
			driver.quit();
		}
	}

	// Extracts all visible text while scrolling
	public static Map<String, String> extractFullPageContent(WebDriver driver, String language) {
		Map<String, String> pageContent = new LinkedHashMap<>();
		JavascriptExecutor js = (JavascriptExecutor) driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

		// Scroll to the top first
		js.executeScript("window.scrollTo(0, 0);");

		long lastHeight = (long) js.executeScript("return document.body.scrollHeight");
		boolean reachedBottom = false;
		int count = 0;

		while (!reachedBottom) {
			for (int i = 0; i < lastHeight; i += 500) {
				js.executeScript("window.scrollBy(0, 500);");
				try {
					Thread.sleep(500);
				} catch (InterruptedException ignored) {
				}
			}

			long newHeight = (long) js.executeScript("return document.body.scrollHeight");
			if (newHeight == lastHeight) {
				reachedBottom = true;
			}
			lastHeight = newHeight;
		}

		// Ensure all dynamic content is loaded
		try {
			Thread.sleep(2000);
		} catch (InterruptedException ignored) {
		}

		// Extract visible text, avoiding duplicates & language buttons
		List<WebElement> elements = wait.until(ExpectedConditions
				.presenceOfAllElementsLocatedBy(By.xpath("//*[not(self::script) and not(self::style)]")));
		System.out.print("Total Elements Scanned : 0"); // Static text, only number changes
		for (WebElement element : elements) {
			try {
				String text = element.getText().trim();
				if (!text.isEmpty() && !text.equalsIgnoreCase("Español") && !text.equalsIgnoreCase("English")
						&& !pageContent.containsValue(text)) {
					count++;
					System.out.print("\rTotal Elements Scanned : " + count); // Updates the number dynamically
					pageContent.put("Element_" + count, text);
				}
			} catch (StaleElementReferenceException ignored) {
			}
		}
		System.out.println();
		return pageContent;
	}

	// Compare English & Spanish content
	public static int countMatchingElements(Map<String, String> english, Map<String, String> spanish) {
		int matchCount = 0;
		for (Map.Entry<String, String> entry : english.entrySet()) {
			String engText = entry.getValue();
			String spanText = spanish.getOrDefault(entry.getKey(), "");
			if (engText.equalsIgnoreCase(spanText)) {
				matchCount++;
			}
		}
		return matchCount;
	}

	// Creates a styled Excel report
	public static void generateExcelReport(Map<String, String> english, Map<String, String> spanish) {
		String filePath = "C:\\Users\\ADC\\eclipse-workspace\\SDET_QA_Selenium_maven\\Testdata\\L10N_Testing_Results2.xlsx";

		Workbook workbook = new XSSFWorkbook();
		Sheet sheet = workbook.createSheet("Language Comparison");

		// Header style with background color
		CellStyle headerStyle = workbook.createCellStyle();
		Font font = workbook.createFont();
		font.setBold(true);
		font.setColor(IndexedColors.WHITE.getIndex());
		headerStyle.setFont(font);
		headerStyle.setFillForegroundColor(IndexedColors.DARK_BLUE.getIndex());
		headerStyle.setFillPattern(FillPatternType.SOLID_FOREGROUND);

		// Border style for cells
		CellStyle borderStyle = workbook.createCellStyle();
		borderStyle.setBorderTop(BorderStyle.THIN);
		borderStyle.setBorderBottom(BorderStyle.THIN);
		borderStyle.setBorderLeft(BorderStyle.THIN);
		borderStyle.setBorderRight(BorderStyle.THIN);

		// Create header row
		Row headerRow = sheet.createRow(0);
		String[] headers = { "Element No.", "English Text", "Spanish Text", "Match Status" };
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
			row.createCell(3).setCellValue(englishText.equalsIgnoreCase(spanishText) ? "✅ Match" : "❌ Mismatch");

			// Apply border style
			for (int j = 0; j < headers.length; j++) {
				row.getCell(j).setCellStyle(borderStyle);
			}
		}

		// Auto-size columns
		for (int i = 0; i < headers.length; i++) {
			sheet.autoSizeColumn(i);
		}

		try (FileOutputStream fileOut = new FileOutputStream(filePath)) {
			workbook.write(fileOut);
			System.out.println("Comparison report saved: " + filePath);
		} catch (IOException e) {
			System.out.println("Error writing Excel report: " + e.getMessage());
		}
	}
}
