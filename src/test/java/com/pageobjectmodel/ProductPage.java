package com.pageobjectmodel;

import java.io.IOException;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseClass.Base_Class;
import com.interfaceelements.ProductPageInterFace;

public class ProductPage<WebElement> extends Base_Class implements ProductPageInterFace{
	
	@FindBy(xpath=laptop_xpath)
	private WebElement laptop;
	
	@FindBy(xpath=product_xpath)
	private WebElement laptopmodel;

	@FindBy(xpath=addtocart_xpath)
	private WebElement addtocart;
	
	
	public ProductPage() {
		PageFactory.initElements(driver, this);
				
	}
	
	public void productAdd() throws IOException , InterruptedException{
			clickonElement( laptop);
			Thread.sleep(3000);
			clickonEelement(laptopmodel);
			Thread.sleep(3000);
			clickonElement(addtocart);
			Thread.sleep(3000);
			alertAcceptDissmis();
	}

	
	
	
	
	
	
	private void clickonElement(WebElement addtocart2) {
		// TODO Auto-generated method stub
		
	}

	private void alertAcceptDissmis() {
		// TODO Auto-generated method stub
		
	}

	private void clickonEelement(WebElement laptopmodel2) {
		// TODO Auto-generated method stub
		
	}
}
	
	
	
	
	
	
	
	
	

		

