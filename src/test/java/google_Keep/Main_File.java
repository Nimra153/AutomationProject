package google_Keep;

import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

public class Main_File {

    appOpen app = new appOpen();

    ExtentReports extent = ExtentManager.getInstance();
    ExtentTest test;

    @BeforeClass
    public void setup() {

        app.launchApp();
        System.out.println("Application launched successfully");
    }

    @Test(priority = 1)
    public void plusButtonTest() throws Exception {

        test = extent.createTest("Plus Button Test");
        plusButton.plusButton(test);
    }

    @Test(priority = 2)
    public void createNoteTest() throws Exception {

        test = extent.createTest("Create Note Test");
        CreateNote.plusButton(test);
    }

    @Test(priority = 3)
    public void openNoteTest() throws Exception {

        test = extent.createTest("Open Note Test");
        OpenNote.OpenNote(test);
    }

    @Test(priority = 4)
    public void editNoteTest() throws Exception {

        test = extent.createTest("Edit Note Test");
        EditNoote.EditNoote(test);
    }

    @AfterClass
    public void tearDown() {

        extent.flush();

        if (appOpen.driver != null) {
            appOpen.driver.quit();
        }

        System.out.println("Report Generated Successfully");
    }
}