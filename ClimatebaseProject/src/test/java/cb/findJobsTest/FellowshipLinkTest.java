package cb.findJobsTest;

import org.testng.annotations.Test;

import cb.baseUtility.BaseClass;
import cb.objectRepositoryUtility.HomePage;

public class FellowshipLinkTest extends BaseClass {
	// smoke test script-2
		@Test(groups = { "smokeTest" })
		public void fellwoshipTest() throws InterruptedException {
			HomePage hp = new HomePage(sdriver);
			Thread.sleep(2000);
			hp.fellowshipLink();
		}
}
