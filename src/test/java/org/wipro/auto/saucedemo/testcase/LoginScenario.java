package org.wipro.auto.saucedemo.testcase;

import org.testng.annotations.Test;
import org.wipro.auto.saucedemo.base.InititateBrowser;
import org.wipro.auto.saucedemo.page.LoginPage_PF;

public class LoginScenario extends InititateBrowser
{

	//webdriver as GV
	
	@Test
	public void tc01_validate_login_functionality_valid_credentials() throws Exception
	{
		
		LoginPage_PF login = new LoginPage_PF(driver);  //webdriver as LV
		
		login.enter_username_textfield("testuser");
		login.enter_password_textfield("pas123");
		login.click_rememberme_checkbox();
		//login.click_login_button();
		
		//java.lang.NullPointerException: Cannot invoke "org.openqa.selenium.WebDriver.findElement(org.openqa.selenium.By)"
		//because "this.driver" is null
		
	}
	
}
