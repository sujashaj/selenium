package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CanvasCalendarPage extends BasePage {

    @FindBy(xpath = "//button[contains(text(), '+')]")
    private WebElement addEventButton;

    @FindBy(name = "title")
    private WebElement eventTitleField;

    @FindBy(name = "date")
    private WebElement eventDateField;

    @FindBy(name = "time")
    private WebElement eventTimeField;

    @FindBy(name = "calendar")
    private WebElement calendarDropdown;

    @FindBy(name = "details")
    private WebElement eventDetailsField;

    @FindBy(xpath = "//button[contains(text(), 'Submit')]")
    private WebElement submitButton;

    public CanvasCalendarPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickAddEvent() {
        clickElement(addEventButton);
    }

    public void enterEventTitle(String title) {
        enterText(eventTitleField, title);
    }

    public void enterEventDate(String date) {
        enterText(eventDateField, date);
    }

    public void enterEventTime(String time) {
        enterText(eventTimeField, time);
    }

    public void selectCalendar(String calendar) {
        // Implementation for dropdown selection
        enterText(calendarDropdown, calendar);
    }

    public void enterEventDetails(String details) {
        enterText(eventDetailsField, details);
    }

    public void clickSubmit() {
        clickElement(submitButton);
    }

    public void createEvent(String title, String date, String time, String calendar, String details) {
        clickAddEvent();
        enterEventTitle(title);
        enterEventDate(date);
        enterEventTime(time);
        selectCalendar(calendar);
        enterEventDetails(details);
        clickSubmit();
    }
}