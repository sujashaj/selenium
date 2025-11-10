package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DigitalRepositoryServicePage extends BasePage {

    @FindBy(linkText = "Datasets")
    private WebElement datasetsLink;

    @FindBy(css = "a[title='Zip File']") // Assuming this is the generic zip file download link
    private WebElement zipFileDownloadLink;

    public DigitalRepositoryServicePage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickDatasetsLink() {
        clickElement(datasetsLink);
    }

    public void clickZipFileDownload() {
        clickElement(zipFileDownloadLink);
    }
}
