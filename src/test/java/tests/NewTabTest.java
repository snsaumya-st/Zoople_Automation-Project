package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.NewTabPage;

public class NewTabTest extends BaseTest{
	@Test
	
	public void verifyNewTab() {

	        NewTabPage page = new NewTabPage(driver);

	        String parentWindow = driver.getWindowHandle();

	        page.clickNewTabButton();

	        // Verify two tabs are open
	        Assert.assertEquals(
	                page.getWindowCount(),
	                2,
	                "New tab was not opened");

	        page.switchToNewTab(parentWindow);

	        // Verify URL is not empty
	        Assert.assertFalse(
	                page.getCurrentUrl().isEmpty(),
	                "URL is empty");

	        System.out.println("Title : " + page.getTitle());
	        System.out.println("URL : " + page.getCurrentUrl());

	        driver.close();

	        driver.switchTo().window(parentWindow);
	    }
}
