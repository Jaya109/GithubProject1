package Locator_Finders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class id_finder_prac2 {

	public static void main(String[] args) {
		
		
		WebDriver input = new ChromeDriver();
		input.get("https://www.facebook.com/");
		input.manage().window().maximize();
		
// finding element by id attribute -- after inspect-- write inside the "" test field related name and 
		//find with that and just copy that and paste in by.id part
		
		input.findElement(By.id("email")).sendKeys("Jayatiwari5640@gmail.com");
		input.findElement(By.id("pass")).sendKeys("Jaya5640");
		

	}

}
