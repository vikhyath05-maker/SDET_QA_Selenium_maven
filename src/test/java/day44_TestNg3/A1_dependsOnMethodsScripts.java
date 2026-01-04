package day44_TestNg3;

import org.testng.Assert;
import org.testng.annotations.Test;

public class A1_dependsOnMethodsScripts {
	@Test(priority = 1)
	public void OpenApp() {
		Assert.assertTrue(true);
	}

	@Test(priority = 2, dependsOnMethods = { "OpenApp" })
	public void login() {
		Assert.assertTrue(false);
	}

	@Test(priority = 3, dependsOnMethods = { "OpenApp", "login" })
	public void Search() {
		Assert.assertTrue(true);
	}

	@Test(priority = 4, dependsOnMethods = { "Search" })
	public void AdvSearch() {
		Assert.assertTrue(true);
	}

	@Test(priority = 5, dependsOnMethods = { "AdvSearch" })
	public void Logout() {
		Assert.assertTrue(true);
	}
}
