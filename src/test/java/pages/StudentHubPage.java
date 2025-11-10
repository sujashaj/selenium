package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class StudentHubPage extends BasePage {

    @FindBy(css = "[data-testid='link-resources']")
    private WebElement resourcesLink;

    public StudentHubPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickResources() {
        clickElement(resourcesLink);
    }
}
