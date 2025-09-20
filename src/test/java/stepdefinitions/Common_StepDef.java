package stepdefinitions;

import config.ConfigReader;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.BasePage;
import pages.LoginPage;
import utils.ExcelReader;
import utils.JSUtilities;

import java.util.List;

public class Common_StepDef {

    private static final Logger logger = LoggerFactory.getLogger(Common_StepDef.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;


    BasePage basePage = new BasePage(driver);
    LoginPage loginPage = new LoginPage(driver);
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");

    @Given("kullanici test data dosyasinda verilen {string}e gider")
    public void kullaniciTestDataDosyasindaVerilenEGider(String bscUrl) {
        driver.get(ConfigReader.getProperty(bscUrl));
        logger.info("BuySellCycle anasayfasına gidildi: " +bscUrl);
    }

    @Given("admin test data dosyasinda verilen {string} sayfasina gider")
    public void adminTestDataDosyasindaVerilenSayfasinaGider(String bscAdminUrl) {
        driver.get(ConfigReader.getProperty(bscAdminUrl));
        logger.info("BuySellCycle Admin Giriş sayfasına gidildi: " +bscAdminUrl);
    }

    @When("kullanici {string} hesabina giris yapar")
    public void kullanici_hesabina_giris_yapar(String kullaniciAdi) throws InterruptedException {

        basePage.click(loginPage.loginButtonHomePage);
        logger.info("Login sayfasına gidildi.");

        List<List<String>> datalar = excelReader.readSheet("Kullanıcı Info");

        for (int i=1; i<datalar.size();i++){

            String kullaniciMail = datalar.get(i).get(0);

            if (kullaniciMail.contains(kullaniciAdi)){
                System.out.println("Kullanıcı info " +i+".data ile eşleşti.");

                basePage.type(loginPage.emailTextBox,kullaniciMail);
                logger.info("Email textbox'a " +kullaniciMail + "girildi");

                String password = datalar.get(1).get(1);
                basePage.type(loginPage.passwordTextBox,password);
                logger.info("Password textbox'a " +password + "girildi");

                JSUtilities.clickWithJS(driver,loginPage.signInButton);
                logger.info("Kullanıcı girişi başarılı şekilde gerçekleşti.");
                break;

            }
        }
    }

    @When("admin {string} hesabina giris yapar")
    public void admin_hesabina_giris_yapar(String adminAdi) throws InterruptedException {

        List<List<String>> datalar = excelReader.readSheet("Admin Info");

        for (int i=1; i<datalar.size();i++){

            String adminMail = datalar.get(i).get(0);

            if (adminMail.contains(adminAdi)){
                System.out.println("Admin info " +i+".data ile eşleşti.");

                basePage.type(loginPage.emailTextBox, adminMail);
                logger.info("Email textbox'a " + adminMail + "girildi");

                String password = datalar.get(1).get(1);
                basePage.type(loginPage.passwordTextBox,password);
                logger.info("Password textbox'a " +password + "girildi");

                basePage.click(loginPage.signInButton);
                logger.info("Admin girişi başarılı şekilde gerçekleşti.");
                break;

            }
        }
    }


}
