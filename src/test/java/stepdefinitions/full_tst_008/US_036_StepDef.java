package stepdefinitions.full_tst_008;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.AdminDashboardPage;
import pages.BasePage;
import pages.LoginPage;
import utils.ExcelReader;
import utils.JSUtilities;
import utils.ReusableMethods;

import java.time.Duration;
import java.util.List;


public class US_036_StepDef {


    private static final Logger logger = LogManager.getLogger(US_036_StepDef.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    BasePage basePage = new BasePage(driver);

    AdminDashboardPage adminDashboardPage = new AdminDashboardPage(driver);
    LoginPage loginPage = new LoginPage(driver);


    @When("Admin ust barda profil ikonuna tiklar")
    public void admin_ust_barda_profil_ikonuna_tiklar() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));
        wait.until(ExpectedConditions.invisibilityOfElementLocated(By.xpath("//div[contains(@class, 'toast')]")));

        basePage.click(adminDashboardPage.ProfilIkon);
        ReusableMethods.bekle(3);
        logger.info("Admin ust barda profil ikonuna tikladi");

    }

    @Then("Admin Dashboard sayfasinda ust barda profil ikonunun gorunur oldugunu dogrular")
    public void admin_dashboard_sayfasinda_ust_barda_profil_ikonunun_gorunur_oldugunu_dogrular() {

        Assert.assertTrue(adminDashboardPage.ProfilIkon.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Admin Dashboard sayfasinda ust barda profil ikonunun gorunur oldugunu dogruladi");

    }


    @When("Admin profil ikonunun uzerine gelir \\(hover yapar)")
    public void admin_profil_ikonunun_uzerine_gelir_hover_yapar() {

        Actions actions = new Actions(driver);
        actions.moveToElement(adminDashboardPage.ProfilIkon).perform();
        ReusableMethods.bekle(3);
        logger.info("Admin profil ikonunun uzerine gelir hover yapti");

    }

    @Then("Profil ikonuna ait acilir menunun gorunur oldugunu dogrular")
    public void profil_ikonuna_ait_acilir_menunun_gorunur_oldugunu_dogrular() {

        Assert.assertTrue(adminDashboardPage.ProfileInfo.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Profil ikonuna ait acilir menunun gorunur oldugunu dogruladi");

    }

    @Then("Acilan menude My Profile linkinin gorunur oldugunu dogrular")
    public void acilan_menude_my_profile_linkinin_gorunur_oldugunu_dogrular() {

        Assert.assertTrue(adminDashboardPage.MyProfileButton.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Acilan menude My Profile linkinin gorunur oldugunu dogruladi");

    }

    @Then("Acilan menude Log Out linkinin gorunur oldugunu dogrular")
    public void acilan_menude_log_out_linkinin_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(adminDashboardPage.LogoutButton.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Acilan menude Log Out linkinin gorunur oldugunu dogrular");

    }

    @When("Acilan menuden My Profile linkine tiklar")
    public void acilan_menuden_my_profile_linkine_tiklar() {

        adminDashboardPage.MyProfileButton.click();
        ReusableMethods.bekle(3);
        logger.info("Acilan menuden My Profile linkine tikladi");
    }

    @Then("Basic Info basligiyla profil sayfasina yonlendirilir")
    public void kullanici_basic_ınfo_basligiyla_profil_sayfasina_yonlendirilir() {
        Assert.assertTrue(adminDashboardPage.BasicInfoText.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Kullanici Basic Info basligiyla profil sayfasina yonlendirildi");
    }

    @Then("Logout butonu goruntuler ve cikis yapip islevselligini kontrol eder")
    public void logout_butonu_goruntuler_ve_cikis_yapip_islevselligini_kontrol_eder() {
        basePage.click(adminDashboardPage.ProfilIkon);
        Assert.assertTrue(adminDashboardPage.LogoutButton.isDisplayed());
        basePage.click(adminDashboardPage.LogoutButton);
        Assert.assertTrue(loginPage.loginButtonHomePage.isDisplayed());
        logger.info("Logout butonu goruntuledi ve cikis yapip islevselligini kontrol etti");

    }

    @Given("Basic Info basligiyla profil sayfasinda oldugunu dogrular")
    public void kullanici_basic_ınfo_basligiyla_profil_sayfasinda_oldugunu_dogrular() {
        Assert.assertTrue(adminDashboardPage.BasicInfoText.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Basic Info basligiyla profil sayfasinda oldugunu dogrular");

    }

    @Then("Profil sayfasinda asagidaki bilgilerin gorunur oldugunu dogrular:")
    public void profil_sayfasinda_asagidaki_bilgilerin_gorunur_oldugunu_dogrular(io.cucumber.datatable.DataTable dataTable) {
        for (String expected : dataTable.asList()) {
            switch (expected.toUpperCase()) {
                case "FIRST NAME":
                    Assert.assertTrue(adminDashboardPage.FirstNameText.isDisplayed());
                    ReusableMethods.bekle(3);
                    break;
                case "LAST NAME":
                    Assert.assertTrue(adminDashboardPage.LastNameText.isDisplayed());
                    ReusableMethods.bekle(3);
                    break;
                case "EMAIL ADDRESS":
                    Assert.assertTrue(adminDashboardPage.EmailAddressText.isDisplayed());
                    ReusableMethods.bekle(3);
                    break;
                case "PHONE NUMBER":
                    Assert.assertTrue(adminDashboardPage.PhoneNumberText.isDisplayed());
                    ReusableMethods.bekle(3);
                    break;
                case "DATE OF BIRTH":
                    Assert.assertTrue(adminDashboardPage.DateofBirth.isDisplayed());
                    ReusableMethods.bekle(3);
                    break;
                case "AVATAR":
                    Assert.assertTrue(adminDashboardPage.Avatar.isDisplayed());
                    ReusableMethods.bekle(3);
                    break;
                case "DESCRIPTION":
                    Assert.assertTrue(adminDashboardPage.Description.isDisplayed());
                    ReusableMethods.bekle(3);
                    break;
                default:
                    logger.info("Profil sayfasinda asagidaki bilgilerin gorunur oldugunu dogrulandi");
            }
        }
    }

    @Then("Zorunlu alanların bos birakir hata mesaji mesajini kontrol eder ve dogrular")
    public void zorunlu_alanların_bos_birakir_hata_mesaji_mesajini_kontrol_eder_ve_dogrular() {

        adminDashboardPage.FirstNameButton.clear();
        ReusableMethods.bekle(2);
        adminDashboardPage.LastNameButton.clear();
        ReusableMethods.bekle(2);
        adminDashboardPage.EmailAddressButton.clear();
        ReusableMethods.bekle(2);
        adminDashboardPage.PhoneButton.clear();
        ReusableMethods.bekle(2);
        adminDashboardPage.DateButton.clear();
        ReusableMethods.bekle(2);
        adminDashboardPage.Avatar.click();
        ReusableMethods.bekle(2);
        adminDashboardPage.DescriptionButton.click();
        ReusableMethods.bekle(2);
        adminDashboardPage.UpdateButton.click();
        ReusableMethods.bekle(2);

        Assert.assertTrue(adminDashboardPage.FirstNameFieldIsRequired.isDisplayed());
        ReusableMethods.bekle(2);
        Assert.assertTrue(adminDashboardPage.EmailFieldIsRequired.isDisplayed());
        ReusableMethods.bekle(2);
        Assert.assertTrue(adminDashboardPage.PhoneFieldIsRequired.isDisplayed());
        ReusableMethods.bekle(3);
        Assert.assertTrue(adminDashboardPage.EmailFieldIsRequired.isDisplayed());
        ReusableMethods.bekle(2);

        logger.info("Zorunlu alanların bos birakir hata mesaji mesajini kontrol etti ve dogruladi");

    }

    @Then("Zorunlu alanlara gecersiz bilgiler girer ve kontrol eder")
    public void zorunlu_alanlara_gecersiz_bilgiler_girer_ve_kontrol_eder() {

        adminDashboardPage.FirstNameButton.sendKeys("Nes_000li");
        ReusableMethods.bekle(3);

        adminDashboardPage.LastNameButton.sendKeys("236554");
        ReusableMethods.bekle(3);

        adminDashboardPage.EmailAddressButton.sendKeys("admin.neslihann__buysellcycle.com");
        ReusableMethods.bekle(3);

        adminDashboardPage.PhoneButton.sendKeys("sjddhdhhdhdhdhdhd");
        ReusableMethods.bekle(3);

        adminDashboardPage.DateButton.sendKeys("hahahaha");
        ReusableMethods.bekle(3);

        adminDashboardPage.UpdateButton.click();

        Assert.assertTrue(adminDashboardPage.ErrorText.isDisplayed());
        ReusableMethods.bekle(2);
        logger.info("Zorunlu alanlara gecersiz bilgiler girdi ve kontrol etti");

    }

    @When("First Name alanina gecerli yeni bir isim girer")
    public void first_name_alanina_yeni_bir_isim_girer() {
        adminDashboardPage.FirstNameButton.clear();
        adminDashboardPage.FirstNameButton.sendKeys("Nesli");
        ReusableMethods.bekle(3);
        logger.info("First Name alanina yeni bir isim girdi");

    }

    @When("Last Name alanina gecerli yeni bir soyisim girer")
    public void last_name_alanina_yeni_bir_soyisim_girer() {
        adminDashboardPage.LastNameButton.clear();
        adminDashboardPage.LastNameButton.sendKeys("Sonmez");
        ReusableMethods.bekle(3);
        logger.info("Last Name alanina yeni bir soyisim girdi");

    }

    @When("Email Address alanina gecerli yeni bir e-mail girer")
    public void email_address_alanina_yeni_bir_e_mail_girer() {
        adminDashboardPage.EmailAddressButton.clear();
        adminDashboardPage.EmailAddressButton.sendKeys("admin.neslihann@buysellcycle.com");
        ReusableMethods.bekle(3);
        logger.info("Email Address alanina yeni bir e-mail girdi");

    }

    @When("Phone Number alanina gecerli yeni bir telefon numarasi girer")
    public void phone_number_alanina_yeni_bir_telefon_numarasi_girer() {
        adminDashboardPage.PhoneButton.clear();
        adminDashboardPage.PhoneButton.sendKeys("0555111111111");
        ReusableMethods.bekle(3);
        logger.info("Phone Number alanina yeni bir telefon numarasi girdi");

    }

    @When("Date of Birth alanina gecerli yeni bir dogum tarihi girer")
    public void date_of_birth_alanina_yeni_bir_dogum_tarihi_girer() {

        adminDashboardPage.DateButton.clear();
        adminDashboardPage.DateButton.sendKeys("01/02/1999");
        ReusableMethods.bekle(3);
        logger.info("Date of Birth alanina yeni bir dogum tarihi girdi");


    }

    @When("Update butonuna tiklar")
    public void update_butonuna_tiklar() {

        basePage.click(adminDashboardPage.UpdateButton);
        ReusableMethods.bekle(3);
        logger.info("Update butonuna tikladi");

    }

    @Then("Guncellemenin basarili oldugunu mesajla dogrular")
    public void guncellemenin_basarili_oldugunu_mesajla_dogrular() {
        Assert.assertTrue(adminDashboardPage.BasicInfoUpdatedText.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Guncellemenin basarili oldugunu mesajla dogrulandi");

    }


    @When("Address butonuna tiklar")
    public void address_butonuna_tiklar() {
        adminDashboardPage.yeniAddressButton.click();
        ReusableMethods.bekle(3);
        logger.info("Address butonuna tikladi");

    }

    @Then("Kullanici Address basligiyla adres sayfasinda oldugunu dogrular")
    public void kullanici_address_basligiyla_adres_sayfasina_yonlendirilir() {
        Assert.assertTrue(adminDashboardPage.AddressAdresBasligi.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Kullanici Address basligiyla adres sayfasinda oldugunu dogruladi");

    }

    @Then("Sayfada asagidaki alanlarin gorundugunu dogrular:")
    public void sayfada_asagidaki_alanlarin_gorundugunu_dogrular(io.cucumber.datatable.DataTable dataTable) {
        for (String expected : dataTable.asList()) {
            switch (expected.toUpperCase()) {
                case "FULL NAME":
                    Assert.assertTrue(adminDashboardPage.AddressFullNameText.isDisplayed());
                    ReusableMethods.bekle(3);
                    break;
                case "ADDRESS":
                    Assert.assertTrue(adminDashboardPage.AddressAddressNameText.isDisplayed());
                    ReusableMethods.bekle(3);
                    break;
                case " REGION":
                    Assert.assertTrue(adminDashboardPage.AddressRegionText.isDisplayed());
                    ReusableMethods.bekle(3);
                    break;
                case "EMAIL":
                    Assert.assertTrue(adminDashboardPage.AddressEmailText.isDisplayed());
                    ReusableMethods.bekle(3);
                    break;
                case "PHONE NUMBER":
                    Assert.assertTrue(adminDashboardPage.AddressPhoneNumberText.isDisplayed());
                    ReusableMethods.bekle(3);
                    break;
                default:
                    logger.info("Sayfada asagidaki alanlarin gorundugunu dogruladi");

            }
        }

    }


    @When("Add New Address butonuna tiklar")
    public void add_new_address_butonuna_tiklar() {
        basePage.click(adminDashboardPage.AddNewAddressText);
        ReusableMethods.bekle(3);
        logger.info("Add New Address butonuna tikladi");

    }

    @Then("Yeni adres formunun gorundugunu save butonuyla dogrular")
    public void yeni_adres_formunun_gorundugunu_adres_basligiyla_dogrular() {
        Assert.assertTrue(adminDashboardPage.SaveButtonu.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Yeni adres formunun gorundugunu save butonuyla dogrular");

    }

    @When("Adres formundaki zorunlu alanlari doldurur")
    public void adres_formundaki_zorunlu_alanlari_doldurur() {
        adminDashboardPage.AdressEmailButon.clear();
        adminDashboardPage.AdressEmailButon.sendKeys("admin.neslihann@buysellcycle.com");
        ReusableMethods.bekle(3);

        adminDashboardPage.AdressNumberButton.clear();
        adminDashboardPage.AdressNumberButton.sendKeys("05444444441111");
        ReusableMethods.bekle(3);

        adminDashboardPage.AdressAdressButton.clear();
        adminDashboardPage.AdressAdressButton.sendKeys("İstanbul/Kadıköy");
        ReusableMethods.bekle(3);

        adminDashboardPage.CountryButton.click();
        List<WebElement> ulkeler = driver.findElements(By.xpath("(//div[@class='nice-select form-control primary_select'])[1]"));

        for (WebElement ulke : ulkeler) {
            if (ulke.getText().equalsIgnoreCase("Turkey")) {
                ulke.click();
                break;
            }
        }

        adminDashboardPage.StateButton.click();
        List<WebElement> sehirler = driver.findElements(By.xpath("(//div[@class='nice-select form-control primary_select'])[2]"));

        for (WebElement sehir : sehirler) {
            if (sehir.getText().equalsIgnoreCase("Istanbul")) {
                sehir.click();
                break;
            }
        }
        adminDashboardPage.AdressPostaCode.clear();
        adminDashboardPage.AdressPostaCode.sendKeys("34000");
        ReusableMethods.bekle(3);
        logger.info("Adres formundaki zorunlu alanlari doldurdu");

    }

    @When("Save butonuna tiklar")
    public void save_butonuna_tiklar() {
        basePage.click(adminDashboardPage.SaveButtonu);
        ReusableMethods.bekle(3);
        logger.info("Save butonuna tikladi");

    }

    @Then("Eklenen adresin adres listesinde Edit butonuyla listede gorundugunu dogrular")
    public void eklenen_adresin_adres_listesinde_edit_butonuyla_gorundugunu_dogrular() {
        adminDashboardPage.AddressButton.click();
        Assert.assertTrue(adminDashboardPage.NewAddressEditText.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("Eklenen adresin adres listesinde Edit butonuyla listede gorundugunu dogruladi");
    }

    @When("Adresi silmek icin edit butonuna ve ardından sil butonuna tıklar")
    public void adresi_silmek_icin_edit_butonuna_ve_ardından_sil_butonuna_tıklar() {
        adminDashboardPage.AddressEditButon.click();
        ReusableMethods.bekle(2);
        adminDashboardPage.AddressDeleteButon.click();
        ReusableMethods.bekle(2);
        adminDashboardPage.OnayDeleteButton.click();
        ReusableMethods.bekle(2);

        logger.info("Adresi silmek icin edit butonuna ve ardından sil butonuna tıkladi");

    }

    @Then("Adresin silinip silinmedigini onay mesajiyla dogrular")
    public void adresin_silinip_silinmedigini_kontrol_eder_ve_dogrular() {

        Assert.assertTrue(adminDashboardPage.DeleteMessage.isDisplayed());
        ReusableMethods.bekle(2);

        logger.info("Adresin silinip silinmedigini onay mesajiyla dogrular");
    }

    @When("Adres formundaki zorunlu alanlari bos birakir ve save butonuna tiklar")
    public void adres_formundaki_zorunlu_alanlari_bos_birakir_ve_save_butonuna_tiklar() {
        basePage.click(adminDashboardPage.SaveButtonu);
        ReusableMethods.bekle(2);

        Assert.assertTrue(adminDashboardPage.AddresWrongMessageText.isDisplayed());
        ReusableMethods.bekle(2);
        logger.info("Adres formundaki zorunlu alanlari bos birakti save butonuna tikladi");
    }

    @Then("Uyari hata mesajini goruntulenip goruntulenmedigini kontrol eder")
    public void uyari_hata_mesajini_goruntulenip_goruntulenmedigini_kontrol_eder() {
        Assert.assertTrue(adminDashboardPage.AddresWrongMessageText.isDisplayed());
        logger.info("Uyari hata mesajini goruntulendigini kontrol etti");

    }

    @When("Adres formundaki zorunlu alanlara gecersiz bilgiler girer")
    public void adres_formundaki_zorunlu_alanlara_gecersiz_bilgi_girer_kontrol_eder() {
        adminDashboardPage.AddressNameButton.sendKeys("%%%1236");
        ReusableMethods.bekle(2);
        adminDashboardPage.yeniAddressEmailButton.sendKeys("!!@12546666abagag");
        ReusableMethods.bekle(2);
        adminDashboardPage.AdressNumberButton.sendKeys("abcgrt");
        ReusableMethods.bekle(2);
        adminDashboardPage.AdressAdressButton.sendKeys("123abcdef");
        ReusableMethods.bekle(2);
        adminDashboardPage.CityButton.click();
        adminDashboardPage.SelectCitySearch.sendKeys("Albany");
        adminDashboardPage.AlbanyCity.click();
        adminDashboardPage.AddressPostalCode.click();
        adminDashboardPage.AddressPostalCode.sendKeys("Kadikoy");
        ReusableMethods.bekle(2);
        JSUtilities.clickWithJS(driver, adminDashboardPage.SaveButtonu);
        ReusableMethods.bekle(2);
        logger.info("Adres formundaki zorunlu alanlara gecersiz bilgiler girdi");
    }

    @When("Save butonuna basar")
    public void save_butonuna_basar() {
        JSUtilities.clickWithJS(driver, adminDashboardPage.SaveButtonu);
        ReusableMethods.bekle(2);
        logger.info("Save butonuna basti");

    }

    @Then("Gecersiz bilgilerle eklenen adresin listede goruntulenip goruntulenmedigini kontrol eder")
    public void gecersiz_bilgilerle_eklenen_adresin_listede_goruntulenip_goruntulenmedigini_kontrol_eder() {
        Assert.assertTrue(adminDashboardPage.AddressEditButon.isDisplayed());
        ReusableMethods.bekle(2);
        logger.warn("BUG!!! Gecersiz bilgilerle eklenen adresin listede goruntulendigini kontrol etti");


    }

}
