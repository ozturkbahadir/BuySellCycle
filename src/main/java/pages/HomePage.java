package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class HomePage {


    protected WebDriver driver;

    public HomePage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "(//img[@title='BuySellCycle'])[1]")
    public WebElement logoButton;

    @FindBy(xpath = "(//input[@id='inlineFormInputGroup'])[1]")
    public WebElement searchBox;

    @FindBy(xpath = "//span[text()='Track Your Order']")
    public WebElement trackYourOrderButton;

    @FindBy(xpath = "//span[text()='Compare(']")
    public WebElement compareButton;

    @FindBy(xpath = "//span[text()='Wishlist (']")
    public WebElement wishlistButton;

    @FindBy(xpath = "(//span[text()='Cart ('])[1]")
    public WebElement cartButton;

    @FindBy(xpath = "//span[text()='New User Zone']")
    public WebElement newUserZoneButton;

    @FindBy(xpath = "(//span[text()='Daily Deals'])[1]")
    public WebElement dailyDealsButton;

    @FindBy(xpath = "(//*[text()='About Us'])[3]")
    public WebElement Aboutus;

    @FindBy(xpath = "(//*[text()='Blog'])[3]")
    public WebElement Blog;

    @FindBy(xpath = "//*[text()='Dashboard']")
    public WebElement Dashboard;

    @FindBy(xpath = "//*[text()='My Profile']")
    public WebElement Myprofile;

    @FindBy(xpath = "//*[text()='My Order']")
    public WebElement Myorder;

    @FindBy(xpath = "(//*[contains(normalize-space(), 'Copyright © 2024. All rights reserved.')])[8]")
    public static WebElement Copyright;

    @FindBy(xpath = "//*[text()='Help & Contact']")
    public WebElement Helpcontact;

    @FindBy(xpath = "//*[text()='Track Order']")
    public WebElement Trackorder;

    @FindBy(xpath = "//*[text()='Return & Exchange']")
    public WebElement ReturnExchange;

    @FindBy(xpath = "//*[@id='subscription_email_id']")
    public static WebElement subscriptionEmailPart;

    @FindBy(xpath = "//*[text()='Subscribe']")
    public static WebElement Subscribe;

    @FindBy(xpath = "//*[text()='Apple Store']")
    public static WebElement AppleStore;

    @FindBy(xpath = "//*[@title='Google Play']")
    public static WebElement GooglePlay;

    @FindBy(xpath = "//*[@class='fab fa-youtube']")
    public static WebElement Youtube;

    @FindBy(xpath = "//*[@class='fab fa-linkedin']")
    public static WebElement Linkedin;

    @FindBy(xpath = "//*[@class='fab fa-instagram']")
    public static WebElement Instagram;

    @FindBy(xpath = "//*[@class='fab fa-facebook-square']")
    public static WebElement Facebook;

    @FindBy(xpath = "(//*[text()='Dashboard'])[1]")
    public WebElement dashboardButton;

    @FindBy(xpath = "(//*[@class='product__meta text-center'])[1]")
    public WebElement firstProductElement;
    @FindBy(xpath = "//*[@class='Categories_togler']")
    public WebElement allCategoriesButton;

    @FindBy(  xpath = "//a[@*='dropdown-item has_arrow d-flex align-items-center']")
    public List<WebElement> allCategoriesDropdownBasliklarList;

    @FindBy(  xpath = "(//a[@*='dropdown-item has_arrow d-flex align-items-center'])[1]")
    public WebElement allCategoriesElectronicsButonu;

    @FindBy (xpath = "//a[.='Mobile Phone']")
    public WebElement mobilePhoneButonu;

    @FindBy(  xpath = "(//*[@class='mega_metu_title'])[1]")
    public WebElement electronicsSubMenuTelephone;
    @FindBy(  xpath = "(//*[@class='mega_metu_title'])[2]")
    public WebElement electronicsSubMenuTVPictureSound;
    @FindBy(  xpath = "(//*[@class='mega_metu_title'])[3]")
    public WebElement electronicsSubmenuPhotoCamera;
    @FindBy(  xpath = "(//*[@class='mega_metu_title'])[4]")
    public WebElement electronicsSubMenuComputerTablet;
    @FindBy(  xpath = "(//*[@class='mega_metu_title'])[5]")
    public WebElement electronicsSubmenuSpecialforPlayers;
    @FindBy(  xpath = "(//*[@class='mega_metu_title'])[6]")
    public WebElement electronicsSubmenuElectronicAccessories;
    @FindBy(  xpath = "(//*[@id='filter_category_title'])[1]")
    public WebElement electronicsCategoryWidgetButton;
    @FindBy(  xpath = "(//*[@class='nav-link active'])[1]")
    public WebElement electronicsCategoryTelephoneButton;
    @FindBy(  xpath = "(//*[@class='product_widget5 style4 mb-0 style5'])[1]")
    public WebElement electronicsCategoryTelephoneProductButton;
    @FindBy(  xpath = "(//*[@class='viendor_text d-flex align-items-center'])[1]")
    public WebElement electronicsCategoryTelephoneProductText;

    @FindBy(xpath = "//*[text()='Subscribe successfully! Thanks For Subscribe.']")
    public static WebElement SubscribeMesaji;

    @FindBy(xpath = "(//a[text()='New Product Deals'])[1]")
    public WebElement newProductDeals;

    @FindBy(  xpath = "(//*[@title='Add to Cart'])[25]")
    public WebElement electronicsCategoryAddToCartIcon;
    @FindBy(  xpath = "//*[text()='Item added to your cart']")
    public WebElement electronicsCategoryAddedText;
    @FindBy(  xpath = "(//*[@class='ti-close'])[5]")
    public WebElement electronicsCategoryCloseItem;
    @FindBy(  xpath = "(//*[@class='ti-control-shuffle'])[25]")
    public WebElement electronicsCategoryCompareIcon;
    @FindBy(xpath = "//*[text()='Product added to compare list successfully']")
    public WebElement successMessage;
    @FindBy(  xpath = "(//*[@id='wishlistbtn_1373'])[1]")
    public WebElement electronicsCategoryWishListIcon;
    @FindBy(  xpath = "(//*[@title='Quick View'])[25]")
    public WebElement electronicsCategoryEyeIcon;
    @FindBy(  xpath = "//*[@id='add_to_cart_btn']")
    public WebElement addToCartButton;
    @FindBy(  xpath = "//*[@class='add_cart_modalAdded']")
    public WebElement addToCartButtonText;
    @FindBy(  xpath = "//*[@id='checked']")
    public WebElement addToCartCheckedIcon;
    @FindBy(  xpath = "//*[@id='add_to_compare_btn_modify']")
    public WebElement addToCompareTextButton;
    @FindBy(  xpath = "//*[@id='wishlist_btn']")
    public WebElement addToWishListTextButton;
    @FindBy(  xpath = "(//*[@class='title_text'])[3]")
    public WebElement moreDealsButton;

}
