package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class PopUpWindowPage {

	WebDriver driver;
	WebDriverWait wait;
	
	public PopUpWindowPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}
	
	//locator
	By popUpButton = By.xpath("//button[@id='PopUp']");
	
	public void ClickPopUp() {
		
		WebElement clickPopUpBtn = wait.until(ExpectedConditions.elementToBeClickable(popUpButton));
		clickPopUpBtn.click();
	}
	 public int getWindowCount() {
	        return driver.getWindowHandles().size();
	 }
	 
	 
}
