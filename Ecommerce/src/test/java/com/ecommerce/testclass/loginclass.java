package com.ecommerce.testclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.ecommerce.pageobjects.Authenticationpage;

public class loginclass {
	
	WebDriver driver;
	@BeforeMethod
	public void precondition() {
    driver=new ChromeDriver();
	driver.manage().window().maximize();
	driver.get("http://www.automationpractice.pl/index.php?controller=authentication&back=my-account");
	}
	@AfterMethod
	public void postcondition() {
		driver.quit();
	}
	
	@Test
	public void enterTf() {
		Authenticationpage ap = new Authenticationpage(driver);
		ap.enterEmail("Sagar@gmail.com");
		ap.enterpsw("Sagar@123");
		ap.clickBtn();
	}
}
