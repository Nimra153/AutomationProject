package google_Keep;

import org.openqa.selenium.By;

import com.aventstack.extentreports.ExtentTest;

public class CreateNote {
	public static void plusButton(ExtentTest test) throws Exception {

	   appOpen. driver.findElement(By.id("com.google.android.keep:id/new_note_button")).click();

	    test.pass("Plus button clicked");
	    
	    
	    
	    
	    appOpen. driver.findElement(By.id("com.google.android.keep:id/note_content_elv"));

	    test.pass("Note Created Successfully");
	    
	    
	    
	}
}