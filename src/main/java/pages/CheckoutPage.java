package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {

    protected WebDriver driver;

    public CheckoutPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//*[@class='flex-fill']")
    public WebElement totalProduct;

    @FindBy(xpath = "//*[@class='font_16_top f_w_500 m-0 text-nowrap']")
    public WebElement qtyText;

    @FindBy(xpath = "//*[@class='font_16 f_w_500 m-0 text-nowrap']")
    public WebElement priceText;

    @FindBy(xpath = "(//*[@class='total_text'])[2]")
    public WebElement totalPrice;

    @FindBy(xpath = "//*[@class='Contact_sVendor_info']")
    public WebElement contactInformationText;

    @FindBy(xpath = "//*[@id='note']")
    public WebElement noteBox;

    @FindBy(xpath = "(//*[@class='checkmark mr_15'])[2]")
    public WebElement termsCheckBox;

    @FindBy(xpath = "//*[@id='error_term_check']")
    public WebElement checkBoxErrorText;

    @FindBy(xpath = "//*[text()='Continue To Shipping']")
    public WebElement continueToShippingButton;

    @FindBy(xpath = "//*[@class='return_text']")
    public WebElement returnToCartButton;

    @FindBy(xpath = "//*[@id='subscription_email_id']")
    public WebElement subsEmailBox;

    @FindBy(xpath = "//*[@id='subscribeBtn']")
    public WebElement subsButton;

    @FindBy(xpath = "//*[@class='text-success']")
    public WebElement successMessage;





}
