package testngdemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestScenario3 
{

	@Test()
	public void first_testcase()
	{
		System.out.println("first Test Case");
		
		
		Assert.assertEquals("FIRST", "FIRST");
	}
	
	
	@Test(groups= {"Smoke","Sanity"})
	public void second_testcasese()
	{
		System.out.println("second Test Case");
	}
	
	@Test(groups="24NovRelease")
	public void registration()
	{
		System.out.println("registration");
		
		Assert.assertEquals("FIRST TC", "FIRST");  //failedAssert.assertEquals("FIRST", "FIRST");
		
	}
	
	@Test(dependsOnMethods={"registration","fifth_testcase"})
	public void login()	
	{
		System.out.println("login");
		
		
	}
	
	@Test
	public void fifth_testcase()	
	{
		System.out.println("fifth Test Case");
		
		Assert.assertEquals("FIRST TC", "FIRST");
	}	
	
	@Test
	public void sixth_testcase()
	{
		System.out.println("sixth Test Case");
	}
}
