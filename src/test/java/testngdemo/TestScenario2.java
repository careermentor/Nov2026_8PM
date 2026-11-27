package testngdemo;

import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class TestScenario2 
{

	@Test
	public void first_testcase()
	{
		System.out.println("first Test Case - step1");
		
		Assert.assertEquals(true, true,"step1 failed");  //hard assertion, it stop here, this is will pass
		
		System.out.println("first Test Case - step2");
		
		SoftAssert sa = new SoftAssert();
		
		sa.assertEquals(false, true,"step2 failed");
		
		System.out.println("first Test Case - step3");
		
		sa.assertEquals(false, true,"step3 failed");
		
		System.out.println("first Test Case - step4");
		
		sa.assertEquals(false, true,"step4 failed");
		
		sa.assertAll();
		
	}
	
	
	@Test(enabled=false)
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
	}	
	
	@Test
	public void sixth_testcase()
	{
		System.out.println("sixth Test Case");
	}
}
