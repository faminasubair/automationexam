package pagepkg;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.testng.Assert;

public class loginpage 
{
	WebDriver driver;
	
	@FindBy(xpath="//*[@id=\"velaHeader\"]/section/div[2]/div/div/div[4]/div[3]/ul/li[1]/a")
	WebElement loginlink;
	
	@FindBy(xpath="//*[@id=\"CustomerEmail\"]")
	WebElement enteremail;
	
	@FindBy(xpath="//*[@id=\"CustomerPassword\"]")
	WebElement enterpassword;
	
	@FindBy(xpath="//*[@id=\"customer_login\"]/div/div[3]/input")
	WebElement loginbtn;
	
	@FindBy(xpath="//*[@id=\"megaDropdown21\"]/div/div/div/div/div/div[3]/div/div[1]/div/a")
	WebElement perfumecollections;
	
	@FindBy(xpath="//*[@id=\"GNIp_g0Z0O/themes/prestige/main__0__liquid-66626cba-7292-a5d3-97e5-a7d3bdacba15\"]/div/div[2]/div/div[2]/div/div/div[1]/div/button")
	WebElement sortbybtn;
	
	@FindBy(xpath="//*[@id=\"8156048326710\"]/div[1]/div[2]/div/div/div[2]/button")
	WebElement addtocartbtn;

	
	public loginpage(WebDriver driver) 
	{
		this.driver=driver;
		PageFactory.initElements(driver,this); 
	}
	
	public void loginmthd(String email, String password)
	{
		loginlink.click();
		enteremail.sendKeys(email);
		enterpassword.sendKeys(password);
		loginbtn.click();
		String expurl="https://www.houseofem5.com/account";
		String acturl=driver.getCurrentUrl();
	}
	
	public void loggedin()
	{
		String expurl="https://www.houseofem5.com/account";
		String acturl=driver.getCurrentUrl();
		Assert.assertEquals(expurl, acturl);
		System.out.println("url matched");
		perfumecollections.click();
		sortbybtn.click();
		addtocartbtn.click();
	}
	
	
	
}
