package CheckBoxes;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class prac2 {
	public static void main(String[] args) throws InterruptedException {
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		List<WebElement> checkbox = driver.findElements(By.xpath("//input[@class='form-check-input']"));
		// it is selecting all checkboxes including redio button bcoz that have same cls name
		for(WebElement i:checkbox) 
		{
//			if(i.isSelected()==false) 
//			{
//				i.click();
//				Thread.sleep(1000);
			}
		
//		}		
		for(int i =0; i<=checkbox.size(); i++) 
		{
			if(i>1) 
			{
				checkbox.get(i).click();
			}
		}
		
		

	}

}
