package stepdefinitions.full_tst_004;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.BasePage;
import pages.TrackYourOrderPage;
import stepdefinitions.Common_StepDef;
import utils.ExcelReader;
import utils.ReusableMethods;

import java.util.List;

public class US_003_StepDef {

    private static final Logger logger = LoggerFactory.getLogger(Common_StepDef.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");

    BasePage basePage = new BasePage(driver);
    TrackYourOrderPage trackYourOrderPage = new TrackYourOrderPage(driver);


    @When("ana sayfada bulunan Track Your Order butonuna tiklar")
    public void anaSayfadaBulunanTrackYourOrderButonunaTiklar() {
        WebElement trackYourOrderButton = driver.findElement(By.xpath("//*[text()='Track Your Order']"));
        basePage.click(trackYourOrderButton);
        logger.info("Track Your Order sayfasına gidildi.");
    }

    @When("sayfada Order Tracking Number text box'in gorunur oldugunu dogrular")
    public void sayfadaOrderTrackingNumberTextBoxInGorunurOldugunuDogrular() {
        Assert.assertTrue(trackYourOrderPage.orderTrackingNumberTextBox.isDisplayed());
        logger.info("Order Tracking Number text box'ının görünürlüğü doğrulandı.");
        ReusableMethods.bekle(2);
    }

    @Then("Track Now butonunun varligini sorgular")
    public void track_now_butonunun_varligini_sorgular() {
        Assert.assertTrue(trackYourOrderPage.trackNowButton.isDisplayed());
        logger.info("Track Now butonunun görünürlüğü doğrulandı.");
    }

    @When("Track Now butonuna tiklar ve zorunlu alan hata mesajinin goruntulendigini dogrular")
    public void track_now_butonuna_tiklar_ve_zorunlu_alan_hata_mesajinin_goruntulendigini_dogrular() {
        trackYourOrderPage.trackNowButton.click();
        logger.info("Track Now butonuna tıklandı.");

        trackYourOrderPage.errorMessage.isDisplayed();
        logger.info("Hata mesajının görünürlüğü doğrulandı.");
    }

    @Then("Track Your Order text box'ina TestData excelinden gecersiz siparis numarasi girer")
    public void trackYourOrderTextBoxInaTestDataExcelindenGecersizSiparisNumarasiGirer() {
        List<List<String>> datalar = excelReader.readSheet("US_003");
        String gecersizSipNo = datalar.get(1).get(1);

        trackYourOrderPage.orderTrackingNumberTextBox.sendKeys(gecersizSipNo);
        logger.info("Geçersiz Sipariş Numarası girildi.");

        trackYourOrderPage.trackNowButton.click();
        logger.info("Sipariş araması yapıldı.");

        Assert.assertTrue(trackYourOrderPage.errorMessage.isDisplayed());
        logger.info("Hata mesajı görüntülendi.");
    }

    @Then("Track Your Order text box'ina TestData excelinden {string} siparis numarasi girer")
    public void track_Your_Order_TextBoxIna_Test_Data_Excelinden_Siparis_Numarasi_Girer(String verilenSipNo) {
        String sipNo;

        if (verilenSipNo.equals("gecerli")){
            List<List<String>> datalar = excelReader.readSheet("US_003");
            sipNo = datalar.get(1).get(0);

            trackYourOrderPage.orderTrackingNumberTextBox.sendKeys(sipNo);
            logger.info("Geçerli Sipariş Numarası girildi.");

            trackYourOrderPage.trackNowButton.click();
            logger.info("Sipariş araması yapıldı.");

        }
        else if (verilenSipNo.equals("gecersiz")){
            List<List<String>> datalar = excelReader.readSheet("US_003");
            sipNo = datalar.get(1).get(1);

            trackYourOrderPage.orderTrackingNumberTextBox.sendKeys(sipNo);
            logger.info("Geçersiz Sipariş Numarası girildi.");

            trackYourOrderPage.trackNowButton.click();
            logger.info("Sipariş araması yapıldı.");

        }
    }

    @And("hata mesaji aldigini dogrular")
    public void hata_Mesaji_Aldigini_Dogrular() {

        Assert.assertTrue(trackYourOrderPage.errorMessage.isDisplayed());
        logger.info("Hata mesajı görüntülendi.");
    }


    @And("siparisin goruntulendigi dogrulanir")
    public void siparisin_Goruntulendigi_Dogrulanir() {

        Assert.assertTrue(trackYourOrderPage.orderIDHeader.isDisplayed());
        logger.info("Order ID başlığının görünürlüğü doğrulandı.");
    }


}
