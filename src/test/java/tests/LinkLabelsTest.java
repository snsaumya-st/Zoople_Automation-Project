package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LinksLabelPage;

public class LinkLabelsTest extends BaseTest{

	/*@Test(priority = 3)
	public void verifyLinksDisplayed() {
		
		LinksLabelPage page = new LinksLabelPage(driver,wait);
		
		Assert.assertTrue(page.isAppleDisplayed(), "Apple link is not displayed");
		
		Assert.assertTrue(page.isLenovoDisplayed(), "Lenovo link is not displayed");
		
		Assert.assertTrue(page.isDellDisplayed(), "Dell link is not displayed");
	}
	@Test(priority = 2)
	public void verifyLinkText() {
		LinksLabelPage page = new LinksLabelPage(driver,wait);
		
		Assert.assertEquals(page.getAppletext(),"Apple", "Apple text mismatch");
		
		Assert.assertEquals(page.getLenovotext(),"Lenovo","Lenovo text mismatch");
		
		Assert.assertEquals(page.getDelltext(),"Dell", "Dell text mismatch");
	}*/
	@Test(priority = 1)
	public void verifyClick() {
		LinksLabelPage page = new LinksLabelPage(driver, wait);
		
      
        page.clickLenovo();
        page.returnTohome();
        page.clickDell();
        page.returnTohome();
        page.clickApple();
       
        
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(
                currentUrl.contains("apple"),
                "Apple page navigation failed");
	}
	
	
}
