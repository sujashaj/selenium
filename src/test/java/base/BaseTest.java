package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import utils.CSVDataReader;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected String testRunTimestamp;

    @BeforeMethod
    public void setUp() {
        WebDriverManager.chromedriver().setup();
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        options.addArguments("--disable-notifications");

        driver = new ChromeDriver(options);
        wait = new WebDriverWait(driver, Duration.ofSeconds(60));
        testRunTimestamp = new SimpleDateFormat("'TestRun'_yyyyMMdd_HHmmss").format(new Date());
    }

    protected void takeScreenshot(String scenarioName, String stepName) {
        try {
            TakesScreenshot ts = (TakesScreenshot) driver;
            File source = ts.getScreenshotAs(OutputType.FILE);

            String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
            Path screenshotDir = Paths.get("screenshots", scenarioName, testRunTimestamp);
            Files.createDirectories(screenshotDir);

            String fileName = stepName + "_" + timestamp + ".png";
            Path destination = screenshotDir.resolve(fileName);
            Files.copy(source.toPath(), destination);

            System.out.println("Screenshot saved: " + destination);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    protected void scrollToEndOfPage() {
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight)");
    }

    protected Map<String, String> getTestData(String fileName) {
        String filePath = "src/test/resources/testdata/" + fileName;
        List<Map<String, String>> testData = CSVDataReader.getTestData(filePath);
        return testData.isEmpty() ? new HashMap<>() : testData.get(0);
    }

    protected Map<String, String> getCommonLoginCredentials() {
        String filePath = "src/test/resources/testdata/common_login_data.csv";
        List<Map<String, String>> loginData = CSVDataReader.getTestData(filePath);
        return loginData.isEmpty() ? new HashMap<>() : loginData.get(0);
    }

    @AfterMethod
    public void tearDown(ITestResult result) {
        if (driver != null) {
            driver.quit();
        }
    }
}