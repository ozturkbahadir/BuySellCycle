package stepdefinitions.full_tst_003;

import config.ConfigReader;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.*;
import stepdefinitions.Hooks;
import utils.ExcelReader;
import utils.LoggerHelper;

import java.util.List;

public class US_002 {

    private static final LoggerHelper logger = new LoggerHelper();
    WebDriver driver = Hooks.getDriver();
    protected WebDriverWait wait;

    HomePage homePage = new HomePage(driver);
    TrackYourOrderPage trackYourOrderPage = new TrackYourOrderPage(driver);
    ComparePage comparePage = new ComparePage(driver);
    CartPage cartPage = new CartPage(driver);
    NewUserZonePage newUserZonePage = new NewUserZonePage(driver);
    DailyDealsPage dailyDealsPage = new DailyDealsPage(driver);
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    List<List<String>> datalar = excelReader.readSheet("US_002");
    String data;
    BasePage basePage = new BasePage(driver);


    @When("Track Your Order butonuna basar")
    public void track_your_order_butonuna_basar() {

        homePage.trackYourOrderButton.click();
        logger.info("Track Your Order butonuna tıklandı ve ilgili sayfaya gidildi");
    }

    @Then("Track Your Order sayfasina gidildigini test eder")
    public void track_your_order_sayfasina_gidildigini_test_eder() {

        Assert.assertTrue(trackYourOrderPage.trackYourOrderText.isDisplayed());
        logger.info("Sayfa üzerinde 'Track Your Order' yazısı göründü");

    }

    @When("Compare butonuna basar")
    public void compareButonunaBasar() {

        homePage.compareButton.click();
        logger.info("Compare butonuna tıklandı ve ilgili sayfaya gidildi");

    }

    @Then("Compare sayfasina gidildigini test eder")
    public void compareSayfasinaGidildiginiTestEder() {

        Assert.assertTrue(comparePage.compareText.isDisplayed());
        logger.info("Sayfa üzerinde 'Product compare' yazısı göründü");

    }


    @Then("Wishlist tiklanilabilirligini test eder")
    public void wishlistTiklanilabilirliginiTestEder() {

        Assert.assertTrue(homePage.wishlistButton.isEnabled());
        logger.info("Sayfa üzerinde 'Wishtlist' butonu görünür ve tıklanabilir");

    }


    @When("Cart butonuna basar")
    public void cartButonunaBasar() {

        homePage.cartButton.click();
        logger.info("Cart butonuna tıklandı ve ilgili sayfaya gidildi");

    }


    @Then("Cart sayfasina gidildigini test eder")
    public void cartSayfasinaGidildiginiTestEder() {

        Assert.assertTrue(cartPage.orderSummaryText.isDisplayed());
        logger.info("Sayfa üzerinde 'Order Summary' yazısı göründü");

    }

    @When("New User Zone butonuna basar")
    public void newUserZoneButonunaBasar() {

        homePage.newUserZoneButton.click();
        logger.info("New User Zone butonuna tıklandı ve ilgili sayfaya gidildi");

    }


    @Then("New User Zone sayfasina gidildigini test eder")
    public void newUserZoneSayfasinaGidildiginiTestEder() {

        Assert.assertTrue(newUserZonePage.surprisesForNewUsersText.isDisplayed());
        logger.info("Sayfa üzerinde 'Surprises For New Users' yazısı göründü");

    }


    @When("Daily Deals butonuna basar")
    public void dailyDealsButonunaBasar() {

        homePage.dailyDealsButton.click();
        logger.info("Daily Deals butonuna tıklandı ve ilgili sayfaya gidildi");

    }


    @Then("Daily Deals sayfasina gidildigini test eder")
    public void dailyDealsSayfasinaGidildiginiTestEder() {

        Assert.assertTrue(dailyDealsPage.dealEndsInText.isDisplayed());
        logger.info("Sayfa üzerinde 'Deal ends in' yazısı göründü");

    }


    @When("Ana sayfa uzerinde logoya tiklar")
    public void anaSayfaUzerindeLogoyaTiklar() {

        homePage.logoButton.click();
        logger.info("Ana sayfa uzerindeki Buy Sell Cycle logosuna tıklandı");

    }

    @Then("Logoya tiklandiginda ana sayfaya gidildigini test eder")
    public void logoyaTiklandigindaAnaSayfayaGidildiginiTestEder() {

        String expectedUrl = ConfigReader.getProperty("bscUrl");
        String actualUrl = driver.getCurrentUrl();

        Assert.assertEquals(expectedUrl,actualUrl);
        logger.info("Logoya tıklandığında ana sayfaya gidildi");

    }

    @When("Ana sayfa uzerinde search box'a excel uzerinden aldigi datayi yazar ve aratir")
    public void anaSayfaUzerindeSearchBoxAExceldenAldigiDatayiYazarVeAratir() {

        data = datalar.get(1).get(0);
        basePage.type(homePage.searchBox, data + Keys.ENTER);
        logger.info("Search box'a excel üzerinden alınan data yazıldı ve arama yapıldı");


    }


    @Then("Arama sonucunda dogru urun bulunabildigini test eder")
    public void aramaSonucundaDogruUrunBulunabildiginiTestEder() {

        String actualData = homePage.firstProductElement.getText();
        Assert.assertTrue(actualData.contains(data));
        logger.info("Arama sonucunda doğru ürün bulunabildiği test edildi");


    }



}
