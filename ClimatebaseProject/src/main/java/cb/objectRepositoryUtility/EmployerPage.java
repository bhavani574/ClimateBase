package cb.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import cb.fileUtility.ExcelUtility;
import cb.webDriverUtility.JavaUtility;
import cb.webDriverUtility.WebDriverUtility;

public class EmployerPage {
	ExcelUtility elib=new ExcelUtility();
	JavaUtility jlib=new JavaUtility();
	WebDriverUtility wlib=new WebDriverUtility();
	WebDriver driver;
	
	public EmployerPage(WebDriver driver)//constructor
	{	
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}

	
	@FindBy(xpath="//span[.='Employer']")
	private WebElement employerbtn;
		
	public WebElement getEmployer() {
		return employerbtn;
	}

	public void employerbutton()
	{
		WebElement embt=employerbtn;
		wlib.waitForElementClick(driver, embt);
		embt.click();
	}
	
	
	@FindBy(xpath="//input[@placeholder='Search here...']")
	private WebElement q1;
	
	public WebElement getQ1() {
		return q1;
	}
	
	
	
	@FindBy(xpath="//button[@class='sc-ea541f86-0 sc-9734c0ba-1 djiSdY iHVYG renderer-core-button']")
	private WebElement skpbtn;
	
	public WebElement getSkpbtn() {
		return skpbtn;
	}

	public void skipbtn() {
		WebElement skipbutton=skpbtn;
		wlib.disableElement(driver, skipbutton);
		skipbutton.click();
	}
	
	
	
//	//@FindBy(xpath="//button[@class='sc-ea541f86-0 sc-9734c0ba-1 dzCEch iHVYG renderer-core-button']")
//	private WebElement skipbtn;
//	
//
//	public WebElement getSkipbtn() {
//		return skipbtn;
//	}
//	
//	public void skipBtun()
//	{
//		WebElement skpbtn=skipbtn;
//		wlib.waitForElementClick(driver, skpbtn);
//		skpbtn.click();
//	}
//	

	@FindBy(xpath="//input[@id='short-text-current_role']")
	private WebElement q2;

	public WebElement getQ2() {
		return q2;
	}

	public void currtnRole()
	{
		WebElement skpbtn=q2;
		wlib.waitForElementClick(driver, skpbtn);
		skpbtn.sendKeys("Software Tester");
	}
	
	
}
