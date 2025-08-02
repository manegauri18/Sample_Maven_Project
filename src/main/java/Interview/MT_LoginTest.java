package Interview;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class MT_LoginTest 
{
	WebDriver driver;
	MT_LoginPage lp;
	
	@BeforeClass
	public void openBrowser()
	{
	   driver = new ChromeDriver();
	   driver.manage().window().maximize();
	   driver.get("https://iemodemoindia.meditab.com");
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(30));
	   
	}  
	
	@BeforeMethod
	public void LoginToApp() throws InterruptedException
	{
		
	    lp= new MT_LoginPage(driver);
		lp.MT_enterClinicCode();
		
		//Thread.sleep(2000);
		
		lp.MT_enterUN();
		Thread.sleep(2000);
		
		lp.MT_enterPWD();
		//Thread.sleep(2000);
		
		lp.MT_ClickOnLoginBtn();
	//	Thread.sleep(2000);
		
	}
	
	@Test
	public void VerifyErrorMsg()
	{
		String actMessage = lp.verifyMsg();
		String errorMsg= " Invalid username or password ";
		
		Assert.assertEquals(actMessage, errorMsg, "Failed: both results are differ.");
	}
	
	
	@AfterClass
	public void closeBrowser()
	{
		driver.quit();
	}
	
	
	
	
}
