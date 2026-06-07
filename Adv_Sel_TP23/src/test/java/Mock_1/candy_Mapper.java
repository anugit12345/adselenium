package Mock_1;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class candy_Mapper {

	public static void main(String[] args) throws InterruptedException 
	{
		
WebDriver driver=new ChromeDriver();

driver.manage().window().maximize();
Thread.sleep(2000);
driver.get("https://candymapper.com/");
Thread.sleep(2000);
driver.findElement(By.xpath("(//*[local-name()='svg'])[18]")).click();
Actions act=new Actions(driver);
Thread.sleep(2000);
act.scrollByAmount(0, 1100).perform();
Thread.sleep(2000);
driver.switchTo().frame(1);
Thread.sleep(2000);
 WebElement drop = driver.findElement(By.xpath("//select[@name='tCounty']"));
 drop.click();
 Select s=new Select(drop);
 Thread.sleep(2000);
 s.selectByIndex(2);
 Thread.sleep(2000);

//driver.findElement(By.xpath("//option[.='Avon']")).click();
driver.quit();


	}

}
