package Mock_1;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class AlertFrame_window {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
WebDriver driver= new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://demoqa.com/alertsWindows");
Actions act=new Actions(driver);
Thread.sleep(2000);
WebElement alert = driver.findElement(By.xpath("//span[contains(text(),'Alerts')]"));
act.scrollByAmount(0, 300).perform();
act.moveToElement(alert).click().perform();
Thread.sleep(2000);
act.scrollByAmount(0, 600).perform();
Thread.sleep(2000);
driver.findElement(By.id("promtButton")).click();
Alert ale = driver.switchTo().alert();
Thread.sleep(2000);
ale.sendKeys("anusha");
System.out.println(ale);
ale.accept();
Thread.sleep(2000);
driver.quit();
	}

}
