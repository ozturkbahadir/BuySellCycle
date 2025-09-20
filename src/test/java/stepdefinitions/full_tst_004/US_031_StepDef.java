package stepdefinitions.full_tst_004;

import config.ConfigReader;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import pages.CartPage;
import pages.HomePage;
import utils.ExcelReader;
import utils.JSUtilities;
import utils.LoggerHelper;
import utils.ReusableMethods;

public class US_031_StepDef {

    private static final LoggerHelper logger = new LoggerHelper();
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");

    BasePage basePage = new BasePage(driver);
    HomePage homePage = new HomePage(driver);
    CartPage cartPage = new CartPage(driver);

    String gidilecekUrunBasligi;
    String gidilenUrunBasligi;

    int urunSayisi;
    int guncelUrunSayisi;
    int urunFiyati;
    int guncelUrunFiyati;

    WebElement oge = null;
    String secilenOgeStr;

    @When("ana sayfada bulunan Cart butonuna tiklar")
    public void ana_sayfada_bulunan_cart_butonuna_tiklar() {
        basePage.click(homePage.cartButton);
        logger.info("Cart butonuna basıldı.");
    }

    @Then("Cart sayfasina erisildigini dogrular")
    public void cart_sayfasina_erisildigini_dogrular() {
        Assert.assertTrue(cartPage.orderSummaryHeader.isDisplayed());
        logger.info("Order Summary görüntülendi.");
    }

    @Then("listedeki {int}. siradaki urunun bilgilerinin gorunur oldugunu dogrular")
    public void listedekiSiradakiUrununBilgilerininGorunurOldugunuDogrular(int urunSirasi) {
        Assert.assertTrue(cartPage.productLinkButtons.get(urunSirasi-1).isDisplayed());
        logger.info("Ürün linki butonunun görünürlüğü doğrulandı.");

        Assert.assertTrue(cartPage.priceInformationTexts.get(urunSirasi-1).isDisplayed());
        logger.info("Ürün PRICE text'i görünürlüğü doğrulandı.");

        Assert.assertTrue(cartPage.quantityInformationTexts.get(urunSirasi-1).isDisplayed());
        logger.info("Ürün QUANTITY text'i görünürlüğü doğrulandı.");

        Assert.assertTrue(cartPage.subTotalTexts.get(urunSirasi-1).isDisplayed());
        logger.info("Ürün SUBTOTAL text'i görünürlüğü doğrulandı.");
    }

    @When("{int}. urunun linkine tiklar")
    public void urununLinkineTiklar(int gidilecekUrununSirasi) {
        JSUtilities.scrollToElement(driver,cartPage.orderSummaryHeader);
        ReusableMethods.bekle(1);
        gidilecekUrunBasligi = cartPage.productLinkButtons.get(gidilecekUrununSirasi-1).getText();

        basePage.click(cartPage.productLinkButtons.get(gidilecekUrununSirasi-1));
        logger.info("Gidilecek ürün linkine tıklar.");
    }


    @Then("urunun linkine gittigi dogrulanir")
    public void urununLinkineGittigiDogrulanir() {

        gidilenUrunBasligi = cartPage.productTitleOnPage.getText();
        logger.info("Cart sayfasındaki ürün başlığı ile ürün sayfasındaki ürün başlığının aynı olduğu doğrulandı.");

        boolean control = gidilenUrunBasligi.equals(gidilecekUrunBasligi);
        if (control) {
            logger.info("Cart sayfasındaki ürün ile yönlendirilen ürünün aynı olduğu doğrulandı.");
        } else {
            logger.error("Cart sayfasındaki ürün ile yönlendirilen ürünün aynı değildir.");
        }
        Assert.assertEquals("Yönlendirilen ürün ile cart'daki ürün aynı değildir.",gidilenUrunBasligi, gidilecekUrunBasligi);
    }


    @When("{int}. urunun urun sayisini artirir")
    public void urununUrunSayisiniArtirir(int urunSirasi) {

        urunSayisi = Integer.parseInt(cartPage.quantityInformationTexts.get(urunSirasi-1).getAttribute("value"));
        urunFiyati = Integer.parseInt(cartPage.subTotalTexts.get(urunSirasi-1).getText().replaceAll("\\D",""));
        ReusableMethods.bekle(2);

        basePage.click(cartPage.productPlusButtons.get(urunSirasi-1));
        logger.info("Ürün sayısını artırmak için '+' butonuna tıklandı.");

    }


    @Then("{int}. urun adedinin ve subtotal bilgisinin guncellendigi dogrulanir")
    public void urunAdedininVeSubtotalBilgisininGuncellendigiDogrulanir(int urunSirasi) {

        ReusableMethods.bekle(2);
        guncelUrunSayisi = Integer.parseInt(cartPage.quantityInformationTexts.get(urunSirasi-1).getAttribute("value"));
        guncelUrunFiyati = Integer.parseInt(cartPage.subTotalTexts.get(urunSirasi-1).getText().replaceAll("\\D",""));

        if (guncelUrunSayisi > urunSayisi){
            Assert.assertEquals(guncelUrunSayisi, urunSayisi + 1);
            logger.info("Ürün sayısının 1 arttığı doğrulandı.");

            Assert.assertTrue(guncelUrunFiyati>urunFiyati);
            logger.info("Ürün fiyatının arttığı doğrulandı.");
        }
        else if (guncelUrunSayisi < urunSayisi){
            Assert.assertEquals(guncelUrunSayisi, urunSayisi - 1);
            logger.info("Ürün sayısının 1 azaldığı doğrulandı.");

            Assert.assertTrue(guncelUrunFiyati<urunFiyati);
            logger.info("Ürün fiyatının azaldığı doğrulandı.");
        }

        else {
            Assert.assertEquals(guncelUrunSayisi, urunSayisi);
            logger.info("Ürün sayısı ve subtotal bilgisi değişmedi.");
        }

    }

