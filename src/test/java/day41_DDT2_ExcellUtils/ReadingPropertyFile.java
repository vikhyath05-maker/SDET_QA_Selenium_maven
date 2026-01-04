package day41_DDT2_ExcellUtils;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

public class ReadingPropertyFile {

	public static void main(String[] args) throws IOException {


		//Location of property File
		FileInputStream file=new FileInputStream(System.getProperty("user.dir")+"\\Testdata\\config.properties");
		
		//Load the property File
		Properties propertiesObj=new Properties();
		propertiesObj.load(file);
		
		//Reading the values from property File
		String url =propertiesObj.getProperty("appurl");
		String emails =propertiesObj.getProperty("email");
		String password =propertiesObj.getProperty("pwd");
		String browserName =propertiesObj.getProperty("browser");
		String customerid =propertiesObj.getProperty("cust_id");
		
		//Printing the values
		System.out.println("Printing the property File values : ");
		System.out.println(url);
		System.out.println(emails);
		System.out.println(password);
		System.out.println(browserName);
		System.out.println(customerid);
 

	 
	}

}
