package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class MouseHoverPage {

	WebDriver driver;
	WebDriverWait wait;
	Actions act;
	
	public  MouseHoverPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		this.act = new Actions(driver);
	}
	//Locators
	By pointMeBtn = By.xpath("//button[normalize-space()='Point Me']");
	By mobilesOption = By.xpath("//a[normalize-space()='Mobiles']");
	By lapTopsOptions = By.xpath("//a[normalize-space()='Laptops']");
	
	//Actions
	public void hoverPointMe()  {
		WebElement pointMe = wait.until(ExpectedConditions.elementToBeClickable(pointMeBtn));
		act.moveToElement(pointMe).perform();
		WebElement mobiles = wait.until(ExpectedConditions.elementToBeClickable(mobilesOption));
		act.moveToElement(mobiles).click().perform();
		act.moveToElement(pointMe).perform();
		
		WebElement laptops = wait.until(ExpectedConditions.elementToBeClickable(lapTopsOptions));
		act.moveToElement(laptops).click().perform();
		
	}
}
