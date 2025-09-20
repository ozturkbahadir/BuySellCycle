package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.nio.file.FileStore;

public class ReferralPage extends BasePage {

    public ReferralPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//*[@class='position-relative d-flex align-items-center active']")
    public WebElement referralButton;

    @FindBy(xpath = "//*[@class='font_24 f_w_700 mb_20']")
    public WebElement myReferralCodeWindow;

    @FindBy(xpath = "//*[@class='font_20 f_w_700 mb_20']")
    public WebElement userListWindow;

    @FindBy(xpath = "//*[@id='code']")
    public WebElement referralCodeBox;

    @FindBy(xpath = "//button[@class='amaz_primary_btn style2 text-nowrap ']")
    public WebElement copyCodeButton;

    @FindBy(xpath = "//*[@class='empty_p']")
    public WebElement EmptylistWindow;

    @FindBy(xpath = "//div[@class='toast-title']")
    public WebElement SuccesWindow;

    @FindBy(xpath = "//*[@class='font_14 f_w_700 priamry_text']]")
    public WebElement listSL;

    @FindBy(xpath = "(//*[@class='font_14 f_w_700 priamry_text border-start-0 border-end-0'])[1]")
    public WebElement listUser;

    @FindBy(xpath = "(//*[@class='font_14 f_w_700 priamry_text border-start-0 border-end-0'])[2]")
    public WebElement listDate;


    @FindBy(xpath = "(//*[@class='font_14 f_w_700 priamry_text border-start-0 border-end-0'])[3]")
    public WebElement listStatus;


    @FindBy(xpath = "(//*[@class='font_14 f_w_700 priamry_text border-start-0 border-end-0'])[4]")
    public WebElement listDıscount;


    @FindBy(xpath = "(//*[@class='font_14 f_w_700 priamry_text border-start-0 border-end-0'])[5]")
    public WebElement listActıon;


    @FindBy(xpath = "//input[@class='primary_input3 rounded-0 style2  flex-fill']") //ekle
    public WebElement coppyBox;



    //*[@class='font_14 f_w_700 priamry_text']

}
