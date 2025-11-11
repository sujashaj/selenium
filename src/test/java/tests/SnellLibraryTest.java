package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import pages.LibraryHomePage;
import pages.StudyRoomReservationPage;
import utils.CSVDataReader;

import java.util.Map;

public class SnellLibraryTest extends BaseTest {

    @DataProvider(name = "snellLibraryData")
    public Object[][] getSnellLibraryData() {
        return CSVDataReader.getTestDataForDataProvider("src/test/resources/testdata/snell_library_data.csv");
    }

    @Test(dataProvider = "snellLibraryData")
    public void testReserveStudyRoom(Map<String, String> testData) {
        String scenarioName = "Scenario3_ReserveStudyRoom";

        try {
            // Extract data from the map
            String seatStyle = testData.get("seatStyle");
            String capacity = testData.get("capacity");

            // Step 1: Navigate to Library Home Page and click "Reserve A Study Room"
            LibraryHomePage libraryHomePage = new LibraryHomePage(driver);
            libraryHomePage.navigateToLibraryHomePage();
            takeScreenshot(scenarioName, "Step1_NavigateToLibraryHomePage");
            Assert.assertTrue(driver.getTitle().contains("Northeastern University Library"), "Failed to navigate to Library Home Page.");
            libraryHomePage.acceptCookies(); // Accept cookies
            takeScreenshot(scenarioName, "Step1b_AcceptedCookies");

            libraryHomePage.clickReserveStudyRoom();
            takeScreenshot(scenarioName, "Step1c_ClickedReserveStudyRoom");
            Assert.assertTrue(driver.getTitle().contains("Rooms & Spaces"), "Expected Study Room Reservation page after clicking 'Reserve A Study Room'.");

            // Step 2: Select 'Boston'
            StudyRoomReservationPage studyRoomReservationPage = new StudyRoomReservationPage(driver);
            studyRoomReservationPage.clickBostonSelection();
            takeScreenshot(scenarioName, "Step2_ClickedBostonSelection");

            // Step 3: Click on 'Book a Room'
            studyRoomReservationPage.clickBookARoom();
            takeScreenshot(scenarioName, "Step3_ClickedBookARoom");
            Assert.assertTrue(driver.getTitle().contains("Space Availability"), "Expected LibCal reservation page after clicking 'Book a Room'.");

            // Step 4: Select 'Individual Study' from "Seat Style" dropdown
            studyRoomReservationPage.selectSeatStyle(seatStyle);
            takeScreenshot(scenarioName, "Step4_SelectedSeatStyle");

            // Step 5: Select 'Space For 1-4 people' from "Capacity" dropdown
            studyRoomReservationPage.selectCapacity(capacity);
            takeScreenshot(scenarioName, "Step5_SelectedCapacity");

            // Step 6: Scroll down to the end of the page
            scrollToEndOfPage();
            takeScreenshot(scenarioName, "Step6_ScrolledToEndOfPage");
            Assert.assertTrue(driver.getPageSource().contains("Available"), "Expected available time slots on the reservation page.");
            System.out.println("Successfully completed Scenario 3: Reserve a Study Room!");

        } catch (Exception e) {
            takeScreenshot(scenarioName, "Error_" + e.getClass().getSimpleName());
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
}
