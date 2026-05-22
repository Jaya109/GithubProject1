package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class prac6 {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://medimention.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@name='name']")).sendKeys("Jaya Tiwari");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@id='banner-email']")).sendKeys("tiwarijjaya551@gmail.com");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@placeholder='Your Phone Number']")).sendKeys("76853452536");
		
		
	}

}
