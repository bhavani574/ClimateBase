package cb.findJobsTest;

import org.testng.annotations.Test;

import cb.baseUtility.BaseClass;
import cb.objectRepositoryUtility.SignupPage;

//smoke test script
public class SignupButtonTest extends BaseClass  {
	@Test
	public void signupTest()
	{
		SignupPage s=new SignupPage(driver);
		s.profIcon();
		s.pfSgnButton();
		
	} 

}
