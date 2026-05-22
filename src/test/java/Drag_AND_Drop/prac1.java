package Drag_AND_Drop;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class prac1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		Actions btn = new Actions(driver);
		WebElement Drag = driver.findElement(By.xpath("//div[@id='draggable']"));
		Thread.sleep(1000);
		WebElement Drop = driver.findElement(By.xpath("//div[@id='droppable']"));
		Thread.sleep(2000);
		
		btn.dragAndDrop(Drag, Drop).perform();
		
		
	}

}
