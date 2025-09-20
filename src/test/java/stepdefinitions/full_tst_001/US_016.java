package stepdefinitions.full_tst_001;

import com.github.javafaker.Faker;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import pages.HomePage;

import utils.JSUtilities;



import static pages.HomePage.subscriptionEmailPart;

public class US_016 {

    private static final Logger logger = LogManager.getLogger(US_016.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;

        HomePage homePage=new HomePage(driver);


    @When("Footer bölümüne dogru ekran asagı kaydırılır")
    public void footer_bölümüne_dogru_ekran_asagı_kaydırılır() {

        JSUtilities.scrollToElement(driver, homePage.Aboutus);
        logger.info("Sayfa aşağı indi.");


    }
    @Then("Gecerli bir e-mail adresi girilir.")
    public void gecerli_bir_e_mail_adresi_girilir() {
        subscriptionEmailPart.click();
        logger.info("Subscribe kısmında bulunan e-maile tıklar.");
        subscriptionEmailPart.sendKeys("customer.ahmet@gmail.com");
        logger.info("Subscribe kısmına e-mail girildi.");


    }
    @Then("Subscribe butonuna tıklar")
    public void subscribe_butonuna_tıklar() {
        HomePage.Subscribe.click();
        logger.info("Subscribe kısmına tıklandı");


    }
    @Then("Copyright yazısının oldugunu test eder.")
    public void copyrightYazısınınOldugunuTestEder() {
        Assert.assertTrue(HomePage.Copyright.isDisplayed());
        logger.info("Ana ekranda bulunan Copyright yazısının gözükmesi test edildi.");

    }

    @Then("Apple ve Google play store iconlarının görünür oldugunu test eder.")
    public void appleVeGooglePlayStoreIconlarınınGörünürOldugunuTestEder() {
        Assert.assertTrue(HomePage.GooglePlay.isDisplayed());
        logger.info("Anasayfada bulunan google play kısmının görünür olması test edildi.");
        Assert.assertTrue(HomePage.AppleStore.isDisplayed());
        logger.info("Anasayfada bulunan apple play kısmının görünür olması  test edildi.");
        
    }

    @Then("Apple ve Google play store iconlarına tıklar.")
    public void appleVeGooglePlayStoreIconlarınaTıklar() {

        Assert.assertTrue(HomePage.GooglePlay.isEnabled());
        logger.info("Anasayfada bulunan Apple store kısmının gorunur olması test edildi.");
        Assert.assertTrue(HomePage.AppleStore.isEnabled());
        logger.info("Anasayfada bulunan Google store kısmının gorunur olması test edildi.");
        
    }

    @Then("Sosyal medya iconlarının görünür oldugunu test eder.")
    public void sosyalMedyaIconlarınınGörünürOldugunuTestEder() {
        Assert.assertTrue(HomePage.Youtube.isDisplayed());
        logger.info("Youtube logosunun görünür olması test edildi.");
        Assert.assertTrue(HomePage.Linkedin.isDisplayed());
        logger.info("Linkedin logosunun görünür olması test edildi.");
        Assert.assertTrue(HomePage.Instagram.isDisplayed());
        logger.info("Instagram logosunun görünür olması test edildi.");
        Assert.assertTrue(HomePage.Facebook.isDisplayed());
        logger.info("Facebook logosunun görünür olması test edildi.");
        
    }

    @Then("Sosyal medya iconları tıklanabilir durumdadır.")
    public void sosyalMedyaIconlarıTıklanabilirDurumdadır() {

        Assert.assertTrue(HomePage.Youtube.isEnabled());
        logger.info("Youtube ikonuna tıklandı.");
        Assert.assertTrue(HomePage.Linkedin.isEnabled());
        logger.info("Linkedin ikonuna tıklandı.");
        Assert.assertTrue(HomePage.Facebook.isEnabled());
        logger.info("Facebook ikonuna tıklandı.");
        Assert.assertTrue(HomePage.Instagram.isEnabled());
        logger.info("Instagram ikonuna tıklandı.");


    }

    @Then("Subscribe successfully! Thanks For Subscribe message seem. yazısı cıkar.")
    public void subscribeSuccessfullyThanksForSubscribeMessageSeemYazısıCıkar() {
        HomePage.SubscribeMesaji.isDisplayed();
        logger.info("Başarıyla e-mailini girdigi görüldü.");


    }

    @Then("Kullanici bir e-mail girer")
    public void kullaniciBirEMailGirer() {
        Faker faker=new Faker();
        subscriptionEmailPart.sendKeys( faker.internet().emailAddress());
        logger.info("E-mail ile abone olundu.");

    }
}
