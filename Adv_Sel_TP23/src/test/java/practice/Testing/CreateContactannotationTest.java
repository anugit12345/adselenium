package practice.Testing;

import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class CreateContactannotationTest {
	
	
	@BeforeMethod
	public void configBM()
	{
		System.out.println("execute BM");
	}
@Test
public void createContact()
{
	System.out.println("execute createContact");
}
}
