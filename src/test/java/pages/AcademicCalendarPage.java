package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class AcademicCalendarPage extends BasePage {

    @FindBy(xpath = "//a[contains(.,'Academic Calendar') and contains(@class, '__item')]")
    private WebElement academicCalendarLink;

    @FindBy(id = "trumba.spud.7.iframe") // Iframe for the academic calendar
    public
    WebElement academicCalendarIframe;

    @FindBy(id = "mixItem1")
    private WebElement checkboxMixItem1;

    @FindBy(id = "ctl04_ctl95_ctl00_buttonAtmc")
    private WebElement addToMyCalendarButton;

    @FindBy(id = "trumba.spud.2.iframe") // Iframe for the "Add to My Calendar" button
    private WebElement addToMyCalendarIframe;

    public AcademicCalendarPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickAcademicCalendarLink() {
        clickElement(academicCalendarLink);
    }

    public void switchToAcademicCalendarIframe() {
        wait.until(ExpectedConditions.visibilityOf(academicCalendarIframe));
        driver.switchTo().frame(academicCalendarIframe);
    }

    public void uncheckMixItem1Checkbox() {
        clickElement(checkboxMixItem1); // Clicking a checked checkbox will uncheck it
    }

    public void switchToAddToMyCalendarIframe() {
        driver.switchTo().frame(addToMyCalendarIframe);
    }

    public boolean isAddToMyCalendarButtonDisplayed() {
        return isElementDisplayed(addToMyCalendarButton);
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }
}
