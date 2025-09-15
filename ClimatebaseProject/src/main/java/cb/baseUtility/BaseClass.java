package cb.baseUtility;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import cb.fileUtility.ExcelUtility;
import cb.fileUtility.FileUtility;
import cb.objectRepositoryUtility.LoginPage;
import cb.objectRepositoryUtility.SignupPage;
import cb.webDriverUtility.JavaUtility;
import cb.webDriverUtility.UtilityClassObject;
import cb.webDriverUtility.WebDriverUtility;

public class BaseClass {
	//create object
	public FileUtility flib = new FileUtility();
	public ExcelUtility elib = new ExcelUtility();
	public JavaUtility jlib=new JavaUtility();
	public WebDriverUtility wlib=new WebDriverUtility();
	public WebDriver driver = null;
	public static WebDriver sdriver=null;

	
	@BeforeSuite(groups= {"smokeTest","regressionTest"})
	public void configBs()
	{
		System.out.println("connect to DB");
		
	}
	//@Parameters("BROWSER")
	@BeforeClass(groups= {"smokeTest","regressionTest"})
	

	public void configBC() throws Throwable
		{
			System.out.println("launch the browser");
			String BROWSER = flib.getDataFromPropertiesFile("browser");
			//String BROWSER = System.getProperty("browser", flib.getDataFromPropertiesFile("browser"));
			//String BROWSER = browser;
			
			  if (BROWSER.equals("chrome"))
			   { driver = new ChromeDriver(); 
			   }
			  else if (BROWSER.equals("firefox")) 
			{
				driver = new FirefoxDriver();
			} 
			else if (BROWSER.equals("edge")) 
			{
				driver = new EdgeDriver();
			} 
			else {
				driver = new ChromeDriver();
			}
			 sdriver=driver;
			 UtilityClassObject.setDriver(driver);
			 String URL = flib.getDataFromPropertiesFile("url");
				driver.get(URL);
				
		}
	
	@BeforeMethod(groups= {"smokeTest","regressionTest"})
	public void configBM() throws Throwable
	{
		System.out.println("Login");
		
		wlib.maxiWindow(driver);
		wlib.waitForPageToLoad(driver);
		
		
		
	}
	
	@AfterMethod(groups= {"smokeTest","regressionTest"})
	public void configAM() throws InterruptedException
	{
		System.out.println("logout");
		
	}
	@AfterClass(groups= {"smokeTest","regressionTest"})
	public void configAC()
	{
		System.out.println("close the browser");
		driver.quit();
	}
	@AfterSuite(groups= {"smokeTest","regressionTest"})
	public void configAS()
	{
		System.out.println("close DB,report backup");
		
	}
}
	

