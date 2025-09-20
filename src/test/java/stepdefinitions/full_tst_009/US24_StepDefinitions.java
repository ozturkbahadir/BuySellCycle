package stepdefinitions.full_tst_009;



import drivers.DriverManager;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.LoggerFactory;
import pages.*;
import stepdefinitions.Common_StepDef;
import stepdefinitions.Hooks;
import utils.ExcelReader;
import utils.JSUtilities;
import utils.LoggerHelper;
import utils.ReusableMethods;


import java.time.Duration;
import java.util.Arrays;
import java.util.List;


public class US24_StepDefinitions {
    private static final Logger logger = LogManager.getLogger(US24_StepDefinitions.class);
    WebDriver driver = Hooks.getDriver();
    protected WebDriverWait wait;

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    BasePage basePage = new BasePage(driver);

    LoginPage loginPage = new LoginPage(driver);
    CustomerDashboardPage customerDashboardPage = new CustomerDashboardPage(driver);
    MyAccountPage myAccountPage = new MyAccountPage(driver);
    List<List<String>> exceldata = excelReader.readSheet("US_024");
    ReferralPage referralPage=new ReferralPage(driver);


    @Then("kullanici sidebar kismindaki myAccount basliginin goruntulendigini dogrular")
    public void kullanici_sidebar_kismindaki_my_account_basliginin_goruntulendigini_dogrular() {
        Assert.assertTrue(myAccountPage.myAccountBox.isDisplayed());
        ReusableMethods.bekle(2);
        logger.info("Kullanici myAccount basligini goruntuledi");

    }


    @When("kullanici myaccount basligina tiklar")
    public void kullanici_myaccount_basligina_tiklar() {
        JSUtilities.clickWithJS(driver, myAccountPage.myAccountBox);
        ReusableMethods.bekle(2);
        logger.info("Kullanici myAccount basligina tikladi");
    }

    @When("kullanici Browse kutusuna tiklar")
    public void kullanici_browse_kutusuna_tiklar() {
        myAccountPage.browseButton.click();
        ReusableMethods.bekle(5);
        logger.info("Kullanici Browse kutusuna tikladi");

    }

