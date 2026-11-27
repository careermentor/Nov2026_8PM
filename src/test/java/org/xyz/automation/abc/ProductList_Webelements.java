package org.xyz.automation.abc;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ProductList_Webelements 
{

	@Test
	public void productList() 
	{
		 // Step 1: Launch Chrome Browser
		
		//ctrl+shift+o --this will bring all the required imports automatically
        WebDriver driver = new EdgeDriver();

        // Step 2: Navigate to Application
        driver.get("https://www.saucedemo.com/");

        // Step 3: Maximize Browser
        driver.manage().window().maximize();

        // Step 4: Enter Username
        driver.findElement(By.id("user-name"))
              .sendKeys("standard_user");

        // Step 5: Enter Password
        driver.findElement(By.id("password"))
              .sendKeys("secret_sauce");

        
        
        Assert.assertEquals(driver.findElement(By.id("login-button")).getAttribute("value"), "Login");
        
        System.out.println(driver.findElement(By.id("login-button")).getLocation());
        
        // Step 6: Click Login Button
        driver.findElement(By.id("login-button"))
              .click();
       
        //this is for single product
      // WebElement product1 =  driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']"));
      // product1.click();

        //multiple product:
        
      List<WebElement> product_list = driver.findElements(By.cssSelector("[class='inventory_item_name ']"));
      //[p1,p2,p3...] // having duplicate values in the list, ordered sequence
      System.out.println(product_list.size());  //0
      
      for(WebElement list: product_list)
      {
    	  System.out.println(list.getText());
      }
      
      for(int i=0;i<=10;i++)
      {
    	  System.out.println(i);
      }
      
     // product_list.get(1).click();
      
        // Step 7: Close Browser
        //driver.quit();
	}
	
}
