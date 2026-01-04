package day22;

import org.testng.annotations.Test;
import org.testng.annotations.BeforeMethod;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;

public class TC001_LocatorExample {
	
	String url="https://www.demoblaze.com/";
	WebDriver driver; 
  @Test
  public void f() {
	  
	  //Number of Links
	  List<WebElement> links =driver.findElements(By.tagName("a"));
	  
	  System.out.println("Total Links on the page " +links.size());
	  
	/*  for(WebElement link: links) {
		  System.out.println(link);
	  }
*/	  
	  List<WebElement> img =driver.findElements(By.tagName("img"));  
	  System.out.println("Total images on the page " +img.size());
	  
  }
  @BeforeMethod
  public void beforeMethod() {
	  driver = new EdgeDriver();
	  driver.get(url);
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
  }

  @AfterMethod
  public void afterMethod() {
	  //driver.quit();
  }

}
