package stepdefinitions.full_tst_001;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;


import pages.AdminDashboardPage;
import pages.BasePage;
import pages.HomePage;
import pages.LoginPage;

import utils.ExcelReader;
import utils.ReusableMethods;

import java.util.List;

public class US_034 {

    private static final Logger logger = LogManager.getLogger(US_034.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    BasePage basePage=new BasePage(driver);
    HomePage homePage=new HomePage(driver);
    LoginPage loginPage=new LoginPage(driver);
    AdminDashboardPage adminDashboardPage=new AdminDashboardPage(driver);

    @And("Kullanici dashboard sayfasında oldugunu test eder.")
    public void kullaniciDashboardSayfasındaOldugunuTestEder() {
        Assert.assertTrue(AdminDashboardPage.Website.isDisplayed());
        logger.info("Dashboard sayfasında Website yazısının göründügü test edildi.");
        
    }
    @Then("Sol tarafta dashboard kısmında Manager Seller kısmına tıklar.")
    public void solTaraftaDashboardKısmındaManagerSellerKısmınaTıklar() {

        AdminDashboardPage.ManageSeller.click();
        logger.info("Admin Manage Seller kısmına tıklandı");


    }

    @Given("kullanici gecersiz e-mail ve gecersiz password girer.")
    public void kullaniciGecersizEMailVeGecersizPasswordGirer() {
        List<List<String>> gecersizEmail = excelReader.readSheet("US_034");
        String gecersizMail = gecersizEmail.get(0).get(1);
        List<List<String>> gecersizSifre = excelReader.readSheet("US_034");
        String gecersizPassword = gecersizSifre.get(1).get(1);

        loginPage.emailTextBox.sendKeys(gecersizMail);
        loginPage.passwordTextBox.sendKeys(gecersizPassword);
        logger.info("Gecersiz E-mail ve Password girildi");



    }

    @Then("kullanici basarısız bir sekilde login olamaz.")
    public void kullaniciBasarısızBirSekildeLoginOlamaz() {
        Assert.assertTrue(AdminDashboardPage.HataliLoginMesaji.isDisplayed());
        logger.info("Hatalı Login mesajı göründü.");

    }

    @And("Kullanici total review bolumune tıklar.")
    public void kullaniciTotalReviewBolumuneTıklar() {

        AdminDashboardPage.TotalReview.click();
        logger.info("Admin Total review'e tıklandı");


    }



    @Then("Kullanici Today bolumune tıklar.")
    public void kullaniciTodayBolumuneTıklar() {

        AdminDashboardPage.Today.click();
        logger.info("Today kısmına tıklandı");


    }

    @And("Kullanici This Month ve This Year bolumlerine tıklar.")
    public void kullaniciThisMonthVeThisYearBolumlerineTıklar() {
        AdminDashboardPage.ThisMonth.click();
        logger.info("This month kısmına tıklandı");
        AdminDashboardPage.ThisYear.click();
        logger.info("This year kısmına tıklandı");


    }

    @Then("Kullanici hepsinin tıklandıgında sayıların guncelledigini gorur.")
    public void kullaniciHepsininTıklandıgındaSayılarınGuncellediginiGorur() {
        AdminDashboardPage.ThisWeek.click();
        logger.info("This week kısmına tıklandı");
        AdminDashboardPage.ThisMonth.click();
        logger.info("This Month kısmına tıklandı");
        AdminDashboardPage.ThisYear.click();
        logger.info("This Year kısmına tıklandı");




    }

    @Then("Kullanici summary kısmında Total Sale ve Total Review kısmına tıklar ve baska sayfaya yonlendirme yapmaz.")
    public void kullaniciSummaryKısmındaTotalSaleVeTotalReviewKısmınaTıklarVeBaskaSayfayaYonlendirmeYapmaz() {
        AdminDashboardPage.TotalReview.click();
        logger.info("Admin Total Review'e tıklandı");


    }

    @When("kullanici admin panelinde oldugunu dogrular.")
    public void kullaniciAdminPanelindeOldugunuDogrular() {

        Assert.assertTrue(AdminDashboardPage.AdminSayfasındaOldugunuDogrulama.isDisplayed());
        logger.info("Admin giriş sayfasında oldugunu dogrulandı.");
    }

    @Then("Seller Setting kısmına tıkladıktan sonra Auto Approve Seller kısmını Inactive yapar.")
    public void sellerSettingKısmınaTıkladıktanSonraAutoApproveSellerKısmınıInactiveYapar() {

        AdminDashboardPage.SellerSetting.click();
        logger.info("Seller Settinge tıklandı");

    }

    @Given("sign-in olur")
    public void signInOlur() {
        loginPage.signInButton.click();
        logger.info("Sign-in butonuna tıklandı");
    }

    @Then("Basarılı giriş yaptıgını dogrular.")
    public void basarılıGirişYaptıgınıDogrular() {
       Assert.assertTrue(AdminDashboardPage.Profilresmi.isDisplayed());
       logger.info("Profil resmi goruntulendi");
    }

    @Then("Kullanici total review bolumune tıkladıgında baska bir sayfaya gider.")
    public void kullaniciTotalReviewBolumuneTıkladıgındaBaskaBirSayfayaGider() {
        String currentUrl= driver.getCurrentUrl();
        AdminDashboardPage.TotalReview.click();
        ReusableMethods.bekle(2);

        String newUrl = driver.getCurrentUrl();
        Assert.assertEquals("The page does not direct to other URL: " + currentUrl, newUrl );
        logger.info("Total Review e tıklandıgında baska sayfaya yonlendirilemedi.");
    }

    @Then("Kullanici summary kısmında Total Sale kısmına tıklar ve baska sayfaya yonlendirme yapar.")
    public void kullaniciSummaryKısmındaTotalSaleKısmınaTıklarVeBaskaSayfayaYonlendirmeYapar() {
        String url= driver.getCurrentUrl();
        AdminDashboardPage.TotalSale.click();
        logger.info("Admin Total Sale kısmına tıklandı");

        String newsturl= driver.getCurrentUrl();
        Assert.assertEquals("The page does not direct to other URL: " + url, newsturl );
        logger.info("Baska sayfaya yonlendirilemedi.");
    }
}
