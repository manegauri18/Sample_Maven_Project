package Practice_login_script;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class OHRM_LoginTest 
{
	WebDriver driver;
	OHRM_LoginPage lp;
	
	@BeforeClass
	public void openBrowser()
	{
		driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://opensource-demo.orangehrmlive.com/");
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
	}
	
	@BeforeMethod
	public void LoginToApp() throws InterruptedException
	{
		lp= new OHRM_LoginPage(driver);
		
		lp.enterUserName();
		Thread.sleep(2000);
		
		lp.enterPassword();
		Thread.sleep(2000);
		
		lp.clickOnLoginBtn();
		Thread.sleep(2000);
	}
	
	@Test
	public void VerifyErrorMsg()
	{
		String ActMsg = lp.VerifyErrorMsg();
		String ErrorMsg="Invalid credentials";
		
		Assert.assertEquals(ActMsg, ErrorMsg, "Failed: both results are differ.");
	}
	
	@AfterClass
	public void closeBrowser() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.quit();
	}

}
