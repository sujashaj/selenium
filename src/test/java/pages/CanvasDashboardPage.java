package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CanvasDashboardPage extends BasePage {

    @FindBy(id = "global_nav_calendar_link")
    private WebElement calendarLink;

    public CanvasDashboardPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickCalendarLink() {
        clickElement(calendarLink);
    }
}
