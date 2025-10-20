package testCases;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;

import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import pageObjects.triumpBikePage;
import pageObjects.triumphHomepage;
import testBase.baseClass;
import utilities.ExcelUtilities;

public class TestCase_002_Triumph_Validation extends baseClass {

	String url;
	Properties p;
	String title = null;
	List<String> bikeNames = new ArrayList<>();
	Map<String, String> bikeOfficialData = new HashMap<>();
	WebElement bikeElement = null;
	

	
	@Test(priority = 1)
	public void fetchTriumpTitle() throws IOException, InterruptedException {
		url= ExcelUtilities.readExcelData("ExcelData","bikewala", "TRIMUPH_OFFICIAL_URL");
		triumphHomepage th = new triumphHomepage(dr);
		
		title = th.navigateToTriumpPage(dr, url);
		captureScreen(dr,"Triumph_Home_Page");
		
		ExcelUtilities.writeExcelData("fetchedData","Triumph_Main_Page", 0, 0, "HOME_PAGE_TITLE");
		ExcelUtilities.writeExcelData("fetchedData","Triumph_Main_Page", 1, 0, title);
	}
	
	
	@Test(priority = 2)
	public void bikesValidation() throws IOException, InterruptedException {
		triumphHomepage th = new triumphHomepage(dr);
		
		bikeNames = th.getBikesNames(dr);
		
		int i = 1;
		for(String s : bikeNames) {
			ExcelUtilities.writeExcelData("fetchedData","Triumph_Main_Page", 0, i, "BIKE_"+i);
			ExcelUtilities.writeExcelData("fetchedData","Triumph_Main_Page", 1, i, s);
			i++;
		}
		
		String bikeName = ExcelUtilities.readExcelData("ExcelData","bikewala", "BIKE_NAME");
		
		bikeElement = th.getBikeAndClick(dr, bikeName);
		
		bikeElement.click();
		
		//System.out.println(bikeFoundIndex);
		
		
	}
	
	
	@Test(priority = 3)
	public void fetchOfficialBikeData() throws IOException, InterruptedException {
		
		triumpBikePage tbp = new triumpBikePage(dr);
		
		tbp.clickHeader(dr);
		
		bikeOfficialData = tbp.getBikeOfficialSpecs(dr);
		
		int col = 0;
		
		for (Map.Entry<String, String> entry : bikeOfficialData.entrySet()) {
	        //System.out.println(entry.getKey() + " : " + entry.getValue());
			String header = entry.getKey();
			String value = entry.getValue();
			ExcelUtilities.writeExcelData("fetchedData","Triumph_Bike_Data", 0, col, header);	
			ExcelUtilities.writeExcelData("fetchedData","Triumph_Bike_Data", 1, col, value);
			
			col++;
			
	    }
		
		Thread.sleep(4000);
		
	}
	
	
	
	@Test(priority = 4)
	public void validateBikeData() throws IOException, InterruptedException {
		triumpBikePage tbp = new triumpBikePage(dr);
		String sourceFileName = "fetchedData";
		String targetFileName = "fetchedData";
		
		ExcelUtilities.writeExcelData("fetchedData","Triumph_Bike_Validation", 0, 0, "Transmission_validation_status");
		ExcelUtilities.writeExcelData("fetchedData","Triumph_Bike_Validation", 0, 1, "Engine_Capacity_validation_status");
		ExcelUtilities.writeExcelData("fetchedData","Triumph_Bike_Validation", 0, 2, "Seat_Height_validation_status");
		ExcelUtilities.writeExcelData("fetchedData","Triumph_Bike_Validation", 0, 3, "Fuel_Tank Capacity_validation_status");
		
		ExcelUtilities.writeExcelData("fetchedData","Triumph_Bike_Validation", 1, 0, tbp.compareDataFromTwoFiles(sourceFileName, targetFileName, "BikeWala_Bike_Data", "Triumph_Bike_Data", "Transmission", "Transmission"));
		ExcelUtilities.writeExcelData("fetchedData","Triumph_Bike_Validation", 1, 1, tbp.compareDataFromTwoFiles(sourceFileName, targetFileName,"BikeWala_Bike_Data", "Triumph_Bike_Data", "Engine Capacity", "Engine Capacity"));
		ExcelUtilities.writeExcelData("fetchedData","Triumph_Bike_Validation", 1, 2, tbp.compareDataFromTwoFiles(sourceFileName, targetFileName,"BikeWala_Bike_Data", "Triumph_Bike_Data", "Seat Height", "Seat Height"));
		ExcelUtilities.writeExcelData("fetchedData","Triumph_Bike_Validation", 1, 3, tbp.compareDataFromTwoFiles(sourceFileName, targetFileName,"BikeWala_Bike_Data", "Triumph_Bike_Data", "Fuel Tank Capacity", "Fuel Tank Capacity"));
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
