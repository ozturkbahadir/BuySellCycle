package stepdefinitions.full_tst_002;

import io.cucumber.java.en.Then;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.junit.Assert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import pages.*;
import utils.ExcelReader;
import utils.ReusableMethods;


public class US_044 {

    private static final Logger logger = LogManager.getLogger(US_044.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;

    AdminDashboardPage adminDashboard = new AdminDashboardPage(driver);
    AdminTotalOrderPage adminTotalOrder = new AdminTotalOrderPage(driver);
    AdminSalesDetailsPage adminSalesDetails = new AdminSalesDetailsPage(driver);
    BasePage basePage = new BasePage(driver);
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    String partialDetailUrl = "ordermanage/sales-details";
    String hedefUrl = "https://qa.buysellcycle.com/ordermanage/total-sales-list";
    String itemID = "20250403000001";
    String confirmedOrderItemID = "20250408000011";
    String completedOrderItemID = "20250408000007";
    String pendingPaymentOrderItemID = "20250415000153";
    String refusedOrdersItemID = "20250408000013";

    //TC_01
    @Then("total order butonuna tiklar")
    public void total_order_butonuna_tiklar() {
        basePage.click(adminDashboard.totalOrderBahadir);
        logger.info("Total order butonuna tiklar");

    }
    @Then("total order sayfasında oldugunu dogrular")
    public void total_order_sayfasında_oldugunu_dogrular() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        Assert.assertTrue(adminDashboard.pendingOrderTitle.isDisplayed());
        ReusableMethods.bekle(3);
        logger.info("total order sayfasinda oldugunu dogrular");
    }

