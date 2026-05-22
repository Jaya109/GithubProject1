package Xpath;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prac7_LIST {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://medimention.com/");
		
		driver.manage().window().maximize();
		// LIST ---
		
		Thread.sleep(1200);
		List<WebElement>Name= driver.findElements(By.xpath("//input[@name='name']"));
		Name.get(0).sendKeys("Jayya TIWARI");
		Thread.sleep(1000);
		Name.get(1).sendKeys("Jayuuuuuu");
		
		
		Thread.sleep(1200);
		List<WebElement>Email =driver.findElements(By.xpath("//input[@name='email']"));
		Email.get(0).sendKeys("twarijayaaaa@gmail.com");
		Thread.sleep(1000);
		Email.get(1).sendKeys("kalyani@gmail.com");
		
		
		Thread.sleep(1200);
		List<WebElement> Phone = driver.findElements(By.xpath("//input[@name='phone']"));
		Phone.get(0).sendKeys("20937982632536");
		Thread.sleep(1000);
		Phone.get(1).sendKeys("123456678");
		Thread.sleep(1000);
		
		driver.quit();
		
		
		

	}

}
