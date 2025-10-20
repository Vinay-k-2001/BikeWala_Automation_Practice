package pageObjects;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

public class triumphHomepage extends basePage {
	
	JavascriptExecutor js = (JavascriptExecutor) dr;
	WebDriverWait wait = new WebDriverWait(dr, Duration.ofSeconds(10));
	

	Wait<WebDriver> fluentWait ;
	List<WebElement> allBikesList = new ArrayList<>();
	List<String> allBikesNames = new ArrayList<>();
	WebElement targetElement = null;

	public triumphHomepage(WebDriver dr) {
		super(dr);
		// TODO Auto-generated constructor stub
		fluentWait = new FluentWait<>(dr)
			    .withTimeout(Duration.ofSeconds(30))           // Maximum wait time
			    .pollingEvery(Duration.ofMillis(500))          // Polling interval
			    .ignoring(NoSuchElementException.class);        // Ignore if element not found
	}
	
	
	public String navigateToTriumpPage(WebDriver dr, String url) {
		dr.switchTo().newWindow(WindowType.TAB);
		dr.navigate().to(url);
		
		return dr.getTitle();
	}
	
	
	public List<String> getBikesNames(WebDriver dr){
		
		try {
			WebElement allowBtn = fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='onetrust-accept-btn-handler']")));
			//dr.findElement(By.xpath("//*[@id='onetrust-accept-btn-handler']"));
			allowBtn.click();
		} catch(Exception e) {
			
		}
		
		
		
		List<WebElement> navBar = dr.findElements(By.xpath("//*[@class=\"header__primary-nav\"]/a"));
		
		for(WebElement e : navBar) {
			if(e.getText().equalsIgnoreCase("Motorcycles")) {
				e.click();
			}
		}
		
		List<WebElement> bikeSections = dr.findElements(By.xpath("(//*[contains(@class,\"NavigationMotorcyclesB\")])[5]/div/button"));
		
		for(WebElement e : bikeSections) {
			if(e.getText().equalsIgnoreCase("400CC")) {
				e.click();
			}
		}
		
		allBikesList = fluentWait.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("(//span[contains(@class,'BikePanelB___StyledSpan2-sc-1nb35fz-8 jgbcqA')])")));
				
				//dr.findElements(By.xpath("(//span[contains(@class,'BikePanelB___StyledSpan2-sc-1nb35fz-8 jgbcqA')])"));
		
		
		
		for(WebElement e : allBikesList ) {
			allBikesNames.add(e.getText());
		}
		
		//targetElement.click();		
		return allBikesNames;
	}
	
	
	public WebElement getBikeAndClick(WebDriver dr, String bikeName) {
		
		
		//System.out.println(bikeName.toLowerCase());
		
		for(WebElement e : allBikesList) {
			//System.out.println(e.getText().toLowerCase());
			//e.getText().toLowerCase().contains(bikeName.toLowerCase())
			if(bikeName.toLowerCase().contains(e.getText().toLowerCase())) {
				//System.out.println(e.getText());
				targetElement = e;
				break;
			}
		}

		
		js.executeScript("arguments[0].scrollIntoView(true);", targetElement);
		
		//System.out.println(targetElement.getText());
		
		return targetElement;
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
