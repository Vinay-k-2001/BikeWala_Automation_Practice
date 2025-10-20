package pageObjects;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class bikeWalaHomepage extends basePage {
	
	String bikeWalaTitle = "New Bikes, New Scooters, Electric Bikes - BikeWale";
	
	JavascriptExecutor js = (JavascriptExecutor) dr;
	WebDriverWait wait = new WebDriverWait(dr, Duration.ofSeconds(10));
	

	Wait<WebDriver> fluentWait ;
//	= new FluentWait<>(dr)
//	    .withTimeout(Duration.ofSeconds(30))           // Maximum wait time
//	    .pollingEvery(Duration.ofMillis(500))          // Polling interval
//	    .ignoring(NoSuchElementException.class);        // Ignore if element not found

	
	public bikeWalaHomepage(WebDriver dr) {
		super(dr);
		fluentWait = new FluentWait<>(dr)
			    .withTimeout(Duration.ofSeconds(30))           // Maximum wait time
			    .pollingEvery(Duration.ofMillis(500))          // Polling interval
			    .ignoring(NoSuchElementException.class);        // Ignore if element not found
	}

	
	@FindBy(xpath = "(//*[@data-section-id='global-search'])[1]/div/div[1]/div/input")
	WebElement mainSearchField;
	
	public String getPageTitle(WebDriver dr) {
		return bikeWalaTitle;
	}
	

	public void setLoc(WebDriver dr, String locName) throws InterruptedException {
		
		Thread.sleep(2000);
		WebElement loc = dr.findElement(By.xpath("//*[@title='Location']"));
		loc.click();	
		System.out.println("----- Location Icon Clicked ----- \n");
		
		Thread.sleep(4000);
		
		WebElement locField = fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@placeholder='Type your Pincode or City']")));


	    fluentWait.until(ExpectedConditions.visibilityOf(locField));
	    
	    locField.sendKeys(locName);
	    
	    System.out.println("----- Location Entered -----\n");

		WebElement searchIcon = (WebElement) js.executeScript(
		    "return arguments[0].previousElementSibling;", locField);
		
		searchIcon.click();
		

		WebElement citiesHeader ;
		boolean locFound;
		
		try {
			citiesHeader = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//span[text()='All Cities']")));
			//Thread.sleep(4000);
			if(citiesHeader.isDisplayed()) {
				locFound = true;
				WebElement city = dr.findElement(By.xpath("//ul/li[1]/span"));
				city.click();
				System.out.println("----- " + city.getText() + " Clicked -----\n");
			}
		}
		catch(Exception e) {
			locFound = false;
			System.out.println("----- Location not found -----\n");
			
		}

		
	}
	
	
	public void searchVehicle(WebDriver dr, String bikeName) throws InterruptedException {
		
		Actions act = new Actions(dr);
		act.click(mainSearchField).build().perform();
		mainSearchField.sendKeys(bikeName);
		

		WebElement searchBikeIcon = (WebElement) js.executeScript(
		    "return arguments[0].nextElementSibling;", mainSearchField);
		
		Thread.sleep(2000);

		searchBikeIcon.click();	
		
		System.out.println("----- "+ bikeName + " given in Search Field -----\n");
		
		
	}
	
	
	

}
