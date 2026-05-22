package CheckBoxes;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Prac3 {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver = new ChromeDriver();
		Thread.sleep(1000);
		driver.get("https://proleed.academy/exercises/selenium/automation-practice-form-with-radio-button-check-boxes-and-drop-down.php");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		List<WebElement> data =driver.findElements(By.xpath("//input[@type='checkbox']"));
		
		for(int i=0; i<=data.size(); i++) 
		{
			data.get(i).click();
		}
		Thread.sleep(1000);

	}

}
