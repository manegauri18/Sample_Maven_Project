package Practice_login_script;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OHRM_LoginPage 
{
	@FindBy(xpath="//input[@name='username']") private WebElement UN;
	
	@FindBy(xpath="//input[@name='password']") private WebElement PWD;
	
	@FindBy(xpath="//button[@type='submit']") private WebElement Login;
	
	@FindBy(xpath="//p[text()='Invalid credentials']") private WebElement ActMessage;
	
	public OHRM_LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	public void enterUserName()
	{
		UN.sendKeys("xyz");
	}
	
	public void enterPassword()
	{
		PWD.sendKeys("xyz");
	}
	
	public void clickOnLoginBtn()
	{
		Login.click();
	}
	
	public String VerifyErrorMsg()
	{
		String ActMsg = ActMessage.getText();
		return ActMsg;
	}

}
