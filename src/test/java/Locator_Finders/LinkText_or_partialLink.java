package Locator_Finders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class LinkText_or_partialLink {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.get("https://www.instagram.com/");
		Thread.sleep(600);
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		/*driver.findElement(By.id("email")).sendKeys("Jayatiwari123");
		Thread.sleep(1000);
		
		driver.findElement(By.id("pass")).sendKeys("jaya123");
		Thread.sleep(1000);
		
		driver.findElement(By.name("login")).click();
		Thread.sleep(3000);
		
		driver.findElement(By.linkText("Instagram")).click();
		Thread.sleep(7000);
		
//		// and its for FB forgot pswd.
				//driver.findElement(By.linkText("Forgotten password?")).click();
//				
//		// This is for insta forgot pswd ???????????????????????????????-->
		//driver.findElement(By.linkText("Forgot password?")).click();
//			//	Thread.sleep(2000);*/
		driver.findElement(By.partialLinkText("Forgot password?")).click();
		
		
	}

}
