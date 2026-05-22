package Screenshot;

import java.io.File;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class prac1 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://uncodemy.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		WebElement ele_location =driver.findElement(By.xpath("//span[text()='CATEGORIES']"));
		Thread.sleep(3000);
		
		File screenshot = ele_location.getScreenshotAs(OutputType.FILE);
		Thread.sleep(2000);
		
		driver.quit();
		
		File targetfile =new File("C:\\Users\\tiwar\\eclipse-workspace\\selenium1_project\\Screenshots.png");
		Thread.sleep(1000);
		
		screenshot.renameTo(targetfile);

	}

}
