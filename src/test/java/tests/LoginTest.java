package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import utils.Log;

public class LoginTest extends BaseTest{

	@Test
	public void testValidLogin() {
		
		Log.info("Starting Login Test...");
		LoginPage loginPage = new LoginPage(driver);
		
		Log.info("Adding Credentials...");
		loginPage.enterUsername("Admin");
		loginPage.enterPassword("admin123");
		loginPage.clickLogin();
		
		System.out.println("The title of the page is " +driver.getTitle());
		Log.info("Verifying Page Tilte...");
		Assert.assertEquals(driver.getTitle(), "OrangeHRM");
	}
	
}
