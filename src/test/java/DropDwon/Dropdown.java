package DropDwon;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class Dropdown {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		WebElement Country = driver.findElement(By.xpath("//select[@id='country']"));
//		Country.click();
		Select dropdown =new Select(Country);
		Thread.sleep(1000);
		dropdown.selectByValue("india");
		Thread.sleep(1000);
		dropdown.selectByIndex(5);
		
		//taking all list name with the hlp loop
		Thread.sleep(1000);
		List<WebElement> count =dropdown.getOptions();
		for(int i=0; i<count.size(); i++) 
		{
			System.out.println(count.get(i).getText());
		}
		
		
		
		
		
		
		
		
		
		
	}

}
