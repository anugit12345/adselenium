package Mock_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestAutomation_svg {

	public static void main(String[] args) throws InterruptedException {
		// TODO Auto-generated method stub
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://testautomationpractice.blogspot.com/");
		Actions act=new Actions(driver);
		act.scrollByAmount(0, 2000).perform();
		Thread.sleep(2000);
		WebElement double_click = driver.findElement(By.xpath("(//*[local-name()='svg'])[2]"));
		act.doubleClick(double_click);
		System.out.println("elemnt double clicked");
		Thread.sleep(2000);
		driver.quit();
	}

}
