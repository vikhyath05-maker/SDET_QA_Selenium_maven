package day39_BrokenLinks_SvgElement_DOM;

import java.net.HttpURLConnection;
import java.net.URL;
import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;

public class P1_BrokenLinks1 {

	public static void main(String[] args) {
		String url = "http://www.deadlinkcity.com/";

		WebDriver driver = new EdgeDriver();
		driver.get(url);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		// Find Total Links on the page
		List<WebElement> links = driver.findElements(By.tagName("a"));
		System.out.println("Total Links Present on the Web" + links.size());
		int brokenlinks = 0;

		for (WebElement currLink : links) {

			String hrefattvalue = currLink.getAttribute("href");
			if (hrefattvalue == null || hrefattvalue.isEmpty()) {

				System.out.println("href value is null/empty hence not possible to check");
				continue;
			}
			
			//converting String to URL
			try {
			URL linkUrl=new URL(hrefattvalue);
			//open connection to server
			    HttpURLConnection conn = (HttpURLConnection) linkUrl.openConnection();
			    //connect and sent request to server,
			    conn.connect();
		   
			    int code=conn.getResponseCode();
			    
			    if(conn.getResponseCode()>400) {
			    	System.out.println(hrefattvalue + "  " + code +" Broken Link");
			    	brokenlinks++;
			    }
			    else {
			    	System.out.println(hrefattvalue+"  "+code+" Not Broken Link");
			    }
			    
			}
			catch(Exception e) {
				System.out.println(e.getMessage());
			}
		}

		System.out.println("Total Links : "+links.size());
		System.out.println("Broken Links : "+brokenlinks);
	//	System.out.println("Not Broken Links : " +(links.size())-(brokenlinks));
		
	}

}
