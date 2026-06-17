package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.WikiSearchPage;

public class WikiSearchTest extends BaseTest{

	@Test
	public void verifySearch() {
	WikiSearchPage page = new WikiSearchPage(driver,wait);
	page.searchWiki("Software Testing");
	
	String currentUrl = driver.getCurrentUrl();
	Assert.assertTrue(currentUrl.contains("https://testautomationpractice.blogspot.com/"), "After submit it should show search result in home page itself");
	}
}
