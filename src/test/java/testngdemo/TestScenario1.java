package testngdemo;

import org.testng.annotations.Test;

public class TestScenario1 
{

	@Test(priority=1)
	public void first_testcase()
	{
		System.out.println("first Test Case");
	}
	
	
	@Test(priority=2,groups="Smoke")
	public void second_testcasese()
	{
		System.out.println("second Test Case");
	}
	
	@Test(groups="Regression")
	public void third_testcase()
	{
		System.out.println("third Test Case");
	}
	
	@Test(priority=0)
	public void fourth_testcase()	
	{
		System.out.println("fourth Test Case");
	}
	
	@Test(priority=-1,groups="Sanity")
	public void fifth_testcase()	
	{
		System.out.println("fifth Test Case");
	}	
	
	@Test(priority=-2)
	public void sixth_testcase()
	{
		System.out.println("sixth Test Case");
	}
}
