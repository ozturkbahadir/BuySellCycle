package stepdefinitions.full_tst_005;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.junit.Assert;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import pages.CustomerDashboardPage;
import pages.HomePage;
import pages.WishlistPage;
import utils.ExcelReader;
import utils.JSUtilities;
import utils.ReusableMethods;
import org.apache.logging.log4j.Logger;
import java.util.List;

public class US_019_StepDef {

    private static final Logger logger = LogManager.getLogger(US_019_StepDef.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    BasePage basePage = new BasePage(driver);
    CustomerDashboardPage customerDashboardPage = new CustomerDashboardPage(driver);
    WishlistPage wishlistPage = new WishlistPage(driver);
    HomePage homePage = new HomePage(driver);
    Actions actions =new Actions(driver);
    String beforeFirstProductText;
    String beforeWishlistResultText;
    String productName;


    @Then("sidebarda My Wishlist menu basliginin aktif oldugunu test eder")
    public void sidebarda_my_wishlist_menu_basliginin_aktif_oldugunu_test_eder() {
        Assert.assertTrue(customerDashboardPage.sidebarWishlist.isEnabled());
        logger.info("Sidebarda My Wishlist menu basliginin aktif");
    }

    @And("sidebardan My Wishlist basligina tiklar")
    public void sidebardanMyWishlistBasliginaTiklar() {
        JSUtilities.scrollToElement(driver, homePage.allCategoriesButton );
        ReusableMethods.bekle(1);
        basePage.click(customerDashboardPage.sidebarWishlist);
        logger.info("Sidebardan My Wishlist basligina tikladi");
    }


    @Then("My Wishlist sayfasinda listelenen urunlerin gorunur oldugunu dogrular")
    public void myWishlistSayfasindaListelenenUrunlerinGorunurOldugunuDogrular() {
        List<WebElement> productList = wishlistPage.wishlistProductList;
        Assert.assertFalse(productList.isEmpty());
        logger.info("My Wishlist sayfasinda begenilen urunlerin gorunur oldugunu dogruladi");
    }

    @And("aramak istedigini urun ismini yazarak filtreleme yapar")
    public void aramakIstediginiUrunIsminiYazarakFiltrelemeYapar() {
        JSUtilities.scrollToElement(driver, homePage.allCategoriesButton);
        productName = wishlistPage.wishlistSecondProductName.getText();
        if (wishlistPage.cart.isDisplayed()){
            basePage.click(wishlistPage.cart);
            basePage.click(wishlistPage.wishlistFilter);
            basePage.click(wishlistPage.wishlistSearch);
            wishlistPage.wishlistSearch.sendKeys(productName);
        } else  { basePage.click(wishlistPage.wishlistFilter);
            basePage.click(wishlistPage.wishlistSearch);
            wishlistPage.wishlistSearch.sendKeys(productName);}
        logger.info("Aramak istedigini urun ismini yazarak filtreleme yapti");
    }



    @Then("filtreleme yapilabildigini dogrular")
    public void filtrelemeYapilabildiginiDogrular() {
        String actualName = wishlistPage.wishlistFirstProductName.getText();

        if (productName.equals(actualName)) {
            logger.info("Filtreleme başarılı: Ürün adı doğru.");
        } else {
            logger.error("Filtreleme başarısız: Beklenen ürün adı '" + productName + "' ancak bulunan '" + actualName + "' oldu.");
        }
        Assert.assertEquals(productName,actualName);
    }




    @And("My wishlist sayfasindaki ilk urunu sepete ekler")
    public void myWishlistSayfasindakiIlkUrunuSepeteEkler() {
        JSUtilities.scrollToElement(driver, homePage.allCategoriesButton);
        ReusableMethods.bekle(1);
        basePage.click(wishlistPage.wishlistFirstAddToCart);
        basePage.click(wishlistPage.wishlistSecondAddToCart);
        ReusableMethods.bekle(1);
        logger.info("My wishlist sayfasindaki ilk urunu sepete ekledi");
    }

    @Then("urunun sepete eklendigini dogrular")
    public void urununSepeteEklendiginiDogrular() {
        Assert.assertTrue(wishlistPage.wishlistItemAddedToYourCartText.isDisplayed());
        logger.info("Urunun sepete eklendigini dogruladi");
    }

    @And("My wishlist sayfasindaki ilk urunu karsilastirma sayfasina ekler")
    public void myWishlistSayfasindakiIlkUrunuKarsilastirmaSayfasinaEkler() {
        actions.moveToElement(wishlistPage.wishlistFirstProduct).perform();
        basePage.click(wishlistPage.wishlistFirstCompare);
        basePage.click(wishlistPage.wishlistSecondCompare);
        ReusableMethods.bekle(2);
        logger.info("My wishlist sayfasindaki ilk urunu karsilastirma sayfasina ekledi");
    }

    @Then("urunun compare sayfasina eklendigini dogrular")
    public void urununCompareSayfasinaEklendiginiDogrular() {
        Assert.assertTrue(wishlistPage.successMessage.isDisplayed());
        logger.info("Urunun compare sayfasina eklendigini dogruladi");
    }

    @And("My wishlist sayfasindaki ilk urune tiklar")
    public void myWishlistSayfasindakiIlkUruneTiklar() {
        basePage.click(wishlistPage.wishlistFirstProduct);
        logger.info("My wishlist sayfasindaki ilk urune tikladi");
    }

    @Then("urunun goruntulendigini dogrular")
    public void urununGoruntulendiginiDogrular() {
        String actualUrl = driver.getCurrentUrl();
        Assert.assertTrue(actualUrl.contains("https://qa.buysellcycle.com/product"));
        logger.info("Urunun goruntulendigini dogruladi");
    }



    @And("My wishlist sayfasindaki ilk urunu siler")
    public void myWishlistSayfasindakiIlkUrunuSiler() {
        beforeFirstProductText = wishlistPage.wishlistFirstProductText.getText();
        actions.moveToElement(wishlistPage.wishlistFirstProduct).perform();
        basePage.click(wishlistPage.wishlistFirstDelete);
        basePage.click(wishlistPage.wishlistSecondDelete);
        logger.info("My wishlist sayfasindaki ilk urunu sildi");
    }

    @Then("urunun silindigini dogrular")
    public void urununSilindiginiDogrular() {
        String afterFirstProductText = wishlistPage.wishlistFirstProductText.getText();
        Assert.assertNotEquals(beforeFirstProductText,afterFirstProductText);
        logger.info("Urunun silindigini dogruladi");
    }

    @And("urun listesi sayfalari arasinda gecis yapar")
    public void urunListesiSayfalariArasindaGecisYapar() {
        JSUtilities.scrollToElement(driver, homePage.allCategoriesButton);
        ReusableMethods.bekle(1);
        beforeWishlistResultText = wishlistPage.wishlistResult.getText();
        WebElement logout = driver.findElement(By.xpath("//a[@class='position-relative d-flex align-items-center log_out']"));
        JSUtilities.scrollToElement(driver, logout);
        ReusableMethods.bekle(1);
        basePage.click(wishlistPage.wishlistNext);
        logger.info("Urun listesi sayfalari arasinda gecis yapti");
    }


    @Then("urun listesi sayfalari arasinda gecis yapabildigini dogrular")
    public void urunListesiSayfalariArasindaGecisYapabildiginiDogrular() {
        JSUtilities.scrollToElement(driver, homePage.allCategoriesButton);
        ReusableMethods.bekle(1);
        String afterWishlistResultText = wishlistPage.wishlistResult.getText();
        Assert.assertNotEquals(beforeFirstProductText,afterWishlistResultText);
        logger.info("Urun listesi sayfalari arasinda gecis yapabildigini dogruladi");
    }
}
