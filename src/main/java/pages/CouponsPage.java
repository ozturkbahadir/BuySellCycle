package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class CouponsPage {

    protected WebDriver driver;

    public CouponsPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    @FindBy(xpath = "//*[text()='Add Coupons']")
    public WebElement addCouponsWindowTitle;

    @FindBy(xpath = "//*[text()='Add Coupon']")
    public WebElement addCoupons;

    @FindBy(xpath = "//*[@id='code']")
    public WebElement couponCodeTextBox;

    @FindBy(xpath = "//*[@class='table amazy_table style4 mb-0']//tr/td[3]")
    public List<WebElement> couponCodeNameList;

    @FindBy(xpath = "(//*[@id='Layer_1'])[2]")
    public List<WebElement> codeCopyButtons;

    @FindBy(xpath = "//*[@id='Group_3528']")
    public List<WebElement> couponTrashButtons;

    @FindBy(xpath = "//*[text()='Empty List.']")
    public WebElement emptyListText;

    @FindBy(xpath = "//*[@id='dataDeleteBtn']")
    public WebElement couponDeleteButton;

    @FindBy(xpath = "//*[text()='Code Copied Successfully.']")
    public WebElement successMessage;


}
