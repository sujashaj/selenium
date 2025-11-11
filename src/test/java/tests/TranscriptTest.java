package tests;

import base.BaseTest;
import org.testng.annotations.DataProvider;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DuoConfirmDevicePage;
import pages.MicrosoftPasswordPage;
import pages.NeuLoginPage;
import pages.ResourcesPage;
import pages.StaySignedInPage;
import pages.StudentHubPage;
import pages.MyTranscriptPage;
import pages.MyTranscriptLoginPage;
import pages.DuoPushPage;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.print.PrintOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import utils.CSVDataReader;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;

public class TranscriptTest extends BaseTest {

    @DataProvider(name = "transcriptData")
    public Object[][] getTranscriptData() {
        return CSVDataReader.getTestDataForDataProvider("src/test/resources/testdata/transcript_data.csv");
    }

    @Test(dataProvider = "transcriptData")
    public void testDownloadTranscript(Map<String, String> testData) {
        String scenarioName = "Scenario1_DownloadTranscript";

        try {
            // Extract data from the map
            Map<String, String> commonLogin = getCommonLoginCredentials();
            String username = commonLogin.get("username");
            String password = commonLogin.get("password");
            String transcriptUsername = testData.get("transcriptUsername");
            String transcriptLevel = testData.get("transcriptLevel");
            String transcriptType = testData.get("transcriptType");

            // Step 1: Login Process
            driver.get("https://me.northeastern.edu/");
            takeScreenshot(scenarioName, "Step1_NavigateToMyNEU");

            NeuLoginPage neuLoginPage = new NeuLoginPage(driver);
            neuLoginPage.enterUsername(username);
            takeScreenshot(scenarioName, "Step1a_UsernameEntered");
            neuLoginPage.clickNext();
            takeScreenshot(scenarioName, "Step1b_NextClicked");

            MicrosoftPasswordPage passwordPage = new MicrosoftPasswordPage(driver);
            passwordPage.enterPassword(password);
            takeScreenshot(scenarioName, "Step1c_PasswordEntered");
            passwordPage.clickSignIn();
            Assert.assertTrue(driver.getTitle().contains("Duo Security") || driver.getTitle().contains("Stay signed in?"), "Expected Duo or Stay Signed In page after login.");

            // Step 1d: After 2FA (This step is now handled by DuoPushPage)
            DuoConfirmDevicePage confirmDevicePage = new DuoConfirmDevicePage(driver);
            confirmDevicePage.clickYes();
            takeScreenshot(scenarioName, "Step1e_DeviceConfirmed");

            StaySignedInPage staySignedInPage = new StaySignedInPage(driver);
            staySignedInPage.clickNo();
            takeScreenshot(scenarioName, "Step1f_StaySignedIn");

            // Step 2: Click on Resources
            StudentHubPage hubPage = new StudentHubPage(driver);
            hubPage.clickResources();
            takeScreenshot(scenarioName, "Step2_ClickedResources");

            // Step 3: Click on Academics, Classes & Registration
            ResourcesPage resourcesPage = new ResourcesPage(driver);
            resourcesPage.clickAcademicsClassesRegistration();
            takeScreenshot(scenarioName, "Step3_ClickedAcademics");

            // Step 4: Click on My Transcript
            resourcesPage.clickMyTranscript();
            takeScreenshot(scenarioName, "Step4_ClickedMyTranscript");
            Assert.assertTrue(driver.getWindowHandles().size() > 1, "Expected a new tab to open for My Transcript.");

            // Handle new tab for My Transcript login
            String originalWindow = driver.getWindowHandle();
            for (String windowHandle : driver.getWindowHandles()) {
                if (!originalWindow.contentEquals(windowHandle)) {
                    driver.switchTo().window(windowHandle);
                    break;
                }
            }
            takeScreenshot(scenarioName, "Step4a_SwitchedToTranscriptLogin");
            MyTranscriptLoginPage myTranscriptLoginPage = new MyTranscriptLoginPage(driver);
            // Step 4a: Login to My Transcript (if required)
            myTranscriptLoginPage.enterUsername(transcriptUsername);
            takeScreenshot(scenarioName, "Step4b_TranscriptUsernameEntered");
            myTranscriptLoginPage.enterPassword(password);
            takeScreenshot(scenarioName, "Step4c_TranscriptPasswordEntered");
            myTranscriptLoginPage.clickLogin();
            takeScreenshot(scenarioName, "Step4d_TranscriptLoggedIn");

            // Step 4e: Handle Duo Push
            DuoPushPage duoPushPage = new DuoPushPage(driver);
            duoPushPage.switchToDuoIframe();
            takeScreenshot(scenarioName, "Step4e_SwitchedToDuoIframe");
            duoPushPage.clickSendMeAPush();
            takeScreenshot(scenarioName, "Step4f_ClickedSendMeAPush");
            duoPushPage.switchToDefaultContent();
            takeScreenshot(scenarioName, "Step4g_SwitchedToDefaultContent");

            // Explicit wait for the My Transcript page to load and the transcript level dropdown to be visible
            wait.until(ExpectedConditions.visibilityOfElementLocated(By.name("levl")));
            Assert.assertTrue(driver.getTitle().contains("Academic Transcript Options"), "Expected Academic Transcript Options page after Duo push.");

            // Step 5: Select 'Graduate' in the Transcript Level field, and 'Audit Transcript' in the Transcript Type field. Click on 'Submit'
            MyTranscriptPage myTranscriptPage = new MyTranscriptPage(driver);
            myTranscriptPage.selectTranscriptLevel(transcriptLevel);
            takeScreenshot(scenarioName, "Step5a_SelectedTranscriptLevel");
            myTranscriptPage.selectTranscriptType(transcriptType);
            takeScreenshot(scenarioName, "Step5b_SelectedTranscriptType");
            myTranscriptPage.clickSubmit();
            takeScreenshot(scenarioName, "Step5c_ClickedSubmit");
            Assert.assertTrue(driver.getTitle().contains("Academic Transcript"), "Expected My Transcript view page after submission.");

            // Step 6: Save the page as PDF using CDP command
            PrintOptions printOptions = new PrintOptions();
            printOptions.setPageRanges("1-3"); // Example: print first two pages

            // Execute CDP command to print to PDF
            Map<String, Object> parameters = new HashMap<>();
            parameters.put("landscape", false);
            parameters.put("displayHeaderFooter", false);
            parameters.put("printBackground", true);
            parameters.put("preferCSSPageSize", true);
            parameters.put("transferMode", "ReturnAsBase64");

            String pdf = ((ChromeDriver) driver).executeCdpCommand("Page.printToPDF", parameters).get("data").toString();
            byte[] pdfBytes = Base64.getDecoder().decode(pdf);

            Path pdfPath = Paths.get(System.getProperty("user.dir"), "downloads", "Academic Transcript.pdf");
            Files.createDirectories(pdfPath.getParent());
            Files.write(pdfPath, pdfBytes);

            System.out.println("PDF saved to: " + pdfPath.toAbsolutePath());
            takeScreenshot(scenarioName, "Step6_SaveAsPDF");



            System.out.println("Successfully completed Scenario 1: Download the latest transcript!");

        } catch (Exception e) {
            takeScreenshot(scenarioName, "Error_" + e.getClass().getSimpleName());
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
}