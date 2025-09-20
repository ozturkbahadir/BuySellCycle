package pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PaymentPage {

    protected WebDriver driver;

    public PaymentPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);

    }


    @FindBy(xpath = "(//*[text()='Change'])[1]")
    public WebElement contactChangeButton;
    @FindBy(xpath = "//h5[1]")
    public WebElement contactInformation;

    @FindBy(xpath = "(//*[text()='Change'])[2]")
    public WebElement shipToChangeButton;

    @FindBy(xpath = "(//h5)[2]")
    public WebElement shipToInformation;
    @FindBy(xpath = "//*[@data-name='Cash On Delivery']")
    public WebElement cashOnDeliveryButton;
    @FindBy(xpath = "//*[@data-name='Stripe']")
    public WebElement stripeButton;
    @FindBy(xpath = "(//*[@name='is_same_billing'])[1]")
    public WebElement sameAdressButton;
    @FindBy(xpath = "(//*[@name='is_same_billing'])[2]")
    public WebElement differentAdressButton;
    @FindBy(xpath = "//*[text()='Order Now']")
    public WebElement orderNowButton;
    @FindBy(xpath = "//*[@class='return_text']")
    public WebElement returnToInformationButton;
    @FindBy(xpath = "(//*[@class='single_total_right'])[1]")
    public WebElement subTotalPrice;
    @FindBy(xpath = "(//*[@class='single_total_right'])[2]")
    public WebElement shippingChargePrice;
    @FindBy(xpath = "(//*[@class='single_total_right'])[3]")
    public WebElement discountPrice;
    @FindBy(xpath = "(//*[@class='single_total_right'])[4]")
    public WebElement taxPrice;
    @FindBy(xpath = "//*[text()='Valid Coupon Code']")
    public WebElement validCouponCodeText;
    @FindBy(xpath = "//*[@id='coupon_code']")
    public WebElement couponCodeBox;
    @FindBy(xpath = "//*[text()='Apply']")
    public WebElement couponApplyButton;
    @FindBy(xpath = "//*[@id='total_amount']")
    public WebElement totalAmount;

    //@FindBy(className = "emailInput input")
    public WebElement emailBox;
    //@FindBy(css = "body > div:nth-child(9) > form:nth-child(3) > div:nth-child(2) > div:nth-child(1) > div:nth-child(4)")
    public WebElement emailBoxcss;

    //@FindBy(className = "cardNumberInput input top")
    public WebElement cardNumberBox;

    //@FindBy(className = "cardExpiresInput input left bottom")
    public WebElement expirationDateBox;

   // @FindBy(className = "cardCVCInput input right bottom")
    public WebElement cvcBox;

    @FindBy(xpath = "//*[text()='Pay now']")
    public WebElement payButton;
    @FindBy(id = "submitButton")
    public WebElement payButtonId;
    @FindBy(xpath = "//*[text()='Thank you for your purchase!']")
    public WebElement successOrderMessage;
    @FindBy(xpath = "(//p)[1]")
    public WebElement orderNumberText;
    @FindBy(xpath = "(//*[@class='thumb'])[1]")
    public WebElement orderProduct;
    @FindBy(xpath = "//*[text()='View Order']")
    public WebElement viewOrderButton;
    @FindBy(xpath = "//*[text()='Continue To Shipping']")
    public WebElement continueToShippingButton;
    @FindBy(xpath = "//*[text()='Continue Shopping']")
    public WebElement continueShoppingButton;
    @FindBy(xpath = "(//iframe)[1]")
    public WebElement stripeIframe;
    @FindBy(xpath = "//h1")
    public WebElement stripePaymentTitle;
    @FindBy(xpath = "//*[text()='Address List ']")
    public WebElement editShipToAddres;
    @FindBy(xpath = "//*[@id='email']")
    public WebElement editContactEmailBox;


    @FindBy(xpath = "//*[@class='toast-message']") //*[text()='invalid Coupon']   //*[text()='Error']
    public WebElement jsInvalidCouponText;
    @FindBy(xpath = "//*[text()='Order summary']")
    public WebElement orderSummaryText;
    @FindBy(xpath = "//*[@class='order_details_progress ']")
    public WebElement orderStatus;




}