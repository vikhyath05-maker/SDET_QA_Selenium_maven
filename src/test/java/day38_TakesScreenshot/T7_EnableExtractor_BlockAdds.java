package day38_TakesScreenshot;

import java.io.File;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class T7_EnableExtractor_BlockAdds {

	public static void main(String[] args) {
		String url = "https://customers.ai/blog/free-advertising-sites/";
		ChromeOptions option = new ChromeOptions();
//		File file = new File(
//				"C:\\Users\\ADC\\eclipse-workspace\\SDET_QA_Selenium_maven\\CRX_Extractor\\uBlock-Origin-Lite-Chrome-Web-Store.crx");
//		option.addExtensions(file);
		
		option.addArguments("--disable-popup-blocking");
        option.addArguments("--disable-ads");
		WebDriver driver = new ChromeDriver(option);
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		System.out.println(" Testing is done");

	}

}
