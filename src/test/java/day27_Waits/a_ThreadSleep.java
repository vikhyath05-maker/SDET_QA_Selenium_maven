package day27_Waits;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;

public class a_ThreadSleep {
	
	String url = "https://opensource-demo.orangehrmlive.com/web/index.php/auth/login";
	WebDriver driver;
  @Test
  public void Test() throws InterruptedException {
	  
	  //Java wait
	  Thread.sleep(5000);
	  driver.findElement(By.xpath("//*[@name='username']")).sendKeys("Admin");
	  Thread.sleep(5000);
	  driver.findElement(By.xpath("//*[@name='password']")).sendKeys("admin123");
	  
	  driver.findElement(By.xpath("//button[contains(@type,'submit')]")).click();
	  
  }
  @BeforeMethod
  public void beforeMethod() throws Exception {
	  driver = new EdgeDriver();
	  driver.get(url);
	  driver.manage().window().maximize();
	   
  }

  @AfterMethod
  public void afterMethod() {
	  driver.quit();
  }

}
