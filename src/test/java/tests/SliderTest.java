package tests;

import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.SliderPage;

public class SliderTest extends BaseTest{
	
	@Test
	public void VerifySliderMovement() {
		SliderPage pages = new SliderPage(driver,wait);
		
		String BeforeMove = pages.getPriceRange();
				
		pages.moveleftSlider(75);
		pages.moverightSlider(-200);
		
		String AfterMove = pages.getPriceRange();
		
		Assertions.assertNotEquals(BeforeMove, AfterMove, "Price range should change after move");
		
	}
	
}
