package Interview;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class demo2
{
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		
		driver.findElement(By.xpath("//a[text()='Create new account']")).click();
		
		driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("gauri");
		
		driver.findElement(By.xpath("//input[@name='lastname']")).sendKeys("khedekar");
		
		driver.findElement(By.xpath("//input[@name='reg_email__']")).sendKeys("7387100353");
		
		WebElement date = driver.findElement(By.xpath("//select[@name='birthday_day']"));
		
       Select s = new Select(date);
		
		s.selectByVisibleText("18");
		
		
		WebElement month = driver.findElement(By.xpath("//select[@name='birthday_month']"));
        Select s1 = new Select(month);
		
		s1.selectByVisibleText("Mar");
		
		
	   WebElement year = driver.findElement(By.xpath("//select[@name='birthday_year']"));
		
	   Select s2 = new Select(year);
		
		s2.selectByVisibleText("1992");
		
		driver.findElement(By.xpath("//label[text()='Female']")).click();
		
        
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}
