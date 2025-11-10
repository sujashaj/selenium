package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.DuoConfirmDevicePage;
import pages.MicrosoftPasswordPage;
import pages.NeuLoginPage;
import pages.ResourcesPage;
import pages.StaySignedInPage;
import pages.StudentHubPage;
import pages.AcademicCalendarPage;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AcademicCalendarTest extends BaseTest {

    @Test
    public void testUpdateAcademicCalendar() {
        String scenarioName = "Scenario5_UpdateAcademicCalendar";

        try {
            // Step 1: Navigate to Student Hub URL and Login
            driver.get("https://student.me.northeastern.edu/");
            takeScreenshot(scenarioName, "Step1_NavigateToStudentHub");

            NeuLoginPage neuLoginPage = new NeuLoginPage(driver);
            String username = "shaj.s@northeastern.edu"; // Assuming same username for Student Hub login
            neuLoginPage.enterUsername(username);
            takeScreenshot(scenarioName, "Step1a_UsernameEntered");
            neuLoginPage.clickNext();
            takeScreenshot(scenarioName, "Step1b_NextClicked");

            MicrosoftPasswordPage passwordPage = new MicrosoftPasswordPage(driver);
            String password = "Holymaryangel@123"; // Assuming same password for Student Hub login
            passwordPage.enterPassword(password);
            takeScreenshot(scenarioName, "Step1c_PasswordEntered");
            passwordPage.clickSignIn();

            // Step 1d: Handle Duo Confirm Device
            DuoConfirmDevicePage confirmDevicePage = new DuoConfirmDevicePage(driver);
            confirmDevicePage.clickYes();
            takeScreenshot(scenarioName, "Step1d_DeviceConfirmed");

            // Step 1e: Handle Stay Signed In
            StaySignedInPage staySignedInPage = new StaySignedInPage(driver);
            staySignedInPage.clickNo();
            takeScreenshot(scenarioName, "Step1e_StaySignedIn");

            // Step 2: Click on Resources
            StudentHubPage hubPage = new StudentHubPage(driver);
            hubPage.clickResources();
            takeScreenshot(scenarioName, "Step2_ClickedResources");

            // Step 3: Click on Academics, Classes & Registration
            ResourcesPage resourcesPage = new ResourcesPage(driver);
            resourcesPage.clickAcademicsClassesRegistration();
            takeScreenshot(scenarioName, "Step3_ClickedAcademics");

            // Step 4: Click on 'Academic Calendar' from Resources
            resourcesPage.clickAcademicCalendar();
            takeScreenshot(scenarioName, "Step4_ClickedAcademicCalendarFromResources");

            // Handle new tab
            String originalWindow = driver.getWindowHandle();
            for (String windowHandle : driver.getWindowHandles()) {
                if (!originalWindow.contentEquals(windowHandle)) {
                    driver.switchTo().window(windowHandle);
                    break;
                }
            }
            takeScreenshot(scenarioName, "Step4a_SwitchedToAcademicCalendarTab");

            // Step 5: Click on 'Academic Calendar' under Northeastern University Registrar
            AcademicCalendarPage academicCalendarPage = new AcademicCalendarPage(driver);
            academicCalendarPage.clickAcademicCalendarLink();
            takeScreenshot(scenarioName, "Step5_ClickedAcademicCalendarUnderRegistrar");

            // Step 6: Scroll down to the calendars and uncheck a checkbox
            scrollToEndOfPage();
            takeScreenshot(scenarioName, "Step6a_ScrolledToEndOfPage");
            wait.until(ExpectedConditions.visibilityOf(academicCalendarPage.academicCalendarIframe)); // Explicit wait for iframe to be visible

            academicCalendarPage.switchToAcademicCalendarIframe();
            takeScreenshot(scenarioName, "Step6b_SwitchedToIframe");
            academicCalendarPage.uncheckMixItem1Checkbox();
            takeScreenshot(scenarioName, "Step6c_UncheckedCheckbox");
            academicCalendarPage.switchToDefaultContent();
            takeScreenshot(scenarioName, "Step6d_SwitchedToDefaultContent");

            // Step 7: Scroll down and verify the ‘Add to My Calendar' button is displayed
            scrollToEndOfPage();
            takeScreenshot(scenarioName, "Step7a_ScrolledToEndOfPage");
            academicCalendarPage.switchToAddToMyCalendarIframe();
            takeScreenshot(scenarioName, "Step7b_SwitchedToAddToMyCalendarIframe");
            Assert.assertTrue(academicCalendarPage.isAddToMyCalendarButtonDisplayed(), "Add to My Calendar button should be displayed.");
            takeScreenshot(scenarioName, "Step7c_VerifiedAddToMyCalendarButton");
            academicCalendarPage.switchToDefaultContent();
            takeScreenshot(scenarioName, "Step7d_SwitchedToDefaultContent");

            System.out.println("Successfully completed Scenario 5: Update Academic Calendar");

        } catch (Exception e) {
            takeScreenshot(scenarioName, "Error_" + e.getClass().getSimpleName());
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
}
