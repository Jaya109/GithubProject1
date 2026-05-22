package GetMethods;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prac3_windowHandlesss {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub

		WebDriver input = new ChromeDriver();
		input.get("https://www.facebook.com/");
		input.manage().window().maximize();
		Thread.sleep(1000);
		
		input.findElement(By.xpath("//a[text()='Instagram']")).click();
		Thread.sleep(1000);
		input.findElement(By.xpath("//a[text()='Meta Pay']")).click();
		
		// it's uses for give the id of current opens windows jo jo open he;
	    System.out.println(input.getWindowHandles());
		
		
		
	}

}
