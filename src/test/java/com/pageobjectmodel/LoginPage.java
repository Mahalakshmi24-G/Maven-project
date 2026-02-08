package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseClass.Base_Class;
import com.interfaceelements.LoginInterPageFaceElements;
import com.pageobjectmanager.PageObjectManager;

public class LoginPage extends Base_Class implements LoginInterPageFaceElements {
	
	@FindBy(xpath = login_xpath)
	private WebElement login;
	
	@FindBy(id =username_id)
	private WebElement username;
	
	@FindBy(css = password_css)
	private WebElement password;
	
	@FindBy(xpath = signin_xpath)
	private WebElement signin;
	
	@FindBy(id = title_id)
	private WebElement title;
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}

	public void validLogin() throws IOException , InterruptedException{
		click(login);
		passInput(username, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("username"));
		passInput(password, PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("password"));
		click(signin);
		Thread.sleep(3000);
		getText(title);
		
		
		
	}
	

}
