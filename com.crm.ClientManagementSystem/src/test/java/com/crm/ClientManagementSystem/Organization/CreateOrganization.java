package com.crm.ClientManagementSystem.Organization;

import java.io.FileInputStream;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.ClientManagementSystem.GenericLibrary.Baseclass;
import com.crm.ClientManagementSystem.GenericLibrary.FileUtils;
import com.crm.ClientManagementSystem.GenericLibrary.IpathConstants;
import com.crm.ClientManagementSystem.GenericLibrary.JavaUtility;
import com.crm.ClientManagementSystem.GenericLibrary.ListenerImplementation;
import com.crm.ClientManagementSystem.GenericLibrary.SeleniumUtility;

import objectRepository.Homepage;
import objectRepository.OrganizationPage;

@Listeners(ListenerImplementation.class)

public class CreateOrganization extends Baseclass{
	@Test
	public void create() throws EncryptedDocumentException, IOException, InterruptedException {
		Homepage lp= new Homepage(driver);
		lp.getOrganizationlink().click();
		OrganizationPage op=new OrganizationPage(driver);
		op.getPlusicon().click();
		FileUtils m= new FileUtils();
		String organname = m.readDataFromExcel("TestingData", 1, 1);
		String Email = m.readDataFromExcel("TestingData", 1, 2);
		String BillingAddress = m.readDataFromExcel("TestingData", 1, 3);
		String ShippingAddress = m.readDataFromExcel("TestingData", 1, 4);
		String BillingCity = m.readDataFromExcel("TestingData", 1, 5);
		String ShippingCity = m.readDataFromExcel("TestingData", 1, 6);
		String BillingCountry = m.readDataFromExcel("TestingData", 1, 7);
		String ShippingCountry = m.readDataFromExcel("TestingData", 1, 8);
		String Description = m.readDataFromExcel("TestingData", 1, 9);
		JavaUtility j= new JavaUtility();
		 int number = j.generateRandomnum(25);
		
		op.createorganization(driver, organname+" "+number, Email,"Engineering", BillingAddress, ShippingAddress, BillingCity, ShippingCity, BillingCountry, ShippingCountry, Description);
		op.getSave().click();
		Thread.sleep(5000);
		op.getCheckbox().click();
		op.getDeleteButton().click();
		
		Alert a = driver.switchTo().alert();
		a.accept();
		
		
	

	}













	}

