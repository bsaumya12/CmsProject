package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.ClientManagementSystem.GenericLibrary.SeleniumUtility;

public class OrganizationPage {
	
	@FindBy(xpath="//img[@title='Create Organization...']")
	private WebElement plusicon;
	
	@FindBy(name="accountname")
	private WebElement orgname;
	
	@FindBy(id="email1")
	private WebElement email;
	
	@FindBy(name="bill_street")
	private WebElement Billaddress;
	
	@FindBy(name="ship_street")
	private WebElement Shipaddress;
	
	@FindBy(id="bill_city")
	private WebElement Billcity;
	
	@FindBy(id="ship_city")
	private WebElement ShipCity;
	
	@FindBy(id="bill_country")
	private WebElement Billcountry;
	
	@FindBy(id="ship_country")
	private WebElement Shipcountry;
	
	@FindBy(name="description")
	private WebElement Description;
	
	@FindBy(name="industry")
	private WebElement Industry;
	
	@FindBy(name="accounttype")
	private WebElement Type;
	
	@FindBy(name="button")
	private WebElement Save;
	
	@FindBy(xpath="(//input[@class='crmbutton small delete'])[1]")
	private WebElement DeleteButton;
	
	@FindBy(name="selected_id")
	private WebElement checkbox;
	
	public WebElement getCheckbox() {
		return checkbox;
	}


	public WebElement getDeleteButton() {
		return DeleteButton;
	}


	public WebElement getSave() {
		return Save;
	}


	public WebElement getIndustry() {
		return Industry;
	}


	public WebElement getType() {
		return Type;
	}


	public OrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
		}

	
	public WebElement getOrgname() {
		return orgname;
	}



	public WebElement getEmail() {
		return email;
	}



	public WebElement getBilladdress() {
		return Billaddress;
	}



	public WebElement getShipaddress() {
		return Shipaddress;
	}



	public WebElement getBillcity() {
		return Billcity;
	}



	public WebElement getShipCity() {
		return ShipCity;
	}


	public WebElement getBillcountry() {
		return Billcountry;
	}



	public WebElement getShipcountry() {
		return Shipcountry;
	}



	public WebElement getDescription() {
		return Description;
	}

public WebElement getPlusicon() {
	return plusicon;
}

public void createorganization(WebDriver driver,String orgname,String email,String text,String BillingAddress,String ShippingAddress,String BillingCity,String ShippingCity,String BillingCountry,String ShippingCountry,String Description){
OrganizationPage op=new OrganizationPage(driver);
op.getOrgname().sendKeys(orgname);
WebElement address = op.getIndustry();
SeleniumUtility s= new SeleniumUtility();
s.handlevisibletest(address,text);
op.getBilladdress().sendKeys(BillingAddress);
op.getBillcountry().sendKeys(BillingCountry);
op.getDescription().sendKeys(Description);
op.getEmail().sendKeys(email);
op.getShipaddress().sendKeys(ShippingAddress);
op.getShipcountry().sendKeys(ShippingCountry );
op.getShipCity().sendKeys(ShippingCity);
op.getBillcity().sendKeys(BillingCity);
op.getSave().click();
op.getCheckbox().click();
op.getDeleteButton().click();
}
}


