package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CustomerDashboardPage {

    protected WebDriver driver;

    public CustomerDashboardPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver,this);
    }


    @FindBy(xpath = "//*[@href='https://qa.buysellcycle.com/my-purchase-histories']")
    public WebElement sidebarPurchaseHistory;

    @FindBy(xpath = "(//*[@href='https://qa.buysellcycle.com/my-wishlist'])[2]")
    public WebElement sidebarWishlist;

    @FindBy(xpath = "//*[@href='https://qa.buysellcycle.com/profile/coupons']")
    public WebElement myCouponsButton;

    @FindBy(xpath = "//*[@class='text-capitalize']")
    public WebElement rechargeWalletButton;

    @FindBy(xpath = "//a[@class=\"log_out\"]")
    public WebElement LogoutButton;

    @FindBy(xpath = "//*[@class='text-white']")
    public WebElement CustomerName;

    @FindBy(xpath = "//*[.='Logout Successfully!']")
    public WebElement LogoutExitText;

    @FindBy(xpath = "(//*[@class='position-relative d-flex align-items-center'])[3]")
    public WebElement sidebarMyOrderlist;
}


