package testCases;

import java.io.IOException;

import org.testng.annotations.Test;

import pageObjects.basePage;
import testBase.baseClass;
import utilities.ExcelUtilities;

public class bikeCompare{
	
	public void compareDataFromTwoFiles(String sourceSheetName, String targetSheetName, String sourceColName, String targetColName) throws IOException {
		
		String sourceVal = ExcelUtilities.readExcelData("fetchedData",sourceSheetName, sourceColName);
		String targetVal = ExcelUtilities.readExcelData("fetchedData",targetSheetName, targetColName);
		
		if(sourceVal.toLowerCase().contains(targetVal.toLowerCase())) {
			System.out.println(sourceColName+" from bikeWala is matching with Triump's " + targetColName);
		}
		else {
			System.out.println(sourceColName+" from bikeWala is not matching with Triump's " + targetColName);
			System.out.println("BikeWala's " + sourceColName + " - " + sourceVal);
			System.out.println("Triumph's " + targetColName + " - " + targetVal);
		}
	}
	
	
	@Test(priority = 1)
	public void compareBikeData() throws IOException {
		compareDataFromTwoFiles("BikeWala_Bike_Data", "Triumph_Bike_Data", "Transmission", "Transmission");
		compareDataFromTwoFiles("BikeWala_Bike_Data", "Triumph_Bike_Data", "Engine Capacity", "Engine Capacity");
		compareDataFromTwoFiles("BikeWala_Bike_Data", "Triumph_Bike_Data", "Seat Height", "Seat Height");
		compareDataFromTwoFiles("BikeWala_Bike_Data", "Triumph_Bike_Data", "Fuel Tank Capacity", "Fuel Tank Capacity");
	}
	

}
