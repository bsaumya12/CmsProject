package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.ClientManagementSystem.GenericLibrary.SeleniumUtility;

public class ContactsPage {
	@FindBy (linkText="Contacts")
	private WebElement Contacts;

	@FindBy(xpath="//img[@src='themes/softed/images/btnL3Add.gif']")
	private WebElement Plusicon;
	
	@FindBy(name="salutationtype")
	private WebElement Salutation;

	@FindBy(name="firstname")
	private WebElement FirstName;

	@FindBy(name="account_name")
	private WebElement organname;
	
	@FindBy(name="lastname")
	private WebElement LastName;

	@FindBy(id="title")
	private WebElement Title;

	@FindBy(id="department")
	private WebElement Department;

	@FindBy(id="mobile")
	private WebElement MobileNO;

	@FindBy(id="email")
	private WebElement Email;
	
	@FindBy(name="button")
	private WebElement SaveButton;
	
	public WebElement getSalutation() {
		return Salutation;
	}


	public WebElement getSaveButton() {
		return SaveButton;
	}



	public WebElement getOrganname() {
		return organname;
	}
	public WebElement getContacts() {
		return Contacts;
	}

	public WebElement getPlusicon() {
		return Plusicon;
	}

	public WebElement getFirstName() {
		return FirstName;
	}

	public WebElement getLastName() {
		return LastName;
	}

	public WebElement getTitle() {
		return Title;
	}

	public WebElement getDepartment() {
		return Department;
	}

	public WebElement getMobileNO() {
		return MobileNO;
	}

	public WebElement getEmail() {
		return Email;
	}

	public ContactsPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}


	public void createContacts(WebDriver driver,String text,String FirstName,String LastName,String Title,String MobileNOO,String Department,String Organization,String Email) {
		ContactsPage p=new ContactsPage(driver);
		SeleniumUtility util=new SeleniumUtility();
		p.getFirstName().sendKeys(FirstName);
		util.handlevisibletest(p.getSalutation(),text);
		p.getLastName().sendKeys(LastName);	
		p.getTitle().sendKeys(Title);
		p.getMobileNO().sendKeys(MobileNOO);
		p.getDepartment().sendKeys(Department);
		p.getOrganname().sendKeys(Organization);
		p.getEmail().sendKeys(Email);
		p.getSaveButton().click();
		
		
	}
}




