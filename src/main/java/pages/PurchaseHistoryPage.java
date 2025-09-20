package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class PurchaseHistoryPage {

    protected WebDriver driver;

    public PurchaseHistoryPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver,this);
    }



    @FindBy(xpath = "(//span[@class='current'])[3]")
    public WebElement purchaseHistoryFilter;

    @FindBy(xpath = "//li[text()='All History']")
    public WebElement purchaseHistoryFilterAllHistory;

    @FindBy(xpath = "//li[text()='Pending Orders']")
    public WebElement purchaseHistoryFilterPendingOrders;

    @FindBy(xpath = "//li[text()='Confirmed Orders']")
    public WebElement purchaseHistoryFilterConfirmedOrders;

    @FindBy(xpath = "//li[text()='Completed Orders']")
    public WebElement purchaseHistoryFilterCompletedOrders;

    @FindBy(xpath = "//li[text()='Refused/Cancelled Orders']")
    public WebElement purchaseHistoryFilterRefusedCancelledOrders;




    @FindBy(xpath = "(//a[@download='purchase-order.pdf'])[1]")
    public WebElement purchaseHistoryDownloadInvoice;

    @FindBy(xpath = "(//button[@class='amazy_status_btn purchase_show'])[1]")
    public WebElement purchaseHistoryShowInvoice;

    @FindBy(xpath = "//h5[contains(text(), 'Order code')]")
    public WebElement purchaseHistoryInvoiceOrderCode;

    @FindBy(xpath = "//h5[contains(text(), 'Package code')]")
    public WebElement purchaseHistoryInvoicePackageCode;

    @FindBy(xpath = "//h5[text()='Order Summary']")
    public WebElement purchaseHistoryInvoiceOrderSummary;

    @FindBy(xpath = "//h5[text()='Order Details']")
    public WebElement purchaseHistoryInvoiceOrderDetails;

    @FindBy(xpath = "//img[@class='img-fluid']")
    public WebElement purchaseHistoryInvoicePaymentType;



    @FindBy(xpath = "//*[contains(text(), 'Order:')]")
    public WebElement purchaseHistoryOrderCode;

    @FindBy(xpath = "(//tr/td)[3]")
    public WebElement purchaseHistoryOrderDeliveryStatus;

    @FindBy(xpath = "//div[@class='order_place_progress mb_30']")
    public WebElement purchaseHistoryOrderInvoiceDeliveryProcess;




}
