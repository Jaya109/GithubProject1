package ConditionalCommands;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class prac3_isSelected {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/campaign/landing.php?campaign_id=14884913640&extra_1=s%7Cc%7C589460569870%7Cb%7Cfacebook%20create%20new%20account%7C&placement&creative=589460569870&keyword=facebook%20create%20new%20account&partner_id=googlesem&extra_2=campaignid%3D14884913640%26adgroupid%3D128696221432%26matchtype%3Db%26network%3Dg%26source%3Dnotmobile%26search_or_content%3Ds%26device%3Dc%26devicemodel%3D%26adposition%3D%26target%3D%26targetid%3Dkwd-298831213137%26loc_physical_ms%3D9302026%26loc_interest_ms%3D%26feeditemid%3D%26param1%3D%26param2%3D&gad_source=1&gad_campaignid=14884913640&gbraid=0AAAAAD2MkOVWcI2OZKzTOJNIGGkY4P022&gclid=Cj0KCQjw8p7GBhCjARIsAEhghZ2hgNNhaP4NZkoHfAPvYb0osAn_6lxZP5426WYYYFYPF_090bfV5VAaAv2aEALw_wcB&wtsid=rdr_0kqhZaxxQDOZPYsXk&_rdr");
		driver.manage().window().maximize();
		
		// we are using isselected for checking out chechbox or rediobutton is selected or not
		Thread.sleep(1000);
		WebElement female =driver.findElement(By.xpath("//input[@value='1']"));
		female.click();
		System.out.println(female.isSelected());
		
		Thread.sleep(1000);
		WebElement Male =driver.findElement(By.xpath("//input[@value='2']"));
		Male.click();
		System.out.println(Male.isSelected());
		System.out.println(female.isSelected());

	}

}
