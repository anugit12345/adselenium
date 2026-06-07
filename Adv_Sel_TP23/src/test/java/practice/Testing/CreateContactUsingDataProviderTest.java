package practice.Testing;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateContactUsingDataProviderTest {
@Test(dataProvider="getData")
public void CreateContact(String firstName, String lastName)
{
	System.out.println("FirstName :"+firstName +", LastName:" + lastName);
}

@DataProvider

	public Object[][] getData()
	{
		Object[][] objArr= new Object[3][2];
		objArr[0][0]="Anu";
		objArr[0][1]="Ml";
		objArr[1][0]="Anu1";
		objArr[1][1]="Ml";
		objArr[2][0]="Anu2";
		objArr[2][1]="Ml";
		return objArr;
	}
}
