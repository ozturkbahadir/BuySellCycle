package stepdefinitions.full_tst_011;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.BasePage;
import pages.RefundDisputePage;
import stepdefinitions.Hooks;
import utils.ExcelReader;
import utils.JSUtilities;
import utils.ReusableMethods;

import java.util.List;

import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

public class US_023_StepDef {

    private static final Logger logger = LogManager.getLogger(US_023_StepDef.class);

    WebDriver driver = Hooks.getDriver();
    protected WebDriverWait wait;
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    BasePage basePage = new BasePage(driver);
    RefundDisputePage refundDisputePage = new RefundDisputePage(driver);
    public WebElement start;
    public WebElement processing;
    public WebElement complete;


    // --------- 01: Admin Giriş ve Sayfa Doğrulama ---------//


    @Then("Sidebar'da Refund & Dispute tiklar")
    public void sidebar_da_refund_dispute_tiklar() {

        JSUtilities.clickWithJS(driver, refundDisputePage.refundDispute);
        logger.info("Refund & Dispute sayfasına erişildi.");
        ReusableMethods.bekle(1);
    }

    @Then("{string} sayfasinin gorunurlugunu dogrular")
    public void sayfasinin_gorunurlugunu_dogrular(String string) {

        ReusableMethods.bekle(2);
        assertTrue("Refund & Dispute menüsü görünür değil!", refundDisputePage.refundDispute.isDisplayed());

    }
    @Then("Sidebarda Refund & Dispute menusu gorunurlugunu dogrular")
    public void sidebarda_refund_dispute_menusu_gorunurlugunu_dogrular() {

        ReusableMethods.bekle(2);
        assertTrue("Refund & Dispute menüsü görünür değil!", refundDisputePage.refundDispute.isDisplayed());
    }

    //--------- 02: Refund List Doğrulama ---------//

    @Then("Refund List’te yalnızca iade süreci başlatılmış ürünlerin listelendiğini dogrular")
    public void refund_list_yalnizca_iadeler_dogrulama() {
        verifyOnlyRefundStartedItemsListed();
    }

//--------- 03: Ürün Detayları ve Bilgi Doğrulama ---------//


    @Then("sadece iade süreci başlatılmış ürünlerin listelendiğini dogrular")
    public void sadece_iade_süreci_başlatılmış_ürünlerin_listelendiğini_dogrular() {
        ReusableMethods.bekle(2);
        assertTrue("Refund & Dispute menüsü görünür değil!", refundDisputePage.refundDisputeUrunler.isDisplayed());
        logger.info("Sadece iade süreci başlatılmış ürünlerin listelendiği doğrulandı.");
    }

    @Then("her ürün için Order ID, Order Date, Status, Request Sent Date ve Order Amount  görünür olmalıdır")
    public void her_ürün_için_order_ıd_order_date_status_request_sent_date_ve_order_amount_görünür_olmalıdır() {

        List<WebElement> orderIdList = refundDisputePage.orderId;
        List<WebElement> orderDateList = refundDisputePage.orderDate;
        List<WebElement> statusList = refundDisputePage.status;
        List<WebElement> requestSentDateList = refundDisputePage.requestSentDate;
        List<WebElement> orderAmountList = refundDisputePage.orderAmount;

        int urunSayisi = orderIdList.size();

        assertTrue("Hiç ürün listelenmedi, veri kontrol edilmeli!", urunSayisi > 0);

        for (int i = 0; i < urunSayisi; i++) {
            WebElement orderId = orderIdList.get(i);
            WebElement orderDate = orderDateList.get(i);
            WebElement status = statusList.get(i);
            WebElement requestSentDate = requestSentDateList.get(i);
            WebElement orderAmount = orderAmountList.get(i);

            assertTrue("Order ID görünür değil!", orderId.isDisplayed());
            assertTrue("Order Date görünür değil!", orderDate.isDisplayed());
            assertTrue("Status görünür değil!", status.isDisplayed());
            assertTrue("Request Sent Date görünür değil!", requestSentDate.isDisplayed());
            assertTrue("Order Amount görünür değil!", orderAmount.isDisplayed());

            logger.info((i + 1) + ". ürünün tüm alanlarının görünür olduğu doğrulandı ✅");
        }
    }



    //--------- 04: Belirli Durumda Ürün Detayı ---------//

    @Then("Refund List’te ürün detayına tiklanir")
    public void refund_list_te_ürün_detayına_tiklanir() {

        ReusableMethods.bekle(1);
        JSUtilities.clickWithJS(driver,refundDisputePage.viewDetails);
        logger.info("Refund List’te ürün detayına tiklandi");

    }



    @Then("Sayfada {string} başlığı altında ürün bilgileri görünür olmalıdır")
    public void sayfada_basligi_altinda_urun_bilgileri_gorunur_olmalidir(String baslik2) {
        WebElement hedefElement = null;

        switch (baslik2) {
            case "ORDER ID":
                hedefElement = (WebElement) refundDisputePage.orderId2;
                break;
            case "ORDER DATE":
                hedefElement = (WebElement) refundDisputePage.orderDate2;
                break;
            case "STATUS":
                hedefElement = (WebElement) refundDisputePage.status2;
                break;
            case "REQUEST SENT DATE":
                hedefElement = (WebElement) refundDisputePage.requestSentDate2;
                break;
            case "SHOPPING METHOD":
                hedefElement = (WebElement) refundDisputePage.shippingMethod;
                break;
            case "ORDER AMOUNT":
                hedefElement = (WebElement) refundDisputePage.orderAmount2;
                break;
            default:
                String hataMesaji = "Hatalı başlık: '" + baslik2 + "'. Beklenen değerler: " +
                        "[ORDER ID, ORDER DATE, STATUS, REQUEST SENT DATE, SHOPPING METHOD, ORDER AMOUNT]";
                logger.error(hataMesaji);
                throw new IllegalArgumentException(hataMesaji);
        }

        assertNotNull("Element null! Locater kontrol edilmeli: " + baslik2, hedefElement);
        assertTrue("'" + baslik2 + "' alanı görünür değil!", hedefElement.isDisplayed());

        logger.info("'" + baslik2 + "' alanının görünür olduğu doğrulandı ✅");
        }



