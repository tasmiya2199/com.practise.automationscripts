package testngscripts;

//import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

public class updateCustomer {



	@Test (invocationCount = 5,priority = 3)
	public void create()
	{
		Reporter.log("hi",true);
	}
	
	@Test(priority = 2) //enabled = falsedisabling the execution
	public void add()
	{
		//Assert.fail();
		Reporter.log("good morning",true);
	}
	
	@Test(priority = 1,dependsOnMethods = "create")	//give priority to run first when given 1
	public void delete()
	{

		Reporter.log("bye",true);
	}

}
