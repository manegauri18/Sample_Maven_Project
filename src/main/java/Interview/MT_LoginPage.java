package Interview;
//POM Class

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MT_LoginPage 
{
	@FindBy(xpath="(//input[@type='TEXT'])[1]") private WebElement clinic;
	
	@FindBy(xpath="(//input[@type='TEXT'])[2]") private WebElement UserName;
	
	@FindBy(xpath="//input[@type='PASSWORD']") private WebElement Password;
	
	@FindBy(xpath="//span[text()='Login']") private WebElement Login;
	
	@FindBy(xpath="//span[@class='mtab-login-error-message']") private WebElement Message;
	
	
	//constructor
	public MT_LoginPage(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	
	public void MT_enterClinicCode()
	{
		clinic.sendKeys("xyz");
		
	}
	
	public void MT_enterUN()
	{
		UserName.sendKeys("xyz");
	}
	
	public void MT_enterPWD()
	{
		Password.sendKeys("xyz");
	}
	
	
	public void MT_ClickOnLoginBtn()
	{
		Login.click();
	}
	
	public String verifyMsg()
	{
		String actMessage = Message.getText();
		return actMessage;
	
	}
}
