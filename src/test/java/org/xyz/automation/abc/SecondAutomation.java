package org.xyz.automation.abc;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class SecondAutomation {

	int x; // global variable

	WebDriver driver;

	@BeforeMethod
	public void launchBrowser() {

		driver = new EdgeDriver(); // launch the edge browser

		//driver.get("https://mail.rediff.com/cgi-bin/login.cgi");
		driver.navigate().to("https://mail.rediff.com/cgi-bin/login.cgi"); //pass the url
		

		driver.manage().window().maximize();
		driver.manage().timeouts().pageLoadTimeout(Duration.ofSeconds(300));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(60));

		x = 100; // global
		System.out.println(x); // yes

	}

	@AfterMethod
	public void closeBrowser() {

		// driver.close(); //will close only one active tab/window
		//driver.quit(); // will close all the open windows/tab
		System.out.println(x); // yes

	}

	@Test
	public void validate_registration_functionality() {
		driver.findElement(By.xpath("//a[text()='Get a new Rediffmail ID']")).click(); //register page
		
		driver.navigate().back(); //will go back to login page
		
		driver.navigate().forward();  //will go forward to register page
		
		driver.navigate().refresh(); //page reload/refresh
		
		String full_name_textbox = driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).getAttribute("placeholder");
		
		Assert.assertEquals(full_name_textbox, "Enter your full name");
		
		String fullname_text = driver.findElement(By.xpath("//label[text()='Full Name']")).getText();
		
		Assert.assertEquals(fullname_text, "Full Name");

		driver.findElement(By.cssSelector("[placeholder='Enter your full name']")).sendKeys("John Seo");
		
		Select country = new Select(driver.findElement(By.xpath("//select[contains(@name,'country')]")));
		
		country.selectByIndex(5); //Antarctica
		country.selectByValue("12"); //Australia
		
		country.selectByVisibleText("Bahrain");
		
		country.selectByContainsVisibleText("Azer");
		
		driver.findElement(By.xpath("//label[text()='Female']")).click();
		
		Actions act = new Actions(driver);
		act.sendKeys(Keys.PAGE_DOWN).perform();
		
		driver.findElement(By.cssSelector("[type='checkbox']")).click();
		
		WebElement hintq = driver.findElement(By.xpath("//select[contains(@name,'hintq')]"));
		
		Select hintq_dropdown = new Select(hintq);
		
		//Explicit wait
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(60));
		
		//this condition should be true
		wait.until(ExpectedConditions.textToBePresentInElement(hintq, "Select a Security Question"));  //true
		
		//then select the drop down value
		hintq_dropdown.selectByVisibleText("What is your favourite food?");
		
		
		//country.deselectAll();

	}

	@Test(enabled=false)
	public void validate_login_functionality() {
		WebElement username_textbox = driver.findElement(By.id("login1"));
		username_textbox.sendKeys("testuser");

		driver.findElement(By.name("passwd")).sendKeys("pass123");

		driver.findElement(By.cssSelector("[type='checkbox']")).click();

		driver.findElement(By.xpath("//button[text()='Log In']")).click();

	}

}