    @When("{int}. urunun sayisini azaltir")
    public void urununSayisiniAzaltir(int urunSirasi) {
        JSUtilities.scrollToElement(driver,cartPage.orderSummaryHeader);
        urunSayisi = Integer.parseInt(cartPage.quantityInformationTexts.get(urunSirasi-1).getAttribute("value"));
        urunFiyati = Integer.parseInt(cartPage.subTotalTexts.get(urunSirasi-1).getText().replaceAll("\\D",""));
        ReusableMethods.bekle(2);

        basePage.click(cartPage.productMinusButtons.get(urunSirasi-1));
        logger.info("Ürün sayısını azaltmak için '-' butonuna tıklandı.");
    }

    @Then("urun sayisi azaltilamayacagini bildiren bir hata verir")
    public void urunSayisiAzaltilamayacaginiBildirenBirHataVerir() {
        ReusableMethods.bekle(1);
        Assert.assertTrue(cartPage.minimumQuantityErrorMessage.isDisplayed());
        logger.info("Ürün sayısı minimum sayıda olduğu için azaltma yapılamadığı doğrulandı.");
    }

    @When("cart sayfasindaki {string} butonuna tiklanir")
    public void cartSayfasindakiButonunaTiklanir(String tiklanacakOge) {
        JSUtilities.scrollToElement(driver,cartPage.orderSummaryHeader);
        ReusableMethods.bekle(1);

        secilenOgeStr = tiklanacakOge;

        switch (tiklanacakOge){
            case "CONTINUE SHOPPING":
                oge = cartPage.continueShoppingButton;
                basePage.click(oge);
                logger.info(tiklanacakOge+" butonuna tıklanıldı.");
                ReusableMethods.bekle(1);

                break;

            case "PROCEED TO CHECKOUT":
                oge = cartPage.proceedToCheckoutButton;
                basePage.click(oge);
                logger.info(tiklanacakOge+" butonuna tıklanıldı.");
                ReusableMethods.bekle(1);

                break;
        }
    }

    @Then("ilgili sayfaya gittigi dogrulanir")
    public void ilgiliSayfayaGittigiDogrulanir() {

        if (secilenOgeStr.equals("CONTINUE SHOPPING")){
            String gidilenUrl = driver.getCurrentUrl();
            Assert.assertEquals(gidilenUrl, ConfigReader.getProperty("bscUrl"));
        }
        else if (secilenOgeStr.equals("PROCEED TO CHECKOUT")){
            Assert.assertTrue(cartPage.proceedToCheckoutShippingAddressHeader.isDisplayed());
        }

    }

    @Then("Order Summary basliginin ve altindaki bilgilerin gorundugu dogrulanir")
    public void orderSummaryBasligininVeAltindakiBilgilerinGorunduguDogrulanir() {
        for (int i=1;i<=5; i++){
            Assert.assertTrue(cartPage.orderSummaryHeader.isDisplayed());
            logger.info("Order Summary başlığının varlığı sorgulandı.");

            WebElement orderSummaryInfoBasliklari = driver.findElement(By.xpath("(//*[@class='single_total_left flex-fill'])["+ i +"]"));
            WebElement orderSummaryCommentInfo = driver.findElement(By.xpath("(//*[@class='single_total_left flex-fill'])["+i+"]"));

            Assert.assertTrue(orderSummaryInfoBasliklari.isDisplayed());
            logger.info("Order Summary başlıklarından "+i+". başlık görüntülendi.");

            Assert.assertTrue(orderSummaryCommentInfo.isDisplayed());
            logger.info("Order Summary'de "+i+". başlığın açıklaması görüntülendi.");
        }


    }

    @When("{int}. siradaki urunu silmek icin cop kutusu simgesine tiklar")
    public void siradakiUrunuSilmekIcinCopKutusuSimgesineTiklar(int silinecekUrunSirasi) {

        if (!cartPage.productDeleteButtons.isEmpty()){
            urunSayisi = cartPage.productDeleteButtons.size();

            JSUtilities.scrollToElement(driver,cartPage.subTotalTitle);
            ReusableMethods.bekle(1);

            basePage.click(cartPage.productDeleteButtons.get(silinecekUrunSirasi-1));
            ReusableMethods.bekle(1);
            logger.info("Silinecek ürünün çöp kutusu simgesine tıklanır.");

            guncelUrunSayisi = cartPage.productDeleteButtons.size();
        }
        else {
            System.out.println("Cart sayfasında ürün bulunmamaktadır.");
        }

    }

    @Then("urunun silindigi kontrol edilir")
    public void urununSilindigiKontrolEdilir() {
        Assert.assertEquals(urunSayisi-1,guncelUrunSayisi);
        logger.info("Ürünün silindiği doğrulandı.");
    }

    @Then("{int}. urunun indirim miktarinin gorunur oldugunu sorgular")
    public void urununIndirimMiktarininGorunurOldugunuSorgular(int urunSirasi) {

        Assert.assertTrue(cartPage.discountAmountOfProducts.get(urunSirasi-1).isDisplayed());
        logger.info("Ürünün indirim miktarının görüntülendiği doğrulandı.");

        int indirimMiktari = Integer.parseInt(cartPage.discountAmountOfProducts.get(urunSirasi-1).getText().replaceAll("\\D",""));
        System.out.println(indirimMiktari);
        Assert.assertTrue(indirimMiktari>0);
        logger.info("Ürünün indirim miktarının 0'dan büyük olduğu doğrulandı.");

    }

}
