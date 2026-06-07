package Mock_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class testAutomation_Fileupload {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Actions act=new Actions(driver);
		act.scrollByAmount(0, 1500).perform();
		Thread.sleep(2000);
		WebElement ele = driver.findElement(By.id("singleFileInput"));
		ele.sendKeys("C:\\Users\\anush\\Desktop\\Mock.txt");
	}

}
