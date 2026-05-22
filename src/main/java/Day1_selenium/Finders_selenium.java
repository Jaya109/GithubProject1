package Day1_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Finders_selenium {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		WebDriver  driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		
		driver.manage().window().maximize();
		driver.findElement(By.id("email")).sendKeys("jaya5640@gmail.com");

	}

}
