package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPage {

    protected WebDriver driver;

    public DashboardPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[@class='customer-info d-flex align-items-center flex-wrap mb-3 rounded-3']")
    public WebElement profileInformation;

    @FindBy(xpath = "(//*[@class='flex-grow-1'])[1]")
    public WebElement totalBalanceInfo;

    @FindBy(xpath = "//*[@class='customer-transaction']")
    public WebElement lastTransaction;

    @FindBy(xpath = "//span[text()=' Total Order']")
    public WebElement totalOrderSum;

    @FindBy(xpath = "//span[text()='My Wishlist']")
    public WebElement myWishlistSum;

    @FindBy(xpath = "//span[text()='Refund Success']")
    public WebElement refundSuccessSum;

    @FindBy(xpath = "//span[text()=' Product in Cart']")
    public WebElement productInCartSum;

    @FindBy(xpath = "//*[text()=' Coupon Used']")
    public WebElement couponUsedSum;

    @FindBy(xpath = "//*[text()=' Completed Order']")
    public WebElement completedOrderSum;

    @FindBy(xpath = "//*[text()='Purchase History']")
    public WebElement purchaseHistoryInfo;

    @FindBy(xpath = "(//*[text()='My Wishlist'])[1]")
    public WebElement myWishlistInfo;

    @FindBy(xpath = "//*[text()='Recent Order']")
    public WebElement recentOrderInfo;

    @FindBy(xpath = "//*[text()='Product in Cart']")
    public WebElement productInCartInfo;


}