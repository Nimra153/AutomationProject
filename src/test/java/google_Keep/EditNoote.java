package google_Keep;

import org.openqa.selenium.By;

import com.aventstack.extentreports.ExtentTest;

import io.appium.java_client.AppiumBy;
import google_Keep.appOpen;

public class EditNoote  {
	public static void EditNoote(ExtentTest test) throws Exception {
		
		
//		Existing Note Open;
		
//		appOpen. driver.findElement(By.id("com.google.android.keep:id/browse_note_interior_content")).click();
//
//	    test.pass("Existing Note opened");
//	    Thread.sleep(2000);
	    
		
		
		appOpen. driver.findElement(By.xpath("(//android.widget.LinearLayout[@resource-id=\"com.google.android.keep:id/browse_note_interior_content\"])[2]"))
		.click();



			    test.pass("Existing Note opened");

			    Thread.sleep(2000);
		
		
	    
	    
	    
//	    Clear Title;
	    
	    appOpen. driver.findElement(By.id("com.google.android.keep:id/editable_title")).clear();

	    test.pass("Existing Title Cleared");
	    Thread.sleep(2000);	
	    
//	    Entered New Title;
	    appOpen. driver.findElement(By.id("com.google.android.keep:id/editable_title")).sendKeys("Nimra practise time");

	    test.pass("Existing Title Cleared");
	    Thread.sleep(2000);
		
		
//	    Clear Content;
	    
	    appOpen. driver.findElement(By.id("com.google.android.keep:id/edit_note_text")).clear();

	    test.pass("Existing Content Cleared");
	    Thread.sleep(2000);
		
//		Entered New Content;
	    
	    appOpen. driver.findElement(By.id("com.google.android.keep:id/edit_note_text")).sendKeys("Automation is easy process");

	    test.pass("Existing Content Cleared");
	    Thread.sleep(2000);
		
	    appOpen.driver.findElement(
                By.xpath("//android.widget.ImageButton[@content-desc='Navigate up']"))
                .click();

        test.pass("Clicked on Navigate Up button");

        Thread.sleep(2000);
		
        
        test.pass("Edit note successfully");

		
	}
}
    