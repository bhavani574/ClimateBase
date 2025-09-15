package cb.findJobsTest;

import org.testng.annotations.Test;

import cb.baseUtility.BaseClass;
import cb.objectRepositoryUtility.HomePage;

public class StoriesLinkTest extends BaseClass {
	// smoke test script-3
	@Test(groups = { "smokeTest" })
		public void storiesTest() throws InterruptedException {
		HomePage hp = new HomePage(sdriver);
			Thread.sleep(4000);		
			hp.jobsStories();
		}

}
