package cb.jobSeekercreateTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import cb.baseUtility.BaseClass;
import cb.objectRepositoryUtility.CreateEmployerPage;
import cb.objectRepositoryUtility.EmployerPage;
import cb.objectRepositoryUtility.FindJobsPage;
import cb.objectRepositoryUtility.HomePage;
import cb.objectRepositoryUtility.JobSeekerPage;
import cb.objectRepositoryUtility.LoginPage;
import cb.objectRepositoryUtility.SignupPage;

public class SignupasJobseekerTest extends BaseClass {

	@Test
	public void signJobSeekerTest() throws Throwable {
	//system test script-1	
		
		String eamilid = elib.getDataFromExcel("Signup", 1, 0) + jlib.getRandomNumber() + "@gmail.com";
		String password = elib.getDataFromExcel("Signup", 1, 1) + jlib.getRandomNumber();
		String name = elib.getDataFromExcel("Signup", 1, 2) + jlib.getRandomNumber();
		
		SignupPage sp = new SignupPage(sdriver);
		sp.profIcon();
		sp.pfSgnButton();
		
		
		JobSeekerPage j = new JobSeekerPage(sdriver);
		j.jobseekBtn();
		j.questionB();
		j.software();
		j.okButton();
		j.earlyCarr();
		j.okButton();
		j.place();
		j.okButton();
		j.role();
		j.okButton();

		j.intrestedRole();
		Thread.sleep(2000);
		j.okButton();
		j.subCatgr();
		j.okButton();
		j.perfSize();
		j.okButton();
		Thread.sleep(2000);
		j.termndCondCheckbox();
		j.okButton();
		j.subtm();
		Thread.sleep(4000);
		sp.userSignup(eamilid, password, name);
		
		 WebElement email = driver.findElement(By.xpath("//input[@id='1-email']"));
		 String data=email.getAttribute("value");
		 elib.setDataIntoExcel("login", 0, 0,data );
		 
		 WebElement passwd=driver.findElement(By.xpath("//input[@name='password']"));
		 String pd=passwd.getAttribute("value");
		 
		 elib.setDataIntoExcel("login", 0, 1, pd);
		sp.signUpButton();
		Thread.sleep(2000);
		j.viewProfilebutton();
		
		
		

		
		
	}
	
	
	
////system script-3
//	@Test
//	public void selectJob() throws Throwable
//	{
//		String eamilid = elib.getDataFromExcel("Login", 0, 0);
//		String password = elib.getDataFromExcel("Login", 0, 1);
//
//		SignupPage sp = new SignupPage(driver);
//		HomePage hp = new HomePage(driver);
//
//		sp.profIcon();
//		sp.pfrofLogin();
//
//		LoginPage lp = new LoginPage(driver);
//		lp.userLogin(eamilid, password);
//
//		// 🚀 Forcefully go to Find Jobs after login (skip verify email page completely)
//		driver.navigate().to("https://climatebase.org/jobs");
//
//		// Now proceed with Find Jobs
//		hp.findJobslink();
//		FindJobsPage fj = new FindJobsPage(driver);
//		fj.selectedJobs();
//
//		// Switch to job details page
//		wlib.switchToUrl(driver, "source=jobs_directory_algolia&queryID");
//
//		FindJobsPage fp = new FindJobsPage(driver);
//		fp.saveButton();
//		fp.saved();
//		// Wait for popup message
//		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
//		WebElement popupMsg = wait.until(
//		    ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[.='Saved! Click to view all']")));
//
//		// Verify popup text
//		String actualMsg = popupMsg.getText();
//		String expectedMsg = "Saved! Click to view all";
//
//		Assert.assertEquals(actualMsg, expectedMsg, "Popup message did not match!");
//		System.out.println(" Popup message verified: " + actualMsg);
//				
//	}
//		

}
