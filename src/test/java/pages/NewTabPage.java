package pages;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class NewTabPage {
	WebDriver driver;
	

    public NewTabPage(WebDriver driver) {
        this.driver = driver;
    }

    By newTabBtn = By.xpath("//button[normalize-space()='New Tab']");

    public void clickNewTabButton() {
        driver.findElement(newTabBtn).click();
    }

    public int getWindowCount() {
        return driver.getWindowHandles().size();
    }

    public void switchToNewTab(String parentWindow) {

        Set<String> windows = driver.getWindowHandles();

        for (String window : windows) {

            if (!window.equals(parentWindow)) {
                driver.switchTo().window(window);
                break;
            }
        }
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public String getTitle() {
        return driver.getTitle();
    }

}
