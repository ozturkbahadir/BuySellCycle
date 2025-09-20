package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CartPage {

    protected WebDriver driver;

    public CartPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//h3[text()='Order Summary']")
    public WebElement orderSummaryText;

    @FindBy(xpath = "//*[@class='font_14 f_w_700 m-0 text-nowrap priamry_text text-uppercase']")
    public List<WebElement> productInformationTitles;

    @FindBy(xpath = "//*[@class='summery_pro_content']")
    public List<WebElement> productLinkButtons;

    @FindBy(xpath = "//*[@class='col-lg col-4 order-1 order-lg-0 my-3 my-lg-0']")
    public List<WebElement> priceInformationTexts;

    @FindBy(xpath = "//*[@class='ti-minus']")
    public List<WebElement> productMinusButtons;

    @FindBy(xpath = "//*[@class='ti-plus']")
    public List<WebElement> productPlusButtons;

    @FindBy(xpath = "//*[@class='font_16 f_w_700 m-0 lh-1 text-nowrap']")
    public List<WebElement> subTotalTexts;

    @FindBy(xpath = "//*[@id='delete_item_1858']")
    public List<WebElement> productDeleteButtons;

    @FindBy(xpath = "//*[text()='Continue Shopping']")
    public WebElement continueShoppingButton;

    @FindBy(xpath = "//*[text()='Proceed to checkout']")
    public WebElement proceedToCheckoutButton;

    @FindBy(xpath = "//*[text()='Order Summary']")
    public WebElement orderSummaryHeader;

    @FindBy(xpath = "(//*[text()='Subtotal'])[2]")
    public WebElement subTotalTitle;

    @FindBy(xpath = "(//*[@class='single_total_right'])[1]")
    public WebElement subTotalPriceInformation;

    @FindBy(xpath = "//*[text()='Shipping Charge']")
    public WebElement shippingChargeTitle;

    @FindBy(xpath = "(//*[@class='single_total_right'])[2]")
    public WebElement shippingChargeInformation;

    @FindBy(xpath = "//*[text()='Discount']")
    public WebElement discountTitle;

    @FindBy(xpath = "(//*[@class='single_total_right'])[3]")
    public WebElement discountPriceInformation;

    @FindBy(xpath = "(//*[@class='single_total_right'])[4]")
    public WebElement vatTaxGstInformation;

    @FindBy(xpath = "(//*[text()='Total'])[3]")
    public WebElement totalTitle;

    @FindBy(xpath = "(//*[@class='single_total_right'])[5]")
    public WebElement totalPriceInformation;

    @FindBy(xpath = "//*[@class='green_badge text-nowrap']")
    public List<WebElement> discountAmountOfProducts;

    @FindBy(xpath = "(//h3)[1]")
    public WebElement productTitleOnPage;

    @FindBy(xpath = "//*[text()='Minimum Quantity Limit Exceed.']")
    public WebElement minimumQuantityErrorMessage;

    @FindBy(xpath = "//*[text()=' Shipping Address ']")
    public WebElement proceedToCheckoutShippingAddressHeader;

    @FindBy(xpath = "//*[@class='count_single_item input-number qty']")
    public List<WebElement> quantityInformationTexts;


}
