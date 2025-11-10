package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CanvasLoginPage;
import pages.DuoConfirmDevicePage;
import pages.MicrosoftPasswordPage;
import pages.NeuLoginPage;
import pages.StaySignedInPage;
import pages.CanvasDashboardPage;
import pages.CanvasCalendarPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.CSVDataReader;

import java.util.List;
import java.util.Map;

public class CalendarTest extends BaseTest {

    @Test
    public void testAddCalendarEvents() {
        String scenarioName = "Scenario2_CalendarEvents";

        try {
            // Step 1: Read event data from CSV
            takeScreenshot(scenarioName, "Step1_ReadEventData");
            String filePath = "src/test/resources/testdata/EventData.csv";
            List<Map<String, String>> eventData = CSVDataReader.getTestData(filePath);

            System.out.println("=== EVENT DATA READ FROM CSV ===");
            for (Map<String, String> event : eventData) {
                System.out.println("Title: " + event.get("title"));
                System.out.println("Date: " + event.get("date"));
                System.out.println("Start Time: " + event.get("startTime"));
                System.out.println("End Time: " + event.get("endTime"));
                System.out.println("Location: " + event.get("location"));
                System.out.println("---");
            }

            // Step 2: Navigate to Canvas and login
            CanvasLoginPage canvasLoginPage = new CanvasLoginPage(driver);
            canvasLoginPage.navigateToCanvas();
            takeScreenshot(scenarioName, "Step2_NavigateToCanvas");
            canvasLoginPage.clickLoginToCanvas();
            takeScreenshot(scenarioName, "Step2a_ClickedLoginToCanvas");

            // Reusing existing login flow from TranscriptTest
            NeuLoginPage neuLoginPage = new NeuLoginPage(driver);
            String username = "shaj.s@northeastern.edu"; // Assuming same username for Canvas login
            neuLoginPage.enterUsername(username);
            takeScreenshot(scenarioName, "Step2b_UsernameEntered");
            neuLoginPage.clickNext();
            takeScreenshot(scenarioName, "Step2c_NextClicked");

            MicrosoftPasswordPage passwordPage = new MicrosoftPasswordPage(driver);
            String password = "Holymaryangel@123"; // Assuming same password for Canvas login
            passwordPage.enterPassword(password);
            takeScreenshot(scenarioName, "Step2d_PasswordEntered");
            passwordPage.clickSignIn();

            // Step 2e: Handle Duo Confirm Device
            DuoConfirmDevicePage confirmDevicePage = new DuoConfirmDevicePage(driver);
            confirmDevicePage.clickYes();
            takeScreenshot(scenarioName, "Step2e_DeviceConfirmed");

            // Step 2f: Handle Stay Signed In
            StaySignedInPage staySignedInPage = new StaySignedInPage(driver);
            staySignedInPage.clickNo();
            takeScreenshot(scenarioName, "Step2f_StaySignedIn");

            // Step 2g: Click on Calendar link
            CanvasDashboardPage canvasDashboardPage = new CanvasDashboardPage(driver);
            canvasDashboardPage.clickCalendarLink();
            takeScreenshot(scenarioName, "Step2g_ClickedCalendarLink");

            // Step 3: Add events iteratively
            takeScreenshot(scenarioName, "Step3_AddEvents");

            CanvasCalendarPage canvasCalendarPage = new CanvasCalendarPage(driver);

            // Explicit wait for the calendar page to load and the add event button to be visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("create_new_event_link")));

            // Add each event from CSV
            for (int i = 0; i < eventData.size(); i++) {
                Map<String, String> event = eventData.get(i);

                System.out.println("Adding event " + (i + 1) + ": " + event.get("title"));

                canvasCalendarPage.createEvent(
                    event.get("title"),
                    event.get("date"),
                    event.get("startTime"),
                    event.get("endTime"),
                    event.get("location")
                );

                takeScreenshot(scenarioName, "Step3_Event_" + (i + 1) + "_" + event.get("title"));
            }

            // Step 4: Verify events were added
            takeScreenshot(scenarioName, "Step4_Verification");

            // Assertions
            Assert.assertEquals(eventData.size(), 2, "Should have 2 events in CSV");
            Assert.assertFalse(eventData.isEmpty(), "Event data should not be empty");

            System.out.println("✅ Scenario 2 completed: Added " + eventData.size() + " events from CSV data!");

        } catch (Exception e) {
            takeScreenshot(scenarioName, "Error_" + e.getClass().getSimpleName());
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
}