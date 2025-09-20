package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AdminDashboardPage {

    protected WebDriver driver;

    public AdminDashboardPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//*[@class='user_avatar_div']")
    public WebElement ProfilIkon;

    @FindBy(xpath = "//div[@class='profile_info_iner']")
    public WebElement ProfileInfo;

    @FindBy(xpath = "//*[@class='log_out']")
    public WebElement LogoutButton;

    @FindBy(xpath = "//*[.='My Profile']")
    public WebElement MyProfileButton;

    @FindBy (xpath = "//*[.='Basic Info']")
    public WebElement AdminInfoText;

    @FindBy(xpath = "(//*[@class='primary_input_label'])[1]")
    public WebElement FirstNameText;

    @FindBy(xpath = "(//*[@class='primary_input_label'])[2]")
    public WebElement LastNameText;

    @FindBy(xpath = "(//*[@class='primary_input_label'])[3]")
    public WebElement EmailAddressText;

    @FindBy(xpath = "(//*[@class='primary_input_label'])[4]")
    public WebElement PhoneNumberText;

    @FindBy (xpath = "(//*[@class='primary_input_label'])[5]")
    public WebElement DateofBirth ;

    @FindBy(xpath = "(//*[@class='primary_input_label'])[6]")
    public WebElement Avatar;

    @FindBy(xpath = "(//*[@class='primary_input_label'])[7]")
    public WebElement Description;

    @FindBy(xpath = "//*[@class='primary-btn semi_large2 fix-gr-bg']")
    public WebElement UpdateButton;

    @FindBy(xpath = "//div[@class='toast toast-error']")
    public WebElement ErrorText;

    @FindBy(xpath = "//*[.='Minimum 10 digits required on phone number']")
    public WebElement BugUpdateErrorText;

    @FindBy(xpath = "//*[@class='primary_input_field first_name']")
    public WebElement FirstNameButton;

    @FindBy(xpath = "//*[@class='primary_input_field last_name']")
    public WebElement  LastNameButton;

    @FindBy(xpath = "//*[@class='primary_input_field email_address']")
    public WebElement EmailAddressButton;

    @FindBy(xpath = "//*[@class='primary_input_field phone']")
    public WebElement PhoneButton;

    @FindBy(xpath = "//*[@class='primary_input_field primary-input date form-control']")
    public WebElement DateButton;

    @FindBy(xpath = "//*[@class='primary_textarea height_112 description']")
    public WebElement DescriptionButton;

    @FindBy(xpath = "(//*[@class='primary_input_field'])[4]")
    public WebElement AddressNameButton;

    @FindBy(xpath = "(//*[@class='primary_input_field'])[5]")
    public WebElement AdressEmailButon;

    @FindBy(xpath = "(//*[@class='primary_input_field'])[6]")
    public WebElement AdressNumberButton;

    @FindBy(xpath = "(//*[@class='primary_input_field'])[7]")
    public WebElement AdressAdressButton;

    @FindBy(xpath = "(//*[@class='primary_input_field'])[8]")
    public WebElement AdressPostaCode;

    @FindBy(xpath = "(//div[@class='nice-select form-control primary_select'])[1]")
    public WebElement CountryButton;

    @FindBy(xpath = "(//div[@class='nice-select form-control primary_select'])[2]")
    public WebElement StateButton;

    @FindBy(xpath = "(//div[@class='nice-select form-control primary_select'])[3]")
    public WebElement CityButton;

    @FindBy(xpath = "(//*[@type='submit'])[2]")
    public WebElement SaveButtonu;

    @FindBy(xpath = "//*[.='Something Went Wrong!']")
    public WebElement AddresWrongMessageText;

    @FindBy(xpath = "//div[@class='toast-message']")
    public WebElement AddAddressConfirmationMessage;

    @FindBy(xpath = "//a[@class='primary-btn radius_30px mr-10 fix-gr-bg edit_address']")
    public WebElement NewAddressEditText;

    @FindBy(xpath = "(//span[@class='text-danger'])[16]")
    public WebElement AddressBosAlanHataMesaji;

    @FindBy(xpath = "(//div[@class='d-block mt-10'])[5]")
    public WebElement TotalOrder;

    @FindBy(xpath = "//*[.='Updated successfully!']")
    public WebElement BasicInfoUpdatedText;

    @FindBy(xpath = "//*[@class='primary-btn radius_30px mr-10 fix-gr-bg add_new_address']")
    public WebElement AddNewAddressText;

    @FindBy(xpath = "(//*[@class='sorting_asc'])[1]")
    public WebElement AddressFullNameText;
    //
    @FindBy(xpath = "(//*[@class='sorting_asc'])[1]")
    public WebElement AddressAddressNameText;

    @FindBy(xpath = "//*[@class='sorting_desc']")
    public WebElement AddressRegionText;

    @FindBy(xpath = "(//*[@class='sorting'])[3]")
    public WebElement AddressEmailText;

    @FindBy(xpath = "(//*[@class='sorting'])[4]")
    public WebElement AddressPhoneNumberText;

    @FindBy(xpath = "(//*[@class='mb-0 mr-30 mb_xs_15px mb_sm_20px'])[1]")
    public WebElement BasicInfoText;


    @FindBy(xpath = "//*[@class='mesaged_send_date']")
    public WebElement SuccessExitButton;


    @FindBy(xpath = "//*[@class='nav-link active']")
    public WebElement AddressButton;


    @FindBy(xpath = "//*[text()='Code Copied Successfully.']")
    public WebElement successMessage;



    @FindBy(xpath = "//*[text()='Total Product']")
    public WebElement  TotalProduct;

    @FindBy(xpath = "//*[text()='Total Customer']")
    public WebElement  TotalCustomer;

    @FindBy(xpath = "(//*[text()='Visitor'])[2]")
    public WebElement  Visitor;

    @FindBy(xpath = "//*[text()='Total Pending Order']")
    public WebElement  TotalPendingOrder;

    @FindBy(xpath = "//*[text()='Total Completed Order']")
    public WebElement  TotalCompletedOrder;

    @FindBy(xpath = "(//*[text()='Total Sale'])[1]")
    public static WebElement  TotalSale;

    @FindBy(xpath = "//*[text()='Total Review']")
    public static WebElement  TotalReview;

    @FindBy(xpath = "//*[text()='Today Revenue']")
    public WebElement  TotalRevenue;

    @FindBy(xpath = "//*[text()='Active Customer']")
    public WebElement  ActiveCustomer;

    @FindBy(xpath = "//*[text()='Total Subscriber']")
    public WebElement  TotalSubscriber;

    @FindBy(xpath = "//*[text()='Website']")
    public static WebElement  Website;

    @FindBy(xpath = "//*[text()='Manage Seller']")
    public static WebElement  ManageSeller;

    @FindBy(xpath = "//*[text()='Seller List']")
    public static WebElement  SellerList;

    @FindBy(xpath = "//*[text()='Today']")
    public static WebElement  Today;

    @FindBy(xpath = "//*[text()='This Week']")
    public static WebElement  ThisWeek;

    @FindBy(xpath = "//*[text()='This Month']")
    public static WebElement  ThisMonth;

    @FindBy(xpath = "//*[text()='This Year']")
    public static WebElement  ThisYear;

    @FindBy(xpath = "(//*[@class='gradient-color2'])[2]")
    public static WebElement  TotalOrderSayi;

    @FindBy(xpath = "//*[@class='gradient-color2 total_order']")
    public static WebElement  ThisMonthTotalOrderSayi;

    @FindBy(xpath = "//*[@class='gradient-color2 total_visitors']")
    public static WebElement  ThisYearSayi;

    @FindBy(xpath = "//*[text()='These credentials do not match our records.']")
    public static WebElement  HataliLoginMesaji;

    @FindBy(xpath = "(//*[text()='Pending Orders'])[2]")
    public WebElement pendingOrderTitle;

    @FindBy(xpath = "//h3[normalize-space()='Total Order']")
    public WebElement totalOrderBahadir;



    @FindBy(xpath = "(//*[@class='text-danger'])[2]")
    public WebElement FirstNameFieldIsRequired;

    @FindBy(xpath = "(//*[@class='text-danger'])[5]")
    public WebElement EmailFieldIsRequired;

    @FindBy(xpath = "(//*[@class='text-danger'])[7]")
    public WebElement PhoneFieldIsRequired;

    @FindBy(xpath = "(//*[@class='text-danger'])[9]")
    public WebElement DateFieldIsRequired;
    @FindBy(xpath = "//*[@id='profile_pic']")
    public static WebElement  Profilresmi;

    @FindBy(xpath = "//*[text()='See your growth and get consulting support!']")
    public static WebElement  AdminSayfasındaOldugunuDogrulama;
    @FindBy(xpath = "//*[text()='Seller Setting']")
    public static WebElement  SellerSetting;

    @FindBy(xpath = "(//*[.='Select from options'])[2]")
    public WebElement CountrySelectOptions;


    @FindBy(xpath = "(//*[.='Select from options'])[4]")
    public WebElement StateSelectOptions;

    @FindBy(xpath = "(//*[@class='primary_input_field'])[8]")
    public WebElement AddressPostalCode;

    @FindBy(xpath = "//*[@class='primary-btn radius_30px mr-10 fix-gr-bg edit_address']")
    public WebElement AddressEditButon;

    @FindBy(xpath = "//*[@class='primary-btn semi_large2 fix-gr-bg float-none delete_address_btn']")
    public WebElement AddressDeleteButon;

    @FindBy(id = "dataDeleteBtn")
    public WebElement OnayDeleteButton;

    @FindBy(xpath = "//*[.='Deleted successfully!']")
    public WebElement DeleteMessage;

    @FindBy(xpath = "(//*[@class='nav-link'])[1]")
    public WebElement MyProfileAddressButton;

    @FindBy(xpath = "(//*[@class='mb-0 mr-30 mb_xs_15px mb_sm_20px'])[3]")
    public WebElement AddressAdresBasligi;

    @FindBy(xpath = "(//*[text()='Address'])[1]")
    public WebElement yeniAddressButton;

    @FindBy(xpath = "(//input[@type='email'])[2]")
    public WebElement yeniAddressEmailButton;

    @FindBy(xpath = "(//*[@class='nice-select-search'])[4]")
    public WebElement SelectCitySearch;

    @FindBy(xpath = "(//*[text()='Albany'])[2]")
    public WebElement AlbanyCity;



}
