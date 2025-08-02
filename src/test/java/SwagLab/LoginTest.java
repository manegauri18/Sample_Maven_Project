package SwagLab;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import Swag_Lab.LoginPage;

public class LoginTest {

	WebDriver driver;
    LoginPage loginPage;
    Properties prop;

    @BeforeClass
    public void loadConfig() throws IOException {
        prop = new Properties();
        FileInputStream fis = new FileInputStream("D:\\Eclipse\\workspace\\Sample_Maven_Project\\Property_File\\SwagLab.properties");
        prop.load(fis);
    }

    @BeforeMethod
    public void setup() {
       
        driver = new ChromeDriver();
        driver.manage().window().maximize();

        // Read URL from config
        String url = prop.getProperty("url");
        driver.get(url);

        loginPage = new LoginPage(driver);
    }

    @Test
    public void validLoginTest() {
        String username = prop.getProperty("username");
        String password = prop.getProperty("password");

        loginPage.loginToSauceDemo(username, password);
        System.out.println("Login attempted at " + prop.getProperty("url") + " with user: " + username);
    }

    @AfterMethod
    public void tearDown() {
        if (driver != null)
            driver.quit();
    }
	
	
	
}
