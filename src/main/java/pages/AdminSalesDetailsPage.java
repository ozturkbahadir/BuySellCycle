package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminSalesDetailsPage {

    protected WebDriver driver;

    public AdminSalesDetailsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//strong[normalize-space()='Billing Info']")
    public WebElement billingInfoTitle;

    @FindBy(xpath = "//strong[normalize-space()='Shipping Info']")
    public WebElement shippingInfoTitle;

    @FindBy(xpath = "//strong[normalize-space()='Payment Info']")
    public WebElement paymentInfoTitle;

    @FindBy(xpath = "//strong[normalize-space()='Order Info']")
    public WebElement orderInfoTitle;

    @FindBy(xpath = "(//div[@class='nice-select primary_select mb-25'])[1]")
    public WebElement orderConfirmationDdm;

    @FindBy(xpath = "(//div[@class='nice-select primary_select mb-25'])[3]")
    public WebElement paymentStatusDdm;

    @FindBy(xpath = "(//div[@class='nice-select primary_select mb-25'])[4]")
    public WebElement isCompletedDdm;

    @FindBy(xpath = "(//div[@class='nice-select primary_select mb-25'])[5]")
    public WebElement deliveryStatusDdm;

    @FindBy(xpath = "(//li[normalize-space()='Confirmed'])[1]")
    public WebElement orderConfirmationDdmConfirmedBtn;

    @FindBy(xpath = "(//li[@class='option'][normalize-space()='Pending'])[1]")
    public WebElement paymentStatusDdmPendingBtn;

    @FindBy(xpath = "(//li[normalize-space()='complete'])[1]")
    public WebElement isCompletedDdmCompletedBtn;

    @FindBy(xpath = "(//li[normalize-space()='Recieved 4'])[1]")
    public WebElement deliveryStatusDdmRecievedBtn;

    @FindBy(xpath = "(//div[@class='nice-select primary_select mb-25'])[5]")
    public WebElement deliveryStatusDdmRecieved4Btn;

    @FindBy(xpath = "(//button[normalize-space()='Update'])[1]")
    public WebElement updateBtn;
}
