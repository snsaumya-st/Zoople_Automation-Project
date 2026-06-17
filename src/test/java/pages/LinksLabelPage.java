package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LinksLabelPage {

	WebDriver driver;
	WebDriverWait wait;
	
	public LinksLabelPage(WebDriver driver,WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;		
	}
	//Locators for Laptop links
			By appleLink = By.id("apple");
			By lenovoLink = By.id("lenovo");
			By dellLink = By.id("dell");
			
			//to check if phone links are displayed
			public boolean isAppleDisplayed() {
				WebElement apple= wait.until(ExpectedConditions.visibilityOfElementLocated(appleLink));
				return apple.isDisplayed();
			}
			public boolean isLenovoDisplayed() {
				WebElement lenevo = wait.until(ExpectedConditions.visibilityOfElementLocated(lenovoLink));
				return lenevo.isDisplayed();
			}
			public boolean isDellDisplayed () {
				WebElement dell = wait.until(ExpectedConditions.visibilityOfElementLocated(dellLink));
				return dell.isDisplayed();
			}
			//to get link texts
			public String getAppletext() {
				WebElement apple= wait.until(ExpectedConditions.visibilityOfElementLocated(appleLink));
				return apple.getText();
			}
			public String getLenovotext() {
				WebElement lenovo= wait.until(ExpectedConditions.visibilityOfElementLocated(lenovoLink));
				return lenovo.getText();
			}
			public String getDelltext() {
				WebElement dell= wait.until(ExpectedConditions.visibilityOfElementLocated(dellLink));
				return dell.getText();
			}
			//to click the links
	
			public void clickApple() {
				WebElement apple= wait.until(ExpectedConditions.visibilityOfElementLocated(appleLink));
				apple.click();
		    }

		    public void clickLenovo() {
		    	WebElement lenevo= wait.until(ExpectedConditions.visibilityOfElementLocated(lenovoLink));
		    	lenevo.click();
		    }

		    public void clickDell() {
		    	WebElement dell= wait.until(ExpectedConditions.visibilityOfElementLocated(dellLink));
		    	dell.click();
		    }
		    public void returnTohome() {
		    	driver.navigate().back();
		    }
	
			
}
