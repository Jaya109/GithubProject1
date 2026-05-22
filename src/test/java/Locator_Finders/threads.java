package Locator_Finders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class threads {

	public static void main(String[] args) throws InterruptedException { 
		// throws interrupt -- for using selenium functionss like thread , clear and etcc
		WebDriver driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		
//thread use in b/w two function or webElements because it use to take some break or moment to run ahed
		
		Thread.sleep(1000);
		driver.findElement(By.id("email")).sendKeys("jayat_iwari");
		
		Thread.sleep(1000);
		driver.findElement(By.id("pass")).sendKeys("jaya5640");
		
		
	}

}
