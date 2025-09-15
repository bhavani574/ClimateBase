package cb.findJobsTest;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import cb.baseUtility.BaseClass;
import cb.objectRepositoryUtility.FindJobsPage;
import cb.objectRepositoryUtility.ForTalentPage;
import cb.objectRepositoryUtility.HomePage;
import cb.objectRepositoryUtility.LoginPage;
import cb.objectRepositoryUtility.SignupPage;
import cb.objectRepositoryUtility.TheFellowshipPage;

public class FindJobsTest extends BaseClass {

	// integration test scripts-1
	@Test
	public void findJobs() throws Throwable {
		String eamilid = elib.getDataFromExcel("Login", 0, 0);
		String password = elib.getDataFromExcel("Login", 0, 1);

		SignupPage sp = new SignupPage(sdriver);
		HomePage hp = new HomePage(sdriver);

		sp.profIcon();
		sp.pfrofLogin();

		LoginPage lp = new LoginPage(sdriver);
		Thread.sleep(2000);
		lp.userLogin(eamilid, password);

		// Forcefully go to Find Jobs after login (skip verify email page completely)
		driver.navigate().to("https://climatebase.org/jobs");

		// Now proceed with Find Jobs
		hp.findJobslink();
		FindJobsPage fj = new FindJobsPage(sdriver);

		// Switch to job details page
		wlib.switchToUrl(driver, "source=jobs_directory_algolia&queryID");

		Thread.sleep(3000);
		WebElement hours = driver.findElement(
				By.xpath("//div[@class=\"sc-e60e5d9a-0 DXCyS\"]/descendant::label[@for=\"radio-radio-past24hours\"]"));
		wlib.scrollElemt(sdriver, hours);
		hours.click();
		fj.pastHoursJobs();
		Thread.sleep(3000);
		fj.userProfile();
		Thread.sleep(3000);
		fj.logoutButton();

	}
}


















//
//	// integration test scripts-2
//	@Test
//	public void forTalent() throws Throwable {
//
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
//		Thread.sleep(2000);
//		lp.userLogin(eamilid, password);
//
//		// Forcefully go to Find Jobs after login (skip verify email page completely)
//		driver.navigate().to("https://climatebase.org/jobs");
//
//		// Now proceed with Find Jobs
//		hp.findJobslink();
//		FindJobsPage fj = new FindJobsPage(driver);
//
//		// Switch to job details page
//		wlib.switchToUrl(driver, "source=jobs_directory_algolia&queryID");
//
//		hp.talentdiscover();
//
//		ForTalentPage ft = new ForTalentPage(driver);
//		ft.disCover();
//		Thread.sleep(2000);
//		
//		fj.userProfile();
//		fj.logoutButton();

//		wlib.switchToUrl(driver, "organizations");
//		ft.loc();
//		 ft.searchButtonForTalent();

//	}


