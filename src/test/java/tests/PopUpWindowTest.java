package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.PopUpWindowPage;

public class PopUpWindowTest extends BaseTest {

	@Test
	public void verifyPopUp() {
		
		PopUpWindowPage page = new PopUpWindowPage(driver,wait);
		page.ClickPopUp();
		
		 Assert.assertEquals(page.getWindowCount(),2,"only two windows should be opened");

		}
}
