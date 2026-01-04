package day37_JavascriptExecutor;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class J3_MultipleFileUploades {

	public static void main(String[] args) {
		String url = "https://davidwalsh.name/demo/multiple-file-upload.php";
		WebDriver driver = new ChromeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		String file1 = "C:\\Users\\ADC\\OneDrive\\Desktop\\FileUploadPracticeBook1.docx";
		String file2 = "C:\\Users\\ADC\\OneDrive\\Desktop\\FileUploadPracticeBook2.docx";
		String file3 = "C:\\Users\\ADC\\OneDrive\\Desktop\\FileUploadPracticeBook3.docx";
		WebElement filebtn = driver.findElement(By.xpath("//*[@id='filesToUpload']"));
		filebtn.sendKeys(file1 + "\n" + file2 + "\n" + file3);

		List<WebElement> totalFiles = driver.findElements(By.xpath("//ul[@id='fileList']//li"));
		System.out.println("Total Files Uploaded : " + totalFiles.size());

		for (int i = 1; i <= totalFiles.size(); i++) {

			String filenames = driver.findElement(By.xpath("//ul[@id='fileList']//li[" + i + "]")).getText();

			if (filenames.equals("FileUploadPracticeBook1.docx") || filenames.equals("FileUploadPracticeBook2.docx")
					|| filenames.equals("FileUploadPracticeBook3.docx")) {
				System.out.println("File " + i + " Uploaded");
			} else {
				System.out.println("Not Uploaded");
			}
		}

		driver.quit();
	}

}
