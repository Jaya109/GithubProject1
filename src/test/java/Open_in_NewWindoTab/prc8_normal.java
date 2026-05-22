package Open_in_NewWindoTab;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;

public class prc8_normal {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		Thread.sleep(1000);
		driver.manage().window().maximize();
		
		// with the help of switch to we will move to the next and 
		// with newWindow we will move to the new window and .TAB means it will open in new tab
		driver.switchTo().newWindow(WindowType.TAB);
		driver.get("https://testautomationpractice.blogspot.com/");
		
		
		

		
	}

}
