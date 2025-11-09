package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NeuLoginPage extends BasePage {

    @FindBy(id = "i0116")
    private WebElement usernameField;

    @FindBy(id = "idSIButton9")
    private WebElement nextButton;

    public NeuLoginPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void enterUsername(String username) {
        enterText(usernameField, username);
    }

    public void clickNext() {
        clickElement(nextButton);
    }
}
