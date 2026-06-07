package Workingon_Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class shadowRoot_closed {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://demoapps.qspiders.com/ui/shadow/closed?sublist=1");
Thread.sleep(2000);
driver.findElement(By.xpath("//h1[.='Login']")).click();
Actions act=new Actions(driver);
act.sendKeys(Keys.TAB).perform();
Thread.sleep(2000);
act.sendKeys("anusha").perform();
Thread.sleep(2000);
act.sendKeys(Keys.TAB).perform();
act.sendKeys("ML").perform();
	}

}
