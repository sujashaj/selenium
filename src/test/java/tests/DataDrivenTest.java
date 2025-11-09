package tests;

import base.BaseTest;
import org.testng.annotations.Test;

import java.util.Map;

public class DataDrivenTest extends BaseTest {

    @Test
    public void testWithLoginData() {
        String scenarioName = "DataDrivenTest";

        try {
            // Get test data from CSV file
            Map<String, String> loginData = getTestData("LoginData.csv");
            Map<String, String> eventData = getTestData("EventData.csv");

            // Step 1: Show we can read data
            takeScreenshot(scenarioName, "Step1_ReadTestData");
            System.out.println("=== LOGIN DATA ===");
            System.out.println("Username: " + loginData.get("username"));
            System.out.println("Password: " + loginData.get("password"));

            System.out.println("=== EVENT DATA ===");
            System.out.println("Title: " + eventData.get("title"));
            System.out.println("Date: " + eventData.get("date"));
            System.out.println("Time: " + eventData.get("time"));
            System.out.println("Calendar: " + eventData.get("calendar"));
            System.out.println("Details: " + eventData.get("details"));

            // Step 2: Navigate to a public website (since we can't test NEU login yet)
            takeScreenshot(scenarioName, "Step2_NavigateToGoogle");
            driver.get("https://www.google.com");

            // Step 3: Demonstrate data usage
            takeScreenshot(scenarioName, "Step3_DataUsageDemo");
            String pageTitle = driver.getTitle();
            System.out.println("Page title: " + pageTitle);

            // Verify we read data correctly
            assert !loginData.get("username").isEmpty() : "Username should not be empty";
            assert !eventData.get("title").isEmpty() : "Event title should not be empty";

            System.out.println("✅ Data-driven test completed successfully!");

        } catch (Exception e) {
            takeScreenshot(scenarioName, "Error_" + e.getClass().getSimpleName());
            System.out.println("❌ Test failed: " + e.getMessage());
            throw e;
        }
    }
}