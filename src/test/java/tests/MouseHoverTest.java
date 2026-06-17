package tests;

import org.apache.hc.core5.util.Asserts;
import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.MouseHoverPage;

public class MouseHoverTest extends BaseTest{
	
	@Test 
	 public void mouseHoverAction(){
		
		MouseHoverPage page = new MouseHoverPage(driver, wait);
		
		
		page.hoverPointMe();
		//Assertion
		String actualUrl = driver.getCurrentUrl();
		String expectedUrl = ("https://testautomationpractice.blogspot.com/#");
		
		Assert.assertEquals(actualUrl,expectedUrl,"Mobile Page was not opened");
		
	}
	
}
