package testCases;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObjects.bikeWalaBikePage;
import pageObjects.bikeWalaHomepage;
import testBase.baseClass;
import utilities.ExcelUtilities;

public class TestCase_001_BikeWala_Validation extends baseClass {

	String expectedLocName;
	String expectedBikeName;
	String bikeName;
	String bikePrice;
	String actualLoc;
	HashMap<String, String> bikeData = new HashMap<>();
	
	
	@Test(priority = 1)
	public void headerValidation() throws IOException, InterruptedException {
		bikeWalaHomepage bw = new bikeWalaHomepage(dr);
//		System.out.println("actual title = " + dr.getTitle());
//		System.out.println("expected title = " + bw.getPageTitle(dr));
		//System.out.println(dr.getTitle());
		ExcelUtilities.writeExcelData("fetchedData","BikeWala_Title_Validation", 0, 0, "Title_validation_Status");	
		if(dr.getTitle().equals(bw.getPageTitle(dr))) {
			ExcelUtilities.writeExcelData("fetchedData","BikeWala_Title_Validation", 1, 0, "Title is validated");	
		}
		else {
			ExcelUtilities.writeExcelData("fetchedData","BikeWala_Title_Validation", 1, 0, "Title is not validated");
		}
		
	}
	
	
	@Test(priority = 2)
	public void locationTest() throws IOException, InterruptedException {
		bikeWalaHomepage bw = new bikeWalaHomepage(dr);
		expectedLocName= ExcelUtilities.readExcelData("ExcelData","bikewala", "LOCATION_NAME");
		//System.out.println(locName);
		bw.setLoc(dr, expectedLocName);
		Thread.sleep(1000);
		captureScreen(dr,"Bikewala_Homepage_With_Location");
	}
	
	
	@Test(priority = 3)
	public void setVehicleTest() throws IOException, InterruptedException {
		bikeWalaHomepage bw = new bikeWalaHomepage(dr);
		expectedBikeName = ExcelUtilities.readExcelData("ExcelData","bikewala", "BIKE_NAME");
		bw.searchVehicle(dr, expectedBikeName);
		Thread.sleep(2000);
		captureScreen(dr,"Bikewala_Bikepage");
	}
	
	
	@Test(priority =4)
	public void validateBasicBikeDetails() throws IOException, InterruptedException {
		bikeWalaBikePage bb = new bikeWalaBikePage(dr);
		bikeName = bb.getBikeName(dr);
		captureScreen(dr,"Triumph_Speed_400");
		bikePrice = bb.getBikePrice(dr);
		actualLoc = bb.getLoc(dr);
		//captureScreen(dr,"Triumph_Speed_400");
		
		ExcelUtilities.writeExcelData("fetchedData","BikeWala_Bike_Validation", 0, 0, "Location_validation_status");	
		ExcelUtilities.writeExcelData("fetchedData","BikeWala_Bike_Validation", 0, 1, "Bike_Name_validation_status");	
//		System.out.println(actualLoc + " - " + expectedLocName);
//		System.out.println(bikeName + " - " + expectedBikeName);
		
		if(expectedLocName.equalsIgnoreCase(actualLoc) && expectedBikeName.toLowerCase().contains(bikeName.toLowerCase())) {
			System.out.println(actualLoc + " - " + bikeName);
			ExcelUtilities.writeExcelData("fetchedData","BikeWala_Bike_Validation", 1, 0, "Location validated successfully");	
			ExcelUtilities.writeExcelData("fetchedData","BikeWala_Bike_Validation", 1, 1, "Bike Name validated successfully");	
		}
		else {
			ExcelUtilities.writeExcelData("fetchedData","BikeWala_Bike_Validation", 1, 0, "Location validation failed");	
			ExcelUtilities.writeExcelData("fetchedData","BikeWala_Bike_Validation", 1, 1, "Bike Name validation failed");
		}
		
		//captureScreen(dr,"");
		
	}
	
	
	@Test(priority = 5)
	public void fetchAndSetVehicleData() throws InterruptedException, IOException {
		bikeWalaBikePage bb = new bikeWalaBikePage(dr);
		bb.scrollToBikeHighlights(dr);
		
		bikeData = bb.getBikeHighlights(dr);
		
		//int row = 0;
		int col = 0;
		
		for (Map.Entry<String, String> entry : bikeData.entrySet()) {
	        //System.out.println(entry.getKey() + " : " + entry.getValue());
			String header = entry.getKey();
			String value = entry.getValue();
			ExcelUtilities.writeExcelData("fetchedData","BikeWala_Bike_Data", 0, col, header);	
			ExcelUtilities.writeExcelData("fetchedData","BikeWala_Bike_Data", 1, col, value);
			
			col++;
			
	    }
		
		captureScreen(dr,"Triumph_Speed_400_Highlights");
		
	}
	
	
	
	
	

}
