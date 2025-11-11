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
            String filePath = "src/test/resources/testdata/event_data.csv";
            List<Map<String, String>> eventData = CSVDataReader.getTestData(filePath);

            // Extract common login credentials
            Map<String, String> commonLogin = getCommonLoginCredentials();
            String username = commonLogin.get("username");
            String password = commonLogin.get("password");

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
            Assert.assertTrue(driver.getTitle().contains("Canvas"), "Failed to navigate to Canvas login page.");
            canvasLoginPage.clickLoginToCanvas();
            takeScreenshot(scenarioName, "Step2a_ClickedLoginToCanvas");

            // Reusing existing login flow from TranscriptTest
            NeuLoginPage neuLoginPage = new NeuLoginPage(driver);
            neuLoginPage.enterUsername(username);
            takeScreenshot(scenarioName, "Step2b_UsernameEntered");
            neuLoginPage.clickNext();
            takeScreenshot(scenarioName, "Step2c_NextClicked");

            MicrosoftPasswordPage passwordPage = new MicrosoftPasswordPage(driver);
            passwordPage.enterPassword(password);
            takeScreenshot(scenarioName, "Step2d_PasswordEntered");
            passwordPage.clickSignIn();
            Assert.assertTrue(driver.getTitle().contains("Duo Security") || driver.getTitle().contains("Stay signed in?"), "Expected Duo or Stay Signed In page after login.");

            // Step 2e: Handle Duo Confirm Device
            DuoConfirmDevicePage confirmDevicePage = new DuoConfirmDevicePage(driver);
            confirmDevicePage.clickYes();
            takeScreenshot(scenarioName, "Step2e_DeviceConfirmed");

            // Step 2f: Handle Stay Signed In
            StaySignedInPage staySignedInPage = new StaySignedInPage(driver);
            staySignedInPage.clickNo();
            takeScreenshot(scenarioName, "Step2f_StaySignedIn");
            Assert.assertTrue(driver.getTitle().contains("Dashboard"), "Expected Canvas Dashboard page after 'Stay Signed In' selection.");

            // Step 2g: Click on Calendar link
            CanvasDashboardPage canvasDashboardPage = new CanvasDashboardPage(driver);
            canvasDashboardPage.clickCalendarLink();
            takeScreenshot(scenarioName, "Step2g_ClickedCalendarLink");
            Assert.assertTrue(driver.getTitle().contains("Calendar"), "Expected Canvas Calendar page after clicking Calendar link.");

            // Step 2h: Add events iteratively
            takeScreenshot(scenarioName, "Step2h_AddEvents");
            CanvasCalendarPage canvasCalendarPage = new CanvasCalendarPage(driver);

            // Explicit wait for the calendar page to load and the add event button to be visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("create_new_event_link")));

            // Add each event from CSV
            for (int i = 0; i < eventData.size(); i++) {
                Map<String, String> event = eventData.get(i);
                addAndVerifyEvent(scenarioName, canvasCalendarPage, event, i + 1);
            }

            // Step 2i: Verify events were added
            takeScreenshot(scenarioName, "Step2i_Verification");

            System.out.println("✅ Scenario 2 completed: Added " + eventData.size() + " events from CSV data!");

        } catch (Exception e) {
            takeScreenshot(scenarioName, "Error_" + e.getClass().getSimpleName());
            Assert.fail("Test failed: " + e.getMessage());
        }
    }

    private void addAndVerifyEvent(String scenarioName, CanvasCalendarPage canvasCalendarPage, Map<String, String> event, int eventNumber) {
        String title = event.get("title");
        String date = event.get("date");
        String startTime = event.get("startTime");
        String endTime = event.get("endTime");
        String location = event.get("location");

        System.out.println("Adding event " + eventNumber + ": " + title);

        canvasCalendarPage.createEvent(title, date, startTime, endTime, location);

        takeScreenshot(scenarioName, "Step2h_Event_" + eventNumber + "_" + title);
        Assert.assertTrue(driver.getPageSource().contains(title), "Event '" + title + "' not found on the calendar page.");
    }
}