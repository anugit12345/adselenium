package Mock_1;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class TestAutomation_dragDrap {

	public static void main(String[] args) throws InterruptedException {
WebDriver driver=new ChromeDriver();
driver.manage().window().maximize();
driver.get("https://testautomationpractice.blogspot.com/");
Actions act=new Actions(driver);
act.scrollByAmount(0, 1500).perform();
WebElement drag = driver.findElement(By.id("draggable"));
Thread.sleep(2000);
WebElement drop = driver.findElement(By.id("droppable"));
act.dragAndDrop(drag, drop).perform();
Thread.sleep(2000);
driver.quit();
	}

}
