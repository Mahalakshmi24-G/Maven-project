package com.pageobjectmodel;

import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.WebElement;
import com.baseClass.Base_Class;
import com.interfaceelements.CartPageInterface;

public class CartPage extends Base_Class implements CartPageInterface {
	@FindBy(xpath = cart_xpath )
	private WebElement cartButton;
	@FindBy(xpath =placeOrder_xpath)
	private WebElement placeOrderButton;
	@FindBy(xpath =  placeOrderName_xpath)
	private WebElement name;
	@FindBy(xpath= placeOrderCountry_xpath )
    private WebElement Country;
    @FindBy(xpath = placeOrderCity_xpath) 
	private WebElement city;
    @FindBy(xpath = placeOrderCardDetail_xpath)
    private WebElement orderDetail;
    @FindBy(xpath = placeOrderMonth_xpath)
    private WebElement month;
    @FindBy(xpath =placeOrderYear_xpath)
    private WebElement year;
    @FindBy (xpath=purchaseOrder_xpath)
    private WebElement purchaseOrder;
    @FindBy (xpath=orderPurcchaseMassage_xpath)
    private WebElement orderPlaced;
    
	
	public CartPage() {
		PageFactory.initElements(driver, this);
		click(cartButton);
		click(placeOrderButton);
		passInput(name, cart_xpath);
		passInput(Country,placeOrder_xpath);
		
			
	}
	
}	
	


