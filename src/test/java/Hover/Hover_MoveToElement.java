package Hover;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Hover_MoveToElement {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		Actions hover = new Actions(driver);
		Thread.sleep(1000);
		WebElement btnLocation = driver.findElement(By.xpath("//button[text()='Point Me']"));
		Thread.sleep(2000);
		hover.moveToElement(btnLocation).perform();
		Thread.sleep(3000);
		
		
	}

}
