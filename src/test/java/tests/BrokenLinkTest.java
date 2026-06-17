package tests;

import java.io.IOException;
import java.util.Map;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.BrokenLinkPage;

public class BrokenLinkTest extends BaseTest{

	@Test
	 public void verifyBrokenLinks() throws IOException {
		BrokenLinkPage page = new BrokenLinkPage(driver, wait);
		Map<String, String> links = page.getBrokenLinkStatusCodes();
		
		//verify links are present
		Assert.assertTrue( page.getTotalBrokenLinks()>0, "No broken links found on this page");
		
		//verify each link returns an error code
		for(Map.Entry<String, String> entry : links.entrySet()) {
			System.out.println(
	                entry.getKey() + " --> " + entry.getValue());

	        Assert.assertNotNull(
	                entry.getValue(),
	                "Status should not be null");
			 
		}
	}
}
