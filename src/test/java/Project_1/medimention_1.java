package Project_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class medimention_1 {
		
public static void main(String[] args) throws InterruptedException     {
				// TODO Auto-generated method stub
				
				WebDriver driver = new ChromeDriver();
				driver.get("https://www.medimention.com/");
				driver.manage().window().maximize();
				
				Thread.sleep(1000);
				driver.findElement(By.xpath("//input[@id='banner-name']")).sendKeys("Jaya Tiwrai");
				WebElement email= driver.findElement(By.id("banner-email"));
				email.sendKeys("tiwarijaya551@gmail.com");
				
				Thread.sleep(1000);
				
				WebElement phone = driver.findElement(By.name("phone"));
				phone.sendKeys("1245678898");
				
				Thread.sleep(1050);
				driver.findElement(By.xpath("//button[text()='Get in Touch']")).click();
				
//				-------------------------------------------------------------------
		         
				Actions ac = new Actions(driver);
				
				Thread.sleep(3000);
				driver.findElement(By.xpath("//a[text()='Home']")).click();
				
//				Thread.sleep(1000);
//				WebElement hv= driver.findElement(By.xpath("//img[@alt='Doctor']"));  //div[@class='item-icon']
//				ac.moveToElement(hv).perform();
				
				
				Thread.sleep(5000);
				driver.findElement(By.xpath("//a[text()='Login']")).click();
				
//				WebElement header = findElement(By.xpath("//div[@class='center']"));
				
//				header.isDisplayed();
//				System.out.println("displayed");
				
				System.out.println(driver.getCurrentUrl());
				System.out.println(driver.getTitle());
			
				Thread.sleep(6000);
				WebElement username = driver.findElement(By.xpath("//input[@name='data[User][username]']"));
//				username.isDisplayed();
//				username.isEnabled();
				username.sendKeys("JayaTiwari");
				System.out.println("both workiing");	
				
				Thread.sleep(5000);
				driver.findElement(By.xpath("//input[@type='password']")).sendKeys("123456");
				
				driver.findElement(By.xpath("//input[@type='checkbox']")).click();
				Thread.sleep(1000);
				driver.findElement(By.xpath("//button[@type='submit']")).click();		
		       
//				driver.findElement(By.xpath("//input[@type='checkbox']")).click();

			}

}
