package practice.hometest;

import java.lang.reflect.Method;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class homePageSampleTest {
@Test
public void homepageTest(Method mtd) {
	Reporter.log(mtd.getName()+ "Test Start");
	Reporter.log("step 1", true);
	Reporter.log("step 2", true);
	Reporter.log("step 3", true);
	Reporter.log("step 4", false);
	Reporter.log(mtd.getName()+ "Test end");
	
}
@Test
public void logohomePageTest(Method mtd) {
	Reporter.log(mtd.getName()+ "Test Start");
	Reporter.log("step 1", true);
	Reporter.log("step 2", true);
	Reporter.log("step 3", true);
	Reporter.log("step 4", true);
	Reporter.log(mtd.getName()+ "Test end");
}

}






//public void homePageTest(Method mtd) {
//System.out.println(mtd.getName()+ "Test Start");
//System.out.println("step-1");
//System.out.println("step-2");
//Assert.assertEquals("Home", "Home");
//System.out.println("step-3");
//Assert.assertEquals("Home-CRM", "Home-CRM");
//System.out.println("step-4");
//	System.out.println(mtd.getName()+ "Test End");
//}
//public class verifyLOGOhomePage {
//@Test
//public void homePageTest(Method mtd) {
//System.out.println(mtd.getName()+ "Test Start");
//System.out.println("step-1");
//System.out.println("step-2");
//Assert.assertTrue(true);
//System.out.println("step-3");
//System.out.println("step-4");
//	System.out.println(mtd.getName()+ "Test End");
//}
//}