package cb.findJobsTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import cb.baseUtility.BaseClass;
import cb.objectRepositoryUtility.FindJobsPage;
import cb.objectRepositoryUtility.JobSeekerPage;
import cb.objectRepositoryUtility.SignupPage;

//System test script=4
public class SignuplogoutTest extends BaseClass {
	@Test
	public void signupLogout() throws Throwable
	{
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
		
		FindJobsPage fj=new FindJobsPage(driver);
		fj.userProfile();
		fj.logoutButton();
		
	}

}
