package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;

public class basePage {
	
	// declaring driver 
	WebDriver dr;
	
	public basePage(WebDriver dr)
	{
		this.dr = dr;
		PageFactory.initElements(dr, this);
	}

}
