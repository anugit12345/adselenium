package practice.Testing;

import org.testng.annotations.Test;

public class DependsOnMethod {
	@Test
	public void createContactTest()
	{
		
		System.out.println("execute createContact with--HDFC");
	}
	@Test(dependsOnMethods ="createContactTest")
	public void modifyContactTest( )
	{
		
		System.out.println("Create contact ICICI");
		System.out.println("execute modifyContactTest--ICICI=>ICICI_1");
	}
	@Test(dependsOnMethods="modifyContactTest")
	public void deleteContactTest()
	{
		
		System.out.println("create UPI Contact");
		System.out.println("execute deleteContactTest UPI");
	}
}
