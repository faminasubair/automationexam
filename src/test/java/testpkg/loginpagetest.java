package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.baseclass;
import pagepkg.loginpage;

public class loginpagetest extends baseclass
{
	@Test
	public void loginvaldtn()
	{
		loginpage ob1=new loginpage(driver);
		ob1.loginmthd("Demouserbot07@gmail.com", "123123");
		ob1.loggedin();
		
	}

}
