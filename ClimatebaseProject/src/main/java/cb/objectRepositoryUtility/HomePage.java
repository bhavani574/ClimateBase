package cb.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import cb.webDriverUtility.WebDriverUtility;

public class HomePage {
	WebDriverUtility wlib=new WebDriverUtility();
	WebDriver driver;
	public HomePage(WebDriver driver)//constructor
	{	
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath="//a[text()='Find Jobs']")
	private WebElement findJobLink;
	public WebElement getFindJob() {
		return findJobLink;
	
	}
	
	public void findJobslink() {
		WebElement job=findJobLink;
		wlib.waitForElementClick(driver, job);
		job.click();
	}
	
	
	@FindBy(xpath="//a[text()='The Fellowship']")
	private WebElement fellowshipLink;
	public WebElement getFellowshipLink() {
		return fellowshipLink;
	}
	public void fellowshipLink()
	{
		WebElement link=fellowshipLink;
		wlib.waitForElementClick(driver, link);
		link.click();
	}
	
	
	@FindBy(xpath="//div[@class='sc-b46db452-0 eLIIHG']/descendant::div[@data-testid='nav-dropdown-for-talent']")
	private WebElement forTalent;
	public WebElement getForTalent() {
		return forTalent;
	}
	public void talentdiscover()
	{
		WebElement talent=forTalent;
		wlib.waitForElementClick(driver, talent);
		talent.click();
	}
	
	
	@FindBy(xpath="//div[text()='For Employers']")
	private WebElement forEmployer;
	public WebElement getForEmployer() {
		return forEmployer;
	}
	
	public void forEmployer()
	{
		WebElement forEmp=forEmployer;
		wlib.waitForElementClick(driver, forEmp);
		forEmp.click();
	}
	
	@FindBy(xpath="//a[@data-testid='nav-header-link-stories']")
	private WebElement stories;
	public WebElement getStories() {
		return stories;
	}
	public void jobsStories()
	{
		WebElement st=stories;
		wlib.waitForElementClick(driver, st);
		st.click();
		
	}
	
	@FindBy(xpath="//div[@class='sc-3badefcc-8 APPJI']")
	private WebElement pfsignupedicon;
	public WebElement getPfsignupedicon() {
		return pfsignupedicon;
	}


	@FindBy(xpath="//h4[.='Speak at our Fellowship']")
	private WebElement sepakfellowship;
	public WebElement getSepakfellowship() {
		return sepakfellowship;
	}
	
	public void fellowshipSpeak()
	{
		WebElement speak=sepakfellowship;
		wlib.waitForElementClick(driver, speak);
		speak.click();
		
	}
}
