package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DynamicButtonPage;

public class DynamicButtonTest extends BaseTest{

	@Test
	public void verifyStartButton() {
		DynamicButtonPage page = new DynamicButtonPage(driver, wait);
		page.clickStartButton();
		Assert.assertEquals(
		        page.getButtonText(),
		        "STOP",
		        "Button text did not change to STOP");
	}
}
