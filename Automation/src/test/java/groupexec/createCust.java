package groupexec;


import org.testng.Reporter;
import org.testng.annotations.Test;

public class createCust {
	
	@Test(groups = "functional")
	public void create()
	{
		Reporter.log("create customer");
	}
	
	@Test(groups = "integration")
	public void delete()
	{
		Reporter.log("Delete customer");
	}

	@Test(groups = "regression")
	public void add()
	{
		Reporter.log("Add customer");
	}
	
	
	@Test(groups = "sanity")
	public void modify()
	{
		Reporter.log("modify customer");
	}
	
	
	@Test(groups = {"sanity","regression"})
	public void update()
	{
		Reporter.log("update customer");
	}
}
