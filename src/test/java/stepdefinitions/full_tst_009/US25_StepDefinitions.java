package stepdefinitions.full_tst_009;

import drivers.DriverManager;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.*;
import stepdefinitions.Hooks;
import utils.ExcelReader;
import utils.LoggerHelper;
import utils.ReusableMethods;
import java.awt.*;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class US25_StepDefinitions {

    private static final Logger logger = LogManager.getLogger(US25_StepDefinitions.class);
    WebDriver driver = Hooks.getDriver();
    protected WebDriverWait wait;

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    BasePage basePage = new BasePage(driver);

    LoginPage loginPage = new LoginPage(driver);
    CustomerDashboardPage customerDashboardPage = new CustomerDashboardPage(driver);
    MyAccountPage myAccountPage = new MyAccountPage(driver);
    ReferralPage referralPage = new ReferralPage(driver);
    List<List<String>> exceldata = excelReader.readSheet("US_024");


    @Given("Kullanici sidebar kisminda bulunan Referral basliginin grountuledigini dogrular")
    public void kullanici_sidebar_kisminda_bulunan_referral_basliginin_grountuledigini_dogrular() {

        Assert.assertTrue(referralPage.referralButton.isDisplayed());
        ReusableMethods.bekle(2);
        logger.info("Kullanici Referral basligini goruntuledi");

    }

    @Given("Kullanici Referral basligina tiklar")
    public void kullaniciReferralBasliginaTiklar() {


        Actions actions = new Actions(driver);
        actions.moveToElement(referralPage.referralButton).click().perform();

        logger.info("Kullanici Referral basligina Actions ile tikladi");


    }

    @When("Kullanici My referral code baslıgini goruntuler")
    public void kullaniciMyReferralCodeBaslıginiGoruntuler() {
        Assert.assertTrue(referralPage.myReferralCodeWindow.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("Kullanici My referral basligini goruntuledi");

    }

    @When("Kullanici User list baslıgını goruntuler")
    public void kullaniciUserListBaslıgınıGoruntuler() {
        Assert.assertTrue(referralPage.userListWindow.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("Kullanici user list basligini goruntuledi");
    }

    @When("Kullanici code textBox icersindeki kodu kopyalar")
    public void kullaniciCodeTextBoxIcersindekiKoduKopyalar() {

        referralPage.copyCodeButton.click();
        ReusableMethods.bekle(1);
        logger.info("Kullanici kodu kopyaladi");
    }

    @When("Kullanici code textBox icersindeki kodu kopyalar ve kopyalandigini dogrular")
    public void kullanici_code_text_box_icersindeki_kodu_kopyalar_ve_kopyalandigini_dogrular() {
        referralPage.copyCodeButton.click();
        ReusableMethods.bekle(1);

        try {
            String expectedCode = referralPage.coppyBox.getAttribute("value");

            Toolkit toolkit = Toolkit.getDefaultToolkit();
            Clipboard clipboard = toolkit.getSystemClipboard();
            String copiedText = (String) clipboard.getData(DataFlavor.stringFlavor);

            Assert.assertEquals("Kopyalanan kod beklenen ile ayni degil", expectedCode, copiedText);

            logger.info("Referral kod başarıyla kopyalandı ve doğrulandı: " + copiedText);

        } catch (Exception e) {
            logger.error("(BUG)Referral kod kopyalama testi sirasinda hata olustu", e);
            Assert.fail("Kopyalanan kod doğrulanamadı");
        }


    }


    @When("Kullanici User List kısmındaki basliklari listeler")
    public void kullaniciUserListKısmındakiBasliklariListeler() {


        List<WebElement> baslikElements = Arrays.asList(
                referralPage.listSL,
                referralPage.listUser,
                referralPage.listDate,
                referralPage.listStatus,
                referralPage.listDıscount,
                referralPage.listActıon
        );


        List<String> actualBasliklar = new ArrayList<>();
        for (WebElement baslik : baslikElements) {
            String text = baslik.getText().trim();
            actualBasliklar.add(text);
            logger.info("Basliklar " + text);
        }
        List<String> expectedBasliklar = Arrays.asList(
                "SL", "User", "Date", "Status", "Discount Amount", "Action"
        );

        Assert.assertEquals("Sayfadaki basliklar beklenen ile ayni degil", expectedBasliklar, actualBasliklar);
        logger.info("Basliklar listelendi ve dogrulandi");
    }

    ;

    @Then("Kullanici Empty List kisminin var oldugunu test eder")
    public void kullanici_empty_list_kisminin_var_oldugunu_test_eder() {
        Assert.assertTrue(referralPage.EmptylistWindow.isDisplayed());
        ReusableMethods.bekle(1);

        DriverManager.quitDriver();
        LoggerHelper.info("Driver kapatıldı.");
    }



}