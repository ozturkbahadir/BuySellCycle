package stepdefinitions.full_tst_010;

import io.cucumber.java.en.Then;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.CustomerDashboardPage;
import pages.MyOrderPage;
import utils.ExcelReader;
import utils.JSUtilities;
import utils.LoggerHelper;
import utils.ReusableMethods;

public class US_020_StepDef {
    private static final LoggerHelper logger = new LoggerHelper();
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    Actions actions = new Actions(driver);
    CustomerDashboardPage customerDashboardPage = new CustomerDashboardPage(driver);
    MyOrderPage myOrderPage = new MyOrderPage(driver);
    @Then("sidebarda My Order menu basliginin aktif oldugunu dogrular")
    public void sidebarda_my_order_menu_basliginin_aktif_oldugunu_dogrular() {
        Assert.assertTrue(customerDashboardPage.sidebarMyOrderlist.isDisplayed());
        Assert.assertTrue(customerDashboardPage.sidebarMyOrderlist.isEnabled());
        logger.info("sidebarda My Order menu basligi görünür ve aktif oldugu dogrulandı");
    }
    @Then("sidebarda My Order menu basligina tiklar")
    public void sidebarda_my_order_menu_basligina_tiklar() {
        actions.moveToElement(customerDashboardPage.sidebarMyOrderlist).click().perform();
        ReusableMethods.bekle(2);
        logger.info("sidebarda My Order menu basligina tıklandı");
    }
    @Then("All seceneginin seceneginin ve ilgili urunlerin goruntulendigini dogrular")
    public void all_seceneginin_seceneginin_ve_ilgili_urunlerin_goruntulendigini_dogrular() {
        Assert.assertTrue(myOrderPage.MyOrderAllButton.isDisplayed());
        actions.moveToElement(myOrderPage.MyOrderAllButton).click().perform();
        ReusableMethods.bekle(2);
        Assert.assertTrue(myOrderPage.MyOrderOrderDetailsButton.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("All seceneginin seceneginin ve ilgili urunlerin goruntulendigi dogrulandı");
    }
    @Then("To pay seceneginin ve ilgili urunlerin goruntulendigini dogrular")
    public void to_pay_seceneginin_ve_ilgili_urunlerin_goruntulendigini_dogrular() {
        Assert.assertTrue(myOrderPage.MyOrderPayButton.isDisplayed());
        JSUtilities.clickWithJS(driver,myOrderPage.MyOrderPayButton);
        ReusableMethods.bekle(5);
        JSUtilities.scrollToElement(driver, myOrderPage.MyOrderOrderDetailsButton);
        ReusableMethods.bekle(5);
        Assert.assertTrue(myOrderPage.MyOrderOrderDetailsButton.isEnabled());
        ReusableMethods.bekle(4);
        logger.info("To pay seceneginin ve ilgili urunlerin goruntulendigi dogrulandı");
    }
    @Then("To Ship seceneginin ve ilgili urunlerin goruntulendigini dogrular")
    public void to_ship_seceneginin_ve_ilgili_urunlerin_goruntulendigini_dogrular() {
        ReusableMethods.bekle(3);
        JSUtilities.clickWithJS(driver,myOrderPage.MyOrderShipButton);
        ReusableMethods.bekle(2);
        Assert.assertTrue(myOrderPage.MyOrderShipButton.isDisplayed());
        ReusableMethods.bekle(5);
        Assert.assertTrue(myOrderPage.MyOrderOrderDetailsButton.isEnabled());
        logger.info("To Ship seceneginin ve ilgili urunlerin goruntulendigi dogrulandı");

    }
    @Then("All secenegine tiklar")
    public void all_secenegine_tiklar() {
        ReusableMethods.bekle(2);
        JSUtilities.clickWithJS(driver, myOrderPage.MyOrderAllButton);
        logger.info("All secenegine tiklar");
    }

    @Then("acilan urun penceresinde herbir siparisin Order ID icerdigini dogrular")
    public void acilan_urun_penceresinde_herbir_siparisin_order_ıd_icerdigini_dogrular() {
       Assert.assertTrue(myOrderPage.MyOrderOrderID.getText().contains("Order"));
       ReusableMethods.bekle(2);
        logger.info("acilan urun penceresinde herbir siparisin Order ID icerdigi dogrulandı");
    }
    @Then("acilan urun penceresinde herbir siparisin Order date icerdigini dogrular")
    public void acilan_urun_penceresinde_herbir_siparisin_order_date_icerdigini_dogrular() {
        Assert.assertTrue(myOrderPage.MyOrderOrderDate.getText().contains("date"));
        ReusableMethods.bekle(2);
        logger.info("acilan urun penceresinde herbir siparisin Order date icerdigi dogrulandı");
    }
    @Then("acilan urun penceresinde herbir siparisin Status icerdigini dogrular")
    public void acilan_urun_penceresinde_herbir_siparisin_status_icerdigini_dogrular() {
        Assert.assertTrue(myOrderPage.MyOrderStatus.getText().contains("Status"));
        ReusableMethods.bekle(2);
        logger.info("acilan urun penceresinde herbir siparisin Status icerdigi dogrulandı");
    }
    @Then("acilan urun penceresinde herbir siparisin Order amount icerdigini dogrular")
    public void acilan_urun_penceresinde_herbir_siparisin_order_amount_icerdigini_dogrular() {
       Assert.assertTrue(myOrderPage.MyOrderOrderamount.getText().contains("amount"));
        ReusableMethods.bekle(2);
        logger.info("acilan urun penceresinde herbir siparisin Status icerdigi dogrulandı");
    }
    @Then("acilan urun penceresinde herbir siparisin Paid By information icerdigini dogrular")
    public void acilan_urun_penceresinde_herbir_siparisin_paid_by_information_icerdigini_dogrular() {
        Assert.assertTrue(myOrderPage.MyOrderOrderPaidBy.getText().contains("Paid"));
        ReusableMethods.bekle(2);
        logger.info("acilan urun penceresinde herbir siparisin Paid icerdigi dogrulandı");
    }
    @Then("Sayfayi Order Details butonuna kadar asagi kaydirir")
    public void sayfayi_order_details_butonuna_kadar_asagi_kaydirir() {
        JSUtilities.scrollToElement(driver,myOrderPage.MyOrderOrderDetailsButton);
        ReusableMethods.bekle(2);
        logger.info("Sayfayi Order Details butonuna kadar asagi kaydirıldı");
    }
    @Then("Order Details Butonuna tiklar")
    public void order_details_butonuna_tiklar() {
        JSUtilities.clickWithJS(driver,myOrderPage.MyOrderOrderDetailsButton);
        ReusableMethods.bekle(2);
        logger.info("Order Details Butonuna tiklandı");
    }
    @Then("acilan pencerede sayfayi asagi kaydirir ve {string} butonuna erişebildigini dogrular")
    public void acilan_pencerede_sayfayi_asagi_kaydirir_ve_butonuna_erişebildigini_dogrular(String cancel) {
        JSUtilities.scrollToElement(driver,myOrderPage.MyOrderCancelOrderButton);
        ReusableMethods.bekle(2);
        Assert.assertTrue(myOrderPage.MyOrderCancelOrderButton.isEnabled());
        logger.info("acilan pencerede sayfa asagi kaydirıldı ve {string} butonuna erişebildigi dogrulandı");
    }
    @Then("acılan urun penceresine tiklar")
    public void acılan_urun_penceresine_tiklar() {
        actions.moveToElement(myOrderPage.MyOrderProductElement).click().perform();
        ReusableMethods.bekle(2);
        logger.info("acılan urun penceresine tiklandı");
    }
    @Then("acilan sayfada Add to Cart butonunun gorunurlugunu dogrular")
    public void acilan_sayfada_add_to_cart_butonunun_gorunurlugunu_dogrular() {
        Assert.assertTrue(myOrderPage.MyOrderAddToCartButton.isDisplayed());
        logger.info("acilan sayfada Add to Cart butonunun gorunurlugu dogrulandı");
    }

    @Then("acilan pencerede Pending description gorunur oldugunu dogrular")
    public void acilan_pencerede_pending_description_gorunur_oldugunu_dogrular() {
        ReusableMethods.bekle(2);
       Assert.assertTrue(myOrderPage.MyOrderPendingDescription.isDisplayed());
       ReusableMethods.bekle(2);
        logger.info("acilan pencerede  Pending description gorunur oldugu dogrulandı");

    }
    @Then("acilan pencerede Processing description gorunur oldugunu dogrular")
    public void acilan_pencerede_processing_description_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(myOrderPage.MyOrderProcessingDescription.isDisplayed());
        ReusableMethods.bekle(2);
        logger.info("acilan pencerede  Processing description gorunur oldugu dogrulandı");
    }
    @Then("acilan pencerede Shipped description gorunur oldugunu dogrular")
    public void acilan_pencerede_shipped_description_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(myOrderPage.MyOrderShippedDescription.isDisplayed());
        ReusableMethods.bekle(2);
        logger.info("acilan pencerede  Shipped description gorunur oldugu dogrulandı");

    }
    @Then("acilan pencerede Received description gorunur oldugunu dogrular")
    public void acilan_pencerede_received_description_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(myOrderPage.MyOrderRecievedDescription.isDisplayed());
        ReusableMethods.bekle(2);
        logger.info("acilan pencerede  Received descriptio  gorunur oldugu dogrulandı");

    }
    @Then("acilan pencerede Delivered description gorunur oldugunu dogrular")
    public void acilan_pencerede_delivered_description_gorunur_oldugunu_dogrular() {
        Assert.assertTrue(myOrderPage.MyOrderDeliveredDescription.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("acilan pencerede  Delivered description  gorunur oldugu dogrulandı");
    }
    @Then("acilan pencerede Package, Sold By, Price, Shipping Info, Billing Info, Payment Info elementlerinin  gorunur oldugunu dogrular")
    public void acilan_pencerede_package_sold_by_price_shipping_ınfo_billing_ınfo_payment_ınfo_elementlerinin_gorunur_oldugunu_dogrular() {
        ReusableMethods.bekle(2);
        Assert.assertTrue(myOrderPage.MyOrderShippingInfo.isDisplayed());
        logger.info("acilan pencerede Package, Sold By, Price, Shipping Info, Billing Info, Payment Info elementlerinin  gorunur oldugu dogrulandı");
    }

    @Then("acilan pencerede sayfayi asagi kaydirir ve {string} butonunun gorunurlugunu dogrular")
    public void acilan_pencerede_sayfayi_asagi_kaydirir_ve_butonunun_gorunurlugunu_dogrular(String string) {
        JSUtilities.scrollToElement(driver,myOrderPage.MyOrderCancelOrderButton);
        ReusableMethods.bekle(2);
        Assert.assertTrue(myOrderPage.MyOrderCancelOrderButton.isDisplayed());
        logger.info("acilan pencerede sayfa asagi kaydirıldı ve {string} butonuna erişebildigi dogrulandı");
    }

    @Then("acilan sayfada listelenen urun sayısını degistirebilecegi elementin erisebildigini dogrular")
    public void acilan_sayfada_listelenen_urun_sayısını_degistirebilecegi_elementin_erisebildigini_dogrular() {
        Assert.assertTrue(myOrderPage.MyOrderNumberOfProductButton.isEnabled());
        logger.info("acilan sayfada listelenen urun sayısını degistirebilecegi elemente erisilebildigi dogrulandı");
    }





}

