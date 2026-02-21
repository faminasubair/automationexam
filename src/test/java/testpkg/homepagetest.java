package testpkg;

import org.testng.Assert;
import org.testng.annotations.Test;

import basepkg.baseclass;
import pagepkg.homepageclass;

public class homepagetest extends baseclass
{
	@Test
	public void titlevaldtn()
	{
		homepageclass ob=new homepageclass(driver);
		ob.title();
		String exptitle="Best Body Perfume Brand for Men and Women Online in India-House of EM5";
		String acttitle=driver.getTitle();
		Assert.assertEquals(exptitle, acttitle);
		System.out.println("Title matched");
	}

}

