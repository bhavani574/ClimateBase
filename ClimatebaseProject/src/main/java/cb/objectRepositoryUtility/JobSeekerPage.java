package cb.objectRepositoryUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import cb.fileUtility.ExcelUtility;
import cb.webDriverUtility.JavaUtility;
import cb.webDriverUtility.WebDriverUtility;

public class JobSeekerPage {
	ExcelUtility elib=new ExcelUtility();
	JavaUtility jlib=new JavaUtility();
	WebDriverUtility wlib=new WebDriverUtility();
	WebDriver driver;
	
	public JobSeekerPage(WebDriver driver)//constructor
	{	
	this.driver=driver;
	PageFactory.initElements(driver,this);
	}

	@FindBy(xpath="//span[text()='Job seeker']")
	private WebElement jobseekerbtn;
	public WebElement getJobseekerbtn() {
		return jobseekerbtn;
	}
	
	public void jobseekBtn()
	{
		WebElement seekerbtn=jobseekerbtn;
		wlib.waitForElementClick(driver, seekerbtn);
		seekerbtn.click();
		
	}
	
	@FindBy(xpath="//span[text()='As soon as possible']")
	private WebElement jobA;
	
	public WebElement getJobA() {
		return jobA;
	}
	public void questionA()
	{
		WebElement a=jobA;
		wlib.waitForElementPresent(driver, a);
		a.click();
	}

	

	@FindBy(xpath="//span[text()='Not sure when, but I would change for the right role']")
	private WebElement jobB;
	
	public WebElement getJobB() {
		return jobB;
	}
	
	public void questionB()
	{
		WebElement b=jobB;
		wlib.waitForElementPresent(driver, b);
		b.click();
	}

	
	@FindBy(xpath="//span[text()='Not looking, just curious']")
	private WebElement jobC;
	public WebElement getJobC() {
		return jobC;
	}
	
	public void questionC()
	{
		WebElement c=jobseekerbtn;
		wlib.waitForElementClick(driver, c);
		c.click();
	}
	
	@FindBy(xpath="//span[text()='Currently employed']")
	private WebElement jobD;
	
	public WebElement getJobD() {
		return jobD;
	}

	public void questionD()
	{
		WebElement d=jobseekerbtn;
		wlib.waitForElementClick(driver, d);
		d.click();
	}
	
	@FindBy(xpath="//span[text()='Software']")
	private WebElement q3sw;

	public WebElement getSw() {
		return q3sw;
	}
	public void software()
	{
		WebElement soft=q3sw;
		wlib.waitForElementClick(driver, soft);
		soft.click();
	}

	
	@FindBy(xpath="//span[text()='Hardware']")
	private WebElement q3hd;
	public WebElement getHd() {
		return q3hd;
	}


	
	@FindBy(xpath="//span[text()='Technology']")
	private WebElement q3tech;
	

	public WebElement getTech() {
		return q3tech;
	}
	
	
	//@FindBy(xpath="(//p[.='OK'])[2]")
	
	@FindBy(xpath="(//button[@class='renderer-core-button css-17aimbd'])[2]")
	private WebElement okbtn;

	public WebElement getOkbtn() {
		return okbtn;
	}
	public void okButton()
	{
		WebElement ok=okbtn;
		wlib.waitForElementClick(driver, ok);
		ok.click();
	}


	@FindBy(xpath="//span[text()='No Previous Experience']")
	private WebElement q4NoExp;
	
	public WebElement getQ4No() {
		return q4NoExp;
	}
	
	@FindBy(xpath="//span[text()='Early Career']")
	private WebElement q4career;
	public WebElement getQ4career() {
		return q4career;
	}
	public void earlyCarr()
	{
		WebElement ec=q4career;
		wlib.waitForElementClick(driver, ec);
		ec.click();
	}
	
	
	
	@FindBy(xpath="//input[@placeholder=\"Search here...\"]")
	private WebElement q5;
	public WebElement getQ5() {
		return q5;
	}
	
	public void place()
	{
		WebElement loc=q5;
		wlib.waitForElementClick(driver, loc);
		loc.sendKeys("USA");
	}
	
	

	
	
	@FindBy(xpath="//input[@placeholder='Type your answer here']")
	private WebElement q6;

	public WebElement getQ6() {
		return q6;
	}
	public void role()
	{
		WebElement rolereq=q6;
		wlib.waitForElementClick(driver, rolereq);
		rolereq.sendKeys("QA");
	}
	
	
	
	

	@FindBy(xpath = "(//div[@class='multiplechoice__options valigned css-rcwede']/descendant::span[@class=\"multipleChoice__optionLabel\"])[4]")
	public WebElement q7;

	public WebElement getQ7() {
		return q7;
	}
	public void intrestedRole()
	{
		WebElement introle=q7;
		wlib.waitForElementClick(driver, introle);
		introle.click();
		
	}
	
	
	
	
	
	@FindBy(xpath="//span[text()='Data Analysis']")
	private WebElement q8;

	public WebElement getQ8() {
		return q8;
	}
	
	public void subCatgr()
	{
		WebElement categorySub=q8;
		wlib.waitForElementClick(driver, categorySub);
		categorySub.click();
	}
	
	
	
	
	@FindBy(xpath="//span[text()='No']")
	private WebElement q9;

	public WebElement getQ9() {
		return q9;
	}
	
	public void perfSize()
	{
		WebElement sizeTeam=q9;
		wlib.waitForElementClick(driver, sizeTeam);
		sizeTeam.click();
	}
	
	


	@FindBy(xpath="//button[@class='renderer-core-button renderer-core-submit-btn css-17aimbd']")
	private WebElement submitbtn;
	
	public WebElement getSubmitbtn() {
		return submitbtn;
	}
	public void subtm()
	{
		WebElement submitbutton=submitbtn;
		wlib.waitForElementClick(driver, submitbutton);
		submitbutton.click();
	}
	
	@FindBy(xpath ="//label[text()='I agree to the Terms of Use and Privacy Policy']")
	private WebElement checkbox;

	public WebElement getCheckbox() {
		return checkbox;
	}

	public void termndCondCheckbox()
	{
		WebElement box=checkbox;
		wlib.waitForElementPresent(driver, box);
		box.click();
	}

	@FindBy(xpath="//div[@class='sc-b46db452-0 bPrHkV']/a[@target='_blank']")
	private WebElement viewprf;
	
	public void viewProfilebutton()
	{
		WebElement vp=viewprf;
		wlib.waitForElementClick(driver, vp);
		vp.click();
	}
	
	
	
}

