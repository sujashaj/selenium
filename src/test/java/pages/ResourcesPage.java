package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ResourcesPage extends BasePage {

    @FindBy(css = "[data-gtm-sh-resources-group='Academics, Classes & Registration']")
    private WebElement academicsClassesRegistrationLink;

    @FindBy(xpath = "//a[text()='My Transcript']")
    private WebElement myTranscriptLink;

    @FindBy(linkText = "Academic Calendar")
    private WebElement academicCalendarLink;

    public ResourcesPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickAcademicsClassesRegistration() {
        clickElement(academicsClassesRegistrationLink);
    }

    public void clickMyTranscript() {
        clickElement(myTranscriptLink);
    }

    public void clickAcademicCalendar() {
        clickElement(academicCalendarLink);
    }
}
