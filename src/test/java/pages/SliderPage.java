package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class SliderPage {

	WebDriver  driver;
	WebDriverWait wait;
	Actions act;
	
	public SliderPage(WebDriver driver, WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
		this.act = new Actions(driver);
		}
	//locator for left and right slides
	By leftSlide = By.xpath("//div[@id='HTML7']//span[1]");
	By rightSlide = By.xpath("//div[@id='HTML7']//span[2]");
	//locator price range text
	By pricerangeTxt = By.id("amount");
	
	public void moveleftSlider(int xOffset){
		
		WebElement leftslider = wait.until(ExpectedConditions.visibilityOfElementLocated(leftSlide));
		act.dragAndDropBy(leftslider, xOffset, 0).perform();
	}
	public void moverightSlider(int xOffset) {
		WebElement rightslider = wait.until(ExpectedConditions.visibilityOfElementLocated(rightSlide));
		act.dragAndDropBy(rightslider, xOffset, 0).perform();
	}
	public String getPriceRange() {
		WebElement piceTxt = wait.until(ExpectedConditions.visibilityOfElementLocated(pricerangeTxt));
		return piceTxt.getAttribute("value");
	}
}
