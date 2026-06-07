package Mock_1;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class flipKaertvalidationTest {

	public void amount() throws InterruptedException
	{
		WebDriver driver=new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
		driver.get("https://www.flipkart.com/");
		Actions act=new Actions(driver);
		WebElement Fashion = driver.findElement(By.xpath("//span[.='Fashion']"));
		Thread.sleep(2000);
		act.moveToElement(Fashion).perform();
		Thread.sleep(2000);
		WebElement wear = driver.findElement(By.xpath("//span[@class='_3Pzn-c']"));
		act.moveToElement(wear).perform();
		Thread.sleep(2000);
		WebElement tShirt = driver.findElement(By.linkText("Men's T-Shirts"));
		act.moveToElement(tShirt).perform();
	}
}
