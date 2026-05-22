package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class prac5_innertext_text {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//span[starts-with(@class,'xv')]")).click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//input[contains(@placeholder,'or ph')]")).sendKeys("654324786");
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[starts-with(@class,'inputtext _55r1 inputtext _9')]")).sendKeys("yyyyyy@vvd");
		Thread.sleep(1000);
//		driver.findElement(By.xpath("//button[@type='submit']")).click(); // by normal x path
		Thread.sleep(1000);
		
//		driver.findElement(By.xpath("//a[text()='Forgotten account?']")).click();
//		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Sign up for Facebook']")).click();
		
		driver.close();

	}

}
