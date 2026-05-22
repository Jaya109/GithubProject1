package Locator_Finders;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class CssSelectors_prac9 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		
// we are using Css selector it's 4 type 
// how to select element by tag id selector 
		//Thread.sleep(2000);
//		driver.findElement(By.cssSelector("input#email")).sendKeys("JayaTiwari");
		//Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input#pass")).sendKeys("jaya5640");
		
		
		
  // how to use element from the tag class
 // it's uses very rare case mostof time it is not select any elemt from tag class 
//		driver.findElement(By.cssSelector("input.inputtext _55r1 _6luy")).sendKeys("JayaTiwari");
//		Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input.inputtext _55r1 _6luy ")).sendKeys("Jaya56643");
		
		
		
		
// How to select element from Tag Attibute
//		driver.findElement(By.cssSelector("input[data-testid=\"royal-email\"]")).sendKeys("jaya123");
//         Thread.sleep(1000);
//		driver.findElement(By.cssSelector("input[type=\"password\"]")).sendKeys("Jaya5640");
//		//login button
//		driver.findElement(By.cssSelector("button[name=\"login\"]")).click();
		
		
		
		
		// How to select element from tag class attribute
	// it is not working and it is used in rare cases.	
		driver.findElement(By.cssSelector("input.inputtext _55r1 _6luy[name=\"email\"]")).sendKeys("jayatiwari");
		Thread.sleep(1000);
		driver.findElement(By.cssSelector("input.inputtext _55r1 _6luy _9npi[name=\"pass\"]")).sendKeys("ajya4530");
		
		
		
		
		}
	
	

}
