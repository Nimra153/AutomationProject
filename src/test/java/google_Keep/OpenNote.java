package google_Keep;

import org.openqa.selenium.By;

import com.aventstack.extentreports.ExtentTest;

import io.appium.java_client.AppiumBy;

public class OpenNote  {
	public static void OpenNote(ExtentTest test) throws Exception {
    
		
		
		appOpen.driver.findElement(
				By.id("com.google.android.keep:id/editable_title")).sendKeys("Google_Keep");
		test.pass("title entered successfully");
		Thread.sleep(2000);
		
		appOpen.driver.findElement(
				By.id("com.google.android.keep:id/edit_note_text")).sendKeys("My Automation Project");
		
		test.pass("text entered successfully");
		Thread.sleep(2000);

		appOpen.driver.findElement(
                By.xpath("//android.widget.ImageButton[@content-desc='Navigate up']"))
                .click();
		test.pass("button navigate for saved note");
		
		test.pass("title and text saved successfully");
		
	}
}
