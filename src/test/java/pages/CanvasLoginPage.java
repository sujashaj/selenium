package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CanvasLoginPage extends BasePage {

    private static final String CANVAS_URL = "https://canvas.northeastern.edu/";

    @FindBy(linkText = "Log in to Canvas")
    private WebElement loginToCanvasLink;

    public CanvasLoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void navigateToCanvas() {
        driver.get(CANVAS_URL);
    }

    public void clickLoginToCanvas() {
        clickElement(loginToCanvasLink);
    }
}
