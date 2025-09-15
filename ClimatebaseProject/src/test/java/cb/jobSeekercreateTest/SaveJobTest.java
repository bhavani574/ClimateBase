package cb.jobSeekercreateTest;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import cb.baseUtility.BaseClass;
import cb.objectRepositoryUtility.FindJobsPage;
import cb.objectRepositoryUtility.HomePage;
import cb.objectRepositoryUtility.LoginPage;
import cb.objectRepositoryUtility.SignupPage;

public class SaveJobTest extends BaseClass {
	//system script-2
		@Test
		public void selectJob() throws Throwable
		{
			String eamilid = elib.getDataFromExcel("Login", 0, 0);
			String password = elib.getDataFromExcel("Login", 0, 1);

			SignupPage sp = new SignupPage(sdriver);
			HomePage hp = new HomePage(sdriver);

			sp.profIcon();
			sp.pfrofLogin();

			LoginPage lp = new LoginPage(driver);
			lp.userLogin(eamilid, password);

			// 🚀 Forcefully go to Find Jobs after login (skip verify email page completely)
			driver.navigate().to("https://climatebase.org/jobs");

			// Now proceed with Find Jobs
			hp.findJobslink();
			FindJobsPage fj = new FindJobsPage(sdriver);
			fj.selectedJobs();

			// Switch to job details page
			wlib.switchToUrl(sdriver, "source=jobs_directory_algolia&queryID");

			FindJobsPage fp = new FindJobsPage(sdriver);
			fp.saveButton();
			fp.saved();
			// Wait for popup message
			WebDriverWait wait = new WebDriverWait(sdriver, Duration.ofSeconds(10));
			WebElement popupMsg = wait.until(
			    ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[.='Saved! Click to view all']")));

			// Verify popup text
			String actualMsg = popupMsg.getText();
			String expectedMsg = "Saved! Click to view all";

			Assert.assertEquals(actualMsg, expectedMsg, "Popup message did not match!");
			System.out.println(" Popup message verified: " + actualMsg);
					
		}
			

}
