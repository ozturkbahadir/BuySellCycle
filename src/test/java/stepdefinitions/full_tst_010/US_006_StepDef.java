package stepdefinitions.full_tst_010;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.HomePage;
import pages.MobilePhonePage;
import utils.ExcelReader;
import utils.LoggerHelper;
import utils.ReusableMethods;

import java.util.List;

public class US_006_StepDef {
    private static final LoggerHelper logger = new LoggerHelper();
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");

    HomePage homePage = new HomePage(driver);
    MobilePhonePage mobilePhonePage = new MobilePhonePage(driver);

    @Given("allCategories butonunun gorunur oldugunu test eder.")
    public void all_categories_butonunun_gorunur_oldugunu_test_eder() {
        Assert.assertTrue(homePage.allCategoriesButton.isDisplayed());
        logger.info("All Categories Butonunun görünürlüğü doğrulandı.");
        ReusableMethods.bekle(1);
    }

    @Given("kullanici allCategoriesButonuna tıklar.")
    public void kullanici_all_categories_butonuna_tıklar() {
        homePage.allCategoriesButton.click();
        logger.info("All Categories Butonuna tıklandı.");
    }
    @Then("allCategories dropdown basliklarinin {string} icerdigini dogrular.")
    public void all_categories_dropdown_basliklarinin_icerdigini_dogrular(String allCategoriesBasliklar) {
        List<WebElement> allCategoriesBasliklarList = homePage.allCategoriesDropdownBasliklarList;
        List<String> basliklar = ReusableMethods.stringListeyeDonustur(allCategoriesBasliklarList);
        Assert.assertTrue(basliklar.contains(allCategoriesBasliklar));
        logger.info("All Categories Dropdown da her bir kategorinin görünürlüğü doğrulandı.");
    }
    @Then("acılan menu başliklarinda Telephone basliginin gorunur oldugunu dogrular")
    public void acılan_menu_başliklarinda_telephone_basliginin_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(homePage.electronicsSubMenuTelephone.isDisplayed());
        logger.info("Electronics alt menu de Telephone başlığının görünürlüğü doğrulandı.");
    }
    @Then("acılan menu başliklarinda TV & Picture & Sound basliginin gorunur oldugunu dogrular")
    public void acılan_menu_başliklarinda_tv_picture_sound_basliginin_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(homePage.electronicsSubMenuTVPictureSound.isDisplayed());
        logger.info("Electronics alt menu de TV & Picture & Sound başlığının görünürlüğü doğrulandı.");
    }
    @Then("acılan menu başliklarinda Photo & Camera basliginin gorunur oldugunu dogrular")
    public void acılan_menu_başliklarinda_photo_camera_basliginin_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(homePage.electronicsSubmenuPhotoCamera.isDisplayed());
        logger.info("Electronics alt menu de Photo & Camera başlığının görünürlüğü doğrulandı.");
    }
    @Then("acılan menu başliklarinda Computer & Tablet basliginin gorunur oldugunu dogrular")
    public void acılan_menu_başliklarinda_computer_tablet_basliginin_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(homePage.electronicsSubMenuComputerTablet.isDisplayed());
        logger.info("Electronics alt menu de Computer & Tablet başlığının görünürlüğü doğrulandı.");
    }
    @Then("acılan menu başliklarinda Special for Players basliginin gorunur oldugunu dogrular")
    public void acılan_menu_başliklarinda_special_for_players_basliginin_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(homePage.electronicsSubmenuSpecialforPlayers.isDisplayed());
        logger.info("Electronics alt menu de Special for Players başlığının görünürlüğü doğrulandı.");
    }
    @Then("acılan menu başliklarinda Electronic Accessories basliginin gorunur oldugunu dogrular")
    public void acılan_menu_başliklarinda_electronic_accessories_basliginin_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(homePage.electronicsSubmenuElectronicAccessories.isDisplayed());
        logger.info("Electronics alt menu de Electronic Accessories başlığının görünürlüğü doğrulandı.");
    }

    @Then("acilan menude Electronics butonuna tıklar")
    public void acilan_menude_electronics_butonuna_tıklar() {
        homePage.allCategoriesElectronicsButonu.click();
        logger.info("All Categories Electronics Butonuna tıklandı.");
    }
    @Then("acilan menude Mobile Phone butonuna tıklar")
    public void acilan_menude_mobile_phone_butonuna_tıklar() {
        homePage.mobilePhoneButonu.click();
        logger.info("All Categories Electronics/Mobile Phone Butonuna tıklandı.");
    }
    @Then("acilan sayfada Mobile Phone yazisina erişilebildigini dogrular")
    public void acilan_sayfada_mobile_phone_yazisina_erişilebildigini_dogrular() {
        Assert.assertTrue(mobilePhonePage.mobilePhoneYaziElementi.isEnabled());
        logger.info("All Categories Electronics/Mobile Phone Butonuna erişildi.");
    }


}
