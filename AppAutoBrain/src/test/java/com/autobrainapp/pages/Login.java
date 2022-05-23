package com.autobrainapp.pages;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.autobrainapp.base.Base;

public class Login extends Base {

	@Test
	public void login() throws InterruptedException {

		// Enter email
		VisibilityOfElementByXpath("//android.widget.EditText[@text='Email']", 5).sendKeys("john@example.com");

		// Enter password
		VisibilityOfElementByXpath("//android.widget.EditText[@text='Password']", 5).sendKeys("welcome");
		Thread.sleep(2000);

		// Click on submit button
		VisibilityOfElementByXpath("//android.widget.Button[@text='LOG IN']", 5).click();

		// Validate home page
		boolean isTrue = VisibilityOfElementByXpath("//android.view.View[contains(@text,'CAR FINDER')]", 60)
				.isDisplayed();
		Assert.assertTrue(isTrue, "Homepage not loading!");

		try {
			VisibilityOfElementByXpath("//*[contains(@text,'GOT IT')]", 2).click();
		}

		catch (Exception e) {

		}

	}

	public void logOut() throws InterruptedException {
		// Click on hamburger which appear on the top left corner
		VisibilityOfElementByXpath("//android.view.View[1]/android.view.View[1]", 2).click();

		// Click on logout button
		VisibilityOfElementByXpath("//android.widget.TextView[contains(@text,'LOG OUT')]", 2).click();

		System.out.println("Done");

	}

}
