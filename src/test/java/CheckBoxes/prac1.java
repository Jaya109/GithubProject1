package CheckBoxes;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class prac1 {

	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://rahulshettyacademy.com/AutomationPractice/");
		driver.manage().window().maximize();
		Thread.sleep(1000);
		
		driver.findElement(By.xpath("//input[@id='checkBoxOption1']")).click();
		
		// now we want to click on all checkbox one by one that's why we are doing this
		 List<WebElement> checkbox = driver.findElements(By.xpath("//input[@type='checkbox']"));
		 
//		 for(int i =0; i<=checkbox.size(); i++) 
//		 {
//			 checkbox.get(i).click();
//			 Thread.sleep(1000);
//			 
//		 }
		 // when we use webElement then webElement does not know the indexing it is works only on elements
		 // and isSelected only work on webelements
		 // that's why we are using foreach loop here----
		 for(WebElement i:checkbox) //means jo bhi chechbox m h bo ek ek kar kr i me ajaye or ye har elemnt pr run krta h
		 {
			 if(i.isSelected()==false) 
			 {
			 i.click();
			 Thread.sleep(1000);
			 }
		 }//
	}

}
