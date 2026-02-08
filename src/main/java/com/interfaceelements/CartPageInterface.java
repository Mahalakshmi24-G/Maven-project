package com.interfaceelements;

public interface CartPageInterface {
	String cart_xpath="//a[@ href='cart.html']" ;
	String placeOrder_xpath="//button[text()='Place Order']";
	String placeOrderName_xpath="//input[@id='name']  ";
	String placeOrderCountry_xpath="//input[@id='country']";
	String placeOrderCity_xpath="//input[@id='city']";
	String placeOrderCardDetail_xpath="//input[@id='cardDetail']";
	String placeOrderMonth_xpath="//input[@id='month']";
	String placeOrderYear_xpath="//input[@id='year']";
	String purchaseOrder_xpath="//button[text()='Purchase']";
	String orderPurcchaseMassage_xpath="//h2[text()='Thank you for your purchase!']";
	

}
