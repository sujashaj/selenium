package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DuoConfirmDevicePage extends BasePage {

    @FindBy(id = "trust-browser-button")
    private WebElement yesButton;

    @FindBy(id = "dont-trust-browser-button")
    private WebElement noButton;

    public DuoConfirmDevicePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickYes() {
        clickElement(yesButton);
    }

    public void clickNo() {
        clickElement(noButton);
    }
}
