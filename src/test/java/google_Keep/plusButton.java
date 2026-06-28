package google_Keep;

import com.aventstack.extentreports.ExtentTest;

import io.appium.java_client.AppiumBy;

public class plusButton {

    public static void plusButton(ExtentTest test) throws Exception {

        Thread.sleep(5000);

        appOpen.driver.findElement(
                AppiumBy.accessibilityId("Create a note"))
                .click();

        test.pass("Plus button clicked");

        Thread.sleep(2000);
    }
}