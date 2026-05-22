package ConditionalCommands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class prac1_isDisplayed {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		// isDisplayed is used to check our functionality is aligned or not 
		WebElement logo =driver.findElement(By.xpath("//img[@class='fb_logo _8ilh img']"));
		System.out.println(logo.isDisplayed());
		

	}

}
