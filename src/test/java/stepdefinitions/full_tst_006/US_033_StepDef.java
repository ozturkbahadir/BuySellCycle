package stepdefinitions.full_tst_006;

import config.ConfigReader;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import pages.BasePage;
import pages.CartPage;
import pages.HomePage;
import pages.PaymentPage;
import utils.ExcelReader;
import utils.JSUtilities;
import utils.ReusableMethods;

import java.util.List;
import java.util.NoSuchElementException;

public class US_033_StepDef {
    private static final Logger logger = LoggerFactory.getLogger(US_033_StepDef.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;


    HomePage homePage = new HomePage(driver);
    BasePage basePage = new BasePage(driver);
    CartPage cartPage = new CartPage(driver);
    PaymentPage paymentPage = new PaymentPage(driver);

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    List<List<String>> datalar = excelReader.readSheet("US_033");
    String data;


    @And("HomePage Header'da bulunan cart'a tıklar.")
    public void home_page_header_da_bulunan_cart_a_tıklar() {
        homePage.cartButton.click();
        logger.info("Cart sayfası goruntulendi");
    }

    @And("Cart sayfasinda Proceed to checkout butonuna tıklar.")
    public void cartSayfasindaProceedToCheckoutButonunaTıklar() {
        JSUtilities.clickWithJS(driver, cartPage.proceedToCheckoutButton);
        logger.info(" Checkout sayfası goruntulendı ");

    }


    @And("Checkout sayfasında  Payment altında Stripe check boxa tıklar.")
    public void checkoutSayfasındaPaymentAltındaStripeCheckBoxaTıklar() {
        paymentPage.stripeButton.click();
        logger.info("Payment Type  Stripe secildi ");

    }

    @And("Checkout sayfasında Continue To Shipping butonuna tıklar")
    public void checkoutSayfasındaContinueToShippingButonunaTıklar() {
        JSUtilities.clickWithJS(driver, paymentPage.continueToShippingButton);
        logger.info(" Biling Adress ve Payment Types goruntulendi. ");
    }

    @And("Checkout  sayfasndan  Order now butonuna tıklar.")
    public void checkoutSayfasndanOrderNowButonunaTıklar() {
        JSUtilities.clickWithJS(driver, paymentPage.orderNowButton);
        logger.info(" Stripe Payment sayfasigoruntulendi. ");

    }


    @Then("kullanici odeme sayfasina gecis yapabildigini Pay butonunun aktifligi ile dogrular.")
    public void kullaniciOdemeSayfasinaGecisYapabildiginiPayButonununAktifligiIleDogrular() {
        List<WebElement> iframeListesi = driver.findElements(By.tagName("iframe"));
        //System.out.println("Sayfadaki iframe sayisi : " + iframeListesi.size());
        driver.switchTo().frame(iframeListesi.get(0));

        Assert.assertTrue(paymentPage.payButtonId.isEnabled());
        logger.info("kullanici odeme sayfasina gecis yapabildigini Pay butonunun aktifligi doğrulandı. ");
    }

    @Then("kullanici Shipto bilgileri goruntuleyerek dogrular.")
    public void kullaniciShiptoBilgileriGoruntuleyerekDogrular() {
        String actualShipToInf = paymentPage.shipToInformation.getText();
        String expectedShipToInf = data = "Mahalle";

        Assert.assertTrue(actualShipToInf.contains(expectedShipToInf));


    }

    @Then("kullanici Contact bilgileri goruntuleyerek dogrular.")
    public void kullaniciContactBilgileriGoruntuleyerekDogrular() {
        String actualContactInf = paymentPage.contactInformation.getText();
        String expectedContactInf = data = "@gmail.com";
        System.out.println(paymentPage.shipToInformation.getText());


        Assert.assertTrue(actualContactInf.contains(expectedContactInf));
    }

    /// ////////////////////////////////*************************************************************************////
    @Then("kullanici odeme seceneklerinden {string} butonlarinin aktif oldugunu dogrular")
    public void kullaniciOdemeSeceneklerindenButonlarininAktifOldugunuDogrular(String paymentTypesKey) {
        WebElement paymentTypes = null;
        switch (paymentTypesKey) {
            case "Cash On Delivery":
                paymentTypes = paymentPage.cashOnDeliveryButton;
                Assert.assertTrue(paymentTypes.isEnabled());
                logger.info("Cash On Delivery butonunun aktif olduğu doğrulandı");
                break;
            case "Stripe":
                paymentTypes = paymentPage.stripeButton;
                Assert.assertTrue(paymentTypes.isEnabled());
                logger.info("Stripe butonunun aktif olduğu doğrulandı");
                break;
        }
    }

    @Then("kullanici fatura seceneklerinden {string} butonlarinin aktif oldugunu dogrular")
    public void kullaniciFaturaSeceneklerindenButonlarininAktifOldugunuDogrular(String billingTypesKey) {
        WebElement billingTypes = null;
        switch (billingTypesKey) {
            case "Same Address":
                billingTypes = paymentPage.sameAdressButton;
                Assert.assertTrue(billingTypes.isEnabled());
                logger.info("Same as shipping address butonunun akrif olduğu doğrulandı");
                break;
            case "Different Address":
                billingTypes = paymentPage.differentAdressButton;
                Assert.assertTrue(billingTypes.isEnabled());
                logger.info("Use a different billing address butonunun aktif olduğu doğrulandı");
                break;
        }
    }

    @And("kupon kutusuna excel uzerinden aldigi gecerli kupon girer")
    public void kuponKutusunaExcelUzerindenAldigiGecerliKuponGirer() {
        data = datalar.get(1).get(0);
        basePage.type(paymentPage.couponCodeBox, data);
        logger.info("Kupon kodunun girildiği kutuya geçerli bir kupon girildi");
    }

    @And("Apply butonuna tiklar")
    public void applyButonunaTiklar() {
        JSUtilities.clickWithJS(driver, paymentPage.couponApplyButton);
        ReusableMethods.bekle(1);
        logger.info("Apply butonuna tıklandı");
    }

    @Then("kuponun gecerli oldugunu test eder")
    public void kuponunGecerliOldugunuTestEder() {
        Assert.assertTrue(paymentPage.validCouponCodeText.isDisplayed());
        logger.info("Var olan kuponların kullanılabildiği doğrulandı");
    }

    @And("kupon kutusuna excel uzerinden aldigi gecersiz kupon girer")
    public void kuponKutusunaExcelUzerindenAldigiGecersizKuponGirer() {
        data = datalar.get(1).get(1);
        basePage.type(paymentPage.couponCodeBox, data);
        logger.info("Kupon kodunun girildiği kutuya geçersiz bir kupon girildi");
    }

    @Then("kuponun gecersiz oldugunu test eder")
    public void kuponunGecersizOldugunuTestEder() {
        Assert.assertTrue(paymentPage.jsInvalidCouponText.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("Geçersiz kupon girildiğinde hata mesajı alındığı doğrulandı");
    }

    @Then("Order now butonunun aktif oldugunu test eder")
    public void orderNowButonununAktifOldugunuTestEder() {
        Assert.assertTrue(paymentPage.orderNowButton.isEnabled());
        logger.info("Order Now butonunun aktif olduğu doğrulandı");
    }

    @Then("Return to Information butonunun aktif oldugunu test eder")
    public void returnToInformationButonununAktifOldugunuTestEder() {
        Assert.assertTrue(paymentPage.returnToInformationButton.isEnabled());
        logger.info("Return to Information butonunun aktif olduğu doğrulandı");
    }

    @And("Order now butonuna tıklar")
    public void orderNowButonunaTıklar() {
        JSUtilities.clickWithJS(driver, paymentPage.orderNowButton);
        ReusableMethods.bekle(1);
        logger.info("Order Now Butonuna tıklandı");
    }

    @Then("Order Confirmation sayfasına gidildigini test eder")
    public void orderConfirmationSayfasınaGidildiginiTestEder() {
        Assert.assertTrue(paymentPage.orderSummaryText.isDisplayed());
        logger.info("Order Confirmation sayfasına gidildiği doğrulandı");
    }

    @Then("Order Number numarasının görünür olduğunu test eder")
    public void orderNumberNumarasınınGörünürOlduğunuTestEder() {
        Assert.assertTrue(paymentPage.orderNumberText.isDisplayed());
        logger.info("Order Number numarasının görünür olduğu doğrulandı");
    }

    @And("view order butonuna tıklar")
    public void viewOrderButonunaTıklar() {
        basePage.click(paymentPage.viewOrderButton);
        logger.info("View Order Butonuna tıklandı");
    }

    @Then("My Purchase Order Details sayfasına gidildigini test eder")
    public void myPurchaseOrderDetailsSayfasınaGidildiginiTestEder() {
        Assert.assertTrue(paymentPage.orderStatus.isDisplayed());
        logger.info("My Purchase Order Details sayfasına gidildigi doğrulandı");
    }

    @And("Continue Shopping butonuna tıklar")
    public void continueShoppingButonunaTıklar() {

        JSUtilities.clickWithJS(driver, paymentPage.continueShoppingButton);
        logger.info("Continue Shopping Butonuna tıklandı");
    }

    @Then("Continue Shopping butonunun ana sayfaya yönlendirdigini test eder")
    public void continueShoppingButonununAnaSayfayaYönlendirdiginiTestEder() {
        String expectedUrl = ConfigReader.getProperty("bscUrl");
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(expectedUrl, actualUrl);
        logger.info("Continue Shopping butonunun ana sayfaya yönlendirdigi doğrulandı");
    }


    @And("kullanici  gecerli email girer")
    public void kullaniciGecerliEmailGirer() {

        paymentPage.emailBox.click();
        JSUtilities.setInputFieldWithJS(driver, paymentPage.emailBoxcss, "customer.ceren@gmail.com");
        //paymentPage.emailBox.sendKeys("customer.ceren@gmail.com");

        logger.info("email girildi");

    }

    @And("kullanici  gecerli  creditCardNumber girer")
    public void kullaniciGecerliCreditCardNumberGirer() {
        //paymentPage.cardNumberBox.click();
        JSUtilities.clickWithJS(driver, paymentPage.cardNumberBox);
        JSUtilities.setInputFieldWithJS(driver, paymentPage.cardNumberBox, "4242424242424242");

        //paymentPage.cardNumberBox.sendKeys("4242424242424242");

        // basePage.type(paymentPage.cardNumberBox,"4242424242424242");
        logger.info("cardnumver girildi");

    }

    @And("kullanici  gecerli  expericateDate girer")
    public void kullaniciGecerliExpericateDateGirer() {
        paymentPage.expirationDateBox.click();
        paymentPage.expirationDateBox.sendKeys("1225");

        //basePage.type(paymentPage.expirationDateBox,"1225");
        logger.info("epericateDate girildi");

    }

    @And("kullanici  gecerli  cVc girer")
    public void kullaniciGecerliCVcGirer() {
        paymentPage.cvcBox.click();
        paymentPage.cvcBox.sendKeys("987");
        basePage.type(paymentPage.cvcBox, "987");
        logger.info("cvc girildi");


    }

    @And("kullanici  pay butonuna tıklar")
    public void kullaniciPayButonunaTıklar() {
        paymentPage.payButtonId.click();
        logger.info("odeme islemi tamamlandı");


    }

    @And("ship to  informationu editlemek icin change linkine tıklar")
    public void shipToInformationuEditlemekIcinChangeLinkineTıklar() {
        JSUtilities.clickWithJS(driver, paymentPage.shipToChangeButton);
    }

    @And("contact  informationu editlemek icin change linkine tıklar")
    public void contactInformationuEditlemekIcinChangeLinkineTıklar() {
        JSUtilities.clickWithJS(driver, paymentPage.contactChangeButton);
    }

    @And("payment type cash on delivery tıklar")
    public void paymentTypeCashOnDeliveryTıklar() {
        JSUtilities.clickWithJS(driver, paymentPage.cashOnDeliveryButton);
    }

    @Then("Thank you for your purchase!  mesajinin görünür olduğunu test eder")
    public void thankYouForYourPurchaseMesajininGörünürOlduğunuTestEder() {
        Assert.assertTrue(paymentPage.successOrderMessage.isDisplayed());
        logger.info("Thank you for your purchase! mesajinin görünür olduğu doğrulandı");
    }


    @Then("Order Summary basligi altinda subtotalPrice'in gorundugu dogrulanir")
    public void orderSummaryBasligiAltindaSubtotalPriceInGorunduguDogrulanir() {
        String actualSubTotalPrice = paymentPage.subTotalPrice.getText();
        String expectedSubTotalPrice = "$";
        Assert.assertTrue(actualSubTotalPrice.contains(expectedSubTotalPrice));
    }



    @Then("shipto bilgilerini editleyebildigini adresslist goruntuleyerek dogrular")
    public void shiptoBilgileriniEditleyebildiginiAdresslistGoruntuleyerekDogrular() {
        logger.info("Adres listesi kontrol ediliyor...");
        try {
            boolean isAddressListDisplayed = paymentPage.editShipToAddres.isDisplayed();
            Assert.assertTrue("Adres listesi görünmüyor veya yanlış sayfadasınız", isAddressListDisplayed);
            logger.info("Adres listesi başarıyla görüntülendi.");
        } catch (NoSuchElementException e) {
            logger.error("Adres listesi bulunamadı. Sayfa yanlış yönlendirilmiş olabilir.", e);
            Assert.fail("Adres listesi bulunamadı. Sayfa yanlış yönlendirilmiş olabilir.");
        }
    }

    @Then("contact bilgilerini editleyebildigini emailbox goruntuleyerek dogrular")
    public void contactBilgileriniEditleyebildiginiEmailboxGoruntuleyerekDogrular() {
        logger.info("Email textbox kontrol ediliyor...");
        try {
            WebElement emailBox = paymentPage.editContactEmailBox;
            if (emailBox.isDisplayed()) {
                logger.info("Email textbox başarıyla görüntülendi.");
                Assert.assertTrue("Email textbox görüntülendi", true);
            } else {
                logger.error("Email textbox bulunamadı veya görünmüyor.");
                Assert.fail("Email textbox bulunamadı veya görünmüyor.");
            }
        } catch (NoSuchElementException e) {
            logger.error("Email textbox locate edilemedi. Sayfa yanlış olabilir veya textbox hiç yok.", e);
            logger.error("Mevcut URL: " + driver.getCurrentUrl());
            Assert.fail("Email textbox locate edilemedi. Sayfa yanlış olabilir veya textbox hiç yok.");
        }
    }

    @And("payment type stripe tıklar")
    public void paymentTypeStripeTıklar() {
        JSUtilities.clickWithJS(driver, paymentPage.stripeButton);
    }

    @And("Checkout  sayfasndan  Pay now butonuna tıklar.")
    public void checkoutSayfasndanPayNowButonunaTıklar() {
        JSUtilities.clickWithJS(driver, paymentPage.payButton);
        logger.info(" Stripe Payment sayfasi goruntulendi. ");
    }
    /*
     @When("Kullanici Sifre alanini bos birakir")
    public void kullanici_sifre_alanini_bos_birakir() {
        List<List<String>> data = excelReader.readSheet("Gecersiz Kullanici Info");
        String email = data.get(3).get(0);
        loginPage.emailTextBox.click();
        loginPage.emailTextBox.sendKeys(email);
        loginPage.passwordTextBox.click();
        loginPage.passwordTextBox.clear();
        ReusableMethods.bekle(5);
        logger.info("Kullanici sifre alanini bos birakti");



     */
}
