package pageObjects;

import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class bikeWalaBikePage extends basePage {
	
	JavascriptExecutor js = (JavascriptExecutor) dr;
	WebDriverWait wait = new WebDriverWait(dr, Duration.ofSeconds(10));
	

	String actualBikeName = null;
	String actualLoc = null;
	String actualPrice = null;
	
	HashMap<String, String> bikeHighlights =  new HashMap<>();
	
	Wait<WebDriver> fluentWait ;

	public bikeWalaBikePage(WebDriver dr) {
		super(dr);
		fluentWait = new FluentWait<>(dr)
			    .withTimeout(Duration.ofSeconds(30))           // Maximum wait time
			    .pollingEvery(Duration.ofMillis(500))          // Polling interval
			    .ignoring(NoSuchElementException.class);        // Ignore if element not found
	}
	
	
	
	public String getBikeName(WebDriver dr) throws InterruptedException {
		
		WebElement bike = fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.tagName("h1")));
		//System.out.println("----- " + bike.getText() + " -----");
		actualBikeName = bike.getText();
		js.executeScript("arguments[0].scrollIntoView(true);", bike);
		Thread.sleep(2000);
		return actualBikeName;
		
	}
	
	
	public String getLoc(WebDriver dr) {
		WebElement locEle = dr.findElement(By.xpath("//*[@bhriguactclick='LocationBoxClick']/div/div[2]"));
		actualLoc = locEle.getText();
		return actualLoc;
	}
	
	
	public String getBikePrice(WebDriver dr) {
		
		WebElement priceEle = dr.findElement(By.xpath("//div[starts-with(text(), 'On-Road Price')]/../../div/span"));
		actualPrice = priceEle.getText();
//		WebElement getBike = dr.findElement(By.xpath("//*[@bcolor='gainsBoroGray']/../div[1]"));
//		js.executeScript("arguments[0].scrollIntoView(true);", getBike);
		return actualPrice;
	}
	
	
	public void scrollToBikeHighlights(WebDriver dr) throws InterruptedException {
		for(int i = 1; i < 4; i++) {
			String loc = "(//h2)[" + i + "]";
			WebElement ele = fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath(loc)));
			js.executeScript("arguments[0].scrollIntoView(true);", ele);
		}
		Thread.sleep(2000);
	}
	
	
	
	public HashMap<String, String> getBikeHighlights(WebDriver dr){
		
		List<WebElement> innerSections = dr.findElements(By.xpath("(//tbody)[2]/tr"));
		
		//System.out.println("----- Overall Sections count is " + innerSections.size() + "-----");
			

		for (WebElement row : innerSections) {
	        String key = row.findElement(By.xpath("./td[1]")).getText();
	        String value = row.findElement(By.xpath("./td[2]")).getText();
	        //System.out.println(key + " - " + value);
	        bikeHighlights.put(key, value);
	    }
		
		return bikeHighlights;
	}
	
	
	
	
	
	

}
