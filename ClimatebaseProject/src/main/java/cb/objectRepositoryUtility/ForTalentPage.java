package cb.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import cb.webDriverUtility.WebDriverUtility;

public class ForTalentPage {
	WebDriverUtility wlib=new WebDriverUtility();
	WebDriver driver;
	public ForTalentPage(WebDriver driver)//constructor
	{	
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//div/descendant::h4[text()='Discover climate organizations']")
	private WebElement discover;
	public WebElement getDiscover() {
		return discover;
	}
	public void disCover()
	{
		WebElement dis=discover;
		wlib.waitForElementPresent(driver, dis);;
		dis.click();
		
	}
	

	@FindBy(xpath="//div[text()='Ex: \"San Francisco, CA\" or \"Cambridge, MA\"']")
	private WebElement location;
	public WebElement getLocation() {
		return location;
	}
	
	public void loc()
	{
		WebElement e=location;
		wlib.waitForElementClick(driver, e);
		e.sendKeys("USA");
	}
	
	@FindBy(xpath="//button[@class='sc-ea541f86-0 sc-ea541f86-7 sc-99b70808-0 dzCEch iNmBNF gRnBZo']")
	private WebElement searchbtn;
	public WebElement getSearchbtn() {
		return searchbtn;
	}
	
	public void searchButtonForTalent()
	{
		WebElement s=searchbtn;
		wlib.waitForElementClick(driver, s);
		s.click();
	}
}
