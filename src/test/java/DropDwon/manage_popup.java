package DropDwon;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class manage_popup {

	public static void main(String[] args) throws InterruptedException {
		// here we are learning how to managw popup just- open random from the home page it's naot taking any time
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://uncodemy.com/");
		driver.manage().window().maximize();
		// it's right name in input field of robot poup small html pgae on home page screen
			Thread.sleep(11000);
			driver.findElement(By.xpath("//input[@id='user-input']")).sendKeys("Hello my jaya");
			
			
	}

} 
