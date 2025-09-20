package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class WishlistPage {

    protected WebDriver driver;

    public WishlistPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver,this);
    }



    @FindBy(xpath = "//h5[@class='font_14 f_w_400 flex-fill mb-0']")
    public WebElement wishlistResult;

    @FindBy(xpath = "(//div[@class='nice-select amaz_select4'])[2]")
    public WebElement wishlistFilter;

    @FindBy(xpath = "(//input[@placeholder='Search...'])[4]")
    public WebElement wishlistSearch;

    @FindBy(xpath = "(//a[@title='Add to Cart'])[1]")
    public WebElement wishlistFirstAddToCart;

    @FindBy(xpath = "//div[@class='col-md-6']")
    public WebElement wishlistSecondAddToCart;

    @FindBy(xpath = "//h4[text()='Item added to your cart']")
    public WebElement wishlistItemAddedToYourCartText;

    @FindBy(xpath = "(//i[@title='Compare'])[1]")
    public WebElement wishlistFirstCompare;

    @FindBy(xpath = "//a[@id='add_to_compare_btn']")
    public WebElement wishlistSecondCompare;

    @FindBy(xpath = "(//i[@title='Delete'])[1]")
    public WebElement wishlistFirstDelete;

    @FindBy(xpath = "//button[@id='dataDeleteBtn']")
    public WebElement wishlistSecondDelete;

    @FindBy(xpath = "(//img[@class='lazyload'])[1]")
    public WebElement wishlistFirstProduct;

    @FindBy(xpath = "(//a[h4])[1]")
    public WebElement wishlistFirstProductText;

    @FindBy(xpath = "//span[text()='Next']")
    public WebElement wishlistNext;




    @FindBy(xpath = "//li[text()='Price (Low to high)']")
    public WebElement wishlistFilterLowToHigh;

    @FindBy(xpath = "//li[text()='Price (High to low)']")
    public WebElement wishlistFilterHighToLow;

    @FindBy(xpath = "//li[text()='New']")
    public WebElement wishlistFilterNew;

    @FindBy(xpath = "//li[text()='Old']")
    public WebElement wishlistFilterOld;

    @FindBy(xpath = "(//div[@class='nice-select amaz_select4'])[1]")
    public WebElement wishlistNumberofItemFilter;

    @FindBy(xpath = "//li[text()='Show 8 Item’s']")
    public WebElement wishlistFilterShow8items;

    @FindBy(xpath = "//li[text()='Show 12 Item’s']")
    public WebElement wishlistFilterShow12items;

    @FindBy(xpath = "//li[text()='Show 16 Item’s']")
    public WebElement wishlistFilterShow16items;

    @FindBy(xpath = "//li[text()='Show 24 Item’s']")
    public WebElement wishlistFilterShow24items;

    @FindBy(xpath = "//li[text()='Show 32 Item’s']")
    public WebElement wishlistFilterShow32items;

    @FindBy(xpath = "//div[@class='col-xl-4 col-lg-4 col-md-6']")
    public List<WebElement> wishlistProductList;

    @FindBy(xpath = "//p//strong")
    public List<WebElement> wishListAllPrices;

    @FindBy(xpath = "//*[text()='Product added to compare list successfully']")
    public WebElement successMessage;


    @FindBy(xpath = "(//a[h4])[1]")
    public WebElement wishlistFirstProductName;

    @FindBy(xpath = "(//a[h4])[2]")
    public WebElement wishlistSecondProductName;

    @FindBy(xpath = "(//i[@class='ti-close'])[4]")
    public WebElement cart;
}
