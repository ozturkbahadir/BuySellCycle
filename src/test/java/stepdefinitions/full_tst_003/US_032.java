package stepdefinitions.full_tst_003;

import com.github.javafaker.Faker;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import pages.CartPage;
import pages.CheckoutPage;
import pages.HomePage;

public class US_032 {

    private static final Logger logger = LogManager.getLogger(US_032.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;

    HomePage homePage = new HomePage(driver);
    CartPage cartPage = new CartPage(driver);
    CheckoutPage checkoutPage = new CheckoutPage(driver);
    Faker faker = new Faker();
    BasePage basePage = new BasePage(driver);

    @And("Proceed To Checkout butona tiklar")
    public void proceedToCheckoutButonaTiklar() {

        basePage.click(cartPage.proceedToCheckoutButton);
        logger.info("Cart sayfasında Proceed To Checkout butonuna tıklandı ");


    }


    @Then("Checkout sayfasinda {string} gorunur oldugunu test eder")
    public void checkout_sayfasinda_gorunur_oldugunu_test_eder(String productInfoKey) {

        WebElement productInfo = null;

        switch (productInfoKey) {
            case "TotalProduct":
                productInfo = checkoutPage.totalProduct;
                Assert.assertTrue(productInfo.isDisplayed());
                logger.info("Toplam ürün sayısı ITEM(S) başlığı altında görüntülendi");
                break;

            case "QtyInfo":
                productInfo = checkoutPage.qtyText;
                Assert.assertTrue(productInfo.isDisplayed());
                logger.info("Her üründen kaç adet alındığı Quantity başlığı altında görüntülendi");
                break;

            case "PriceInfo":
                productInfo = checkoutPage.priceText;
                Assert.assertTrue(productInfo.isDisplayed());
                logger.info("Ürün fiyatı Price başlığı altında görüntülendi");
                break;

        }

    }

    @Then("Checkout sayfasinda odenecek toplam tutarin gorunur oldugunu test eder")
    public void checkoutSayfasindaOdenecekToplamTutarinGorunurOldugunuTestEder() {

        Assert.assertTrue(checkoutPage.totalPrice.isDisplayed());
        logger.info("Toplam sepet tutarı görüntülendi");

    }


    @Then("Checkout sayfasinda Contact Information bilgilerinin gorunur oldugunu test eder")
    public void checkoutSayfasindaContactInformationBilgilerininGorunurOldugunuTestEder() {

        Assert.assertTrue(checkoutPage.contactInformationText.isDisplayed());
        logger.info("Contact information altında hesap bilgileri görüntülendi");

    }


    @Then("Checkout sayfasinda Note kutusunun aktifligini test eder")
    public void checkoutSayfasindaNoteKutusununAktifliginiTestEder() {

        Assert.assertTrue(checkoutPage.noteBox.isEnabled());
        logger.info("Note kutusu aktif");

    }

    @Then("Checkout sayfasinda Subscriber aktif calistigini test eder")
    public void checkoutSayfasindaSubscriberAktifCalistiginiTestEder() {

        basePage.type(checkoutPage.subsEmailBox, faker.internet().emailAddress());
        logger.info("Subscriber Email box'a geçerli bir Email girildi");

        basePage.click(checkoutPage.subsButton);
        logger.info("Subscriber butonuna tıklandı");


        Assert.assertTrue(checkoutPage.successMessage.isDisplayed());
        logger.info("Subscriber onay mesajı alındı");


    }

    @Then("Checkout sayfasinda I agree with the terms and conditions kutusunun isaretleme zorunlulugunu test eder")
    public void checkoutSayfasindaIAgreeWithTheTermsAndConditionsKutusununIsaretlemeZorunlulugunuTestEder() {

        basePage.click(checkoutPage.termsCheckBox);
        logger.info("I agree with the terms and conditions checkbox işareti kaldırılmak için tıklandı");

        basePage.click(checkoutPage.continueToShippingButton);
        logger.info("Continue To Shipping butonuna tıklandı");


        Assert.assertTrue(checkoutPage.checkBoxErrorText.isDisplayed());
        logger.info("Hata mesajı alındı");


    }

    @Then("Checkout sayfasinda {string} aktif oldugunu test eder")
    public void checkoutSayfasindaAktifOldugunuTestEder(String buttonKey) {

        WebElement button = null;

        switch (buttonKey) {
            case "ContinueToShippingButton":
                button = checkoutPage.continueToShippingButton;
                Assert.assertTrue(button.isEnabled());
                logger.info("Continue To Shipping butonu aktif");
                break;

            case "ReturnToCartButton":
                button = checkoutPage.returnToCartButton;
                Assert.assertTrue(button.isEnabled());
                logger.info("Return To Cart butonu aktif");
                break;

        }
    }
}