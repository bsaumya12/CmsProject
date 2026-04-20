package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
	//declaration
	@FindBy(name = "user_name")
	private WebElement untbx;
	@FindBy(name ="user_password")
	private WebElement pwtbx;
	@FindBy(id ="submitButton")
	private WebElement lgbtn;
	
	//Initialization
	public LoginPage(WebDriver driver) {
		PageFactory.initElements(driver,this);
	}

	//utilization
	public WebElement getUntbx() {
		return untbx;
	}

	public WebElement getPwtbx() {
		return pwtbx;
	}

	public WebElement getLgbtn() {
		return lgbtn;
	}

//Business Logic
	public void logintoCms(WebDriver driver,String username,String pwd) {
		LoginPage lp=new LoginPage(driver);
		lp.getUntbx().sendKeys(username);	
		lp.getPwtbx().sendKeys(pwd);
		lp.getLgbtn().click();
	}
	
}
