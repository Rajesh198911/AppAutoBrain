package com.autobrainapp.base;

import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.io.File;
import java.net.MalformedURLException;
import java.net.URL;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeTest;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.AndroidElement;
import io.appium.java_client.remote.MobileCapabilityType;

public class Base {
	public AndroidDriver<AndroidElement> driver;

	@BeforeTest
	public void launchApp() throws MalformedURLException {
		File appDir = new File("Apk");
		File app = new File(appDir, "Autobrain_base.apk");

		DesiredCapabilities cap = new DesiredCapabilities();
//		cap.setCapability(MobileCapabilityType.DEVICE_NAME, "Rajeshemulator");
//		cap.setCapability(MobileCapabilityType.APP, app.getAbsolutePath());
//		cap.setCapability(MobileCapabilityType.AUTOMATION_NAME, "uiautomator2");
		
		cap.setCapability(MobileCapabilityType.APP, app.getAbsolutePath());
		cap.setCapability("deviceName", "Redmi Note 7");
		cap.setCapability("udid", "b828c2ce");
		cap.setCapability("platformName", "Android");
		cap.setCapability("platformVersion", "10");
		
		cap.setCapability("appPackage", "com.autobrain.android");
		cap.setCapability("appActivity", "com.autobrain.android.activities.LoginActivity");

		driver = new AndroidDriver<>(new URL("http://127.0.0.1:4723/wd/hub"), cap);
		System.out.println("Application started successfully!");
		

	}
	
	@AfterMethod
	public void quitApp() {
		driver.quit();
	}

	// Visibility of element by xpath
	public WebElement VisibilityOfElementByXpath(String xpath, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(xpath)));
	}

	// Visibility all of elements by xpath
	public List<WebElement> VisibilityOfAllElementsByXpath(String xpath, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		return wait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath(xpath)));
	}

	// Visibility of element by ID
	public WebElement VisibilityOfElementByID(String ID, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.id(ID)));
	}

	// Visibility of element by class name
	public WebElement VisibilityOfElementByClassName(String className, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.className(className)));
	}

	// Visibility of element by name
	public WebElement VisibilityOfElementByName(String Name, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		return wait.until(ExpectedConditions.visibilityOfElementLocated(By.name(Name)));
	}

	// Presence of element by xpath
	public WebElement PresenceOfElementByXpath(String xpath, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		return wait.until(ExpectedConditions.presenceOfElementLocated(By.xpath(xpath)));
	}

	// Presence all of elements by xpath
	public List<WebElement> PresenceOfAllElementsByXpath(String xpath, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(By.xpath(xpath)));
	}

	// Presence of element
	public WebElement PresenceOfWebElement(WebElement element, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		return wait.until(ExpectedConditions.visibilityOf(element));
	}

	// Presence of all elements
	public List<WebElement> PresenceOfAllWebElements(By element, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		return wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy((By) element));
	}

	// Element clickable by xpath
	public WebElement ElementToBeClickableByXpath(String xpath, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		return wait.until(ExpectedConditions.elementToBeClickable(By.xpath(xpath)));
	}

	// Element clickable by webelement
	public WebElement ElementToBeClickableByWebElement(WebElement webElement, int time) {
		WebDriverWait wait = new WebDriverWait(driver, time);
		return wait.until(ExpectedConditions.elementToBeClickable(webElement));
	}

	// DATE FORMATE CHANGE METHOD
	public static String date_format(String sdate) throws Exception {
		SimpleDateFormat formatter2 = new SimpleDateFormat("dd MMM yyyy");
		SimpleDateFormat formatter3 = new SimpleDateFormat("MMM dd, yyyy");
		Date date2 = formatter2.parse(sdate);
		String d = formatter3.format(date2);
		return d;
	}

	// OPEN NEW TAB IN BROWSER
	public void new_tab() throws Exception {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_T);
		robot.keyRelease(KeyEvent.VK_T);
		robot.keyRelease(KeyEvent.VK_CONTROL);
		Thread.sleep(4000);
	}

	// HARD REFRESH PAGE
	public void hard_refresh_page() throws Exception {
		Robot robot = new Robot();
		robot.keyPress(KeyEvent.VK_CONTROL);
		robot.keyPress(KeyEvent.VK_F5);
		robot.keyRelease(KeyEvent.VK_F5);
		robot.keyRelease(KeyEvent.VK_CONTROL);
	}

	// SCROLL UNITL THE ELEMENT NOT FOUND
	public void scroll_until_ele_not_found(List<WebElement> Element) {
		JavascriptExecutor js = (JavascriptExecutor) driver;
		int i = Element.size();
		WebElement ele = Element.get(i - 1);
		js.executeScript("arguments[0].scrollIntoView();", ele);
	}

	// TYPE IN INPUT FIELD SLOWLY (SENDKEYS)
	public void TypeInFieldSlowly(WebElement ele, String value) throws Exception {
		String val = value;
		for (int i = 0; i < val.length(); i++) {
			char c = val.charAt(i);
			String s = new StringBuilder().append(c).toString();
			ele.sendKeys(s);
			Thread.sleep(150);
		}
	}

	// PRINT CURRENT DATE AND TIME
	public String GetCurrentDateTime() {
		// Create object of SimpleDateFormat class and decide the format for date and
		// time
		DateFormat dateFormat = new SimpleDateFormat("dd/MM/yyyy hh:mm a");
		// get current date time with Date()
		Date date = new Date();
		// Now format the date
		String date1 = dateFormat.format(date);
		return date1;
	}

}
