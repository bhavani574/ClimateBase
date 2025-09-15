package cb.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import cb.fileUtility.ExcelUtility;
import cb.webDriverUtility.JavaUtility;
import cb.webDriverUtility.WebDriverUtility;

public class SignupPage extends WebDriverUtility {
	ExcelUtility elib=new ExcelUtility();
	JavaUtility jlib=new JavaUtility();
	WebDriverUtility wlib=new WebDriverUtility();
	
	WebDriver driver;
	public SignupPage(WebDriver driver)//constructor
	{	
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}

	@FindBy(xpath="//div[@class='sc-f7b50c78-2 htHgxD navbarWrapper']/descendant::div[@class='sc-3badefcc-10 gkXCmS']")
	private WebElement profileicon;
	
	public WebElement getProfileicon() {
		return profileicon;
	}
	public void profIcon()
	{
		WebElement pf=profileicon;
		wlib.waitForElementClick(driver, pf);
		pf.click();
		
	}
	@FindBy(xpath="//a[@data-testid='login-link']")
	private WebElement pflogin;
	public WebElement getPflogin() {
		return pflogin;
	}
	
	public void pfrofLogin()
	{
		WebElement pl=pflogin;
		wlib.waitForElementClick(driver, pl);
		pl.click();
	}
	
	@FindBy(xpath="//a[@data-testid='signup-link']")
	private WebElement prfsignupbtn;

		public WebElement getPrfsignupbtn() {
		return prfsignupbtn;
	}

		public void pfSgnButton()
		{
			WebElement bt=prfsignupbtn;
			wlib.waitForElementClick(driver, bt);
			bt.click();
		}
		
		@FindBy(xpath="//input[@id=\"1-email\"]")
		private WebElement emailid;
		public WebElement getEmailid() {
			return emailid;
		}


		@FindBy(xpath="//input[@name='password']")
		private WebElement password;
		public WebElement getPassword() {
			return password;
		}

		
		
		@FindBy(xpath="//input[@placeholder='Enter your full name']")
		private WebElement username;
		

		public WebElement getUsername() {
			return username;
		}
		
		@FindBy(xpath="//span[@class='auth0-label-submit']")
		private WebElement sbtn;
		public WebElement getSbtn() {
			return sbtn;
		}
		public void signUpButton()
		{
			WebElement sbutton=sbtn;
			wlib.waitForElementClick(driver, sbutton);
			sbutton.click();
		}
		
		
		
		@FindBy(xpath="//a[.='Sign in here']")
		private WebElement signuplnk;
		;
		public WebElement getSignuplnk() {
			return signuplnk;
		}
		public void signupLink()
		{
			WebElement sign=signuplnk;
			wlib.waitForElementClick(driver, sign);
			sign.click();
		}

		
		@FindBy(xpath="//ul[@class='auth0-lock-tabs']/descendant::a[@href='#']")
		private WebElement signupsection;

		public WebElement getSignupsection() {
			return signupsection;
		}
		public void signPortion()
		{
			WebElement sgn=signupsection;
			wlib.waitForElementClick(driver, sgn);
			sgn.click();
		}
		
		
		public void userSignup(String email,String passowrd,String name)
		{
			emailid.sendKeys(email);
			password.sendKeys(passowrd);
			username.sendKeys(name);	
			
			
		}
		
		
		
	   
}

	
	

