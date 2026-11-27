package org.wipro.auto.saucedemo.data;

import org.testng.annotations.DataProvider;

public class DataProviderClass 
{


	@DataProvider(name="login")
	public Object[][] login_data()
	{
		//String data1 = "user1";
		
		//Object[] data2 = {"user1","pass1"};  // 1-dimensional array
		Object[][] data3 = {{"user1","pass1"},{"user2","pass2"},{"user3","pass3"}};  // 2-dimensional array
		
		return data3;
		
	}
	
	
	@DataProvider(name="register")
	public Object[][] register_data()
	{
		//String data1 = "user1";
		
		//Object[] data2 = {"user1","pass1"};  // 1-dimensional array
		Object[][] data3 = {{"John seo","jon@rediffmail","07"},{"Leena Mathew","leena.m@rediffmail","10"},{"Steven M","steven.m@rediffmail","15"}};  // 2-dimensional array
		
		return data3;
		
	}

	
}
