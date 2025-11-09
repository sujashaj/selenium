package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class StaySignedInPage extends BasePage {

    @FindBy(id = "idBtn_Back")
    private WebElement noButton;

    @FindBy(id = "idSIButton9")
    private WebElement yesButton;

    public StaySignedInPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickNo() {
        clickElement(noButton);
    }

    public void clickYes() {
        clickElement(yesButton);
    }
}
