package cb.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import cb.fileUtility.ExcelUtility;
import cb.webDriverUtility.JavaUtility;
import cb.webDriverUtility.WebDriverUtility;

public class FindJobsPage {
	ExcelUtility elib=new ExcelUtility();
	JavaUtility jlib=new JavaUtility();
	WebDriverUtility wlib=new WebDriverUtility();
	
	WebDriver driver;
	public FindJobsPage(WebDriver driver)//constructor
	{	
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}
	
	@FindBy(xpath="//div[text()='Name or keyword']")
	private WebElement keywordjobs;
	public WebElement getKeywordjobs() {
		return keywordjobs;
	}
	
	
	@FindBy(xpath="//*[local-name()='svg']/*[local-name()='path' and @d=\'M2.264 8.875a5.019 5.019 0 0 0 6.637.411l3.324 3.324a.625.625 0 0 0 .883-.884L9.785 8.403a5.025 5.025 0 1 0-8.611-5.008 5.026 5.026 0 0 0 1.09 5.48Zm.884-6.225a3.777 3.777 0 1 1-1.106 2.67 3.75 3.75 0 0 1 1.106-2.672v.002Z\']")
	private WebElement searchicon;
	public WebElement getSearchicon() {
		return searchicon;
	}

	
	@FindBy(xpath="//input[@id='search-title-desktop']")
	private WebElement searchbar;
	public WebElement getSearchbar() {
		return searchbar;
	}
	
	@FindBy(xpath="//button[@class='sc-1e1982fb-6 kGLbVa']")
	private WebElement searchbutton;
	public WebElement getSearchbutton() {
		return searchbutton;
	}
	
	public void button()
	{
		searchbutton.click();

	}
	
	
	
	@FindBy(xpath="//div[@class='Card_Information__HkDL9']")
	private WebElement selcjob;
	public WebElement getSelcjob() {
		return selcjob;
	}
	
	public void selectedJobs()
	{
		WebElement job=selcjob;
		wlib.waitForElementClick(driver, job);
		job.click();
		
	}
	
	@FindBy(xpath="//div[@class='JobMainSummary_Card__Buttons__fb7Fe']/descendant::button[@class='button button-size-md button-rectangle button-outlined button-primary JobMainSummary_Card__Button__Bookmark__ksmti']")
	private WebElement saveicon;
	public WebElement getSaveicon() {
		return saveicon;
	}
	
	public void saveButton()
	{
		WebElement save=saveicon;
		wlib.waitForElementClick(driver, save);
		save.click();
		
	}
	@FindBy(xpath="//a[text()='Saved Jobs']")
	private WebElement savedbutton;
	public WebElement getSavedbutton() {
		return savedbutton;
	}
	public void saved()
	{
		WebElement savedalready=savedbutton;
		wlib.waitForElementClick(driver, savedalready);
		savedalready.click();
		
	}
	
	@FindBy(xpath="//span[.='Saved! Click to view all']")
	private WebElement actuMsg;
	public WebElement getActuMsg() {
		return actuMsg;

	}
	
	public void waitMsg(String confirmsge )
	{
		WebElement confirmsg=actuMsg;
		wlib.waitForElementPresent(driver, confirmsg);
		
		
	}
	
	@FindBy(xpath="//a[text()='About the Company']")
	private WebElement aboutCompy;
	public WebElement getAboutCompy() {
		return aboutCompy;
	}
	
	
	public void aboutCompany()
	{
		WebElement comp=aboutCompy;
		wlib.waitForElementClick(driver, comp);
		comp.click();
	}
	
	
	@FindBy(xpath="//span[text()='View Company Profile']")
	private WebElement viewCompay;
	public WebElement getViewCompay() {
		return viewCompay;
	}
	public void viewCompanyDeatilsbutton()
	{
		WebElement view=viewCompay;
		wlib.waitForElementClick(driver, view);
		view.click();
	}

	
	
	@FindBy(xpath="//span[text()='Past 24 Hours']")
	private WebElement radiobutton24;
	public WebElement getRadiobutton24() {
		return radiobutton24;
	}
	
	public void past24Hours()
	{
		WebElement past=radiobutton24;
		wlib.waitForElementClick(driver, past);
		past.click();
	}
	
	@FindBy(xpath="//div[@class=\"sc-160a4b41-1 eoUwzE\"]")
	private WebElement hoursjobs;
	public WebElement getHoursjobs() {
		return hoursjobs;
	}
	public void pastHoursJobs()
	{
		WebElement job=hoursjobs;
		wlib.waitForElementClick(driver, job);
		job.click();
	}
	
	@FindBy(xpath="//div[@class=\"sc-3badefcc-8 APPJI\"]")
	private WebElement userProf;
	public WebElement getUserProf() {
		return userProf;
	}
	public void userProfile()
	{
		WebElement u=userProf;
		wlib.waitForElementClick(driver, u);
		u.click();
	}
	@FindBy(xpath="//span[text()='log out']")
	private WebElement logout;
	public WebElement getLogout() {
		return logout;
	}
	public void logoutButton()
	{
		WebElement log=logout;
		wlib.waitForElementClick(driver, log);
		log.click();
	}
}



