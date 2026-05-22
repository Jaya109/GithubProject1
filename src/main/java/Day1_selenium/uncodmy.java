package Day1_selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class uncodmy {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		// we are using this for calling any website link for open 
		WebDriver driver = new ChromeDriver();
		
		// here this is use for get any link and after the run it will open website or webpage
		driver.get( "https://uncodemy.com/");
		
		// it will increse / maximize your screnn when your website will not showing on whole screnn
		driver.manage().window().maximize();
		
		driver.findElement(By.id("")).sendkeys("jaya5640@gmail.com");
		

	}

}
