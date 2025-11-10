package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class LibraryHomePage extends BasePage {

    private static final String LIBRARY_URL = "https://library.northeastern.edu/";

    @FindBy(xpath = "//p[@class='color-title-lightblue']/a[text()='Reserve A Study Room']")
    private WebElement reserveStudyRoomLink;

    @FindBy(id = "accept-selected")
    private WebElement acceptCookiesButton;

    public LibraryHomePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void navigateToLibraryHomePage() {
        driver.get(LIBRARY_URL);
    }

    public void clickReserveStudyRoom() {
        scrollIntoView(reserveStudyRoomLink);
        clickElementByJS(reserveStudyRoomLink);
    }

    public void acceptCookies() {
        // Wait for the cookie banner to be visible
        wait.until(ExpectedConditions.visibilityOf(acceptCookiesButton));
        clickElement(acceptCookiesButton);
    }
}
