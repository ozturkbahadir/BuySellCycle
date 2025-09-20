package stepdefinitions.full_tst_004;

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
import pages.CouponsPage;
import pages.CustomerDashboardPage;
import pages.HomePage;
import stepdefinitions.Common_StepDef;
import utils.ExcelReader;
import utils.JSUtilities;
import utils.ReusableMethods;

import java.util.List;

public class US_022_StepDef {

    private static final Logger logger = LoggerFactory.getLogger(Common_StepDef.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");

    BasePage basePage = new BasePage(driver);
    CouponsPage couponsPage = new CouponsPage(driver);
    CustomerDashboardPage customerDashboardPage = new CustomerDashboardPage(driver);
    HomePage homePage = new HomePage(driver);

    String gecerliDataKupon;
    String gecersizDataKupon;
    int ilkKuponSayisi;
    int sonKuponSayisi;

    @When("dashboard butonuna tiklar")
    public void dashboardButonunaTiklar() {
        basePage.click(homePage.dashboardButton);
        logger.info("Dashboard sayfasına erişildi.");
    }

    @When("dashboard menusunden My Coupons butonuna tiklar")
    public void dashboardMenusundenMyCouponsButonunaTiklar() {
        JSUtilities.scrollToElement(driver, customerDashboardPage.rechargeWalletButton);
        ReusableMethods.bekle(1);
        basePage.click(customerDashboardPage.myCouponsButton);
        ReusableMethods.bekle(1);
        logger.info("My Coupons sayfasına erişildi.");

    }

    @Then("My Coupons sayfasina gittigini dogrular")
    public void myCouponsSayfasinaGittiginiDogrular() {
        Assert.assertTrue(couponsPage.addCoupons.isDisplayed());
        logger.info("My Coupons sayfasına erişildiği doğrulandı.");
    }

    @Then("Add Coupons penceresinin gorunur oldugunu dogrular")
    public void AddCouponspenceresininGorunurOldugunuDogrular() {
        Assert.assertTrue(couponsPage.addCouponsWindowTitle.isDisplayed());
        logger.info("Add Coupons penceresinin varlığı doğrulandı.");
    }

    @When("Add Coupons penceresindeki Code Textbox'ina gecerli data olarak {string} kupon kodunu girer")
    public void addCouponsPenceresindekiCodeTextboxInaGecerliDataOlarakKuponKodunuGirer(String gecerliKuponKodu) {
        List<List<String>> datalar = excelReader.readSheet("US_022");

        for (int i=1; i<datalar.size();i++){
            gecerliDataKupon = datalar.get(i).get(0);

            if (gecerliDataKupon.equals(gecerliKuponKodu)){
                basePage.type(couponsPage.couponCodeTextBox,gecerliDataKupon);
                logger.info("Kupon Kodu text box'ına, geçerli data girildi.");
                break;
            }

            else {
                System.out.println("Eklenen kupon, data ile eşleşmedi.");
            }
        }
    }

    @When("Add Coupons penceresindeki Code Textbox'ina gecersiz data olarak {string} kupon kodunu girer")
    public void addCouponsPenceresindekiCodeTextboxInaGecersizDataOlarakKuponKodunuGirer(String gecersizKuponKodu) {
        List<List<String>> datalar = excelReader.readSheet("US_022");

        for (int i=1; i<datalar.size();i++){
            gecersizDataKupon = datalar.get(i).get(1);

            if (gecersizDataKupon.equals(gecersizKuponKodu)){
                basePage.type(couponsPage.couponCodeTextBox,gecersizDataKupon);
                logger.info("Kupon Kodu text box'ına, geçerli data girildi.");
                break;
            }

            else {
                System.out.println("Eklenen kupon, data ile eşleşmedi.");
            }
        }
    }


    @When("Add Coupons butonuna tiklar")
    public void add_coupons_butonuna_tiklar() {
        ilkKuponSayisi = couponsPage.couponCodeNameList.size();

        basePage.click(couponsPage.addCoupons);
        logger.info("Add Coupons butonuna tıkladı.");
        ReusableMethods.bekle(1);

        sonKuponSayisi = couponsPage.couponCodeNameList.size();
    }
    @Then("gecerli kuponun Collected Coupons listesinde gorundugunu dogrular")
    public void gecerli_kuponun_collected_coupons_listesinde_gorundugunu_dogrular() {

        for (int i=0; i<couponsPage.couponCodeNameList.size(); i++){

            if (couponsPage.couponCodeNameList.get(i).getText().equals(gecerliDataKupon)){
                System.out.println((i+1) +".data ile eklenen kupon eşleşmiştir.");

                Assert.assertTrue(couponsPage.couponCodeNameList.get(i).isDisplayed());
                logger.info("Eklenen kuponun varlığı doğrulandı.");
                break;
            }
            else {
                System.out.println(+i +".data ile eklenen kupon eşleşmemektedir.");
            }

        }
    }

    @Then("gecersiz kuponun Collected Coupons listesine eklenmedigini dogrular")
    public void gecersizKuponunCollectedCouponsListesineEklenmediginiDogrular() {

        if (couponsPage.couponCodeNameList.isEmpty()){
            JSUtilities.scrollToElement(driver,couponsPage.addCoupons);
            ReusableMethods.bekle(1);

            Assert.assertTrue(couponsPage.emptyListText.isDisplayed());
            logger.info("Kuponun eklenemediği doğrulandı.");
        }
        else {
            Assert.assertEquals(ilkKuponSayisi, sonKuponSayisi);
        }
    }

    @Then("Collected Coupons listesinin bos olmadigini dogrular")
    public void collectedCouponsListesininBosOlmadiginiDogrular() {
        Assert.assertTrue(couponsPage.couponTrashButtons.get(0).isDisplayed());
        logger.info("Listenin boş olmadığı doğrulandı.");
    }


    @When("listedeki {int}. siradaki kuponu siler")
    public void listedekiSiradakiKuponuSiler(int silinecekKuponSirasi) {
        JSUtilities.scrollToElement(driver,homePage.dashboardButton);
        ilkKuponSayisi = couponsPage.couponCodeNameList.size();

        if (ilkKuponSayisi == 0){
            System.out.println("Listede kupon mevcut değil.");
            logger.info("Listede kupon mevcut değil.");
        }
        else {
            ReusableMethods.bekle(1);
            basePage.click(couponsPage.couponTrashButtons.get(silinecekKuponSirasi -1));
            logger.info("Seçilen kuponun çöp kutusu butonuna tıklanıldı.");
            ReusableMethods.bekle(1);

            basePage.click(couponsPage.couponDeleteButton);
            logger.info("Delete butonuna tıklanıldı.");

            sonKuponSayisi = couponsPage.couponCodeNameList.size();
        }

    }

    @Then("kuponun silindigini dogrular")
    public void kuponunSilindiginiDogrular() {
        Assert.assertEquals(ilkKuponSayisi,sonKuponSayisi);
    }

    @When("listedeki {int}.siradaki kuponu kopyalar")
    public void listedekiSiradakiKuponuKopyalar(int kopyalanacakKuponSirasi) {
        JSUtilities.scrollToElement(driver,couponsPage.addCouponsWindowTitle);
        ReusableMethods.bekle(1);
        basePage.click(couponsPage.codeCopyButtons.get(kopyalanacakKuponSirasi-1));
        logger.info("Kupon kopyalandı.");
    }

    @Then("kopyalandigini dogrular")
    public void kopyalandiginiDogrular() {
        ReusableMethods.bekle(1);
        Assert.assertTrue(couponsPage.successMessage.isDisplayed());
        logger.info("Kuponun kopyalandığı doğrulandı.");
    }
}
