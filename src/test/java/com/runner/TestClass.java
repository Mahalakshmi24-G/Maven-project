package com.runner;
import java.io.IOException;

import com.baseClass.Base_Class;
import com.pageobjectmanager.PageObjectManager;

public class TestClass extends Base_Class {
	  public static void main(String[]args) throws IOException, InterruptedException  {
	    launchbrowser(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("browser"));	  
	   launchUrl(PageObjectManager.getPageObjectManager().getFileReader().getDataProperty("url"));		
	   PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
	   PageObjectManager.getPageObjectManager().getProductPage().productAdd();
	   PageObjectManager.getPageObjectManager().getCartPage().CartPage();
	    
	    }

	
	  }


