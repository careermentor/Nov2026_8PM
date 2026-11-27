package testngdemo;

import org.testng.Assert;
import org.testng.annotations.Test;

public class TestScenario5 
{

	@Test()
	public void first_testcase()
	{
		System.out.println("first Test Case");
	}
	
	
	@Test
	public void second_testcasese()
	{
		System.out.println("second Test Case");
	}
	
	@Test
	public void third_testcase()
	{
		System.out.println("third Test Case");
	}
	
	@Test
	public void fourth_testcase()	
	{
		System.out.println("fourth Test Case");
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
