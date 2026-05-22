package doubleClick;


import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebElement;

public class prac1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		Actions Dclick = new Actions(driver);
		Thread.sleep(1000);

		
		WebElement button = driver.findElement(By.xpath("//button[text()='Copy Text']"));
		Thread.sleep(2000);
		Dclick.doubleClick(button).build().perform();
		
		
		

	}

}
