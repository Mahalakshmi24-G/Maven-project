package com.pageobjectmanager;

import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.ProductPage;
import com.pageobjectmodel.SearchPage;
import com.utility.FileReaderManager;

public class PageObjectManager {
	private static PageObjectManager pageObjectManager;
	private FileReaderManager fileReader;
	private LoginPage loginpage;
	private SearchPage serachpage;
	private ProductPage productpage;
	
	public FileReaderManager getFileReader() {
		if (fileReader==null) {
			fileReader=new FileReaderManager();
			
		}return fileReader;
	}public static PageObjectManager getPageObjectManager() {
		if (pageObjectManager==null) {
			pageObjectManager=new PageObjectManager();
		}
		return pageObjectManager;
	}
	public LoginPage getLoginPage() {
		if (loginpage==null) {
			loginpage= new LoginPage();
		}
		return loginpage;		
	}
    
	public ProductPage getProductPage() {
		if( productpage == null) {
			productpage = new ProductPage();
		}
		return productpage;
	}
	public void setSerachpage(SearchPage serachpage) {
		this.serachpage = serachpage;
	}
	public Object getCartPage() {
		// TODO Auto-generated method stub
		return null;
	}
}
