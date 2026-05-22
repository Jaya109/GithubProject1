package Waits;

import java.rmi.AccessException;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Captcha {

	public static void main(String[] args) throws () {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.amity.edu/");
		driver.manage().window().maximize();
		driver.findElement(By.xpath("//a[text()='Apply Now']")).click();
		Thread.sleep(1000);
		driver.findElement(By.xpath("//input[@name='Full Name']")).sendKeys("jaya Tiwari");
	
	}

}
