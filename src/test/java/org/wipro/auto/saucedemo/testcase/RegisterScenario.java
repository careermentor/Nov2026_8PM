package org.wipro.auto.saucedemo.testcase;

import org.testng.annotations.Test;
import org.wipro.auto.saucedemo.base.InititateBrowser;
import org.wipro.auto.saucedemo.data.DataProviderClass;
import org.wipro.auto.saucedemo.page.RegisterPage;

public class RegisterScenario extends InititateBrowser
{

	//webdriver as GV
	
	@Test
	public void tc03_validate_register_functionality_valid_credentials() throws Exception
	{
		
		RegisterPage reg = new RegisterPage(driver);  //webdriver as LV
		
		
		reg.click_newrediffmailid_link();
		reg.enter_fullname_textfield("John Seo");
		reg.enter_rediffmailid_textfield("john@rediffmail.com");
		reg.select_dob_day_dropdown("05");
		
	}
	
	@Test(dataProvider="register",dataProviderClass=DataProviderClass.class)
	public void tc04_validate_register_functionality_valid_credentials(String fullname, String email, String day) throws Exception
	{
		
		RegisterPage reg = new RegisterPage(driver);  //webdriver as LV
		
		
		reg.click_newrediffmailid_link();
		reg.enter_fullname_textfield(fullname);
		reg.enter_rediffmailid_textfield(email);
		reg.select_dob_day_dropdown(day);
		
	}
	
}
