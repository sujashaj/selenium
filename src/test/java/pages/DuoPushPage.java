package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DuoPushPage extends BasePage {

    @FindBy(id = "duo_iframe")
    private WebElement duoIframe;

    // Assuming a button with text "Send Me a Push" or similar
    @FindBy(xpath = "//button[contains(text(), 'Send Me a Push')]")
    private WebElement sendMeAPushButton;

    public DuoPushPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void switchToDuoIframe() {
        driver.switchTo().frame(duoIframe);
    }

    public void clickSendMeAPush() {
        clickElement(sendMeAPushButton);
    }

    public void switchToDefaultContent() {
        driver.switchTo().defaultContent();
    }
}
