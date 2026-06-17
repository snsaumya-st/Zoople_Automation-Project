package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class GUIElementsPage {
	
		WebDriver driver;
		WebDriverWait wait;
		
		public GUIElementsPage(WebDriver driver, WebDriverWait wait) {
			this.driver = driver;
			this.wait = wait;
		}
		//locators
		By 	name = By.id("name");
		By email = By.id("email");
		By phonenumber = By.id("phone");
		By addresstxt = By.id("textarea");
		
		By maleRadioBtn = By.id("male");
		By femaleRadioBtn = By.id("female");

	    By sundayCheckbox = By.id("sunday");
	    By mondayCheckbox = By.id("monday");
	    By tuesdayCheckbox = By.id("tuesday");
	    By wednesdayCheckbox = By.id("wednesday");
	    By thursdayCheckbox = By.id("thursday");
	    By fridayCheckbox = By.id("friday");
	    By saturdayCheckbox = By.id("saturday");

	    By countryDropdown = By.id("country");
	    By colorsDropdown = By.id("colors");
	    By sortedListDropdown = By.id("animals");
	   
	    By datePicker1 = By.id("datepicker");
	    By date1 = By.xpath("//a[@class='ui-state-default'][normalize-space()='3']");
	    By datePicker2 = By.id("txtDate");
	    By dateNextBtn = By.xpath("//span[@class='ui-icon ui-icon-circle-triangle-e']");
	    By date2 = By.xpath("//a[normalize-space()='11']");
	    By datePicker3strtdate = By.id("start-date");
	    By datePicker3endDate = By.id("end-date");
	    By submitBtn = By.xpath("//button[@class='submit-btn']");
	    
	    //Actions
	    //to enter Name and Email
	    public void enterNameEmail(String user, String id) {
	    	WebElement nameField = wait.until(ExpectedConditions.visibilityOfElementLocated(name));
	    	nameField.sendKeys(user);
	    	WebElement emailField = wait.until(ExpectedConditions.visibilityOfElementLocated(email));
	    	emailField.sendKeys(id);
	    }
	    //to enter phone and address
	    public void enterPhoneAddress(String phone, String address) {
	    	WebElement phoneField = wait.until(ExpectedConditions.visibilityOfElementLocated(phonenumber));
	    	phoneField.sendKeys(phone);
	    	WebElement addressField = wait.until(ExpectedConditions.visibilityOfElementLocated(addresstxt));
	    	phoneField.sendKeys(address);
	    }
	    
	    //to select radio button
	    public String selectGenderRadioButton() {
	    	WebElement male = wait.until(ExpectedConditions.visibilityOfElementLocated(maleRadioBtn));
	    	//male.click();
	    	WebElement female = wait.until(ExpectedConditions.visibilityOfElementLocated(femaleRadioBtn));
	    	female.click();
	    	if(male.isSelected()) {
	    		male.click();
	    		return "male";
	    	}
	    	else if(female.isSelected()) {
	    		female.click();
	    		return "female";
	    	}
	    	return "none";
	    	
	    }
	    // to select days
	    public void selectDays() {
	    	WebElement sunday = wait.until(ExpectedConditions.visibilityOfElementLocated(sundayCheckbox));
	    	sunday.click();
	    	WebElement monday = wait.until(ExpectedConditions.visibilityOfElementLocated(mondayCheckbox));
	    	monday.click();
	    	WebElement tuesday = wait.until(ExpectedConditions.visibilityOfElementLocated(tuesdayCheckbox));
	    	tuesday.click();
	    	WebElement wednesday = wait.until(ExpectedConditions.visibilityOfElementLocated(wednesdayCheckbox));
	    	wednesday.click();
	    	WebElement thursday = wait.until(ExpectedConditions.visibilityOfElementLocated(thursdayCheckbox));
	    	thursday.click();
	    	WebElement friday = wait.until(ExpectedConditions.visibilityOfElementLocated(fridayCheckbox));
	    	friday.click();
	    	WebElement saturday = wait.until(ExpectedConditions.visibilityOfElementLocated(saturdayCheckbox));
	    	saturday.click();
	    	
	    	
	    }
	    //to select country
	    public String selectCountry(String countryname) {
	    	
	    	Select country = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown)));
	    	country.selectByVisibleText(countryname);
	    	return countryname;
	    }
	    //to select country
	    public String selectedCountry() {
	    	Select country = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(countryDropdown)));
	    	return country.getFirstSelectedOption().getText();
	    }
	    
	    //to to select colors : multiple selection
	    public void selectColors(String... Colornames ) {
	    	Select colors = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(colorsDropdown)));
	    	for(String colour: Colornames) {
	    		colors.selectByVisibleText(colour);
	    	}
	    }
	    //verify selected colors
	    
	    //sorted list
	    public void sortedList(String... animalnames) {
	    	Select animals = new Select(wait.until(ExpectedConditions.visibilityOfElementLocated(sortedListDropdown)));
	    	for(String animal: animalnames) 
	    	{
	    		animals.selectByVisibleText(animal);
	    	}
	    }
	    	//datePicker1
	    public void pickStartEndDate() {
	    	WebElement datePick1 = wait.until(ExpectedConditions.elementToBeClickable(datePicker1));
	    	datePick1.click();
	    	WebElement selectDate1 = wait.until(ExpectedConditions.elementToBeClickable(date1));
	    	selectDate1.click();
	    	
	    	WebElement datePick2 = wait.until(ExpectedConditions.elementToBeClickable(datePicker2));
	    	datePick2.click();
	    	WebElement clickNextbtn = wait.until(ExpectedConditions.elementToBeClickable(dateNextBtn));
	    	clickNextbtn.click();
	    	WebElement selectDate2 = wait.until(ExpectedConditions.elementToBeClickable(date2));
	    	selectDate2.click();
	    }
	    public String strdatePicker3(String date) {
	    	WebElement strtDate3 = wait.until(ExpectedConditions.elementToBeClickable(datePicker3strtdate));
	    	strtDate3.sendKeys(date);
	    return date;
	    }
	    public String endDatePicker3(String date) {
	    	WebElement endDate3 = wait.until(ExpectedConditions.elementToBeClickable(datePicker3endDate));
	    	endDate3.sendKeys(date);
	    	WebElement submit = wait.until(ExpectedConditions.elementToBeClickable(submitBtn));
	    	submit.click();
	    return date;
	    
	    }
}
	    

