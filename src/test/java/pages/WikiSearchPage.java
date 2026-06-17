package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WikiSearchPage {
	
	WebDriver driver;
	WebDriverWait wait;
	
	public WikiSearchPage(WebDriver driver,WebDriverWait wait) {
		this.driver = driver;
		this.wait = wait;
	}
	
	//locators
	By searchTab = By.id("Wikipedia1_wikipedia-search-input");
	By searchBtn = By.xpath("//input[@type='submit']");
	
	public void searchWiki(String search) {
		
		WebElement searchInputTab = wait.until(ExpectedConditions.visibilityOfElementLocated(searchTab));
		searchInputTab.sendKeys(search);
		WebElement searchButton = wait.until(ExpectedConditions.visibilityOfElementLocated(searchBtn));
		searchButton.click();
		}
}
