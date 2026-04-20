package com.crm.ClientManagementSystem.GenericLibrary;

import java.io.IOException;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import objectRepository.Homepage;
import objectRepository.LoginPage;

public class Baseclass {
	SeleniumUtility sutil= new SeleniumUtility();
	public static WebDriver driver;
	FileUtils f= new FileUtils();
	
	@BeforeSuite
	public void connecttoDatabase() {
		Reporter.log("Database connected",true);
	}
	@BeforeTest
	public void launchBrowser() throws IOException {
		driver=new ChromeDriver();
		sutil.maximizeBrowser(driver);
		sutil.implicitWait(driver);
		String URL = f.readDataFromPropertyFile("url");
		sutil.navtoApp(driver, URL);
		Reporter.log("Browser launched successfully",true);
	}
@BeforeMethod
public void logintoCMS() throws IOException {
	String un = f.readDataFromPropertyFile("username");
	LoginPage lp=new LoginPage(driver);
	lp.getUntbx().sendKeys(un);
	String pw = f.readDataFromPropertyFile("password");
	lp.getPwtbx().sendKeys(pw);
	lp.getLgbtn().click();
	
	
}

@AfterMethod
public void LogoutCms() {
		Homepage h=new Homepage(driver);
			WebElement PF = h.getProfile();
		sutil.mousehover(driver, PF);
		h.getSignoutlink().click();
		
		
	}
		

@AfterTest
public void closeBrowser() {
	driver.quit();
	Reporter.log("Browser closed",true);
}
@AfterSuite
public void disconnectDatabase() {
Reporter.log("Database disconnected",true);
}


}
