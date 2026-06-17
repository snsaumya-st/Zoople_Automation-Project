package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class FileUploadPage {

		WebDriver driver;
		WebDriverWait wait;
		Actions act;
		public FileUploadPage(WebDriver driver, WebDriverWait wait) {
			this.driver = driver;
			this.wait = wait;
			this.act = new Actions(driver);
		}
		
		//Locators
		By chooseFile1 = By.id("singleFileInput");
		By chooseFile2 = By.id("multipleFilesInput");
		
		
		//Actions
		//to upload files
		public void fileUpload1(String file) {
			WebElement file1 = wait.until(ExpectedConditions.visibilityOfElementLocated(chooseFile1));
			act.moveToElement(file1).click().perform();
			
			file1.sendKeys(file);
		}
		public void fileUpload2(String file)	{
			WebElement file2 = wait.until(ExpectedConditions.visibilityOfElementLocated(chooseFile2));
			file2.sendKeys(file);
		}
		//method to get uploaded file value
		public String getUploadedFileName() {
			WebElement file1 = wait.until(ExpectedConditions.visibilityOfElementLocated(chooseFile1));
			return file1.getAttribute("value");
		}
}