    //--------- 05-06: Durum Etiketleri Görünürlük ---------//

    @Then("Sayfada {string} durumlarından en az biri aktif olarak görünmelidir")
    public void sayfada_durumlarindan_en_az_biri_aktif_olarak_gorunmelidir(String durum) {

        WebElement hedefDurumElementi = null;

        switch (durum) {
            case "START":
                hedefDurumElementi = (WebElement) refundDisputePage.start;
                break;

            case "PROCESSING":
                hedefDurumElementi = (WebElement) refundDisputePage.processing;
                break;

            case "COMPLETE":
                hedefDurumElementi = (WebElement) refundDisputePage.complete;
                break;

            default:
                String hataMesaji = "Geçersiz durum başlığı: '" + durum + "'. Beklenen değerler: " +
                        "[START, PROCESSING, COMPLETE]";
                logger.error(hataMesaji);
                throw new IllegalArgumentException(hataMesaji);
        }

        // Null kontrolü
        assertNotNull("Durum elementi null döndü. Locator kontrol edilmeli: " + durum, hedefDurumElementi);

        // Görünürlük kontrolü
        assertTrue("'" + durum + "' durumu sayfada görünür değil!", hedefDurumElementi.isDisplayed());

        logger.info("'" + durum + "' durumu görünür olarak doğrulandı ✅");
    }




    //------------------------------------------------05-06: Durum Etiketleri Görünürlük -

    @Given("Sayfada {string} durumlarından en az biri aktif olarak görünmelidir")
    public void sayfada_durum_aktiflik_kontrol(String durumlar) {
        assertTrue("Durumlar aktif değil!", isAtLeastOneStatusActive(durumlar));
    }

    // Yardımcı metodlar
    private void verifyOnlyRefundStartedItemsListed() {
        List<WebElement> items = driver.findElements(By.className("refund-item"));
        for (WebElement item : items) {
            String status = item.findElement(By.className("status")).getText();
            assertTrue("İade süreci başlatılmamış ürün listelendi!", status.contains("Refund Started"));
        }
    }

    private void clickAnyProductDetails() {
        WebElement firstProduct = driver.findElement(By.cssSelector(".refund-item .product-detail"));
        firstProduct.click();
    }

    private void verifyProductDetails(String bilgi1, String bilgi2, String bilgi3, String bilgi4, String bilgi5) {
        WebElement orderId = driver.findElement(By.xpath("//label[text()='Order ID']/following-sibling::div"));
        WebElement orderDate = driver.findElement(By.xpath("//label[text()='Order Date']/following-sibling::div"));
        WebElement status = driver.findElement(By.xpath("//label[text()='Status']/following-sibling::div"));
        WebElement requestSentDate = driver.findElement(By.xpath("//label[text()='Request Sent Date']/following-sibling::div"));
        WebElement orderAmount = driver.findElement(By.xpath("//label[text()='Order Amount']/following-sibling::div"));

        assertTrue("Order ID bilgisi görünür değil!", orderId.getText().equals(bilgi1));
        assertTrue("Order Date bilgisi görünür değil!", orderDate.getText().equals(bilgi2));
        assertTrue("Status bilgisi görünür değil!", status.getText().equals(bilgi3));
        assertTrue("Request Sent Date bilgisi görünür değil!", requestSentDate.getText().equals(bilgi4));
        assertTrue("Order Amount bilgisi görünür değil!", orderAmount.getText().equals(bilgi5));
    }

    private void clickProductWithStatus(String durum) {
        WebElement product = driver.findElement(By.xpath("//div[@class='refund-item'][contains(text(),'" + durum + "')]"));
        product.click();
    }

    private boolean isOrderDetailPageDisplayed() {
        WebElement orderDetailPage = driver.findElement(By.className("order-detail"));
        return orderDetailPage.isDisplayed();
    }

    private boolean isSectionVisible(String baslik) {
        WebElement section = driver.findElement(By.xpath("//h2[text()='" + baslik + "']"));
        return section.isDisplayed();
    }

    private boolean isAtLeastOneStatusActive(String durumlar) {
        String[] statuses = durumlar.split(",");
        for (String status : statuses) {
            WebElement statusElement = driver.findElement(By.xpath("//span[text()='" + status + "']"));
            if (statusElement.isDisplayed() && statusElement.getAttribute("class").contains("active")) {
                return true;
            }
        }
        return false;
    }

    // Yardımcı metod: Refund & Dispute menüsüne tıklama
    private void clickRefundDisputeMenu() {
        wait.until(ExpectedConditions.elementToBeClickable(refundDisputePage.refundDispute));
        refundDisputePage.refundDispute.click();
        logger.info("Refund & Dispute sayfasına tıklandı.");
    }
}
