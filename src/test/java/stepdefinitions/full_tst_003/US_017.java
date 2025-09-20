package stepdefinitions.full_tst_003;

import io.cucumber.java.en.*;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.DashboardPage;
import pages.HomePage;
import utils.LoggerHelper;


public class US_017 {


    private static final LoggerHelper logger = new LoggerHelper();
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;

    HomePage homePage = new HomePage(driver);
    DashboardPage dashboardPage = new DashboardPage(driver);


    @Then("Ana sayfa uzerinde Dashboard linkinin aktifligini test eder")
    public void ana_sayfa_uzerinde_dashboard_linkinin_aktifligini_test_eder() {

        Assert.assertTrue(homePage.dashboardButton.isEnabled());
        logger.info("Ana sayfa üzerinde Dashboard butonu aktif");

    }


    @When("Ana sayfa uzerinde Dashboard butonuna tiklar")
    public void anaSayfaUzerindeDashboardButonunaTiklar() {

        homePage.dashboardButton.click();
        logger.info("Dashboard butonuna tıklandı ve ilgili sayfaya gidildi");

    }


    @Then("Dashboard sayfasinda profil bilgileri gorunurlulugunu test eder")
    public void dashboardSayfasindaProfilBilgileriGorunurlulugunuTestEder() {

        Assert.assertTrue(dashboardPage.profileInformation.isDisplayed());
        logger.info("Dashboard sayfasında profil bilgileri göründü");

    }

    @Then("Dashboard sayfasinda Total Balance bilgilerinin gorunurlulugunu test eder")
    public void dashboardSayfasindaTotalBalanceBilgilerininGorunurlulugunuTestEder() {

        Assert.assertTrue(dashboardPage.totalBalanceInfo.isDisplayed());
        logger.info("Dashboard sayfasında total balance bilgileri göründü");

    }

    @Then("Dashboard sayfasinda Last Transaction bilgileri gorunurlulugunu test eder")
    public void dashboardSayfasindaLastTransactionBilgileriGorunurlulugunuTestEder() {

        Assert.assertTrue(dashboardPage.lastTransaction.isDisplayed());
        logger.info("Dashboard sayfasında Last Transaction bilgileri görüntülendi");

    }


    @Then("Dashboard sayfasinda Total Order ozet bilgisinin aktifligini test eder")
    public void dashboardSayfasindaTotalOrderOzetBilgisininAktifliginiTestEder() {

        Assert.assertTrue(dashboardPage.totalOrderSum.isEnabled());
    }


    @Then("{string} dashboard sayfasindaki ozet bilgilerin aktif oldugunu test eder")
    public void dashboardSayfasindakiOzetBilgilerinAktifOldugunuTestEder(String summaryKey) {

        WebElement summary = null;

        switch (summaryKey) {
            case "TotalOrderSum":
                summary = dashboardPage.totalOrderSum;
                Assert.assertTrue(summary.isEnabled());
                logger.info("Dashboard sayfasında Total Order özet bilgisi aktif");
                break;
            case "MyWishlistSum":
                summary = dashboardPage.myWishlistSum;
                Assert.assertTrue(summary.isEnabled());
                logger.info("Dashboard sayfasında My Wishlist özet bilgisi aktif");
                break;
            case "RefundSuccessSum":
                summary = dashboardPage.refundSuccessSum;
                Assert.assertTrue(summary.isEnabled());
                logger.info("Dashboard sayfasında Refund Success özet bilgisi aktif");
                break;
            case "ProductInCartSum":
                summary = dashboardPage.productInCartSum;
                Assert.assertTrue(summary.isEnabled());
                logger.info("Dashboard sayfasında Product In Cart özet bilgisi aktif");
                break;
            case "CouponUsedSum":
                summary = dashboardPage.couponUsedSum;
                Assert.assertTrue(summary.isEnabled());
                logger.info("Dashboard sayfasında Coupon Used özet bilgisi aktif");
                break;
            case "CompletedOrderSum":
                summary = dashboardPage.completedOrderSum;
                Assert.assertTrue(summary.isEnabled());
                logger.info("Dashboard sayfasında Completed Order özet bilgisi aktif");
                break;
        }
    }

    @Then("{string} dashboard sayfasinda body bolumundeki basliklarin gorunur oldugunu test eder")
    public void dashboardSayfasindaBodyBolumundekiBasliklarinGorunurOldugunuTestEder(String titleKey) {

        WebElement title = null;

        switch (titleKey) {
            case "PurchaseHistoryInfo":
                title = dashboardPage.purchaseHistoryInfo;
                Assert.assertTrue(title.isDisplayed());
                logger.info("Dashboard sayfasında Purchase History başlığı görüntülendi");
                break;
            case "MyWishlistInfo":
                title = dashboardPage.myWishlistInfo;
                Assert.assertTrue(title.isDisplayed());
                logger.info("Dashboard sayfasında My Wishlist başlığı görüntülendi");
                break;
            case "RecentOrderInfo":
                title = dashboardPage.recentOrderInfo;
                Assert.assertTrue(title.isDisplayed());
                logger.info("Dashboard sayfasında Recent Order başlığı görüntülendi");
                break;
            case "ProductInCartInfo":
                title = dashboardPage.productInCartInfo;
                Assert.assertTrue(title.isDisplayed());
                logger.info("Dashboard sayfasında Product In Cart başlığı görüntülendi");
                break;

        }
    }
}
