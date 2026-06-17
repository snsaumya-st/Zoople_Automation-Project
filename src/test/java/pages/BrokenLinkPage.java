package pages;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BrokenLinkPage {

	WebDriver driver;
	WebDriverWait wait;
	public BrokenLinkPage(WebDriver driver, WebDriverWait wait) {
		
		this.driver = driver;
		this.wait = wait;
	}
	//All links under Broken Links sections
	By brokenLinks = By.xpath("//h4[text()='Broken Links']/following-sibling::a");
		
	public Map<String, String> getBrokenLinkStatusCodes() throws IOException{
		Map<String, String> linkStatusMap = new LinkedHashMap<>();
		List<WebElement> links = driver.findElements(brokenLinks);
		
		for (WebElement link: links) {
			String url = link.getAttribute("href");
			
			try {
			HttpURLConnection  conn = (HttpURLConnection) new URL(url).openConnection();
			conn.setRequestMethod("HEAD");
			conn.connect();
			
			int responseCode = conn.getResponseCode();
			linkStatusMap.put(url, String.valueOf(responseCode));
			conn.disconnect();
			}catch (Exception e)  {

				linkStatusMap.put(url,"BROKEN - " + e.getClass().getSimpleName());
	        }
		}
		return linkStatusMap;		
	}
	public int getTotalBrokenLinks() {
		return driver.findElements(brokenLinks).size();
	}
}
