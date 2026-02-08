package com.runner;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.ReadExcelData;

public class TestRunner1 {
public static void main(String[] args)  {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		
		//driver.get("https://www.facebook.com");
		driver.get("https://www.youtube.com/");
		String userName = ReadExcelData.getParticularRowData(3,2);
		driver.findElement(By.xpath("//input[@name='search_query']"));
		driver.findElement(By.xpath("//button[@class='ytSearchboxComponentSearchButton']")).click();
		
		//driver.findElement(By.name("email")).sendKeys(userName);
		
		//String password = ReadExcelData.getParticularRowData(1,1);
		
	//	driver.findElement(By.name("pass")).sendKeys(password);
		
		
	}

}
