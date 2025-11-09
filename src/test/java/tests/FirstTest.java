package tests;

import base.BaseTest;
import org.testng.annotations.Test;

public class FirstTest extends BaseTest {

    @Test
    public void testGoogleTitle() {
        takeScreenshot("FirstTest", "Step1_OpenGoogle");
        driver.get("https://www.google.com");
        System.out.println("Page title: " + driver.getTitle());
        takeScreenshot("FirstTest", "Step2_GoogleLoaded");
    }
}