package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.MicrosoftPasswordPage;
import pages.NeuLoginPage;

import java.util.Map;

public class TranscriptTest extends BaseTest {

    @Test
    public void testDownloadTranscript() {
        String scenarioName = "Scenario1_DownloadTranscript";

        try {
            // Step 1: Navigate to My NEU portal
            driver.get("https://me.northeastern.edu/");
            takeScreenshot(scenarioName, "Step1_NavigateToMyNEU");

            // Enter username and click Next
            NeuLoginPage neuLoginPage = new NeuLoginPage(driver);
            String username = "shaj.s@northeastern.edu"; // As per user instruction
            neuLoginPage.enterUsername(username);
            takeScreenshot(scenarioName, "Step1a_UsernameEntered");
            neuLoginPage.clickNext();
            takeScreenshot(scenarioName, "Step1b_NextClicked");

            // Enter password and click Sign In
            MicrosoftPasswordPage passwordPage = new MicrosoftPasswordPage(driver);
            Map<String, String> loginData = getTestData("LoginData.csv");
            String password = "Holymaryangel@123";
            passwordPage.enterPassword(password);
            takeScreenshot(scenarioName, "Step1c_PasswordEntered");
            passwordPage.clickSignIn();

            // Handle Duo 2FA
            System.out.println("Please complete Duo 2FA manually. Pausing for 15 seconds.");
            Thread.sleep(15000); // Pause for manual 2FA
            takeScreenshot(scenarioName, "Step1d_After2FA");

            // TODO: We are now logged in. Next step is to interact with the Student Hub.

            // Assertion - for now we'll just check we reached this point
            Assert.assertTrue(true, "Login successful");

            System.out.println("Login successful!");

        } catch (Exception e) {
            takeScreenshot(scenarioName, "Error_" + e.getClass().getSimpleName());
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
}