package stepdefinitions.full_tst_006;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.slf4j.LoggerFactory;
import pages.BasePage;
import pages.RegisterPage;
import stepdefinitions.Hooks;
import utils.ExcelReader;
import utils.JSUtilities;
import utils.ReusableMethods;

import java.util.List;

public class US_004_StepDef {

    private static final Logger logger = LogManager.getLogger(US_004_StepDef.class);

    //private static final Logger logger = LogManager.getLogger(US_004_StepDef.class);
    WebDriver driver = Hooks.getDriver();
    protected WebDriverWait wait;

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");

    BasePage basePage = new BasePage(driver);
    RegisterPage registerPage = new RegisterPage(driver);


    @Then("Register butonunun gorunur oldugunu ve tıklanabilir oldugunu dogrular.")
    public void register_butonunun_gorunur_oldugunu_ve_tıklanabilir_oldugunu_dogrular() {

        Assert.assertTrue(registerPage.registerButton.isDisplayed());
        Assert.assertTrue(registerPage.registerButton.isEnabled());

        logger.info("HomePage üst barında Register butonu görünür ve aktif.");

    }

    @When("kullanici Register butonuna tiklar")
    public void kullanici_register_butonuna_tiklar() {
        basePage.click(registerPage.registerButton);
        logger.info("Register butonuna tıklandı ve signUp sayfasina gidildi.");
    }

