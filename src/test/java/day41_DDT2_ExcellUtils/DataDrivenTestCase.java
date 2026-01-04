package day41_DDT2_ExcellUtils;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class DataDrivenTestCase {

    public static void main(String[] args) {

        // Setup ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();
        WebDriver driver = new ChromeDriver();

        try {
            String url = "https://fd-calculator.in/result";
            driver.get(url);
            driver.manage().window().maximize();
            driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

            String filepath = System.getProperty("user.dir") + "/Testdata/Excell_DDT_Testing.xlsx";
            ExcelUtils excel = new ExcelUtils(filepath, "Sheet1");
            int rowCount = excel.getRowCount();

            for (int i = 1; i <= rowCount; i++) {
                String fdAmount = excel.getCellData(i, 0);
                String rateOfInterest = excel.getCellData(i, 1);
                String periodInNumbers = excel.getCellData(i, 2);
                String periodInText = excel.getCellData(i, 3);
                String compoundingFrequency = excel.getCellData(i, 4);
                String expectedMaturityAmount = excel.getCellData(i, 7);
                String expectedInterestEarned = excel.getCellData(i, 8);

                // Input FD Amount
                WebElement amountField = driver.findElement(By.xpath("//*[@id='amountInputField']"));
                amountField.clear();
                amountField.sendKeys(fdAmount);

                // Input Rate of Interest
                WebElement interestField = driver.findElement(By.xpath("//*[@id='interestInputField']"));
                interestField.clear();
                interestField.sendKeys(rateOfInterest);

                // Input Period
                WebElement periodField = driver.findElement(By.xpath("//*[@id='periodInputField']"));
                periodField.clear();
                periodField.sendKeys(periodInNumbers);

                // Select Period Type
                WebElement periodSelect = driver.findElement(By.xpath("//*[@id='amountSelectField']"));
                Select selectPeriod = new Select(periodSelect);
                selectPeriod.selectByVisibleText(periodInText);

                // Select Compounding Frequency
                WebElement frequencySelect = driver.findElement(By.xpath("//*[@id='frequencySelectField']"));
                Select selectFrequency = new Select(frequencySelect);
                selectFrequency.selectByVisibleText(compoundingFrequency);

                // Click Calculate
                driver.findElement(By.xpath("//*[@id='calculateButton']")).click();

                // Wait for results to load
                Thread.sleep(2000); // Consider using WebDriverWait for better practice

                // Retrieve Results
                String actualMaturityAmount = driver.findElement(By.xpath("//*[@id='futureValue']")).getText();
                String actualInterestEarned = driver.findElement(By.xpath("//*[@id='totalInterestEarned']")).getText();

                // Compare and Write Results
                if (actualMaturityAmount.equals(expectedMaturityAmount) && actualInterestEarned.equals(expectedInterestEarned)) {
                    excel.setCellData("Pass", i, 9);
                    // Thread.sleep(2000);
                } else {
                    excel.setCellData("Fail", i, 9);
                   // Thread.sleep(2000);
                }
            }

            excel.closeWorkbook();

        } catch (Exception e) {
            e.printStackTrace();
        } finally {
        	System.out.println("Testing is done successfully");
            driver.quit();
        }
    }
}