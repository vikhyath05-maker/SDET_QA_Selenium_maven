package day33_PaginationTable;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P3_PaginationTable3 {

	public static void main(String[] args) {
		String url = "https://currency.world/countries";
		WebDriver driver = new EdgeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		List<WebElement> rows =driver.findElements(By.xpath("//div[@class='list_table nolinkborder']//table//tbody//tr"));
		List<WebElement> columns =driver.findElements(By.xpath("//div[@class='list_table nolinkborder']//table//tbody//tr//td"));
		
		System.out.println(rows.size());
		System.out.println(columns.size());
	 	
		for(int i=2; i<=59; i++)
		{
			
			for(int j=2; j<=5; j++) {
				
				String data =driver.findElement(By.xpath("//div[@class='list_table nolinkborder']//table//tbody//tr["+i+"]//td["+j+"]")).getText();
				System.out.print(data + "      ");
			}
			System.out.println();
		}
		
 	
		
	}

}
