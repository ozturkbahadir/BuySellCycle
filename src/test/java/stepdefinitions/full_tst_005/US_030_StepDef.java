package stepdefinitions.full_tst_005;


import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import pages.HomePage;
import pages.WishlistPage;
import utils.ExcelReader;
import utils.JSUtilities;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import utils.ReusableMethods;

import java.util.ArrayList;
import java.util.List;

public class US_030_StepDef {

    private static final Logger logger = LogManager.getLogger(US_030_StepDef.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    BasePage basePage = new BasePage(driver);
    HomePage homePage = new HomePage(driver);
    Actions actions = new Actions(driver);
    WishlistPage wishlistPage = new WishlistPage(driver);


    @Then("ana sayfadan excel test data dosyasinda verilen {string} page'e erisebildigini test eder")
    public void ana_sayfadan_excel_test_data_dosyasinda_verilen_page_e_erisebildigini_test_eder(String string) {
        homePage.wishlistButton.click();
        String actualUrl= driver.getCurrentUrl();
        List<List<String>> expectedUrlexcel = excelReader.readSheet("US_030");
        String expectedUrl = expectedUrlexcel.get(0).get(1);
        Assert.assertEquals(expectedUrl,actualUrl);
        logger.info("Ana sayfadan excel test data dosyasinda verilen \"MyWishlistUrl\" page'e erisebildi");
    }


    @And("ana sayfa header bolumunden My Wishlist page'e erisir")
    public void anaSayfadaHeaderBolumundenMyWishlistPageEErisir() {
        basePage.click(homePage.wishlistButton);
        logger.info("Ana sayfa header bolumunden My Wishlist page'e eristi");
    }

    @Then("urunleri filtreler ve urunlerin secilen {string}ye uygun sekilde listelendigini dogrular")
    public void urunleriFiltrelerVeUrunlerinSecilenYeUygunSekildeListelendiginiDogrular(String filtreKeys) {
        WebElement selectedFilter = null;
        List<WebElement> prices;
        List<String> strPrices;
        List<String> pricesDigit;
        String strFirstProductText;
        switch (filtreKeys) {
            case "Price (low to high)":
                basePage.click(wishlistPage.wishlistFilter);
                ReusableMethods.bekle(1);
                selectedFilter = wishlistPage.wishlistFilterLowToHigh;
                basePage.click(selectedFilter);
                prices = wishlistPage.wishListAllPrices;
                strPrices = ReusableMethods.stringListeyeDonustur(prices);
                pricesDigit = new ArrayList<>();
                for (int i = 0; i <8 ; i++) {
                    pricesDigit.add(strPrices.get(i).replaceAll("\\D", ""));
                }



                for (int i = 0; i < pricesDigit.size()-1 ; i++) {
                    boolean isSmaller = Integer.parseInt(pricesDigit.get(i)) < Integer.parseInt(pricesDigit.get(i+1));
                    if (!isSmaller) {
                        logger.error("Urunler secilen Price (low to high) filtresine uygun sekilde listelenmedi");
                    }
                    Assert.assertTrue(isSmaller);
                }
                logger.info("Urunler secilen Price (low to high) filtresine uygun sekilde listelendigini dogruladi");
                break;
            case "Price (high to low)":
                basePage.click(wishlistPage.wishlistFilter);
                selectedFilter = wishlistPage.wishlistFilterHighToLow;
                basePage.click(selectedFilter);
                prices = wishlistPage.wishListAllPrices;
                strPrices = ReusableMethods.stringListeyeDonustur(prices);
                pricesDigit = new ArrayList<>();
                for (int i = 0; i <8 ; i++) {
                    pricesDigit.add(strPrices.get(i).replaceAll("\\D", ""));
                }
                for (int i = 0; i < pricesDigit.size()-1 ; i++) {
                    boolean isBigger = Integer.parseInt(pricesDigit.get(i)) > Integer.parseInt(pricesDigit.get(i+1));
                    if (!isBigger) {
                        logger.error("Urunler secilen Price (high to low) filtresine uygun sekilde listelenmedi");
                    }
                    Assert.assertTrue(isBigger);
                }
                logger.info("Urunler secilen Price (high to low) filtresine uygun sekilde listelendigini dogruladi");
                break;
            case "New":
                basePage.click(homePage.newProductDeals);
                strFirstProductText = wishlistPage.wishlistFirstProductText.getText();
                actions.moveToElement(wishlistPage.wishlistFirstProduct).perform();
                WebElement addToWishlist = driver.findElement(By.xpath("(//a[@class='add_to_wishlist '])[1]"));
                addToWishlist.click();

                basePage.click(homePage.wishlistButton);
                basePage.click(wishlistPage.wishlistFilter);


                selectedFilter = wishlistPage.wishlistFilterNew;
                ReusableMethods.bekle(1);
                basePage.click(selectedFilter);
                String strWishlistFirstProductText = wishlistPage.wishlistFirstProductText.getText();
                if (strFirstProductText.equals(strWishlistFirstProductText)) {
                    logger.info("Ürünler seçilen New filtresine uygun şekilde listelendi.");
                } else {
                    logger.error("Ürünler seçilen New filtresine uygun şekilde listelenmedi.");
                }
                Assert.assertEquals(strFirstProductText,strWishlistFirstProductText);
                break;
            case "Old":
                basePage.click(wishlistPage.wishlistFilter);
                selectedFilter = wishlistPage.wishlistFilterOld;
                basePage.click(selectedFilter);
                strFirstProductText = wishlistPage.wishlistFirstProductText.getText();
                strWishlistFirstProductText = wishlistPage.wishlistFirstProductText.getText();
                if (!strFirstProductText.equals(strWishlistFirstProductText)) {
                    logger.info("Ürünler seçilen Old filtresine uygun şekilde listelendi.");
                } else {
                    logger.error("Ürünler seçilen Old filtresine uygun şekilde listelenmedi.");
                }
                Assert.assertNotEquals(strFirstProductText,strWishlistFirstProductText);
                break;
        }
    }

    @And("wishlist sayfasinda gosterilecek item sayisini degistirir")
    public void wishlistSayfasindaGosterilecekItemSayisiniDegistirir() {
        basePage.click(wishlistPage.wishlistNumberofItemFilter);
        logger.info("Wishlist sayfasinda gosterilecek item sayisini degistirdi");
    }

    @Then("secilen {string} kadar sayida urun listelendigini dogrular")
    public void secilenKadarSayidaUrunListelendiginiDogrular(String itemKey) {
        WebElement itemSayisi = null;
        String actualItemNumber ;
        String strNumber;
        int number;

        switch (itemKey) {
            case "Show 8 Item's":
                itemSayisi = wishlistPage.wishlistFilterShow8items;
                ReusableMethods.bekle(1);
                basePage.click(itemSayisi);
                ReusableMethods.bekle(5);
                actualItemNumber = wishlistPage.wishlistResult.getText();
                strNumber = actualItemNumber.substring(12,13);
                number = Integer.parseInt(strNumber);
                Assert.assertTrue(number == 8 || number < 8);
                logger.info("Secilen item sayisi kadar sayida urun listelendigini dogruladi");
                break;
            case "Show 12 Item's":
                itemSayisi = wishlistPage.wishlistFilterShow12items;
                basePage.click(itemSayisi);
                ReusableMethods.bekle(5);
                actualItemNumber = wishlistPage.wishlistResult.getText();
                strNumber = actualItemNumber.substring(12,14);
                number = Integer.parseInt(strNumber);
                Assert.assertTrue(number == 12 || number < 12);
                logger.info("Secilen item sayisi kadar sayida urun listelendigini dogruladi");
                break;
            case "Show 16 Item's":
                itemSayisi = wishlistPage.wishlistFilterShow16items;
                basePage.click(itemSayisi);
                ReusableMethods.bekle(5);
                actualItemNumber = wishlistPage.wishlistResult.getText();
                strNumber = actualItemNumber.substring(12,14);
                number = Integer.parseInt(strNumber);
                Assert.assertTrue(number == 16 || number < 16);
                logger.info("Secilen item sayisi kadar sayida urun listelendigini dogruladi");
                break;
            case "Show 24 Item's":
                itemSayisi = wishlistPage.wishlistFilterShow24items;
                basePage.click(itemSayisi);
                ReusableMethods.bekle(5);
                actualItemNumber = wishlistPage.wishlistResult.getText();
                strNumber = actualItemNumber.substring(12,14);
                number = Integer.parseInt(strNumber);
                Assert.assertTrue(number == 24 || number < 24);
                logger.info("Secilen item sayisi kadar sayida urun listelendigini dogruladi");
                break;
            case "Show 32 Item's":
                itemSayisi = wishlistPage.wishlistFilterShow32items;
                basePage.click(itemSayisi);
                ReusableMethods.bekle(5);
                actualItemNumber = wishlistPage.wishlistResult.getText();
                strNumber = actualItemNumber.substring(12,14);
                number = Integer.parseInt(strNumber);
                Assert.assertTrue(number == 32 || number < 32);
                logger.info("Secilen item sayisi kadar sayida urun listelendigini dogruladi");
                break;
        }
    }


    @Then("Wishlist'te urunlerin uzerine gelindiginde Compare ikonunun goruntulendigini dogrular")
    public void wishlistTeUrunlerinUzerineGelindigindeCompareIkonununGoruntulendiginiDogrular() {
        actions.moveToElement(wishlistPage.wishlistFirstProduct).perform();
        ReusableMethods.bekle(1);
        Assert.assertTrue(wishlistPage.wishlistFirstCompare.isDisplayed());
        logger.info("Wishlist'te urunlerin uzerine gelindiginde Compare ikonunun goruntulendigini dogruladi");
    }
}
