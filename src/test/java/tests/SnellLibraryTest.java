package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LibraryHomePage;
import pages.StudyRoomReservationPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.By;

public class SnellLibraryTest extends BaseTest {

    @Test
    public void testReserveStudyRoom() {
        String scenarioName = "Scenario3_ReserveStudyRoom";

        try {
            // Step 1: Navigate to Library Home Page and click "Reserve A Study Room"
            LibraryHomePage libraryHomePage = new LibraryHomePage(driver);
            libraryHomePage.navigateToLibraryHomePage();
            takeScreenshot(scenarioName, "Step1_NavigateToLibraryHomePage");
            libraryHomePage.acceptCookies(); // Accept cookies
            takeScreenshot(scenarioName, "Step1b_AcceptedCookies");

            libraryHomePage.clickReserveStudyRoom();
            takeScreenshot(scenarioName, "Step1c_ClickedReserveStudyRoom");

            // Step 2: Select 'Boston'
            StudyRoomReservationPage studyRoomReservationPage = new StudyRoomReservationPage(driver);
            studyRoomReservationPage.clickBostonSelection();
            takeScreenshot(scenarioName, "Step2_ClickedBostonSelection");

            // Step 3: Click on 'Book a Room'
            studyRoomReservationPage.clickBookARoom();
            takeScreenshot(scenarioName, "Step3_ClickedBookARoom");

            // Step 4: Select 'Individual Study' from "Seat Style" dropdown
            studyRoomReservationPage.selectSeatStyle("Individual Study");
            takeScreenshot(scenarioName, "Step4_SelectedSeatStyle");

            // Step 5: Select 'Space For 1-4 people' from "Capacity" dropdown
            studyRoomReservationPage.selectCapacity("Space For 1-4 people");
            takeScreenshot(scenarioName, "Step5_SelectedCapacity");

            // Step 6: Scroll down to the end of the page
            scrollToEndOfPage();
            takeScreenshot(scenarioName, "Step6_ScrolledToEndOfPage");

            // TODO: Continue with Study Room Reservation Page interactions

            // Assertion (placeholder)
            Assert.assertTrue(driver.getCurrentUrl().contains("libcal.com/spaces"), "Should be on the LibCal spaces page for room reservations.");

            System.out.println("Successfully completed Scenario 3: Reserve a Study Room (initial steps)!");

        } catch (Exception e) {
            takeScreenshot(scenarioName, "Error_" + e.getClass().getSimpleName());
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
}
