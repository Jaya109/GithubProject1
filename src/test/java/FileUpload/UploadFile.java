package FileUpload;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class UploadFile {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		//WebDriver driver = new FirefoxDriver();
		WebDriver driver = new ChromeDriver();
		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();
		//Thread.sleep(1000);
		WebElement file= driver.findElement(By.xpath("//input[@id='singleFileInput']"));
		Thread.sleep(1000);
		file.sendKeys("C://Users//tiwar//Downloads//Jaya Tiwari TesterCV.pdf");
		
	driver.manage().window().minimize();
		
		
		

	}

}
