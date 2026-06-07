package practice.Testing;

import org.testng.annotations.Test;

public class OrderTest {
@Test(invocationCount = 5)
public void createOrderTest()
{
	System.out.println("Executed createOrderTest==123");
}
@Test(enabled = false)
public void billingAnOrderTest()
{
	System.out.println("Executed billingAnOrderTest==123");
}
}
