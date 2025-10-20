package pageObjects;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.NoSuchElementException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.FluentWait;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import utilities.ExcelUtilities;

public class triumpBikePage extends basePage {
	
	
	JavascriptExecutor js = (JavascriptExecutor) dr;
	WebDriverWait wait = new WebDriverWait(dr, Duration.ofSeconds(10));
	Wait<WebDriver> fluentWait ;
	
	Map<String, String> bikeOfficialSpecs =  new HashMap<>();

	public triumpBikePage(WebDriver dr) {
		super(dr);
		// TODO Auto-generated constructor stub
		fluentWait = new FluentWait<>(dr)
			    .withTimeout(Duration.ofSeconds(30))           // Maximum wait time
			    .pollingEvery(Duration.ofMillis(500))          // Polling interval
			    .ignoring(NoSuchElementException.class);        // Ignore if element not found
		
	}
	
	
	public void clickHeader(WebDriver dr) {
		
		WebElement specsHeader = fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@class='specs-table__heading']")));
		
		js.executeScript("arguments[0].scrollIntoView(true);", specsHeader);
		
		WebElement engHeader = dr.findElement(By.xpath("//*[@data-id=\"speed-400-my25-engine--transmission\"]"));
		engHeader.click();
		
	}
	
	
	
	public Map<String, String> getBikeOfficialSpecs(WebDriver dr) {
		
		WebElement engCap = dr.findElement(By.xpath("//*[@aria-labelledby='concertina-button-speed-400-my25-engine--transmission']/div/div/table/tbody/tr[3]/td"));
		js.executeScript("arguments[0].scrollIntoView(true);", engCap);
		bikeOfficialSpecs.put("Engine Capacity", engCap.getText());
		
		WebElement gearBoxEle = fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@aria-labelledby='concertina-button-speed-400-my25-engine--transmission']/div/div/table/tbody/tr[13]/td")));
		bikeOfficialSpecs.put("Transmission", gearBoxEle.getText());
		
		WebElement dimensionsHeader = dr.findElement(By.xpath("//*[@data-id=\"speed-400-my25-dimensions--weights\"]"));
		dimensionsHeader.click();
		
		WebElement heightCap = dr.findElement(By.xpath("//*[@id=\"speed-400-my25-seat-height\"]/../td"));
		js.executeScript("arguments[0].scrollIntoView(true);", heightCap);
		bikeOfficialSpecs.put("Seat Height", heightCap.getText());
		
		
		WebElement tankCap = fluentWait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='speed-400-my25-tank-capacity']/../td")));
		//dr.findElement(By.xpath("//*[@id='speed-400-my25-tank-capacity']/../td"));
		//System.out.println(tankCap.getText());
		bikeOfficialSpecs.put("Fuel Tank Capacity", tankCap.getText());
		
		
		return bikeOfficialSpecs;
	}
	
	
	public String compareDataFromTwoFiles(String sourceFileName, String targetFileName, String sourceSheetName, String targetSheetName, String sourceColName, String targetColName) throws IOException {
		
		String sourceVal = ExcelUtilities.readExcelData(sourceFileName,sourceSheetName, sourceColName);
		String targetVal = ExcelUtilities.readExcelData(targetFileName,targetSheetName, targetColName);
		
		String op = null;
		
		if(sourceVal.toLowerCase().contains(targetVal.toLowerCase())) {
			op = sourceColName+" from bikeWala is matching with Triumph's " + targetColName;
//			System.out.println(sourceColName+" from bikeWala is matching with Triump's " + targetColName);
		}
		else {
			
			op = sourceColName+" from bikeWala is not matching with Triumph's " + targetColName +
					". As BikeWala's " + sourceColName + " - " + sourceVal +
					" and Triumph's " + targetColName + " - " + targetVal;
			
//			System.out.println(sourceColName+" from bikeWala is not matching with Triump's " + targetColName);
//			System.out.println("BikeWala's " + sourceColName + " - " + sourceVal);
//			System.out.println("Triumph's " + targetColName + " - " + targetVal);
		}
		
		return op;
	}
	
	
	
	
	
	
	
	
	
	
	
	
	

}
