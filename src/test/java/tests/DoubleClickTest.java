package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.DoubleClickPage;

public class DoubleClickTest extends BaseTest {

	@Test
	public void testDoubleClick() {
		
		DoubleClickPage page = new DoubleClickPage(driver,wait);
		page.doubleClickAct();
		
		String actualText = page.copiedText();
		String expectedText = page.getSourceText();
		
		
		Assert.assertEquals(actualText, expectedText, "Text not copied");
	}
}
