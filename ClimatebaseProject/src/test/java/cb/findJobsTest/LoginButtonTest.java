package cb.findJobsTest;

import org.testng.annotations.Test;

import cb.baseUtility.BaseClass;
import cb.objectRepositoryUtility.SignupPage;

//smoke test script
public class LoginButtonTest extends BaseClass  {
	@Test
	public void loginTest()
	{
		SignupPage s=new SignupPage(driver);
		s.profIcon();
		s.pfrofLogin();
		
	}
	

}
