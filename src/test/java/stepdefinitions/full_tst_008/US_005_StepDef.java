package stepdefinitions.full_tst_008;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import pages.CustomerDashboardPage;
import pages.LoginPage;
import utils.ExcelReader;
import utils.JSUtilities;
import utils.ReusableMethods;

import java.util.List;

public class US_005_StepDef {

    private static final Logger logger = LogManager.getLogger(US_005_StepDef.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    BasePage basePage = new BasePage(driver);

    LoginPage loginPage = new LoginPage(driver);
    CustomerDashboardPage customerDashboardPage = new CustomerDashboardPage(driver);


    @When("Kullanici ana sayfada Login butonuna gorur ve tiklar ve Sign In sayfasina gider")
    public void kullanici_ana_sayfada_login_butonuna_basar_ve_sign_ın_sayfasina_gider() {
        loginPage.loginButtonHomePage.click();
        logger.info("Login sayfasina gidildi");
        Assert.assertTrue(loginPage.SignInText.isDisplayed());
        logger.info("Login sayfasinda oldugunu Sign In yazisiyla dogruladi");
        ReusableMethods.bekle(3);

    }

    @Then("Login butonu aktif oldugunu Sign In yazisiyla dogrular.")
    public void login_butonu_aktif_oldugunu_Sign_In_yayisiyla_dogrular() {

        Assert.assertTrue(loginPage.SignInText.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Login butonuna aktif oldugunu Sign In yazisiyla dogruladi ");

    }

    @Then("Login sayfasinin dogru yüklendigini Sign In basligiyla görür ve dogrular")
    public void login_sayfasinin_dogru_yüklendigini_sign_ın_basligiyla_görür_ve_dogrular() {
        Assert.assertTrue(loginPage.SignInText.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Login sayfasinin dogru yuklendigini Sign In basligiyla dogruladi ");

    }

    @Then("Login sayfasinin sag bolumunde bir fotograf gorunur oldugunu dogrular")
    public void login_sayfasinin_sag_bolumunde_bir_fotograf_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(loginPage.Photograph.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Login sayfasinin sag bolumunde fotografi gordu ve dogruladi");

    }

    @Then("Login sayfasinin sag bolumunde Turn your ideas into reality yazisini oldugunu dogrular")
    public void login_sayfasinin_sag_bolumunde_turn_your_ideas_into_reality_yazisini_oldugunu_dogrular() {
        Assert.assertTrue(loginPage.TurnYourIdeasIntoRealityText.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Login sayfasinda Turn your ideas into reality yazisini gordu ve dogruladi ");

    }

    @Then("Sign In formunun görüntüler ve görünür oldugunu dogrular")
    public void sign_ın_formunun_görüntüler_ve_görünür_oldugunu_dogrular() {
        Assert.assertTrue(loginPage.SignInText.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Sign In formunu dogru goruntuledi Sign In basligiyla dogruladi ");


    }

    @Then("Kullanici gecerli email ve sifresini  girer")
    public void kullanici_gecerli_email_ve_sifresini_girer() {
        List<List<String>> data = excelReader.readSheet("Kullanıcı Info");
        String email = data.get(9).get(0);
        String password = data.get(9).get(1);

        loginPage.emailTextBox.click();
        loginPage.emailTextBox.sendKeys(email);
        ReusableMethods.bekle(2);

        loginPage.passwordTextBox.click();
        loginPage.passwordTextBox.sendKeys(password);
        ReusableMethods.bekle(2);

    }

    @Then("Sign In butonuna tiklar ve aktif oldugunu logout butonuyla dogrular")
    public void sign_ın_butonuna_tiklar_ve_aktif_oldugunu_dogrular() {
        loginPage.signInButton.click();
        logger.info("Sign In butonu tikladi");
        Assert.assertTrue(customerDashboardPage.LogoutButton.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Sign In butonun aktif oldugunu logout butonuyla dogruladi");

    }

    @Then("Kullanici dashboard sayfasina guvenli giris yapildi mesaji görür ve test eder")
    public void kullanici_dashboard_sayfasina_basariyla_giris_yaptigi_mesaji_görür_ve_test_eder() {
        Assert.assertTrue(loginPage.SuccessText.isDisplayed());
        ReusableMethods.bekle(4);
        logger.info("Kullanici dashboard sayfasinda guvenli giris yapildi mesajini test etti");

    }

    @Then("Kullanici Remember Me kutusunu secilebildigini dogrular ve tiklar")
    public void kullanici_remember_me_kutusunu_secilebildigini_dogrular_ve_tiklar() {
        Assert.assertTrue(loginPage.RememberMeText.isDisplayed());
        ReusableMethods.bekle(2);
        logger.info("Kullanici Remember Me kutusunu gördü");
        basePage.click(loginPage.RememberMeText);
        ReusableMethods.bekle(3);
        logger.info("Kullanici Remember Me kutusunu tikladi");


    }

    @Then("Kullanici Forgot Password yazisini gordugunu dogrular")
    public void kullanici_forgot_password_yazisini_gordugunu_dogrular() {
        Assert.assertTrue(loginPage.ForgotPasswordText.isDisplayed());
        JSUtilities.scrollToElement(driver, loginPage.RememberMeText);
        logger.info("Kullanici Forgot Password yazisini gordugunu dogruladi");

    }

    @Then("Click Here butonuna tiklayarak  Forgot Password sayfasina gecis yapilabildigini Send Link butonuyla dogrular")
    public void click_here_butonuna_tiklayarak_forgot_password_sayfasina_gecis_yapilabildigini_send_link_butonuyla_dogrular() {
        JSUtilities.scrollToElement(driver, loginPage.ClickHere);
        basePage.click(loginPage.ClickHere);
        logger.info("Click Here butonuna tikladi");

        Assert.assertTrue(loginPage.SendLink.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Forgot Password sayfasina gecis yaptigini Send Link butonuyla dogruladi");

    }

    @Then("Kullanici Login sayfasinda Sing Up butonuna tiklayarak Register sayfasinda oldugunu" +
            " Sign Up basligiyla gecis yaptigini dogrular")
    public void kullanici_login_sayfasinda_sing_up_a_butonuna_tiklayarak_sign_up_basligiyla_gecis_yaptigini_dogrular() {

        JSUtilities.scrollToElement(driver, loginPage.SignUp);
        Assert.assertTrue(loginPage.SignUpText.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Register sayfasinda oldugunu Sign Up basligiyla giris yaptigini dogruladi");

    }

    @When("Kullanici Email alanina gecersiz bir email girer")
    public void kullanici_email_alanina_gecersiz_bir_email_girer() {

        List<List<String>> data = excelReader.readSheet("Gecersiz Kullanici Info");
        String email = data.get(1).get(0);
        loginPage.emailTextBox.click();
        loginPage.emailTextBox.sendKeys(email);
        ReusableMethods.bekle(5);
        logger.info("Kullanici gecersiz email girdi");

    }

    @When("Kullanici Şifre alanina gecersiz bir sifre girer")
    public void kullanici_şifre_alanina_gecersiz_bir_sifre_girer() {
        List<List<String>> data = excelReader.readSheet("Gecersiz Kullanici Info");
        String password = data.get(1).get(1);
        loginPage.passwordTextBox.click();
        loginPage.passwordTextBox.sendKeys(password);
        ReusableMethods.bekle(5);
        logger.info("Kullanici sifre alanina gecersiz bir sifre girdi");

    }

    @When("Sign In butonuna tiklar")
    public void sign_ın_butonuna_tiklar() {
        basePage.click(loginPage.signInButton);
        logger.info("Kullanici Sign In butonuna tikladi");

    }

    @Then("Kullanıcı geçersiz bilgilerle giriş yaptığı için uyarı mesajı alır ve doğrular")
    public void kullanıcı_geçersiz_bilgilerle_giriş_yaptığı_için_uyarı_mesajı_alır_ve_doğrular() {
        Assert.assertTrue(loginPage.ErrorMessageText.isDisplayed());
        ReusableMethods.bekle(5);
        logger.info("Kullanici gecersiz bilgilerle giris yaptigi icin uyari mesaji aldi");


    }

    @When("Kullanici Email alanini bos birakir")
    public void kullanici_email_alanini_bos_birakir() {
        List<List<String>> data = excelReader.readSheet("Gecersiz Kullanici Info");
        String email = data.get(2).get(0);
        String password = data.get(2).get(1);
        loginPage.emailTextBox.click();
        loginPage.emailTextBox.clear();
        loginPage.passwordTextBox.sendKeys(password);
        ReusableMethods.bekle(5);
        logger.info("Kullanici email alanini bos birakti");


    }

    @Then("Kullanici Email alani bos biraktigi icin uyari mesaji alir ve dogrular")
    public void kullanici_email_alani_icin_bos_biraktigi_uyari_mesaji_alir_ve_dogrular() {
        Assert.assertTrue(loginPage.RequiredFieldEmailText.isDisplayed());
        ReusableMethods.bekle(5);
        logger.info("Kullanici email alani icin uyari mesaji aldi");

    }

    @When("Kullanici Sifre alanini bos birakir")
    public void kullanici_sifre_alanini_bos_birakir() {
        List<List<String>> data = excelReader.readSheet("Gecersiz Kullanici Info");
        String email = data.get(3).get(0);
        loginPage.emailTextBox.click();
        loginPage.emailTextBox.sendKeys(email);
        loginPage.passwordTextBox.click();
        loginPage.passwordTextBox.clear();
        ReusableMethods.bekle(5);
        logger.info("Kullanici sifre alanini bos birakti");


    }

    @Then("Kullanici Sifre alani bos biraktigi icin uyari mesaji alir ve dogrular")
    public void kullanici_sifre_alani_bos_biraktigi_icin_uyari_mesaji_alir_ve_dogrular() {
        Assert.assertTrue(loginPage.RequiredFieldPasswordText.isDisplayed());
        ReusableMethods.bekle(5);
        logger.info("Kullanici sifre alani icin biraktigi icin uyari mesaj aldi");

    }

    @When("kullanici login sayfasinda gecerli email ve sifresiyle giris yapar")
    public void kullanici_login_sayfasinda_gecerli_email_ve_sifresiyle_giris_yapar() {
        List<List<String>> data = excelReader.readSheet("Kullanıcı Info");
        String email = data.get(9).get(0);
        String password = data.get(9).get(1);

        loginPage.emailTextBox.click();
        loginPage.emailTextBox.sendKeys(email);
        ReusableMethods.bekle(2);
        logger.info("Kullanici gecerli mail ile giris yapti");

        loginPage.passwordTextBox.click();
        loginPage.passwordTextBox.sendKeys(password);
        ReusableMethods.bekle(2);
        logger.info("Kullanici gecerli sifreyle giris yapti");

        loginPage.signInButton.click();

    }

    @Then("Kullanici Dashboard sayfasina basarili bir sekilde giris yaptigini basarili giris yapildi mesajiyla dogrular")
    public void kullanici_dashboard_sayfasina_basarili_bir_sekilde_giris_yaptigini_basarili_giris_yapildi_mesajiyla_dogrular() {

        Assert.assertTrue(loginPage.SuccessText.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Kullanici dashboard sayfasinda basarili bir sekilde giris yapildi mesajini dogruladi");

    }

    @Then("Kullanici ismini gorur ve Dashboard sayfasinda oldugunu dogrular")
    public void kullanici_ismini_gorur_ve_dashboard_sayfasinda_oldugunu_dogrular() {
        Assert.assertTrue(customerDashboardPage.CustomerName.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Kullani");

    }

    @Then("Kullanici logout butonuyla guvenli bir sekilde cikis yapar ve dogrular")
    public void kullanici_logout_butonuyla_guvenli_bir_sekilde_cikis_yapar_ve_dogrular() {
        customerDashboardPage.LogoutButton.click();
        logger.info("Kullanici logout'a basti");
        Assert.assertTrue(customerDashboardPage.LogoutExitText.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Kullanici guvenli bir sekilde cikis yapti ve dogrulati");

    }


}
