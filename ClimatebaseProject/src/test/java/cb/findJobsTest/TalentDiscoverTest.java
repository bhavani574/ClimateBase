package cb.findJobsTest;

import org.testng.annotations.Test;

import cb.baseUtility.BaseClass;
import cb.objectRepositoryUtility.FindJobsPage;
import cb.objectRepositoryUtility.ForTalentPage;
import cb.objectRepositoryUtility.HomePage;
import cb.objectRepositoryUtility.LoginPage;
import cb.objectRepositoryUtility.SignupPage;

public class TalentDiscoverTest extends BaseClass {

	// integration test scripts-2
	@Test
	public void forTalent() throws Throwable {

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

		hp.talentdiscover();

		ForTalentPage ft = new ForTalentPage(sdriver);
		ft.disCover();
		Thread.sleep(2000);
		
		fj.userProfile();
		fj.logoutButton();
	}

}
