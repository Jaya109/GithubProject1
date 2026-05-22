package Locator_Finders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class prac1 {

	public static void main(String[] args) {
		// How to open websites on chrome Browser.
		
      WebDriver driver = new ChromeDriver();
//creating obj, and webDriver is-class or driver is object name ,chromedriver is constructor
      
      // how to open any websites on any browsers with selenium
      driver.get("https://www.facebook.com/");
      
      // how to maximize the window with selenium
      driver.manage().window().maximize();
      
      // how to find out element with the help of id without xpath
       driver.findElement(By.id("email")).sendKeys("Jaya2@gmail.com");
       driver.findElement(By.id("pass")).sendKeys("jaya5640");
		

	}

}
