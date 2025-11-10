package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CanvasCalendarPage extends BasePage {

    @FindBy(id = "create_new_event_link")
    private WebElement addEventButton;

    @FindBy(css = "[data-testid='edit-calendar-event-form-title']") // Using data-testid for robustness
    private WebElement eventTitleField;

    @FindBy(css = "[data-testid='edit-calendar-event-form-date']") // Using data-testid for robustness
    private WebElement eventDateField;

    @FindBy(css = "[data-testid='event-form-start-time']") // Using data-testid for robustness
    private WebElement eventStartTimeField;

    @FindBy(css = "[data-testid='event-form-end-time']") // Using data-testid for robustness
    private WebElement eventEndTimeField;

    @FindBy(css = "[data-testid='edit-calendar-event-form-location']") // Using data-testid for robustness
    private WebElement eventLocationField;

    @FindBy(id = "edit-calendar-event-submit-button")
    private WebElement submitButton;

    public CanvasCalendarPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickAddEvent() {
        clickElement(addEventButton);
        wait = new WebDriverWait(driver, Duration.ofSeconds(30)); // Increase wait time for dialog to appear
        wait.until(ExpectedConditions.visibilityOf(eventTitleField));
    }

    public void enterEventTitle(String title) {
        enterText(eventTitleField, title);
    }

    public void enterEventDate(String date) {
        enterText(eventDateField, date);
    }

    public void enterEventStartTime(String startTime) {
        enterText(eventStartTimeField, startTime);
    }

    public void enterEventEndTime(String endTime) {
        enterText(eventEndTimeField, endTime);
    }

    public void enterEventLocation(String location) {
        enterText(eventLocationField, location);
    }

    public void clickSubmit() {
        clickElement(submitButton);
    }

    public void createEvent(String title, String date, String startTime, String endTime, String location) {
        clickAddEvent();
        enterEventTitle(title);
        enterEventDate(date);
        enterEventStartTime(startTime);
        enterEventEndTime(endTime);
        enterEventLocation(location);
        clickSubmit();
    }
}