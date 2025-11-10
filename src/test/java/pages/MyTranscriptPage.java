package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class MyTranscriptPage extends BasePage {

    @FindBy(name = "levl")
    private WebElement transcriptLevelDropdown;

    @FindBy(name = "tprt")
    private WebElement transcriptTypeDropdown;

    @FindBy(xpath = "//input[@value='Submit']")
    private WebElement submitButton;

    public MyTranscriptPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void selectTranscriptLevel(String level) {
        Select select = new Select(transcriptLevelDropdown);
        select.selectByVisibleText(level);
    }

    public void selectTranscriptType(String type) {
        Select select = new Select(transcriptTypeDropdown);
        select.selectByVisibleText(type);
    }

    public void clickSubmit() {
        clickElement(submitButton);
    }
}
