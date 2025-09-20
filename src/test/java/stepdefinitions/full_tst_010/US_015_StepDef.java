package stepdefinitions.full_tst_010;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.ElectronicsPage;
import pages.HomePage;
import pages.MobilePhonePage;
import utils.ExcelReader;
import utils.JSUtilities;
import utils.LoggerHelper;
import utils.ReusableMethods;

public class US_015_StepDef {
    private static final LoggerHelper logger = new LoggerHelper();
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    Actions actions = new Actions(driver);
    HomePage homePage = new HomePage(driver);
    MobilePhonePage mobilePhonePage = new MobilePhonePage(driver);
    ElectronicsPage electronicsPage = new ElectronicsPage(driver);

    @Then("sayfayi asagiya buysellcycle sitesi body bolumu boyunca kaydirir")
    public void sayfayi_asagiya_buysellcycle_sitesi_body_bolumu_boyunca_kaydirir() {
        JSUtilities.scrollToElement(driver, homePage.electronicsCategoryWidgetButton);
        ReusableMethods.bekle(2);
        logger.info("Sayfa body bölümü boyunca aşağıya kaydırıldı.");
    }
    @Then("Electronics kategori butonunun gorunur oldugunu dogrular")
    public void electronics_kategori_butonunun_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(homePage.electronicsCategoryWidgetButton.isDisplayed());
        logger.info("Electronics kategori butonunun görünürlüğü doğrulandı.");
    }
    @Then("Electronics Category butonu altında Telephone butonunun gorunur oldugunu dogrular")
    public void electronics_kategory_butonu_altında_telephone_butonunun_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(homePage.electronicsCategoryTelephoneButton.isDisplayed());
        ReusableMethods.bekle(2);
        logger.info("Electronics Category butonu altında Telephone butonunun gorunur oldugu dogrulandı.");
    }

    @Then("Electronics Category butonu altında Telephone butonuna tiklar")
    public void electronics_category_butonu_altında_telephone_butonuna_tiklar() {
        actions.moveToElement(homePage.electronicsCategoryTelephoneButton).click().perform();
        logger.info("Electronics Category butonu altında Telephone butonu tıklandı");
    }

    @Then("acilan urun penceresinde ilk urune tiklar")
    public void acilan_urun_penceresinde_ilk_urune_tiklar() {
        homePage.electronicsCategoryTelephoneProductButton.click();
        logger.info("Electronics Category butonu altında Telephone Peroduct butonu tıklandı");
    }
    @Then("acilan urun sayfasinda add to cart butonuna tiklar")
    public void acilan_urun_sayfasinda_add_to_cart_butonuna_tiklar() {

    }
    @Then("acilan sayfada urun aciklamasinin {string} icerdigini dorular.")
    public void acilan_sayfada_urun_aciklamasinin_icerdigini_dorular(String Telephone) {
        String yazi = homePage.electronicsCategoryTelephoneProductText.getText();
        ReusableMethods.bekle(2);
        Assert.assertTrue(yazi.contains(Telephone));
        logger.info("Acılan sayfada urun acıklamasının Telephone içeridiği doğrulandı.");
    }

    // TC 04
    @Then("acilan ilk urun kartı üzerinde add to cart ikonunu tiklar")
    public void acilan_ilk_urun_kartı_üzerinde_add_to_cart_ikonunu_tiklar() {
        actions.moveToElement(homePage.electronicsCategoryAddToCartIcon).click().perform();
        ReusableMethods.bekle(2);
        logger.info("acilan ilk urun kartı üzerinde add to cart ikonu tiklandı.");
    }
    @Then("acilan bilgilendirici pencerede {string} yazisinin gorunur oldugunu dogrular")
    public void acilan_bilgilendirici_pencerede_yazisinin_gorunur_oldugunu_dogrular(String added) {
        Assert.assertTrue(homePage.addToCartCheckedIcon.isEnabled());
        ReusableMethods.bekle(3);
        logger.info("acilan bilgilendirici pencerede added yazisinin gorunur oldugunu dogrulandı");

    }
    @Then("acilan bilgilendirici pencereyi kapatir")
    public void acilan_bilgilendirici_pencereyi_kapatir() {
        JSUtilities.clickWithJS(driver,homePage.electronicsCategoryCloseItem);
        ReusableMethods.bekle(2);
        logger.info("bilgilendirici pencere kapatıldı.");
    }

    @Then("acilan ilk urun kartı üzerinde compare ikonunu tiklar")
    public void acilan_ilk_urun_kartı_üzerinde_compare_ikonunu_tiklar() {
        actions.moveToElement(homePage.electronicsCategoryCompareIcon).click().perform();
        ReusableMethods.bekle(5);
        logger.info("acilan ilk urun kartı üzerinde compare ikonu tiklandı");
    }

    @Then("{string} yazisinin bulunduğu bolume erisilebildigini dogrular")
    public void yazisinin_bulunduğu_bolume_erisilebildigini_dogrular(String string) {
        Assert.assertTrue(homePage.addToCompareTextButton.isEnabled());
        ReusableMethods.bekle(2);
        logger.info("{string} yazisinin bulunduğu bolume erisilebildigini dogrular");
    }
    @Then("{string} yazisininin bulundugu bolume erisilebildigini dogrular")
    public void yazisininin_bulundugu_bolume_erisilebildigini_dogrular(String string) {
        Assert.assertTrue(homePage.addToWishListTextButton.isEnabled());
        ReusableMethods.bekle(2);
        logger.info("{string} yazisinin bulunduğu bolume erisilebildigi dogrulandı");
    }

    @Then("sayfayi urun kartini gorunceye kadar kaydirir")
    public void sayfayi_urun_kartini_gorunceye_kadar_kaydirir() {
        JSUtilities.scrollToElement(driver,homePage.electronicsCategoryAddToCartIcon);
        ReusableMethods.bekle(2);
        logger.info("sayfayi urun kartini gorunceye kadar kaydirdı");
    }
    @Then("acilan ilk urun kartı üzerinde wishlist ikonunu tiklar")
    public void acilan_ilk_urun_kartı_üzerinde_wishlist_ikonunu_tiklar() {
        actions.moveToElement(homePage.electronicsCategoryWishListIcon).click().perform();
        ReusableMethods.bekle(3);
        logger.info("acilan ilk urun kartı üzerinde wishlist ikonu tiklandı");
    }

    @Then("More Deals Butonuna tiklar")
    public void more_deals_butonuna_tiklar() {
        actions.moveToElement(homePage.moreDealsButton).click().perform();
        logger.info("more deals butonuna tiklandi.");
    }
    @Then("acilan sayfanın basliginin {string} icerdigini dogrular")
    public void acilan_sayfanın_basliginin_icerdigini_dogrular(String ELECTRONICS) {
        Assert.assertTrue(electronicsPage.electronicsTextElement.getText().toUpperCase().contains(ELECTRONICS));

        logger.info("ELECTRONICS yazısına ulaşıldı.");
    }


}


