package Mock_1;

import java.time.Duration;
import java.util.Set;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class demoQa_Text {

	public static void main(String[] args) throws Exception {
		// TODO Auto-generated method stub
   WebDriver driver=new FirefoxDriver();
   driver.manage().window().maximize();
   driver.get("https://demoqa.com/alertsWindows");
   Actions act=new Actions(driver);
   driver.findElement(By.xpath("//span[.='Browser Windows']")).click(); 
   Thread.sleep(2000);
   //act.scrollToElement(messageWindowButton);
  // messageWindowButton.click();
   act.scrollByAmount(0, 300).perform();
   Thread.sleep(2000);
  String parent = driver.getWindowHandle();
  WebElement WindowButton = driver.findElement(By.xpath("//button[@id='messageWindowButton']"));
  WindowButton.click();
  Thread.sleep(2000);
   Set<String> child = driver.getWindowHandles(); 
 
   for(String print:child)
   {
	   driver.switchTo().window(print);
	   if(!parent.equals(print));
	   {
		   WebElement ele=driver.findElement(By.tagName("body"));
		   WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(15));
		   wait.until(ExpectedConditions.visibilityOf(ele));
		   String txt = ele.getText();
		   System.out.println(txt);
		   driver.close();
	   }
	   
	  
	
   }
   
	}

}
