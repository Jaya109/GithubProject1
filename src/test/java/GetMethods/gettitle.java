package GetMethods;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class gettitle {

	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/"); //for tetching any url
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		// one way to print the title of any website means heading (title)
//		System.out.println(driver.getTitle());
		
		// second way
//	    String title = driver.getTitle();
//	    System.out.println(title);
		
	}

}