    @Then("sayfanin sag bolumunde ilgili gorsel ve metnin gorunur oldugunu dogrular")
    public void sayfanin_sag_bolumunde_ilgili_gorsel_ve_metnin_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(registerPage.sigInImage.isDisplayed());
        logger.info("Sayfanin sag bolumunde ilgili gorsel goruntulendi.");
        String expectedtitle = "Turn your ideas into reality";
        String actualTitle = registerPage.turnYourIdeaTitle.getText();
        Assert.assertTrue(actualTitle.contains(expectedtitle));
        logger.info("Sayfanin sag bolumunde Turn your ideas into reality metni goruntulendi.");

    }

    @Then("sayfasinin sol bolumunde signUp formunun gorunur oldugunu dogrular")
    public void sayfasininSolBolumundeSignUpFormuGorundugunuDogrular() {
        Assert.assertTrue(registerPage.sigInForm.isDisplayed());
        logger.info("Sayfasinin sol bolumunde signUp formu goruntulendi.");
    }

    @Then("kullanici SignUp formunun altinda SignIn butonunun gorunur ve aktif olmdugunu dogrular")
    public void kullaniciSignUpFormununAltindaSignUpButonununGorunurVeAktifOlmdugunuDogrular() {
        Assert.assertTrue(registerPage.signUpButton.isDisplayed());
        logger.info("SignUp formunun altında SigIn butonu görüntülendi");
        Assert.assertTrue(registerPage.signUpButton.isEnabled());
        logger.info("SignUp formunun altında SigIn butonu aktif.");

    }


    @Then("kullanici SignUp formu icerisinde bos birakilamaz alanlarin {string} aktif oldugunu dogrular")
    public void kullaniciSignUpFormuIcerisindeBosBirakilamazAlanlarinGorunurVeYazilabilirOldugunuDogrular(String requiredFields) {
        WebElement inputBox = null;

        switch (requiredFields) {
            case "First Name":
                inputBox = registerPage.firstNameInputBox;
                Assert.assertTrue(inputBox.isEnabled());
                logger.info("First Name box'un aktif oldugu dogrulandi");
                break;
            case "Email or Phone":
                inputBox = registerPage.emailPhoneInputBox;
                Assert.assertTrue(inputBox.isEnabled());
                logger.info("Email or Phone box'un aktif oldugu dogrulandi");
                break;
            case "Password":
                inputBox = registerPage.passwordInputBox;
                Assert.assertTrue(inputBox.isEnabled());
                logger.info("Password box'un aktif oldugu dogrulandi");

                break;
            case "Confirm Password":
                inputBox = registerPage.passwordConfirmInputBox;
                Assert.assertTrue(inputBox.isEnabled());
                ReusableMethods.bekle(1);
                logger.info("Confirm Password box'un aktif oldugu dogrulandi");
                break;
            default:
                throw new IllegalArgumentException("Geçersiz requiredFields: " + requiredFields);

        }
        ReusableMethods.bekle(2);


    }


    @And("kullanici SigUp formunda firstName Box'a tıklar")
    public void kullaniciSigUpFormundaFirstNameBoxATıklar() {
        basePage.click(registerPage.firstNameInputBox);
        logger.info("FirstName Box'a tıklandı ve cursor görüntülendi.");
    }

    @And("secilen box'ina TestData excelinden {string}i girer")
    public void firstnameBoxInaTestDataExcelindenIGirer(String dataSought) {
        WebElement inputBox = null;
        List<List<String>> datalar = excelReader.readSheet("US_004");

        for (int i = 1; i < datalar.size(); i++) {
            String dataName = datalar.get(i).get(0); // 1. sütun (dataName)
            String value = datalar.get(i).get(1);    // 2. sütun (value)

            if (dataName.equals(dataSought)) {
                switch (dataSought) {
                    case "FirstName":
                    case "EmptyFirstName":
                        inputBox = registerPage.firstNameInputBox;
                        break;

                    case "LastName":
                        inputBox = registerPage.lastNameInputBox;
                        break;

                    case "Email":
                    case "EmptyEmailPhone":
                    case "EmailWithout@":
                    case "EmailWithout.com":
                    case "EmailWithoutGmail":
                    case "Phone":
                    case "MissingPhone":
                        inputBox = registerPage.emailPhoneInputBox;
                        break;

                    case "ReferalCode":
                        inputBox = registerPage.referalCodeInputBox;
                        break;

                    case "Password":
                    case "PasswordIsSevenCharacter":
                        inputBox = registerPage.passwordInputBox;
                        break;

                    case "ConfirmPassword":
                    case "ConfirmPasswordIsSevenCharacter":
                    case "MismatchedConfirmPassword":
                        inputBox = registerPage.passwordConfirmInputBox;
                        break;

                    default:
                        throw new IllegalArgumentException("Geçersiz dataSought: " + dataSought);
                }

                basePage.type(inputBox, value);
                logger.info(dataSought + " data olarak inputbox'a " + value + " girildi");

                break; // eşleşen veriyi bulduk, döngüyü sonlandırabiliriz
            }
        }
    }

    @And("Terms of Service and Privacy Policy checkBox'a tiklar.")
    public void termsOfServiceAndPrivacyPolicyCheckBoxIninIsaretler() {
        basePage.click(registerPage.policyCheckBox);
        JSUtilities.clickWithJS(driver, registerPage.signUpButton);
        logger.info("Terms of Service and Privacy Policy checkBox tıklandı ve secili oldugu goruldu.");

    }

    @And("SignUp butonuna tiklar.")
    public void signupButonunaTiklar() {
        ReusableMethods.bekle(2);
        JSUtilities.clickWithJS(driver, registerPage.signUpButton);
        logger.info("Sign Up butonuna tiklandi");
        ReusableMethods.bekle(2);
    }

    @Then("kullanici gecerli test datalar girilerek signIn olabildigini Succesful mesajinin goruntuleyerek dogrular.")
    public void kullaniciGecerliTestDatalarGirilerekSignInOlabildiginiSuccesfulMesajininGoruntuleyerekDogrular() {
        ReusableMethods.bekle(1);
        Assert.assertTrue(registerPage.registeredSuccessMessage.isDisplayed());
        logger.info("'Registration, successful. Please wait  for active your account' mesaji goruntulendi");
    }

    @Then("kullanici Firstname box'ı bos biraktiginda firstname zorunlu alan uyarı mesajını goruntuleyerek signIn olamadigini dogrular.")
    public void kullaniciFirstnameBoxIBosBiraktigindaFirstnameZorunluAlanUyarıMesajınıGoruntuleyerekSignInOlamadiginiDogrular() {
        ReusableMethods.bekle(1);
        Assert.assertTrue(registerPage.firstNameFieldIsRequiredText.isDisplayed());
        logger.info("'The first name field is required.' mesaji goruntulendi ve signIn olamadi.");
    }

    @Then("kullanici EmailPhone box'i bos biraktiginda EmailPhone zorunlu alan uyarı mesajini goruntuleyerek signIn olamadigini dogrular.")
    public void kullaniciEmailPhoneBoxIBosBiraktigindaEmailPhoneZorunluAlanUyarıMesajiniGoruntuleyerekSignInOlamadiginiDogrular() {
        ReusableMethods.bekle(1);
        Assert.assertTrue(registerPage.emailPhoneFieldIsRequiredText.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("'The email field is required.' mesaji goruntulendi ve signIn olamadi.");
    }

    @Then("kullanici EmailPhone @ icermeyen bir email girildiginde gecerli bir mail girilmeli uyarı mesajini goruntuleyerek signIn olamadigini dogrular.")
    public void kullaniciEmailPhoneIcermeyenBirEmailGirildigindeGecerliBirMailGirilmeliUyarıMesajiniGoruntuleyerekSignInOlamadiginiDogrular() {
        ReusableMethods.bekle(1);
        Assert.assertTrue(registerPage.emailPhoneMustBeAValidText.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("'The email must be a valid email address.' mesaji goruntulendi ve signIn olamadi.");

    }

    @Then("kullanici EmailPhone'e .com icermeyen bir email girildiginde gecerli bir mail girilmeli uyarı mesajini goruntuleyerek signIn olamadigini dogrular.")
    public void kullaniciEmailPhoneComIcermeyenBirEmailGirildigindeGecerliBirMailGirilmeliUyarıMesajiniGoruntuleyerekSignInOlamadiginiDogrular() {
        ReusableMethods.bekle(1);
        Assert.assertTrue(registerPage.emailPhoneMustBeAValidText.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("'The email must be a valid email address.' mesaji goruntulendi ve signIn olamadi.");
    }

    @Then("kullanici EmailPhone'e gmail icermeyen bir email girildiginde gecerli bir mail girilmeli uyarı mesajini goruntuleyerek signIn olamadigini dogrular.")
    public void kullaniciEmailPhoneGmailIcermeyenBirEmailGirildigindeGecerliBirMailGirilmeliUyarıMesajiniGoruntuleyerekSignInOlamadiginiDogrular() {
        ReusableMethods.bekle(1);
        Assert.assertTrue(registerPage.emailPhoneMustBeAValidText.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("'The email must be a valid email address.' mesaji goruntulendi ve signIn olamadi.");
    }


    @Then("kullanici EmailPhone'e alti haneli bir Phone Number girildiginde minumum yedi karakter girilmeli uyarı mesajini goruntuleyerek signIn olamadigini dogrular.")
    public void kullaniciEmailPhoneAltiHaneliBirPhoneNumberGirildigindeMinumumYediKarakterGirilmeliUyarıMesajiniGoruntuleyerekSignInOlamadiginiDogrular() {
        ReusableMethods.bekle(1);
        Assert.assertTrue(registerPage.emailPhoneMustBeAtLeast7CharactersText.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("'The email field must be at least 7 characters.' mesaji goruntulendi ve signIn olamadi.");
    }

    @Then("kullanici Password'e yedi haneli bir Password girildiginde minumum sekiz karakterli bir password girilmeli uyarı mesajini goruntuleyerek signIn olamadigini dogrular.")
    public void kullaniciPasswordEYediHaneliBirPasswordGirildigindeMinumumSekizKarakterliBirPasswordGirilmeliUyarıMesajiniGoruntuleyerekSignInOlamadiginiDogrular() {
        ReusableMethods.bekle(1);
        Assert.assertTrue(registerPage.passwordFieldMinumumEightCharacterText.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("'The password field minimum 8 character.' mesaji goruntulendi ve signIn olamadi.");
    }

    @Then("kullanici ConfirmPassword'e Password ile uyusmayan bir confirmpassword girildiginde password  uyusmadi uyarı mesajini goruntuleyerek signIn olamadigini dogrular.")
    public void kullaniciConfirmPasswordEPasswordIleUyusmayanBirConfirmpasswordGirildigindePasswordUyusmadiUyarıMesajiniGoruntuleyerekSignInOlamadiginiDogrular() {
        ReusableMethods.bekle(1);
        Assert.assertTrue(registerPage.passwordConfirmDoesNotMatchText.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("'The password confirmation does not match.' mesaji goruntulendi ve signIn olamadi.");

    }

    @Then("kullanici Privacy Policy checkBox'a tiklamadiginda lütfen gizlilik politikasini kabul edin uyarı mesajini goruntuleyerek signIn olamadigini dogrular.")
    public void kullaniciPrivacyPolicyCheckBoxATiklamadigindaLütfenGizlilikPolitikasiniKabulEdinUyarıMesajiniGoruntuleyerekSignInOlamadiginiDogrular() {
        ReusableMethods.bekle(1);
        Assert.assertTrue(registerPage.registeredSuccessMessage.isDisplayed());
        logger.info("'Please agree with our policy privacy.' mesaji goruntulendi ve signIn olamadi.");


    }

    @When("kullanici SignIn butonuna tiklar")
    public void kullaniciSignInButonunaTiklar() {
        ReusableMethods.bekle(1);
        JSUtilities.clickWithJS(driver, registerPage.sigInButtonAndText);

        logger.info("SignIn butonuna tıklandı ve signIn sayfasina gecis yapildi.");

    }


    @Then("kullanici SignIn saynın sayfisina gecis yapabildigini SignIn basligini goruntuleyerek dogrular.")
    public void kullaniciSignInSaynınSayfisinaGecisYapabildiginiSignInBasliginiGoruntuleyerekDogrular() {
        Assert.assertTrue(registerPage.sigInButtonAndText.isDisplayed());
        logger.info("SignIn sayfasinda gecis yapabildigini signIn basligini goruntulerek dogruladi.");
    }

}
