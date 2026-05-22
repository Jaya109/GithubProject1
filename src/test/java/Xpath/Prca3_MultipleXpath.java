package Xpath;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;


public class Prca3_MultipleXpath {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://medimention.com/");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		
		Thread.sleep(1000);
//		driver.findElement(By.xpath("//input[@class='form-control'][@name='name'][@id='banner-name']")).sendKeys("jayatiwari");
// driver.findElement(By.xpath("//input[@name='name'and@class='form-control'and @id='banner-name']")).sendKeys("tiwarijaya");
 driver.findElement(By.xpath("//input[@placeholder='Your Name' or @id='banner-name']")).sendKeys("HelloJaya");)
		
	}

}
