package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DynamicButtonPage {

	WebDriver driver;
	WebDriverWait wait;
	
	public DynamicButtonPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}
	By startButton =  By.xpath("/html[1]/body[1]/div[4]/div[2]/div[2]/div[2]/div[2]/div[2]/div[2]/div[1]/div[4]/div[3]/div[1]/aside[1]/div[1]/div[2]/div[1]/button[1]");
	public void clickStartButton() {
		WebElement start = wait.until(ExpectedConditions.elementToBeClickable(startButton));
		start.click();
	}
	public String getButtonText() {
		String startTxt = driver.findElement(startButton).getText();
		return startTxt;
	}
}
