package org.wipro.auto.saucedemo.testcase;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.wipro.auto.saucedemo.base.InititateBrowser;
import org.wipro.auto.saucedemo.data.DataProviderClass;
import org.wipro.auto.saucedemo.page.LoginPage_PF;

public class LoginScenario_DDF extends InititateBrowser
{

	//webdriver as GV
	
	@Test(dataProvider="login",dataProviderClass=DataProviderClass.class)
	public void tc02_validate_login_functionality_invalid_credentials(String uname, String pass) throws Exception
	{
		
		LoginPage_PF login = new LoginPage_PF(driver);  //webdriver as LV
		
		login.enter_username_textfield(uname);
		login.enter_password_textfield(pass);
		login.click_rememberme_checkbox();
		//login.click_login_button();
		
		
	}
	
	}
