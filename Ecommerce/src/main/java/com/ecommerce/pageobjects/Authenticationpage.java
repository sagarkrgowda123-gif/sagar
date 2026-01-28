package com.ecommerce.pageobjects;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Authenticationpage{
	private WebDriver driver;
	final private By emailTf = By.id("email");
	final private By pswTf = By.id("passwd");
	final private By signIn =By.id("SubmitLogin");
	
	
	public Authenticationpage(WebDriver driver) {
		this.driver=driver;
	
	}
	
	
	public void enterEmail(String email) {
		driver.findElement(emailTf).sendKeys(email);
	}
	public void enterpsw(String psw) {
		driver.findElement(pswTf).sendKeys(psw);
	}
	public void clickBtn() {
		driver.findElement(signIn).click();
	}
	

}
