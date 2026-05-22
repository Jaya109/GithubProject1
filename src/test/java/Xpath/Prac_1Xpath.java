package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prac_1Xpath {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver wb = new ChromeDriver();
		Thread.sleep(1000);
		wb.get("https://testautomationpractice.blogspot.com/");
		wb.manage().window().maximize();
		Thread.sleep(1000);
		wb.findElement(By.xpath("//input[@id='name']")).sendKeys("Jaya Tiwari");
		Thread.sleep(1000);
		wb.findElement(By.xpath("//input[@id='email']")).sendKeys("tiwarijaya551@gmail.com");
		Thread.sleep(1000);
		wb.findElement(By.xpath("//input[@id='phone']")).sendKeys("898575443");
		wb.findElement(By.xpath("")).sendKeys("");
		
		
		
		
		
	}

}
