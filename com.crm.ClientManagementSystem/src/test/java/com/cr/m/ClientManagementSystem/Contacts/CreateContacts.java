package com.cr.m.ClientManagementSystem.Contacts;

import java.io.IOException;



import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import com.crm.ClientManagementSystem.GenericLibrary.Baseclass;
import com.crm.ClientManagementSystem.GenericLibrary.FileUtils;
import com.crm.ClientManagementSystem.GenericLibrary.JavaUtility;
import com.crm.ClientManagementSystem.GenericLibrary.ListenerImplementation;
import com.crm.ClientManagementSystem.GenericLibrary.SeleniumUtility;

import objectRepository.ContactsPage;
import objectRepository.Homepage;

@Listeners(ListenerImplementation.class)

public class CreateContacts extends Baseclass {
	@Test

	public void createContacts() throws EncryptedDocumentException, IOException, InterruptedException {
		Homepage lp= new Homepage(driver);
		lp.getContactslink().click();
		ContactsPage p=new ContactsPage(driver);
		p.getPlusicon().click();
		FileUtils c=new FileUtils();
		String firstName = c.readDataFromExcel1("Contacts",1,1);
		String LastName = c.readDataFromExcel1("Contacts",1,2);
		String Organization = c.readDataFromExcel1("Contacts",1,3);
		String Title = c.readDataFromExcel1("Contacts",1,4);
		String Department = c.readDataFromExcel1("Contacts",1,5);
		String Email = c.readDataFromExcel1("Contacts",1,6);
		String Mobile = c.readDataFromExcel1("Contacts",1,7);
		JavaUtility util=new JavaUtility();
		int num = util.generateRandomnum(25);
		Thread.sleep(5000);
		p.createContacts(driver, "Ms.", firstName+""+num, LastName, Title, Mobile, Department, Organization, Email);
		p.getSaveButton().click();
		
				}
}
