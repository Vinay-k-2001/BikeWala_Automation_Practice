package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

public class baseClass {
	
	public static WebDriver dr;
	public Properties p;
	
	public Properties getProperties() throws IOException {
		//System.out.println(System.getProperty("user.dir") + "\\src\\test\\resources\\config.properties");
		FileReader file=new FileReader(System.getProperty("user.dir") + "\\src\\test\\resources\\config.properties");
		p=new Properties();
		p.load(file);
		return p;
	}
	
	@BeforeSuite
	public void setUp() throws IOException {
		
		if(getProperties().getProperty("browserApp").equalsIgnoreCase("chrome")) {
			dr = new ChromeDriver();
		}
		else if(getProperties().getProperty("browserApp").equalsIgnoreCase("edge")) {
			dr = new EdgeDriver();
		}
		else {
			System.out.println("No Driver Found.");
		}
		
		String url = getProperties().getProperty("mainURL");
		
		dr.get(url);
		dr.manage().window().maximize();
		
	}
	
//		@AfterClass
//		public void tearDown() 
//		{
//			dr.quit();
//		}
	
	
	
	public String captureScreen(WebDriver dr, String screenshotName) {
	    String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
		TakesScreenshot takesScreenshot = (TakesScreenshot) dr;
		File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
		String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + screenshotName + "_" + timeStamp + ".png";
		File targetFile=new File(targetFilePath);
		sourceFile.renameTo(targetFile);
		return targetFilePath;
	}

}
