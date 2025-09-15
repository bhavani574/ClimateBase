package cb.findJobsTest;

import org.testng.annotations.Test;

import cb.baseUtility.BaseClass;
import cb.objectRepositoryUtility.HomePage;
import cb.objectRepositoryUtility.LoginPage;
import cb.objectRepositoryUtility.SignupPage;
import cb.objectRepositoryUtility.TheFellowshipPage;

public class FindJobsLinksTest extends BaseClass {

	// smoke test script-1
	@Test(groups = { "smokeTest" })
	public void jobsTest() throws Throwable {
		HomePage hp=new HomePage(sdriver);
		hp.findJobslink();
	}

//	// smoke test script-2
//	@Test(groups = { "smokeTest" })
//	public void fellwoshipTest() throws InterruptedException {
//		HomePage hp = new HomePage(driver);
//		Thread.sleep(2000);
//		hp.fellowshipLink();
//		
//
//}
////
////	// smoke test script-3
//	@Test(groups = { "smokeTest" })
//	public void storiesTest() throws InterruptedException {
//		HomePage hp = new HomePage(driver);
//		Thread.sleep(4000);		
//		hp.jobsStories();
//	}
//
////	// smoke test script-4
//	@Test(groups = { "smokeTest" })
//	public void speaktAtFellowship() {
//		HomePage hp = new HomePage(driver);
//		hp.forEmployer();
//		hp.fellowshipSpeak();
//	}

	
}
