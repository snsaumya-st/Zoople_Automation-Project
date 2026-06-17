package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DoubleClickPage {

	WebDriver driver;
	WebDriverWait wait;
	Actions act;
	
	public DoubleClickPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		this.act = new Actions(driver);	
	}
	//locators
	By copyTxt = By.xpath("//button[normalize-space()='Copy Text']");
	By field1 = By.xpath("//input[@id='field1']");
	By field2 = By.xpath("//input[@id='field2']");
	//Actions
	public void doubleClickAct() {
		WebElement copyButton = wait.until(ExpectedConditions.elementToBeClickable(copyTxt));
		act.doubleClick(copyButton).perform();
	}
	public String getSourceText() {
		WebElement sourceText = wait.until(ExpectedConditions.elementToBeClickable(field1));
		return sourceText.getAttribute("value");
	}
	public String copiedText() {
		WebElement copyButton2 = wait.until(ExpectedConditions.elementToBeClickable(field2));
		
		return copyButton2.getAttribute("value");
	}
	
	
	
}
