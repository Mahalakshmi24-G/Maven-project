package com.baseClass;

import org.openqa.selenium.WebDriver;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;
import java.util.ArrayList;
import java.util.List;

import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
public abstract class Base_Class {

	public static WebDriver driver;

	// launch browser

	protected static void launchbrowser(String browserName) {

		try {
			if (browserName.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
			} else if (browserName.equalsIgnoreCase("firefox")) {
				driver = new FirefoxDriver();
			} else if (browserName.equalsIgnoreCase("edge")) {
				driver = new EdgeDriver();
			}
		} catch (Exception e) {
			Assert.fail("ERROR : OCCURE DURING BROWSER LAUNCH ");
		}

		driver.manage().window().maximize();

	}protected static void launchUrl(String url) {
		try {
			driver.get(url);
		} catch (Exception e) {
			// TODO: handle exception
		}
		
	}
	protected static void browserTerminaton() {
		try {
			driver.quit();
		} catch (Exception e) {
			Assert.fail("ERROR  : OCCURE DURING BROWSERTERMINATION");
			
		}
	}

			// click
			protected static void click(WebElement element) {
				try {
					element.click();
				} catch (Exception e) {
				}
			}

			//
			protected static void WebElement(WebElement element, String value) {

				try {
					WebElement element1 = driver.findElement(By.name(value));
				} catch (Exception e) {
				}
			}

			// pass input
			protected static void passInput(WebElement element, String value) {
				try {
					element.sendKeys(value);
				} catch (Exception e) {
				}
			}

		// 
			protected static void selectOptions(WebElement element, String type, String value) {
				try {
					Select select = new Select(element);
					if (type.equalsIgnoreCase("text")) {
						select.selectByVisibleText(value);
					} else if (type.equalsIgnoreCase("index")) {
						select.selectByIndex(Integer.parseInt(value));
					} else if (type.equalsIgnoreCase("value")) {
					}
					select.selectByValue(value);
				} catch (Exception e) {
				}
			}

		// Navigate to, Navigate forward, Navigate back, Navigate refresh

			protected static void navigationMethods(String navigate, String url) {
				try {
					if (navigate.equalsIgnoreCase("launch")) {
						driver = new ChromeDriver();
						driver.manage().window().maximize();
					} else if (navigate.equalsIgnoreCase("to")) {
						driver.navigate().to(url);
					} else if (navigate.equalsIgnoreCase("back")) {
						driver.navigate().back();
					} else if (navigate.equalsIgnoreCase("forward")) {
						driver.navigate().forward();
					} else if (navigate.equalsIgnoreCase("refresh")) {
						driver.navigate().refresh();
					}
				}

				catch (Exception e) {
				}
			}

		//Simple Alert, Confirm Alert, Prompt Alert

			protected static void alertExecution(String action, String value) {
				try {
					Alert alert = driver.switchTo().alert();

					if (action.equalsIgnoreCase("accept")) {
						alert.accept();
					} else if (action.equalsIgnoreCase("dismiss")) {
						alert.dismiss();
					} else if (action.equalsIgnoreCase("gettext")) {
						System.out.println(alert.getText());
					} else if (action.equalsIgnoreCase("sendkeys"))
						alert.sendKeys(value);
				} catch (Exception e) {

				}
			}
			//get text
			protected static void getText(WebElement ele) {
				String text=ele.getText();
				System.out.println("Get Text :"  +text);
			}

			// Frame by index

			protected static void frameByIndex(int index) {
				try {
					driver.switchTo().frame(index);
				} catch (Exception e) {
				}
			}
			// Frame by name or id

			protected static void frameByNameOrId(String nameOrId) {
				try {
					driver.switchTo().frame(nameOrId);
				} catch (Exception e) {
				}
			}

		//frame by webelement
			protected static void frameByElement(WebElement element) {
				try {
					driver.switchTo().frame(element);
				} catch (Exception e) {
				}
			}

		//  default content

			protected static void defaultContent() {
				try {
					driver.switchTo().defaultContent();
				} catch (Exception e) {
				}
			}

		//Windowhandles()

			protected static void windowsHandles(int num) {
				try {
					List<String> allWindows = new ArrayList<>(driver.getWindowHandles());
					driver.switchTo().window(allWindows.get(num));
				} catch (Exception e) {
				}
			}
		//click(),contextclick(),doubleclick()

			protected static void actionsMethods(WebElement element, String action) {
				try {
					Actions actions = new Actions(driver);

					if (action.equalsIgnoreCase("click")) {
						actions.click(element).perform();
					} else if (action.equalsIgnoreCase("doubleclick")) {
						actions.doubleClick(element).perform();
					} else if (action.equalsIgnoreCase("rightclick")) {
						actions.contextClick(element).perform();
					}
				} catch (Exception e) {
				}
			}

		//browser close

			protected static void browserClose() {
				try {
					driver.close();
				} catch (Exception e) {
				}

			}	
}
       