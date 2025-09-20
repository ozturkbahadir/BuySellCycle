package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

import java.util.List;


public class MyAccountPage extends BasePage {


    public MyAccountPage(WebDriver driver){
    super(driver);
}
    @FindBy(xpath = "(//a[@class='position-relative d-flex align-items-center'])[7]")
    public WebElement myAccountBox;

        //myaccount bolumunde bulunan basıcInfo button locateleri;

    @FindBy(xpath = "//label[@class='primary-btn small fix-gr-bg']")
    public WebElement browseButton;

    @FindBy(xpath = "//*[@placeholder='kediFoto.jpg']")
    public WebElement photoButton;

    @FindBy(xpath = "//*[@id='first_name']")
    public WebElement firstNameButton;

    @FindBy(xpath = "//*[@id='last_name']")
    public WebElement lastNameButton;

    @FindBy(xpath = "//*[@id='email']")
    public WebElement emailButton;

    @FindBy(xpath = "//*[@id='phone']")
    public WebElement phoneButton;

    @FindBy(xpath = "//*[@id='start_datepicker']")
    public WebElement dateOfBirthButton;

    @FindBy(xpath = "//*[@id='textarea']")
    public WebElement descriptionButton;

    @FindBy(xpath = "//*[@id='update_info']")
    public WebElement upDateNowButton;

    @FindBy(xpath = "//span[@class='text-danger']")
    public List<WebElement> errorMessages;


    //changePassword bolum locateleri;

    @FindBy(xpath = "(//li[@class='nav-item'])[2]")
    public WebElement changePasswordButton;

    @FindBy(xpath = "//*[@name='current_password']")
    public WebElement currenttPasswordButton;

    @FindBy(xpath = "//input[@id='newPass']")
    public WebElement newPasswordButton;

    @FindBy(xpath = "//*[@id='rePass']")
    public WebElement ReEnterNewPasswordButton;

    @FindBy(xpath = "//*[@class='amaz_primary_btn style2 rounded-0  text-uppercase  text-center min_200 change_password']")
    public WebElement changeUpdateNowButton;

    //Adress bolum locateleri;

    @FindBy(xpath = "//*[@id='Address-tab']")
    public WebElement adressButton;

    @FindBy(xpath = "//div[@class='tab-pane fade active show']")
    public WebElement userInfo;

    @FindBy(xpath = "//*[@id='address_name']")
    public WebElement nameButton;

    @FindBy(xpath = "//*[@id='Email_Address1']")
    public WebElement adressEmailButton;

    @FindBy(xpath = "//*[@id='customer_phn']")
    public WebElement adresPhoneNumberButton;

    @FindBy(xpath = "(//div[@class='nice-select theme_select style2 wide'])[3]")
    public WebElement adrescountryButton;

    @FindBy(xpath = "(//input[@class='nice-select-search'])[5]")
    public WebElement adrescountrySearchButton;

    @FindBy(xpath = "(//div[@class='nice-select theme_select style2 wide'])[4]")
    public WebElement adresStateButton;

    @FindBy(xpath = "(//input[@class='nice-select-search'])[6]")
    public WebElement adresStateSearchButton;

    @FindBy(xpath = "(//div[@class='nice-select theme_select style2 wide'])[5]")
    public WebElement adresCityButton;

    @FindBy(xpath = "(//input[@class='nice-select-search'])[7]")
    public WebElement adresCitySearchButton;

    @FindBy(xpath = "//*[@placeholder='Postal code']")
    public WebElement adresPostalCodeButton;

    @FindBy(xpath = "//*[@id='address']]")
    public WebElement streetAdresButton;

    @FindBy(xpath = "//*[@class='tab-pane fade active show']")
    public WebElement AdresInfoButton;

    @FindBy(xpath = "//[@class='add_new_address amaz_primary_btn style2 rounded-0 text-uppercase text-center min_200']")
    public WebElement addNewAdresButton;

    @FindBy(xpath = "(//button[@class='amaz_primary_btn style2 radius_5px w-100 text-center  text-uppercase  text-center min_200'])[1]")
    public WebElement adresCreateButton;

    @FindBy(xpath = "(//span[@class='font_14 f_w_400 mute_text text-nowrap'])[5]") // orijınal projeye ekle
    public WebElement Addlist;




}
