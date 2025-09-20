package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import java.util.List;


public class AdminTotalOrderPage {

    protected WebDriver driver;

    public AdminTotalOrderPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//a[@id='1']")
    public WebElement pendingOrders;

    @FindBy(xpath = "//a[@id='2']")
    public WebElement confirmedOrders;

    @FindBy(xpath = "//a[@id='3']")
    public WebElement completedOrders;

    @FindBy(xpath = "//a[@id='4']")
    public WebElement pendingPaymentOrders;

    @FindBy(xpath = "//a[@id='5']")
    public WebElement refusedOrders;

    @FindBy(xpath = "//a[@id='6']")
    public WebElement inHouseOrders;

    @FindBy(xpath = "//button[@id='dropdownMenu2']")
    public WebElement pendingOrdersSelectDropdownButton;

    @FindBy(xpath = "//a[contains(@href, '/ordermanage/sales-details')]")
    public WebElement pendingOrdersDdmDetails;

    @FindBy(xpath = "//a[contains(@href, '/ordermanage/order/confirm')]")
    public WebElement pendingOrdersDdmConfirm;

    @FindBy(xpath = "//input[@aria-controls='orderPendingTable']")
    public WebElement pendingOrdersSearchBoxBtn;

    @FindBy(xpath = "//td[normalize-space()='20250403000001']")
    public WebElement pendingOrdersOrderID;

    @FindBy(xpath = "//td[normalize-space()='20250408000011']")
    public WebElement confirmedOrdersOrderID;

    @FindBy(xpath = "//input[@aria-controls='confirmedTable']")
    public WebElement confirmedOrdersSearchBoxBtn;

    @FindBy(xpath = "/html[1]/body[1]/div[2]/div[1]/section[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[2]/div[2]/div[1]/div[1]/div[1]/table[1]/tbody[1]/tr[1]/td[9]/div[1]/button[1]")
    public WebElement confirmedOrdersSelectDdm;

    @FindBy(xpath = "//div[@class='dropdown-menu dropdown-menu-right show']//a[@type='button'][normalize-space()='Details']")
    public WebElement confirmedOrdersDdmDetails;

    @FindBy(xpath = "//input[@aria-controls='completedTable']")
    public WebElement completedOrdersSearchBoxBtn;

    @FindBy(xpath = "//td[normalize-space()='20250408000007']")
    public WebElement completedOrdersOrderID;

    @FindBy(xpath = "/html[1]/body[1]/div[2]/div[1]/section[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[3]/div[2]/div[1]/div[1]/div[1]/table[1]/tbody[1]/tr[1]/td[9]/div[1]/button[1]")
    public WebElement completedOrdersSelectDdm;

    @FindBy(xpath = "//div[@class='dropdown-menu dropdown-menu-right show']//a[@type='button'][normalize-space()='Details']")
    public WebElement completedOrdersDdmDetails;

    @FindBy(xpath = "//strong[normalize-space()='Billing Info']")
    public WebElement completedOrdersDetailsBillingInfo;

    @FindBy(xpath = "//input[@aria-controls='pendingPaymentTable']")
    public WebElement pendingPaymentOrdersSearchBoxBtn;

    @FindBy(xpath = "(//td[normalize-space()='20250415000153'])[1]")
    public WebElement pendingPaymentOrdersOrderID;

    @FindBy(xpath = "//body[1]/div[2]/div[1]/section[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[4]/div[2]/div[1]/div[1]/div[1]/table[1]/tbody[1]/tr[1]/td[4]")
    public WebElement pendingPaymentOrdersOrderEmail;

    @FindBy(xpath = "/html[1]/body[1]/div[2]/div[1]/section[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[4]/div[2]/div[1]/div[1]/div[1]/table[1]/tbody[1]/tr[1]/td[9]/div[1]/button[1]")
    public WebElement pendingPaymentOrdersSelectDdm;

    @FindBy(xpath = "//div[@class='dropdown-menu dropdown-menu-right show']//a[@type='button'][normalize-space()='Details']")
    public WebElement pendingPaymentOrdersDdmDetails;

    @FindBy(xpath = "//strong[normalize-space()='Billing Info']")
    public WebElement pendingPaymentOrdersDetailsBillingInfo;

    @FindBy(xpath = "//input[@aria-controls='canceledTable']")
    public WebElement refusedOrdersSearchBoxBtn;

    @FindBy(xpath = "//td[normalize-space()='20250408000013']")
    public WebElement refusedOrdersOrderID;

    @FindBy(xpath = "(/html[1]/body[1]/div[2]/div[1]/section[1]/div[1]/div[1]/div[2]/div[1]/div[1]/div[5]/div[2]/div[1]/div[1]/div[1]/table[1]/tbody[1]/tr[1]/td[9]/div[1]/button[1])")
    public WebElement refusedOrdersSelectDdm;

    @FindBy(xpath = "//div[@class='dropdown-menu dropdown-menu-right show']//a[@type='button'][normalize-space()='Details']")
    public WebElement refusedOrdersDdmDetails;

    @FindBy(xpath = "//*[text()='Billing Info'] ")
    public WebElement refusedOrdersDetailsBillingInfo;






}