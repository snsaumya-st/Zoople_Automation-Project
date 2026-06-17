package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.AlertsPage;

public class AlertsTest extends BaseTest{
	
	@Test 
	public void AlertChecks() {
		
		AlertsPage alert = new AlertsPage(driver,wait);
		
		alert.clicksimpleAlert();
	}
	@Test
	public void ClickPromptAlert()  {
		AlertsPage prompt = new AlertsPage(driver, wait);
		prompt.clickPromptAlert();
		
		String alertTxt = prompt.getPromptText();
		Assert.assertEquals(alertTxt, "Please enter your name:","Prompt doesnot match");
		prompt.enetrTxtInPrompt("Saumya");
		
	}

}
