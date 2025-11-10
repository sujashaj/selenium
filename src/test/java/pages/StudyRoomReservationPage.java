package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class StudyRoomReservationPage extends BasePage {

    @FindBy(css = "img[alt='Boston Skyline Silhouette']")
    private WebElement bostonSelection;

    @FindBy(linkText = "Book a Room")
    private WebElement bookARoomLink;

    @FindBy(id = "gid")
    private WebElement seatStyleDropdown;

    @FindBy(id = "capacity")
    private WebElement capacityDropdown;

    public StudyRoomReservationPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }

    public void clickBostonSelection() {
        clickElement(bostonSelection);
    }

    public void clickBookARoom() {
        clickElement(bookARoomLink);
    }

    public void selectSeatStyle(String style) {
        selectOptionByVisibleText(seatStyleDropdown, style);
    }

    public void selectCapacity(String capacity) {
        selectOptionByVisibleText(capacityDropdown, capacity);
    }
}
