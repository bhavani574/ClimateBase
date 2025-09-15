package cb.findJobsTest;

import org.testng.annotations.Test;

import cb.baseUtility.BaseClass;
import cb.objectRepositoryUtility.HomePage;

public class SpeakFellwoshipTest extends BaseClass {
// smoke test script-4
	@Test(groups = { "smokeTest" })
	public void speaktAtFellowship() throws InterruptedException {
		HomePage hp = new HomePage(sdriver);
		hp.forEmployer();
		Thread.sleep(3000);
		hp.fellowshipSpeak();
	}

}
