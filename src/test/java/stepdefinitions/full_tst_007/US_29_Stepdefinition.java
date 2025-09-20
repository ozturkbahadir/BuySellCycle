package stepdefinitions.full_tst_007;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.LoggerFactory;
import pages.BasePage;
import pages.LoginPage;
import pages.LogoutPage;
import stepdefinitions.Common_StepDef;
import stepdefinitions.Hooks;
import utils.ExcelReader;
import utils.ReusableMethods;

import static org.junit.Assert.assertTrue;

public class US_29_Stepdefinition {

    private static final Logger logger = LogManager.getLogger(US_29_Stepdefinition.class);
    WebDriver driver = Hooks.getDriver();
    protected WebDriverWait wait;


    Actions actions = new Actions(driver);
    BasePage basePage = new BasePage(driver);
    LogoutPage logoutPage = new LogoutPage(driver);
    LoginPage loginPage = new LoginPage(driver);
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");


    @Then("ana sayfada logout linkinin gorunurlugunu dogrular")
    public void ana_sayfada_logout_linkinin_gorunurlugunu_dogrular() {

        assertTrue(logoutPage.kullaniciLogOut.isDisplayed());
        logger.info("Anasayfada logout buttonu görüntülendi" );

    }

    @When("Logout linkine tıklar")
    public void logout_linkine_tıklar() {

        logoutPage.kullaniciLogOut.click();
        logger.info("Kullanici anasayfadaki logout butonuna tikladi." );


    }

    @Then("Cikis yapabildigini dogrular")
    public void cikis_yapabildigini_dogrular() {

        assertTrue(loginPage.loginButtonHomePage.isDisplayed());
        logger.info("Kullanıcı başarili bir sekilde çıkıs yapabildi");


    }

    @Then("Sidebarda logout butonunun oldugunu dogrular")
    public void sidebarda_logout_butonunun_oldugunu_dogrular() {

        actions.sendKeys(Keys.PAGE_DOWN).perform();
        assertTrue(logoutPage.sidebarLogOut.isDisplayed());
        logger.info("Sidebar'da logout buttonu görüntülendi" );


    }

    @Then("Sidebardaki logout butonunun aktif oldugunu dogrular")
    public void sidebardakiLogoutButonununAktifOldugunuDogrular() {

        actions.sendKeys(Keys.PAGE_DOWN).perform();
        assertTrue(logoutPage.sidebarLogOut.isEnabled());
        logger.info("Logout butonunun aktif olduğu görüldü" );

    }

    @When("sidebarda bulunan logout butonuna tiklar")
    public void sidebarda_bulunan_logout_butonuna_tiklar() {

        actions.sendKeys(Keys.PAGE_DOWN).perform();
        logoutPage.sidebarLogOut.click();
        ReusableMethods.bekle(1);
        logger.info("Sidebar'da logout buttonuna tıklandı" );




    }

    @Then("Cikis yapabildiğini dogrular")
    public void cikis_yapabildiğini_dogrular() {

        assertTrue(loginPage.loginButtonHomePage.isDisplayed());
        logger.info("Kullanıcı başarili bir sekilde çıkıs yapabildi");


    }

}