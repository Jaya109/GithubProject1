package AlertsPoups;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prac1 {

	public static void main(String[] args) throws InterruptedException {
	
		WebDriver driver = new ChromeDriver();
		driver.get( " https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		// its simple alert we just click on ok buton it will accept the alert
		driver.findElement(By.xpath("//button[text()='Simple Alert']")).click();
		Thread.sleep(1000);
		// switch to means ,it will switch the cursor to the alert tab
		// and alert means its a location shift the cursor to the alert tab 
		// accpet ,it will click on ok button means accept the alert
		driver.switchTo().alert().accept();
		
		// its confirme we click on cancle button beacuse it has two conditon accept (ok) or cancle the alert.
		driver.findElement(By.xpath("//button[text()='Confirmation Alert']")).click();
		Thread.sleep(1000);
		driver.switchTo().alert().dismiss();
		
		// propmpt alert means write give input and click on ok button
		driver.findElement(By.xpath("//button[@id='promptBtn']")).click();
		Alert promptAlert = driver.switchTo().alert();
		Thread.sleep(1000);
		promptAlert.sendKeys("jAya");
		Thread.sleep(1000);
		promptAlert.accept();
		

}
}
