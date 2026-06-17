package tests;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.GUIElementsPage;

public class GUIElementsTest extends BaseTest {

	@Test
	public void entervalidDetails() {
		
		GUIElementsPage validDetails = new GUIElementsPage(driver, wait);
		
		validDetails.enterNameEmail("Sam", "sam.abc@gmail.com");
		validDetails.enterPhoneAddress("9898989898", "Flat No.12,SS Square, Chennai");
		validDetails.selectGenderRadioButton();
		validDetails.selectDays();
		validDetails.selectCountry("Australia");
		validDetails.selectedCountry();
		validDetails.selectColors("Red","Green","Blue");
		validDetails.sortedList("Deer", "Dog");
		validDetails.pickStartEndDate();
		validDetails.strdatePicker3("02-06-26");
		validDetails.endDatePicker3("30-02-26");
		
		Assert.assertEquals(validDetails.selectGenderRadioButton(), "female");
		Assert.assertEquals(validDetails.selectedCountry(),"Australia","Incorrect country selected");
		
		
			
	}
	
	
	
}
