package pages;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertsPage {
	WebDriver driver;
	WebDriverWait wait;
	Actions act;
	public AlertsPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		this.act = new Actions(driver);
	}
	
	//locators
	By simpleAlert = By.id("alertBtn");
	By confirmationAlert = By.id("confirmBtn");
	By promptAlert = By.id("promptBtn");
	
	//Alert Actions
	
	public void clicksimpleAlert() {
		WebElement simpleAlrtBtn = wait.until(ExpectedConditions.elementToBeClickable(simpleAlert));
		act.moveToElement(simpleAlrtBtn).click().perform();
		driver.switchTo().alert().accept();
		
		WebElement confirmationAlertBtn = wait.until(ExpectedConditions.elementToBeClickable(confirmationAlert));
		confirmationAlertBtn.click();
		driver.switchTo().alert().dismiss();
		}
	public void clickPromptAlert() {
		WebElement promptAlrtBtn = wait.until(ExpectedConditions.elementToBeClickable(promptAlert));
		promptAlrtBtn.click();
	}
	//enter text and accept

	public void enetrTxtInPrompt(String text)  {
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		alert.sendKeys(text);
		alert.accept();
		
	}
	
	public String getPromptText() {
		Alert alert = wait.until(ExpectedConditions.alertIsPresent());
		return alert.getText();
	}
}


