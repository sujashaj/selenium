package tests;

import base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.OneSearchLibraryPage;
import pages.DigitalRepositoryServicePage;

public class DatasetDownloadTest extends BaseTest {

    @Test
    public void testDownloadDataset() {
        String scenarioName = "Scenario4_DownloadDataset";

        try {
            // Step 1: Navigate to OneSearch Library Page and click "Digital Repository Service"
            OneSearchLibraryPage oneSearchLibraryPage = new OneSearchLibraryPage(driver);
            oneSearchLibraryPage.navigateToOneSearchLibraryPage();
            takeScreenshot(scenarioName, "Step1_NavigateToOneSearchLibraryPage");
            oneSearchLibraryPage.clickDigitalRepositoryService();
            takeScreenshot(scenarioName, "Step1a_ClickedDigitalRepositoryService");

            // Handle new tab
            String originalWindow = driver.getWindowHandle();
            for (String windowHandle : driver.getWindowHandles()) {
                if (!originalWindow.contentEquals(windowHandle)) {
                    driver.switchTo().window(windowHandle);
                    break;
                }
            }
            takeScreenshot(scenarioName, "Step1b_SwitchedToDRSTab");

            // Step 2: Click on 'Datasets'
            DigitalRepositoryServicePage drsPage = new DigitalRepositoryServicePage(driver);
            drsPage.clickDatasetsLink();
            takeScreenshot(scenarioName, "Step2_ClickedDatasetsLink");

            // Step 3: Click "Zip File" to attempt download
            drsPage.clickZipFileDownload();
            takeScreenshot(scenarioName, "Step3_ClickedZipFileDownload");

            // Assertion: This scenario must fail.
            // For now, we'll explicitly fail the test as per the negative scenario requirement.
            Assert.fail("Scenario 4: Download a Dataset must fail as per instructions.");
            System.out.println("Successfully completed Scenario 4: Download a Dataset (initial steps)!");

        } catch (Exception e) {
            takeScreenshot(scenarioName, "Error_" + e.getClass().getSimpleName());
            Assert.fail("Test failed: " + e.getMessage());
        }
    }
}
