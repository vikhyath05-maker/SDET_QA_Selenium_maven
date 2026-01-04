package day37_JavascriptExecutor;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class J2_SingleFileUpload {

	public static void main(String[] args) {

		String url = "https://davidwalsh.name/demo/multiple-file-upload.php";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//Single File Upload
		WebElement filebtn=driver.findElement(By.xpath("//*[@id='filesToUpload']"));
		filebtn.sendKeys("C:\\Users\\ADC\\OneDrive\\Desktop\\FileUploadPracticeBook.docx");
		
		//FileUploadPracticeBook.docx
		if(driver.findElement(By.xpath("//ul[@id='fileList']//li")).getText().equals("FileUploadPracticeBook.docx"))
		{
			System.out.println("File has been Uploaded successfully");
		}
		else {
			System.out.println("Failed to upload file");
		}
		
		
	}

}
