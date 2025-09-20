package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RegisterPage {


    protected WebDriver driver;

    public RegisterPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    // HomePage Register button
    @FindBy(xpath = "(//*[contains(text(),'Register')])[1]")
    public WebElement registerButton;

    @FindBy(xpath = "//*[@class='amazy_login_form']")
    public WebElement sigInForm;


    @FindBy(xpath = "//*[@class='img-fluid']")
    public WebElement sigInImage;
    @FindBy(xpath = "//h4[.='Turn your ideas into reality.']")
    public WebElement turnYourIdeaTitle;

    @FindBy(xpath = "//input[@id='first_name']")
    public WebElement firstNameInputBox;
    @FindBy(xpath = "//input[@id='last_name']")
    public WebElement lastNameInputBox;
    @FindBy(xpath = "//input[@id='email']")
    public WebElement emailPhoneInputBox;
    @FindBy(xpath = "//input[@id='referral_code']")
    public WebElement referalCodeInputBox;
    @FindBy(xpath = "//input[@id='password']")
    public WebElement passwordInputBox;
    @FindBy(xpath = "//input[@id='password-confirm']")
    public WebElement passwordConfirmInputBox;

    @FindBy(xpath = "//*[@class='checkmark mr_15']")
    public WebElement policyCheckBox;
    @FindBy(xpath = "//button[text()='Sign Up']")
    public WebElement signUpButton;
    @FindBy(xpath = "(//*[@class='text-danger'])[1]")
    public WebElement firstNameFieldIsRequiredText;
    @FindBy(xpath = "//*[text()='The email field is required.']")
    public WebElement emailPhoneFieldIsRequiredText;
    @FindBy(xpath = "//*[text()='The email must be a valid email address.']") //The email must be a valid email address.
    public WebElement emailPhoneMustBeAValidText;
    @FindBy(xpath = "//*[text()='The email field must be at least 7 characters.']")
    public WebElement emailPhoneMustBeAtLeast7CharactersText;
    @FindBy(xpath = "//*[text()='The password field minimum 8 character.']")
    public WebElement passwordFieldMinumumEightCharacterText;
    @FindBy(xpath = "//*[text()='The password confirmation does not match.']")
    public WebElement passwordConfirmDoesNotMatchText;
    @FindBy(xpath = "//*[text()='//*[text()='Please agree with our policy privacy.']']")
    public WebElement termsPolicyPrivacyAgreeText;

    @FindBy(xpath = "//*[@class='toast-title']")//*[contains(text()='Success')]
    public WebElement registeredSuccessMessage;

    @FindBy(xpath = "(//*[text()='Sign In'])[1]")
    public WebElement sigInButtonAndText;


}