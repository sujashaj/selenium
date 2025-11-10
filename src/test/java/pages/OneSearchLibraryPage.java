package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OneSearchLibraryPage extends BasePage {

    private static final String ONESEARCH_URL = "https://onesearch.library.northeastern.edu/discovery/search?vid=01NEU_INST:NU&lang=en";

    @FindBy(xpath = "//div[@id='mainMenu']/div[5]/a/span")
    private WebElement digitalRepositoryServiceLink;

    public OneSearchLibraryPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void navigateToOneSearchLibraryPage() {
        driver.get(ONESEARCH_URL);
    }

    public void clickDigitalRepositoryService() {
        clickElement(digitalRepositoryServiceLink);
    }
}
