package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	//declaration
		
		@FindBy (xpath ="//img[@src='themes/softed/images/user.PNG']")
		private WebElement profile;
		
		@FindBy(linkText ="Sign Out")
		private WebElement signoutlink;
		
		@FindBy(linkText="Calendar")
		private WebElement Calendarlink;
	
		@FindBy(linkText="Leads")
		private WebElement Leadslink;
		
		@FindBy(xpath="//a[text()='Organizations']/parent::td[@class='tabUnSelected']")
		private WebElement Organizationlink;
		
		@FindBy(xpath="//a[text()='Contacts']/parent::td[@class='tabUnSelected']")
		private WebElement Contactslink;
		
		@FindBy(xpath="//a[text()='Opportunities']/parent::td[@class='tabUnSelected']")
		private WebElement Opportunitieslink;
		
		@FindBy(xpath="//a[text()='Products']/parent::td[@class='tabUnSelected']")
		private WebElement Productslink;
		
		@FindBy(xpath="//a[text()='Documents']/parent::td[@class='tabUnSelected']")
		private WebElement Documentlink;
		
		@FindBy(xpath="//a[text()='Email']/parent::td[@class='tabUnSelected']")
		private WebElement Emaillink;
		
		@FindBy(xpath="//a[text()='Trouble Tickets']/parent::td[@class='tabUnSelected']")
		private WebElement TroubleTicketslink;
		
		@FindBy(xpath="//a[text()='Dashboard']/parent::td[@class='tabUnSelected']")
		private WebElement Dashboardlink;
		
	

		//initialization
		public Homepage(WebDriver driver) {
			PageFactory.initElements(driver, this);
		}
		
		//utilization
		public WebElement getProfile() {
					return profile;
				}

							
		
		public WebElement getSignoutlink() {
			return signoutlink;
		}

		public WebElement getCalendarlink() {
			return Calendarlink;
		}

		public WebElement getLeadslink() {
			return Leadslink;
		}

		public WebElement getOrganizationlink() {
			return Organizationlink;
		}

		public WebElement getContactslink() {
			return Contactslink;
		}

		public WebElement getOpportunitieslink() {
			return Opportunitieslink;
		}

		public WebElement getProductslink() {
			return Productslink;
		}

		public WebElement getDocumentlink() {
			return Documentlink;
		}

		public WebElement getEmaillink() {
			return Emaillink;
		}

		public WebElement getTroubleTicketslink() {
			return TroubleTicketslink;
		}

		public WebElement getDashboardlink() {
			return Dashboardlink;
		}

	

		
		
}
