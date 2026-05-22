package NavigatesMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class all_Navigates_methods {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		// navigate is used to fetching url and after rendering on website.
		driver.navigate().to("https://www.facebook.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		System.out.println(driver.getTitle());//fb
		
		Thread.sleep(1000);
		driver.findElement(By.xpath("//a[text()='Messenger']")).click();
		System.out.println(driver.getTitle());// ms
		driver.navigate().back();
		System.out.println(driver.getTitle()); // fb
		
		
		Thread.sleep(1000);
		driver.navigate().forward();
		System.out.println(driver.getTitle());// ms
		
		Thread.sleep(1000);
		driver.navigate().refresh();
		System.out.println(driver.getTitle());// ms
		
		
		
		
		
		
		
		
		
		

	}

}
