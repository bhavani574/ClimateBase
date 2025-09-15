package cb.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import cb.fileUtility.ExcelUtility;
import cb.webDriverUtility.JavaUtility;
import cb.webDriverUtility.WebDriverUtility;

public class TheFellowshipPage {
	ExcelUtility elib=new ExcelUtility();
	JavaUtility jlib=new JavaUtility();
	WebDriverUtility wlib=new WebDriverUtility();
		WebDriver driver;
		public TheFellowshipPage(WebDriver driver)//constructor
		{	
		this.driver=driver;
		PageFactory.initElements(driver,this);
		}
		@FindBy(xpath="//div[text()='OVERVIEW']")
		private WebElement elem;
		public WebElement getElem() {
			return elem;
		}
		
		@FindBy(xpath="//a[text()='Success Stories']")
		private WebElement success;
		public WebElement getSuccess() {
			return success;
		}
		
		public void successStories()
		{
			WebElement e=success;
			wlib.waitForElementClick(driver, e);
			e.click();
			
		}
	}





