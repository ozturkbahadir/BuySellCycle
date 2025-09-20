package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyOrderPage {
    protected WebDriver driver;

    public MyOrderPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "(//*[@id='home-tab'])[1]")
    public WebElement MyOrderAllButton;
    @FindBy(id = "Pay-tab")
    public WebElement MyOrderPayButton;
    @FindBy(id="Ship-tab")
    public WebElement MyOrderShipButton;
    @FindBy(xpath = "(//*[text()='Order Details'])[1]")
    public WebElement MyOrderOrderDetailsButton;
    @FindBy(xpath = "(//*[text()='Order ID: '])[1]")
    public WebElement MyOrderOrderID;
    @FindBy(xpath = "(//*[text()='Order date : '])[1]")
    public WebElement MyOrderOrderDate;
    @FindBy(xpath = "(//*[text()='Status: '])[1]")
    public WebElement MyOrderStatus;
    @FindBy(xpath = "(//*[text()='Order amount: '])[1]")
    public WebElement MyOrderOrderamount;
    @FindBy(xpath = "(//*[text()='Paid By: '])[1]")
    public WebElement MyOrderOrderPaidBy;
    @FindBy(xpath = "//*[text()='Cancel Order']")
    public WebElement MyOrderCancelOrderButton;
    @FindBy(xpath = "(//*[@class='summery_pro_content'])[1]")
    public WebElement MyOrderProductElement;
    @FindBy(xpath = "//*[@id='add_to_cart_btn']")
    public WebElement MyOrderAddToCartButton;
    @FindBy(xpath = "(//*[text()='Pending'])[1]")
    public WebElement MyOrderPendingDescription;
    @FindBy(xpath = "(//*[text()='Processing'])[1]")
    public WebElement MyOrderProcessingDescription;
    @FindBy(xpath = "(//*[text()='Shipped'])[1]")
    public WebElement MyOrderShippedDescription;
    @FindBy(xpath = "(//*[text()='Recieved'])[1]")
    public WebElement MyOrderRecievedDescription;
    @FindBy(xpath = "(//*[text()='Delivered'])[1]")
    public WebElement MyOrderDeliveredDescription;
    @FindBy(xpath = "//*[text()='Shipping Info ']")
    public WebElement MyOrderShippingInfo;
    @FindBy(xpath = "(//*[@class='current'])[3]")
    public WebElement MyOrderNumberOfProductButton;

}
