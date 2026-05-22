package ConditionalCommands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class prac2_isEnabled {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
			driver.get("https://www.instagram.com/");
			
			driver.manage().window().maximize();
			Thread.sleep(1000);
			
			// we use isenable for checking our function is clickable or  is active or not 
			WebElement email =driver.findElement(By.xpath("//input[@name='username']"));
			System.out.println(email.isEnabled());
			email.sendKeys("JayaTiwari");
			Thread.sleep(1000);
			
			Thread.sleep(1000);
			WebElement pswd = driver.findElement(By.xpath("//input[@name='password']"));
			pswd.sendKeys("Jaya56740");
			System.out.println(pswd.isEnabled());
//			
			Thread.sleep(1000);
			WebElement login = driver.findElement(By.xpath("//button[@type='submit']"));
			System.out.println(login.isEnabled()); // for Facebook ko puchhna hee? true kyu show
	
	}

}
