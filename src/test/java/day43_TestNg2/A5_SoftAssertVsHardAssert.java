package day43_TestNg2;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;
import org.testng.annotations.BeforeMethod;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;

public class A5_SoftAssertVsHardAssert {
	@Test
	public void SoftAssert() {

		System.out.println("Soft Asserts First Line");

		Assert.assertEquals(1, 1);

		System.out.println("Soft Asserts Last line ");
	}

	@Test(priority = 1)
	public void HardAssert() {

		System.out.println("Hard Asserts First Line");

		// Assert.assertEquals(1, 2);

		SoftAssert softassert = new SoftAssert();
		
		softassert.assertEquals(1, 1);

		System.out.println("Hard Asserts Last line ");
		softassert.assertAll();
	}

	@BeforeMethod
	public void beforeMethod() {
		System.out.println("Start");
	}

	@AfterMethod
	public void afterMethod() {
		System.out.println("End");
	}

}
