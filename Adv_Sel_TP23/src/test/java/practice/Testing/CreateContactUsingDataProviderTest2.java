package practice.Testing;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class CreateContactUsingDataProviderTest2 {
	@Test(dataProvider="getData")
	public void CreateContact(String firstName, String lastName, long phoneNumber)
	{
		System.out.println("FirstName :"+firstName +", LastName:" + lastName +", phoneNumber :"+phoneNumber);
	}

	@DataProvider

		public Object[][] getData()
		{
			Object[][] objArr= new Object[3][3];
			objArr[0][0]="Anu";
			objArr[0][1]="Ml";
			objArr[0][2]=8971435671l;
			
			objArr[1][0]="Anu1";
			objArr[1][1]="Ml";
			objArr[1][2]=8971535671l;
			
			objArr[2][0]="Anu2";
			objArr[2][1]="Ml";
			objArr[2][2]=8971935671l;
			return objArr;
		}
}
