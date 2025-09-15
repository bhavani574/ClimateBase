package cb.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import cb.fileUtility.ExcelUtility;
import cb.webDriverUtility.JavaUtility;
import cb.webDriverUtility.WebDriverUtility;

public class LoginPage {
	ExcelUtility elib=new ExcelUtility();
	JavaUtility jlib=new JavaUtility();
	WebDriverUtility wlib=new WebDriverUtility();
	WebDriver driver;

	public LoginPage(WebDriver driver)// constructor
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}

	@FindBy(xpath = "//input[@placeholder='yours@example.com']")
	private WebElement email;

	public WebElement getEmail() {
		return email;
	}

	@FindBy(xpath = "//input[@name='password']")
	private WebElement password;

	public WebElement getPassword() {
		return password;
	}

	@FindBy(xpath = "//button[@name='submit']")
	private WebElement loginbtn;

	public WebElement getLoginbtn() {
		return loginbtn;
	}

	public void loginButton() {
		WebElement btn=loginbtn;
		wlib.waitForElementClick(driver, btn);
		btn.click();
	
	}
	
	public void userLogin(String emailid,String passwd) {

		email.sendKeys(emailid);
		password.sendKeys(passwd);
		loginbtn.click();

	}

}
