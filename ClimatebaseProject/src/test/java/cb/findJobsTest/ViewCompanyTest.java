package cb.findJobsTest;

import org.testng.annotations.Test;

import cb.baseUtility.BaseClass;
import cb.objectRepositoryUtility.FindJobsPage;
import cb.objectRepositoryUtility.HomePage;
import cb.objectRepositoryUtility.LoginPage;
import cb.objectRepositoryUtility.SignupPage;

public class ViewCompanyTest extends BaseClass {


	//system test script-3
	//login,select any job,click on about company , click on view profile of company
	@Test(priority=2)
	public void viewCompany() throws Throwable
	{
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
		Thread.sleep(2000);
		FindJobsPage fj = new FindJobsPage(sdriver);
		fj.selectedJobs();

		// Switch to job details page
		wlib.switchToUrl(driver, "source=jobs_directory_algolia&queryID");
		FindJobsPage fp=new FindJobsPage(sdriver);
		
		fp.aboutCompany();
		Thread.sleep(3000);
		fp.viewCompanyDeatilsbutton();

		
	}
	
}
