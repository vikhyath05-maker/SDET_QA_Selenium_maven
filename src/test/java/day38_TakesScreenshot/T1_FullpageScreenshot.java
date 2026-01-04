package day38_TakesScreenshot;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class T1_FullpageScreenshot {

	public static void main(String[] args) throws InterruptedException {
		String url = "https://automationpanda.com/2021/12/29/want-to-practice-test-automation-try-these-demo-sites/";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		JavascriptExecutor js=(JavascriptExecutor)driver;
		js.executeScript("document.body.style.zoom='40%'");
		// Type 1: Full page Screenshots
		TakesScreenshot ts = (TakesScreenshot) driver;
		File sourcefile = ts.getScreenshotAs(OutputType.FILE);
		File targetFile = new File(System.getProperty("user.dir")+"\\Screenshots\\Fullpages.png");
		sourcefile.renameTo(targetFile);
		// driver.quit();

		js.executeScript("document.body.style.zoom='50%'");
		// Type 2: Particular Section

		WebElement section = driver.findElement(By.xpath("//*[@id='post-12958']/header/div/img"));
		File sourcefile2 = section.getScreenshotAs(OutputType.FILE);
		File targetFile2 = new File(System.getProperty("user.dir") + "\\Screenshots\\section5.png");
		sourcefile2.renameTo(targetFile2);

		// Thread.sleep(3000);

		// Type 3: Particular WebElement

		js.executeScript("document.body.style.zoom='120%'");
		WebElement element3 = driver.findElement(By.xpath("//*[@id='div-comment-29345']/footer/div[1]/img"));
		File sourcefile3 = element3.getScreenshotAs(OutputType.FILE);
		File targetFile3 = new File(System.getProperty("user.dir") + "\\Screenshots\\element6.png");
		sourcefile3.renameTo(targetFile3);

		driver.quit();
	}

}
