package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TrackYourOrderPage {

    protected WebDriver driver;

    public TrackYourOrderPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//h3[text()='Track Your Order']")
    public WebElement trackYourOrderText;

    @FindBy(xpath = "//*[text()='Track Your Order']")
    public WebElement trackYourOrderHeader;

    @FindBy(xpath = "//*[@id='order_number']")
    public WebElement orderTrackingNumberTextBox;

    @FindBy(xpath = "//*[text()='Track Now']")
    public WebElement trackNowButton;

    @FindBy(xpath = "//*[@class='text-danger']")
    public WebElement errorMessage;

    @FindBy(xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[1]")
    public WebElement orderIDHeader;

}
