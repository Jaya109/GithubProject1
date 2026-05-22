package Locator_Finders;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class KeyboardAction_or_browserCommands {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		WebElement email =driver.findElement(By.name("email"));
		email.sendKeys("Jayat_iwari");
		Thread.sleep(1000);
		
		// control + a will select all text that is written in input field it's used to select the text 
		email.sendKeys(Keys.CONTROL +"a");
		Thread.sleep(1000);
		// delete use to delete the selected text , or normal text
		email.sendKeys(Keys.DELETE);
		Thread.sleep(1000);
		
		email.sendKeys("Jayatuyt27465");
		Thread.sleep(1000);
		
		driver.findElement(By.name("pass")).sendKeys("jaya123445");
		Thread.sleep(2000);
		// browser command click()
		driver.findElement(By.linkText("Instagram")).click();
		Thread.sleep(2000);
		
		// its a browser command and it's used to close previous window tab to the current working tab
//		driver.close();
		
		// it's also browser command and it used to close all window tabs that is open currently from single tab by automation
           driver.quit();
	}

}
