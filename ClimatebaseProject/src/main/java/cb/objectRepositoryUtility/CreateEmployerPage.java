package cb.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import cb.fileUtility.ExcelUtility;
import cb.webDriverUtility.JavaUtility;
import cb.webDriverUtility.WebDriverUtility;

public class CreateEmployerPage {
		ExcelUtility elib=new ExcelUtility();
		JavaUtility jlib=new JavaUtility();
		WebDriverUtility wlib=new WebDriverUtility();
		WebDriver driver;
		
		public CreateEmployerPage(WebDriver driver)//constructor
		{	
		this.driver=driver;
		PageFactory.initElements(driver,this);
		}

		@FindBy(xpath="//input[@name=\"company_name\"]")
		private WebElement companyname;

		public WebElement getCompanyname() {
			return companyname;
		}
		
		public void cmpName()
		{
			companyname.sendKeys("Sandy");
		}
		
		
		
		
		@FindBy(xpath="//input[@name='website']")
		private WebElement websitesurl;

		public WebElement getWebsitesurl() {
			return websitesurl;
		}
		public void webUrl()
		{
			websitesurl.sendKeys("https://www.Snady.com");
		}
		
		
		@FindBy(xpath="//div[@id=\"company_description\"]/descendant::div[@role=\"textbox\"]")
		private WebElement companyDescrp;

		public WebElement getCompanyDescrp() {
			return companyDescrp;
		}
		
		public void companyFullDescrp()
		{
			companyDescrp.sendKeys("A company description provides a concise overview detailing its purpose, goals,");
		}
					
		
		
		
		
		@FindBy(xpath="//div[@style=\"display:flex;gap:8px\"]/label[@aria-labelledby=\"radio-label-radio-radio-contacted-onsite\"]")
		private WebElement Onsite;

		public WebElement getWorkPreferences() {
			return Onsite;
		}
		
		public void onSiteWorkradiobutton()
		{
			Onsite.click();
		}

		@FindBy(xpath="//div[@style='display:flex;gap:8px']/label[@aria-labelledby='radio-label-radio-radio-contacted-remote']")
		private WebElement remote;

		public WebElement getRemote() {
			return remote;
		}
		public void remoteWorkradiobutton()
		{
			remote.click();

		}
		
		
		@FindBy(xpath="//span[text()='Hybrid']")
		private WebElement hybrid;

		public WebElement getHybrid() {
			return hybrid;
		}
		public void hybridWorkradiobutton()
		{
			WebElement h=hybrid;
			wlib.waitForElementClick(driver, h);
			h.click();
		}
		
		
//		@FindBy(xpath="//div[text()='Where is your organization headquartered?']")
//		private WebElement loc;
//
//		public WebElement getLoc() {
//			return loc;
//		}
////		public void locationOrgaPrseneted()
//		{ WebElement location=loc;
//			wlib.waitForElementPresent(driver, location);
//			location.sendKeys("USA");
//		}
//		
		
		@FindBy(xpath="(//div[@class=\"react-select-container css-48r3j7-container\"]/descendant::div[@aria-hidden=\"true\"])[1]")
		private WebElement orgtypeDropdown;

		public WebElement getOrgtypeDropdown() {
			return orgtypeDropdown;
		}
		public void orgType()
		{
			orgtypeDropdown.click();
			WebElement type=orgtypeDropdown;
			wlib.waitForElementClick(driver, type);
			type.sendKeys("Company");
		}
		
		@FindBy(xpath="//div[text()='Company']")
		private WebElement compOptions;

		public WebElement getCompOptions() {
			return compOptions;
		}
		public void companyOptions()
		{
			compOptions.click();
		}
		
		
		
		@FindBy(xpath="//div[text()='Nonprofit']")
		private WebElement nonproOptions;

		public WebElement getNonproOptions() {
			return nonproOptions;
		}
		
		public void nonProfitOptions()
		{
			nonproOptions.click();
		}
		
		
		
		@FindBy(xpath="//div[text()='Project']")
		private WebElement proj;
		public WebElement getProj() {
			return proj;
		}
		public void projectOptions()
		{
			proj.click();
		}
		
		@FindBy(xpath="//div[text()='Educational Institute']")
		private WebElement eduIns;
		public WebElement getEduIns() {
			return eduIns;
		}
		public void educaInsOptions()
		{
			eduIns.click();
		}
		
		
		@FindBy(xpath="//div[text()='Governmental']")
		private WebElement govert;
		public WebElement getGovert() {
			return govert;
		}
		public void govertOptions()
		{
			govert.click();
		}
		
		//div[text()='1-5']
		//div[text()='6-10']
		//div[text()='11-20']
		
		
		
		@FindBy(xpath="//div[text()='Research & Education']")
		private WebElement sectrOptions;

		public WebElement getSectorOptions() {
			return sectrOptions;
		}
		
		public void sectorOpt()
		{
			sectrOptions.click();
		}
		
		@FindBy(xpath="//div[text()='Software']")
		private WebElement industryType;

		public WebElement getIndustryType() {
			return industryType;
		}
		
		public void industry()
		{
			industryType.click();
		}
		
		@FindBy(xpath="//label[@class='sc-8d6f36b9-2 cgNVyG']")
		private WebElement checkBox;

		public WebElement getCheckBox() {
			return checkBox;
		}
		public void termCheckbox()
		{
			checkBox.click();
		}
		
		@FindBy(xpath="//button[@data-testid='submit-employer-form']")
		private WebElement crtbutton;

		public WebElement getCrtbutton() {
			return crtbutton;
		}
		
		public void createButton()
		{
			crtbutton.click();
		}
		
}
