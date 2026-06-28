package google_Keep;
import org.openqa.selenium.By;
import com.aventstack.extentreports.ExtentTest;

import google_Keep.appOpen;

public class DeleteNote {
	
	public void DeleteNote(ExtentTest test) throws Exception {
	
	
//Existing Note Open;	
		
		appOpen. driver.findElement(By.xpath("(//android.widget.LinearLayout[@resource-id=\"com.google.android.keep:id/browse_note_interior_content\"])[2]"))
		.click();

			    test.pass("Existing Note opened");

			    Thread.sleep(2000);
		
		
			    appOpen. driver.findElement(By.id("com.google.android.keep:id/editor_action_button")).click();

			    test.pass("3 dot menue clicked");
			    
			    
//			     Click Delete option
		       appOpen.driver.findElement(
		                By.xpath("//android.widget.TextView[@resource-id=\"com.google.android.keep:id/menu_text\" and @text='Delete']]"))
		                .click();

		        test.pass("Clicked on Delete option");

		        Thread.sleep(2000);
		
		
	
}

	
	
	
}
