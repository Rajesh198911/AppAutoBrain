package com.autobrainapp.pages;

import org.testng.Assert;
import org.testng.annotations.Test;
import com.autobrainapp.base.Base;

public class ForgotPassword extends Base {
	String date = GetCurrentDateTime();
	String reset_pass = date.replace(" ", "");
	String email = "junking4946@yopmail.com";

	@Test
	public void validateForgotPassword() throws Exception {
		forgotPassword(email);
	}

	public void forgotPassword(String email) throws Exception {

		VisibilityOfElementByXpath("//android.widget.Button[contains(@text,'Forgot Password')]", 10).click();

		// Validating user redirected to actual page or not
		Assert.assertTrue(
				VisibilityOfElementByXpath("//android.view.View[contains(@text,'Forgot Password')]", 15).isDisplayed());

		// Entering registered email in forgot password field
		VisibilityOfElementByClassName("android.widget.EditText", 5).sendKeys(email);

		Thread.sleep(1500);

		// Click on submit button
		VisibilityOfElementByXpath("//android.widget.Button[contains(@text,'Submit')]", 5).click();

		// Validating success message
		Assert.assertTrue(
				VisibilityOfElementByXpath("//android.view.View[contains(@text(),'Email Sent')]", 15).isDisplayed());

	}

}
