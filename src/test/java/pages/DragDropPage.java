package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class DragDropPage {

	WebDriver driver;
	WebDriverWait wait;
	Actions act;
	
	//constructor
	public DragDropPage(WebDriver driver, WebDriverWait wait) {
		
		this.driver = driver;
		this.wait = wait;
		this.act = new Actions(driver);
	}
	//Locators
	By drag = By.xpath("//div[@id='draggable']");
	By drop = By.xpath("//div[@id='droppable']");
	
	public void dragAndDrop()  {
		WebElement from = wait.until(ExpectedConditions.elementToBeClickable(drag));
		WebElement to = wait.until(ExpectedConditions.elementToBeClickable(drop));
		
		act.dragAndDrop(from, to).build().perform();
		
		}
	public String getDroppedMsg() {
		WebElement to = wait.until(ExpectedConditions.elementToBeClickable(drop));
		return to.getText();
	}
	
}