    //TC_02
    @Then("pending orders gorunurlugunu dogrular")
    public void pending_orders_gorunurlugunu_dogrular() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        Assert.assertTrue(adminTotalOrder.pendingOrders.isDisplayed());
        logger.info("Pending Orders butonu goruntulendi.");
    }

    @Then("confirmed orders gorunurlugunu dogrular")
    public void confirmed_orders_gorunurlugunu_dogrular() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        Assert.assertTrue(adminTotalOrder.confirmedOrders.isDisplayed());
        logger.info("Confirmed Orders butonu goruntulendi.");
    }

    @Then("completed orders gorunurlugunu dogrular")
    public void completed_orders_gorunurlugunu_dogrular() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        Assert.assertTrue(adminTotalOrder.completedOrders.isDisplayed());
        logger.info("Completed Orders butonu goruntulendi.");
    }

    @Then("pending payment orders gorunurlugunu dogrular")
    public void pending_payment_orders_gorunurlugunu_dogrular() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        Assert.assertTrue(adminTotalOrder.pendingPaymentOrders.isDisplayed());
        logger.info("Pending Payment Orders butonu goruntulendi.");
    }

    @Then("refused orders gorunurlugunu dogrular")
    public void refused_orders_gorunurlugunu_dogrular() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        Assert.assertTrue(adminTotalOrder.refusedOrders.isDisplayed());
        logger.info("Refused Orders butonu goruntulendi.");
    }

    @Then("inhouse orders gorunurlugunu dogrular")
    public void inhouse_orders_gorunurlugunu_dogrular() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        Assert.assertTrue(adminTotalOrder.inHouseOrders.isDisplayed());
        logger.info("InHouse Orders butonu goruntulendi.");
    }

    // TC_03
    @Then("select ddm butonuna tiklar")
    public void select_ddm_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.pendingOrdersSelectDropdownButton);
        logger.info("Select butonuna tiklandi");
    }
    @Then("ddm details butonuna tiklar")
    public void ddm_details_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.pendingOrdersDdmDetails);
        logger.info("ddm details butonuna tiklar");

    }
    @Then("details sayfasında oldugunu dogrular")
    public void details_sayfasında_oldugunu_dogrular() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        ReusableMethods.verifyPartialURL(driver, partialDetailUrl);
        logger.info("details sayfasında oldugunu dogrular");

    }

    //TC_04
    @Then("billing info bilgilerini goruntuler")
    public void billing_info_bilgilerini_goruntuler() {
        //ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        Assert.assertTrue(adminSalesDetails.billingInfoTitle.isDisplayed());
        logger.info("billing info goruntulendi.");

    }
    @Then("shipping info bilgilerini goruntuler")
    public void shipping_info_bilgilerini_goruntuler() {
        //ReusableMethods.urlIleWindowDegistir(driver, partialDetailUrl);
        Assert.assertTrue(adminSalesDetails.shippingInfoTitle.isDisplayed());
        logger.info("shipping info goruntulendi.");
    }
    @Then("payment info bilgilerini goruntuler")
    public void payment_info_bilgilerini_goruntuler() {
        //ReusableMethods.urlIleWindowDegistir(driver, partialDetailUrl);
        Assert.assertTrue(adminSalesDetails.paymentInfoTitle.isDisplayed());
        logger.info("payment info goruntulendi.");
    }
    @Then("order info bilgilerini goruntuler")
    public void order_info_bilgilerini_goruntuler() {
        //ReusableMethods.urlIleWindowDegistir(driver, partialDetailUrl);
        Assert.assertTrue(adminSalesDetails.orderInfoTitle.isDisplayed());
        logger.info("order info goruntulendi.");
    }

    //TC_05
    @Then("order confirmation ddm butonuna tiklar")
    public void order_confirmation_ddm_butonuna_tiklar() {
        basePage.click(adminSalesDetails.orderConfirmationDdm);
        logger.info("Order Confirmation dropdown butonuna tıklandı.");
    }

    @Then("ddm confirmed butonuna tiklar")
    public void ddm_confirmed_butonuna_tiklar() {
        basePage.click(adminSalesDetails.orderConfirmationDdmConfirmedBtn);
        logger.info("Dropdown içinden 'Confirmed' seçeneğine tıklandı.");
    }

    @Then("payment status ddm butonuna tiklar")
    public void payment_status_ddm_butonuna_tiklar() {
        basePage.click(adminSalesDetails.paymentStatusDdm);
        logger.info("Payment Status dropdown butonuna tıklandı.");
    }

    @Then("ddm pending butonuna tiklar")
    public void ddm_pending_butonuna_tiklar() {
        basePage.click(adminSalesDetails.paymentStatusDdmPendingBtn);
        logger.info("Dropdown içinden 'Pending' seçeneğine tıklandı.");
    }

    @Then("is completed ddm butonuna tiklar")
    public void is_completed_ddm_butonuna_tiklar() {
        basePage.click(adminSalesDetails.isCompletedDdm);
        logger.info("Is Completed dropdown butonuna tıklandı.");
    }

    @Then("ddm complete butonuna tiklar")
    public void ddm_complete_butonuna_tiklar() {
        basePage.click(adminSalesDetails.isCompletedDdmCompletedBtn);
        logger.info("Dropdown içinden 'Complete' seçeneğine tıklandı.");
    }

    @Then("delivery status ddm butonuna tiklar")
    public void delivery_status_ddm_butonuna_tiklar() {
        basePage.click(adminSalesDetails.deliveryStatusDdm);
        logger.info("Delivery Status dropdown butonuna tıklandı.");
    }

    @Then("ddm received butonuna tiklar")
    public void ddm_received_butonuna_tiklar() {
        basePage.click(adminSalesDetails.deliveryStatusDdmRecievedBtn);
        logger.info("Dropdown içinden 'Received' seçeneğine tıklandı.");
    }

    @Then("update butonuna tiklar")
    public void update_butonuna_tiklar() {
        basePage.click(adminSalesDetails.updateBtn);
        logger.info("Update butonuna tıklandı.");
    }

    @Then("confirmed oldugunu dogrular")
    public void confirmed_oldugunu_dogrular() {
        Assert.assertTrue(adminSalesDetails.orderConfirmationDdm.getText().contains("Confirmed"));
        logger.info("Order Confirmation alanında 'Confirmed' seçiminin doğrulaması yapıldı.");
    }

    @Then("pending oldugunu dogrular")
    public void pending_oldugunu_dogrular() {
        Assert.assertTrue(adminSalesDetails.paymentStatusDdm.getText().contains("Pending"));
        logger.info("Payment Status alanında 'Pending' seçiminin doğrulaması yapıldı.");
    }

    @Then("complete oldugunu dogrular")
    public void complete_oldugunu_dogrular() {
        Assert.assertTrue(adminSalesDetails.isCompletedDdm.getText().toLowerCase().contains("complete"));
        logger.info("Is Completed alanında 'Complete' seçiminin doğrulaması yapıldı.");
    }

    @Then("received oldugunu dogrular")
    public void received_oldugunu_dogrular() {
        Assert.assertTrue(adminSalesDetails.deliveryStatusDdmRecieved4Btn.isDisplayed());
        logger.info("Delivery Status alanında 'Received' seçiminin doğrulaması yapıldı.");
    }

    //TC_06
    @Then("ddm confirm butonuna tiklar")
    public void ddm_confirm_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.pendingOrdersDdmConfirm);
        logger.info("Confirm butonuna tiklandi.");
    }

    //TC_07
    @Then("quick search butonuna tiklar")
    public void quick_search_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.pendingOrdersSearchBoxBtn);
        logger.info("quick search butonuna tiklandi.");
    }
    @Then("urun id girer")
    public void urun_id_girer() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.type(adminTotalOrder.pendingOrdersSearchBoxBtn,itemID);
        logger.info("urun id girildi.");

    }
    @Then("sonucu dogrular")
    public void sonucu_dogrular() {
        Assert.assertTrue(adminTotalOrder.pendingOrdersOrderID.isDisplayed());
        logger.info("sonucu dogrulandi.");
    }

    //TC_08
    @Then("confirmed orders butonuna tiklar")
    public void confirmed_orders_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.confirmedOrders);
        logger.info("confirmed orders butonuna tiklandi.");
    }
    @Then("confirmed orders quick search butonuna tiklar")
    public void confirmed_orders_quick_search_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.confirmedOrdersSearchBoxBtn);
        logger.info("confirmed orders quick search butonuna tiklandi.");
    }
    @Then("confirmed orders urun id girer")
    public void confirmed_orders_urun_id_girer() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.type(adminTotalOrder.confirmedOrdersSearchBoxBtn,confirmedOrderItemID);
        logger.info("confirmed orders urun id girildi.");
    }
    @Then("confirmed orders sonucunu dogrular")
    public void confirmed_orders_sonucunu_dogrular() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        Assert.assertTrue(adminTotalOrder.confirmedOrdersOrderID.isDisplayed());
        logger.info("confirmed orders sonucunu dogruladi.");
    }

    //TC_09
    @Then("confirmed orders select ddm butonuna tiklar")
    public void confirmed_orders_select_ddm_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.confirmedOrdersSelectDdm);
        logger.info("confirmed orders select ddm butonuna tiklandi.");
    }
    @Then("confirmed orders ddm details butonuna tiklar")
    public void confirmed_orders_ddm_details_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.confirmedOrdersDdmDetails);
        logger.info("confirmed orders ddm details butonuna tiklandi.");
    }

    //TC_10
    @Then("completed orders butonuna tiklar")
    public void completed_orders_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.completedOrders);
        logger.info("completed orders butonuna tiklandi.");
    }
    @Then("completed orders search butonuna tiklar")
    public void completed_orders_search_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.completedOrdersSearchBoxBtn);
        logger.info("completed orders search butonuna tiklandi.");
    }
    @Then("completed orders order id girer")
    public void completed_orders_order_id_girer() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.type(adminTotalOrder.completedOrdersSearchBoxBtn,completedOrderItemID);
        logger.info("completed orders order id girer.");
    }
    @Then("completed orders sonucunu dogrular")
    public void completed_orders_sonucunu_dogrular() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        Assert.assertTrue(adminTotalOrder.completedOrdersOrderID.isDisplayed());
        logger.info("completed orders sonucunu dogrular.");
    }

    //TC_11
    @Then("completed orders select ddm butonuna tiklar")
    public void completed_orders_select_ddm_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.completedOrdersSelectDdm);
        logger.info("completed orders select ddm butonuna tiklandi.");
    }
    @Then("completed orders ddm details butonuna tiklar")
    public void completed_orders_ddm_details_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.completedOrdersDdmDetails);
        logger.info("completed orders ddm details butonuna tiklandi.");
    }
    @Then("completed orders details sayfasinda oldugunu dogrular")
    public void completed_orders_details_sayfasinda_oldugunu_dogrular() {
        Assert.assertTrue(adminTotalOrder.completedOrdersDetailsBillingInfo.isDisplayed());
        logger.info("completed orders details sayfasinda dogrulandi.");
    }

    //TC_12
    @Then("pending payment orders butonuna tiklar")
    public void pending_payment_orders_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.pendingPaymentOrders);
        logger.info("pending payment orders butonuna tiklandi.");
    }
    @Then("pending payment orders search box butonuna tiklar")
    public void pending_payment_orders_search_box_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.pendingPaymentOrdersSearchBoxBtn);
        logger.info("pending payment orders search box butonuna tiklandi.");
    }
    @Then("pending payment orders order id girer")
    public void pending_payment_orders_order_id_girer() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.type(adminTotalOrder.pendingPaymentOrdersSearchBoxBtn,pendingPaymentOrderItemID);
        logger.info("pending payment orders order id girildi.");
    }
    @Then("pending payment orders sonucunu dogrular")
    public void pending_payment_orders_sonucunu_dogrular() {
        Assert.assertTrue(adminTotalOrder.pendingPaymentOrdersOrderEmail.isDisplayed());
        logger.info("pending payment orders sonucunu dogrulandi.");
    }

    //TC_13
    @Then("pending payment orders select ddm butonuna tiklar")
    public void pending_payment_orders_select_ddm_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.pendingPaymentOrdersSelectDdm);
        logger.info("pending payment orders select ddm butonuna tiklandi.");
    }
    @Then("pending payment orders ddm details butonuna tiklar")
    public void pending_payment_orders_ddm_details_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.pendingPaymentOrdersDdmDetails);
        logger.info("pending payments order ddm details butonuna tiklandi.");
    }
    @Then("pending payment orders details sayfasinda oldugunu dogrular")
    public void pending_payment_orders_details_sayfasinda_oldugunu_dogrular() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        Assert.assertTrue(adminTotalOrder.pendingPaymentOrdersDetailsBillingInfo.isDisplayed());
        logger.info("pending payment orders details sayfasinda dogrulandi.");
    }

    //TC_14
    @Then("refused orders butonuna tiklar")
    public void refused_orders_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.refusedOrders);
        logger.info("refused orders butonuna tiklandi.");
    }
    @Then("refused orders search box butonuna tiklar")
    public void refused_orders_search_box_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.refusedOrdersSearchBoxBtn);
        logger.info("refused orders search box butonuna tiklandi.");
    }
    @Then("refused orders order id girer")
    public void refused_orders_order_id_girer() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.type(adminTotalOrder.refusedOrdersSearchBoxBtn,refusedOrdersItemID);
        logger.info("refused orders order id girer.");
    }
    @Then("refused orders sonucunu dogrular")
    public void refused_orders_sonucunu_dogrular() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        Assert.assertTrue(adminTotalOrder.refusedOrdersOrderID.isDisplayed());
        logger.info("refused orders sonucunu dogrular.");
    }

    //TC_15
    @Then("refused orders select ddm butonuna tiklar")
    public void refused_orders_select_ddm_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.refusedOrdersSelectDdm);
        logger.info("refused orders select ddm butonuna tiklandi.");
    }
    @Then("refused orders ddm details butonuna tiklar")
    public void refused_orders_ddm_details_butonuna_tiklar() {
        ReusableMethods.urlIleWindowDegistir(driver, hedefUrl);
        basePage.click(adminTotalOrder.refusedOrdersDdmDetails);
        logger.info("refused orders ddm details butonuna tiklandi.");
    }
    @Then("refused orders details sayfasinda oldugunu dogrular")
    public void refused_orders_details_sayfasinda_oldugunu_dogrular() {
        Assert.assertTrue(adminTotalOrder.refusedOrdersDetailsBillingInfo.isDisplayed());
        logger.info("refused orders details sayfasinda dogrulandi.");
    }
}
