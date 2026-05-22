package Locator_Finders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebElemet_or_clearFun_prac5 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
	   driver.get("https://www.facebook.com/");
	   driver.manage().window().maximize();
	   Thread.sleep(1000);
	   
//	   // WebElement is a data type of selenium just like int ,string - 
//	   it's used to allocate memory space to the variable  and variable is email--here
	   
	   WebElement email =driver.findElement(By.id("email"));
	   email.sendKeys("123jayatiwari");
	   Thread.sleep(1000);
	   
	   WebElement password = driver.findElement(By.id("pass"));
	   password.sendKeys("5640jaya");
	   Thread.sleep(1000);
	   
	   // .clear() using for clear the previous text means recent jo likha hua hi h input field me;
	   email.clear();
	   
	   Thread.sleep(1000);
	   email.sendKeys("radhikatiwari11"); 
		
		
	}

}