    @Then("kullanici resmin yuklendigini dogrular")
    public void kullanici_resmin_yuklendigini_dogrular() {
        Assert.assertTrue(myAccountPage.photoButton.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("Resim yuklendi");

    }

    @When("kullanici firstname, lastname, emailAdres, phoneNumber, dateOfBirt textboxlarini goruntuler")
    public void kullaniciFirstnameLastnameEmailAdresPhoneNumberDateOfBirtTextboxlariniGoruntuler() {

        myAccountPage.firstNameButton.isDisplayed();
        myAccountPage.lastNameButton.isDisplayed();
        myAccountPage.emailButton.isDisplayed();
        myAccountPage.phoneButton.isDisplayed();
        myAccountPage.dateOfBirthButton.isDisplayed();
        ReusableMethods.bekle(1);
        logger.info("Kullanici firstname, lastname, emailAdres, phoneNumber, dateOfBirt textboxlarini goruntuledi");
    }

    @Then("kullanici fırstname lastname emailAdres duzgun goruntulendigini dogrular")
    public void kullaniciFırstnameLastnameEmailAdresDuzgunGoruntulendiginiDogrular() {
        List<WebElement> textBoxes = Arrays.asList(
                myAccountPage.firstNameButton,
                myAccountPage.lastNameButton,
                myAccountPage.emailButton,
                myAccountPage.phoneButton,
                myAccountPage.dateOfBirthButton
        );

        for (WebElement textBox : textBoxes) {
            Assert.assertTrue(textBox.isDisplayed());

        }
        logger.info("Kullanici firstname lastname emailAdres duzgun goruntuledi");
    }

    @When("kullanici firstname kutusuna tiklar isim yazar")
    public void kullanici_firstname_kutusuna_tiklar_isim_yazar() {

        myAccountPage.firstNameButton.click();
        myAccountPage.firstNameButton.clear();
        myAccountPage.firstNameButton.sendKeys(exceldata.get(1).get(0)); //gecersiz veri
        logger.info("Kullanici firstname kutusuna tikladi");
    }

    @When("kullanici lastname kutusuna tiklar soyisim yazar")
    public void kullanici_lastname_kutusuna_tiklar_soyisim_yazar() {
        myAccountPage.lastNameButton.click();
        myAccountPage.lastNameButton.clear();
        myAccountPage.lastNameButton.sendKeys(exceldata.get(0).get(1));
        logger.info("Kullanici lastname kutusuna tikladi ve verisini yazdi");

    }

    @When("kullanici Email Adres kutusuna tiklar email yazar")
    public void kullanici_email_adres_kutusuna_tiklar_email_yazar() {
        myAccountPage.emailButton.click();
        myAccountPage.emailButton.clear();
        myAccountPage.emailButton.sendKeys(exceldata.get(2).get(0));
        logger.info("Kullanici Email. Adres kutusuna tikladi ve verisini yazdi");
    }


    @When("kullanici Phone Number kutusuna tiklar telefon numarasini  yazar")
    public void kullanici_phone_number_kutusuna_tiklar_telefon_numarasini_yazar() {
        myAccountPage.phoneButton.click();
        myAccountPage.phoneButton.clear();
        myAccountPage.phoneButton.sendKeys(exceldata.get(3).get(1)); //gecersiz veri
        logger.info("Kullanici Phone Number kutusuna tikladi ve verisini yazdi");
    }


    @When("kullanici DateOfBirt kutusuna tiklar dogum tarihini ekler")
    public void kullanici_date_of_birt_kutusuna_tiklar_dogum_tarihini_ekler() {
        JSUtilities.clickWithJS(driver, myAccountPage.dateOfBirthButton);
        myAccountPage.dateOfBirthButton.clear();
        myAccountPage.dateOfBirthButton.sendKeys(exceldata.get(4).get(1));
        logger.info("Kullanici DateOfBirt kutusuna tikladi ve verisini ekledi");

    }

    @When("kullanici UpdateNow kutusu tiklar ve editlemede hata olup olmadigi sonucunu dogrular")
    public void kullanici_update_now_kutusu_tiklar_ve_editlemede_hata_olup_olmadigi_sonucunu_dogrular() {
        JSUtilities.clickWithJS(driver, myAccountPage.upDateNowButton);
        ReusableMethods.bekle(2);


        boolean hataMesajiGorundu = false;

        for (WebElement hata : myAccountPage.errorMessages) {
            if (hata.isDisplayed()) {
                hataMesajiGorundu = true;
                break;
            }
        }

        Assert.assertTrue("Geçersiz veri girildi ancak sistem hata göstermedi", hataMesajiGorundu);
        if (hataMesajiGorundu) {
            System.out.println("hata mesajı gorundu");
        } else {
            System.out.println("hata mesaji gorunmedi.");
        }
        logger.info("Kullanici UpdateNow kutusuna tikladi ve hata oldugunu dogruladi");
    }

    @When("kullanici Change pasword basligina tiklar")
    public void kullanici_change_pasword_basligina_tiklar() {
        basePage.click(myAccountPage.changePasswordButton);
        ReusableMethods.bekle(2);
        logger.info("Kullanici Change pasword kutusuna tikladi");
    }

    @When("kullanici Current pasword kutusuna tiklar ve eski sifresini yazar")
    public void kullanici_current_pasword_kutusuna_tiklar_ve_eski_sifresini_yazar() {
        myAccountPage.currenttPasswordButton.click();
        ReusableMethods.bekle(1);
        myAccountPage.currenttPasswordButton.sendKeys(exceldata.get(6).get(0));
        logger.info("Kullanici current password kutusuna tikladi ve eski sifresini yazdi");

    }

    @And("kullanici New Pasword kutusuna tiklar ve yeni sifresini yazar")
    public void kullaniciNewPaswordKutusunaTiklarVeYeniSifresiniYazar() {
        ReusableMethods.bekle(1);
        myAccountPage.newPasswordButton.click();
        myAccountPage.newPasswordButton.sendKeys(exceldata.get(6).get(0));
        logger.info("Kullanici new password kutusuna tikladi ve yeni sifresini yazdi");

    }

    @And("kullanici Re enter New Password kutusuna tiklar ve sifresini tekrar yazar")
    public void kullaniciReEnterNewPasswordKutusunaTiklarVeSifresiniTekrarYazar() {
        myAccountPage.ReEnterNewPasswordButton.click();
        myAccountPage.ReEnterNewPasswordButton.sendKeys(exceldata.get(6).get(0));
        logger.info("Kullanici new password kutusuna tikladi ve yeni sifresini tekrar yazdi");

    }

    @And("kullanici Update Now kutusuna tiklar")
    public void kullaniciUpdateNowKutusunaTiklar() {
        myAccountPage.changeUpdateNowButton.click();
        logger.info("Kullanici update now kutusuna tikladi ");
    }

    @Then("kullanici Update Now kutusunu tekrar goruntuler ve update ısleminin basarılı oldugunu dogrular")
    public void kullaniciUpdateNowKutusunuTekrarGoruntulerVeUpdateIslemininBasarılıOldugunuDogrular() {
        Assert.assertTrue(myAccountPage.upDateNowButton.isDisplayed());

        logger.info("Kullanici guncelleme islemini dogruladı");

    }
    @When("kullanici Adres basligina tiklar")
    public void kullaniciAdresBasliginaTiklar() {
        myAccountPage.adressButton.click();
        ReusableMethods.bekle(1);
        logger.info("Kullanici adres baslıgına tikladı ");
    }

    @Then("kullanici bilgilerinin goruntulenebilir oldugunu dogrular")
    public void kullaniciBilgilerininGoruntulenebilirOldugunuDogrular() {
        Assert.assertTrue(myAccountPage.userInfo.isDisplayed());
        logger.info("Kullanici bilgilerini goruntuledi ");


    }

    @When("Adres baslıgına tiklar")
    public void adresBaslıgınaTiklar() {
        myAccountPage.adressButton.click();
        logger.info("Kullanici adres baslıgına tikladı ");

    }

    @And("kullanici Add New Adress butonuna tiklar")
    public void kullaniciAddNewAdressButonunaTiklar() {
        myAccountPage.addNewAdresButton.click();
        logger.info("Kullanici new adres baslıgına tikladi ");

    }

    @And("kullanici Shippin Adress panelindeki name kutusuna isim yazar")
    public void kullaniciShippinAdressPanelindekiNameKutusunaIsimYazar() {
        ReusableMethods.bekle(3);
        myAccountPage.nameButton.click();
        myAccountPage.nameButton.sendKeys(exceldata.get(0).get(0));
        logger.info("Shippin Adres panelindeki name kutusuna isim yazdi ");
    }

    @And("kullanici Email Adres kutusuna email yazar")
    public void kullaniciEmailAdresKutusunaEmailYazar() {
        myAccountPage.adressEmailButton.click();
        myAccountPage.adressEmailButton.sendKeys(exceldata.get(2).get(0));
        logger.info("Shippin Adres panelindeki emailAdres kutusuna email yazdi ");

    }

    @And("kullanici Phone Number kutusuna telefon numarasini yazar")
    public void kullaniciPhoneNumberKutusunaTelefonNumarasiniYazar() {

        String phoneNumber = exceldata.get(3).get(1);
        myAccountPage.adresPhoneNumberButton.click();
        myAccountPage.adresPhoneNumberButton.sendKeys(phoneNumber);
        ReusableMethods.bekle(1);

    }



    @And("kullanici Country kutusundan ulke, State kutusundan eyalet, City kutusundan sehir secer Street' acık adres yazar ve create kutusuna tiklar ve islemi dogrular")
    public void kullaniciCountryKutusundanUlkeStateKutusundanEyaletCityKutusundanSehirSecerStreetAcıkAdresYazarVeCreateKutusunaTiklar() {

        String ulke = "Austria";
        String eyalet = "Salzburg";
        String sehir = "Anif";


        myAccountPage.adrescountryButton.click();
        ReusableMethods.bekle(1);
        myAccountPage.adrescountrySearchButton.sendKeys(ulke);
        ReusableMethods.bekle(1);
        for (WebElement secenek : driver.findElements(By.xpath("//li[@class='option']"))) {
            if (secenek.getText().equalsIgnoreCase(ulke)) {
                secenek.click();
                break;
            }
        }


        ReusableMethods.bekle(1);
        myAccountPage.adresStateButton.click();
        ReusableMethods.bekle(1);
        myAccountPage.adresStateSearchButton.sendKeys(eyalet);
        ReusableMethods.bekle(1);
        for (WebElement secenek : driver.findElements(By.xpath("//li[@class='option']"))) {
            if (secenek.getText().equalsIgnoreCase(eyalet)) {
                secenek.click();
                break;
            }
        }


        ReusableMethods.bekle(1);
        myAccountPage.adresCityButton.click();
        ReusableMethods.bekle(1);
        myAccountPage.adresCitySearchButton.sendKeys(sehir);
        ReusableMethods.bekle(1);
        for (WebElement secenek : driver.findElements(By.xpath("//li[@class='option']"))) {
            if (secenek.getText().equalsIgnoreCase(sehir)) {
                secenek.click();
                break;
            }
        }

        logger.info("Kullanici ülke, eyalet ve şehir seçti: " + ulke + " / " + eyalet + " / " + sehir);

        ReusableMethods.bekle(1);
        myAccountPage.streetAdresButton.click();
        myAccountPage.streetAdresButton.sendKeys(exceldata.get(9).get(1));


        ReusableMethods.bekle(2);
        myAccountPage.adresCreateButton.click();
        logger.info("Kullanici create kutusuna tikladi");
        Assert.assertTrue(referralPage.SuccesWindow.isDisplayed());
        ReusableMethods.bekle(1);

        if (referralPage.SuccesWindow.isDisplayed()) {
            logger.warn("(BUG)Geçersiz bilgi girilmesine ragmen sistem onayladı.");
        }


    }
    @When("kullanici adress basligina tiklar ve yeni data ekledigini dogrular")
    public void kullaniciAdressBasliginaTiklar() {
        myAccountPage.adressButton.click();
        ReusableMethods.bekle(1);
        Assert.assertTrue(myAccountPage.Addlist.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("Kullanici yeni kisi eklendigini dogruladi");
        DriverManager.quitDriver();
        LoggerHelper.info("Driver kapatıldı.");

    }














}