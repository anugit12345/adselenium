package practice.Testing;

import org.testng.annotations.Test;


public class ContactTest {
@Test
public void createContactTest()
{
	//System.out.println("execute createContactTest");//withPriority
	System.out.println("execute createContact with--HDFC");//without Priority
}
@Test
public void modifyContactTest()
{
	//System.out.println("execute modifyContactTest");//withPriority
	System.out.println("Create contact ICICI");//without Priority
	System.out.println("execute modifyContactTest--ICICI=>ICICI_1");
}
@Test
public void deleteContactTest()
{
	//System.out.println("execute deleteContactTest");//withPriority
	System.out.println("create UPI Contact");//without Priority
	System.out.println("execute deleteContactTest UPI");
}
}
