package stepdefinitions.full_tst_002;

import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.*;
import stepdefinitions.Common_StepDef;
import utils.ExcelReader;


public class US_001 {

    private static final Logger logger = LoggerFactory.getLogger(Common_StepDef.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;

    BasePage basePage = new BasePage(driver);
    LoginPage loginPage = new LoginPage(driver);
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    HomePage homePage = new HomePage(driver);


    @When("logonun görüntülendigini onaylar.")
    public void logonun_görüntülendigini_onaylar() {
        Assert.assertTrue(homePage.logoButton.isDisplayed());
        logger.info("Anasayfa logosu doğrulandı.");

    }
}
