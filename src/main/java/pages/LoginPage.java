package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {

    protected WebDriver driver;

    public LoginPage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver,this);
    }

    //anasayfanın locate'i
    @FindBy(xpath = "(//*[text()='Login'])[1]")
    public WebElement loginButtonHomePage;

    @FindBy(xpath = "//input[@id='text']")
    public WebElement emailTextBox;

    @FindBy(xpath = "//input[@id='password']")
    public WebElement passwordTextBox;

    @FindBy(xpath = "//button[@id='sign_in_btn']")
    public WebElement signInButton;


    @FindBy(xpath = "//*[@class='img-fluid']")
    public WebElement Photograph;

    @FindBy(xpath = "//*[.='Turn your ideas into reality..']")
    public WebElement TurnYourIdeasIntoRealityText;


    @FindBy(xpath = "//span[@class='checkmark mr_15']")
    public WebElement RememberMeBox;

    @FindBy(xpath = "//*[.='Remember me']")
    public WebElement RememberMeText;

    @FindBy(id = "sign_in_btn")
    public WebElement SignInButon;

    @FindBy(xpath = "(//*[@class='sign_up_text'])[1]")
    public WebElement ForgotPasswordText;

    @FindBy(xpath = "//a[.='Click Here']")
    public WebElement ClickHere;

    @FindBy(xpath = "(//*[@class='sign_up_text'])[2]")
    public WebElement DontHaveAnAccountText;

    @FindBy(xpath = "//a[.='Sign Up']")
    public WebElement SignUp;

    @FindBy(xpath = "(//*[.='Sign Up'])[1]")
    public  WebElement SignUpText;

    @FindBy(xpath = "//*[.='These credentials do not match our records.']")
    public WebElement ErrorMessageText;

    @FindBy(xpath = "//*[.='The email or phone field is required.']")
    public WebElement RequiredFieldEmailText;

    @FindBy(xpath = "//*[.='The password field is required.']")
    public WebElement RequiredFieldPasswordText;

    @FindBy(xpath = "(//a[.='Dashboard'])[1]")
    public WebElement DashboardText;

    @FindBy(xpath = "//*[.='Logged In Successfully!']")
    public WebElement SuccessText;

    @FindBy(xpath = "//*[@class='amaz_primary_btn style2 radius_5px  w-100 text-uppercase  text-center mb_25']")
    public WebElement SendLink;

    @FindBy(xpath = "(//*[.='Sign In'])[1]")
    public WebElement SignInText;







}
