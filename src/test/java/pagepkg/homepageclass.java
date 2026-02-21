package pagepkg;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class homepageclass 
{
	WebDriver driver;
	
	public homepageclass(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this); 
	}
	
	public void title()
	{
		String exptitle="Best Body Perfume Brand for Men and Women Online in India-House of EM5";
		String acttitle=driver.getTitle();
		
	}

}
