package stepdefinitions.full_tst_005;

import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.apache.logging.log4j.LogManager;
import org.junit.Assert;
import org.junit.jupiter.api.Assertions;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.apache.logging.log4j.Logger;
import pages.*;
import utils.ExcelReader;
import utils.JSUtilities;
import utils.ReusableMethods;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class US_018_StepDef {

    private static final Logger logger = LogManager.getLogger(US_018_StepDef.class);
    WebDriver driver = stepdefinitions.Hooks.getDriver();
    protected WebDriverWait wait;
    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");
    BasePage basePage = new BasePage(driver);
    CustomerDashboardPage customerDashboardPage = new CustomerDashboardPage(driver);
    PurchaseHistoryPage purchaseHistoryPage = new PurchaseHistoryPage(driver);
    HomePage homePage =new HomePage(driver);


    @Then("sidebarda Purchase History menu basliginin aktif oldugunu test eder")
    public void sidebarda_purchase_history_menu_basliginin_aktif_oldugunu_test_eder() {
        Assert.assertTrue(customerDashboardPage.sidebarPurchaseHistory.isEnabled());
        logger.info("Sidebarda Purchase History menu basliginin aktif");

    }


    @And("sidebardan Purchase History basligina tiklar")
    public void sidebardan_purchase_history_basligina_tiklar() {
        JSUtilities.scrollToElement(driver, homePage.allCategoriesButton);
        ReusableMethods.bekle(1);
        customerDashboardPage.sidebarPurchaseHistory.click();
        logger.info("Sidebardan Purchase History basligina tikladi");
        ReusableMethods.bekle(2);
    }

    @Then("Purchase History sayfasinda alisveris gecmisinin \\(Details,Amount,Delivery Status,Payment Status,Action bilgileri ile) goruntulendigini dogrular")
    public void purchaseHistorySayfasindaAlisverisGecmisininDetailsAmountDeliveryStatusPaymentStatusActionBilgileriIleGoruntulendiginiDogrular() {
        List<WebElement> cells = new ArrayList<>();
        for (int i = 1; i <6 ; i++) {
            WebElement row = driver.findElement(By.xpath("(//tr[1]//td)[" + i + "]"));
            cells.add(row);
            Assert.assertTrue(cells.get(i-1).isDisplayed());
        }
        logger.info("Purchase History sayfasinda alisveris gecmisinin (Details,Amount,Delivery Status,Payment Status,Action bilgileri ile) goruntulendigini dogruladi");
    }


    @And("Purchase history sayfasinda siparisleri arasinda delivery statuse gore filtreler")
    public void purchaseHistorySayfasindaSiparisleriArasindaDeliveryStatuseGoreFiltreler() {
        basePage.click(purchaseHistoryPage.purchaseHistoryFilter);
        logger.info("Purchase history sayfasinda siparisleri arasinda delivery statuse gore filtreledi");

    }

    @Then("{string} sectiginde urunlerin delivery status durumlarina uygun sekilde listelendigini dogrular")
    public void sectigindeUrunlerinDurumlarinaUygunSekildeListelendiginiDogrular(String filtreKey) {
        WebElement filtre = null;

        switch (filtreKey) {
            case "PendingOrders":
                filtre = purchaseHistoryPage.purchaseHistoryFilterPendingOrders;
                basePage.click(filtre);
                String actualStatus = purchaseHistoryPage.purchaseHistoryOrderDeliveryStatus.getText();
                Assert.assertFalse(
                        actualStatus.contains("Completed") &&
                                actualStatus.contains("Processing") &&
                                actualStatus.contains("Cancelled")
                );
                logger.info("Pending Orders filtresini sectiginde urunlerin Delivery Status durumlarina uygun sekilde listelendigini dogruladi");
                break;
            case "ConfirmedOrders":
                filtre = purchaseHistoryPage.purchaseHistoryFilterConfirmedOrders;
                basePage.click(filtre);
                actualStatus = purchaseHistoryPage.purchaseHistoryOrderDeliveryStatus.getText();
                Assert.assertFalse(
                        actualStatus.contains("Completed") &&
                                actualStatus.contains("Pending") &&
                                actualStatus.contains("Cancelled")
                );
                logger.info("Confirmed Orders filtresini sectiginde urunlerin Delivery Status durumlarina uygun sekilde listelendigini dogruladi");
                break;
            case "CompletedOrders":
                filtre = purchaseHistoryPage.purchaseHistoryFilterCompletedOrders;
                basePage.click(filtre);
                actualStatus = purchaseHistoryPage.purchaseHistoryOrderDeliveryStatus.getText();
                Assert.assertFalse(
                        actualStatus.contains("Processing") &&
                                actualStatus.contains("Pending") &&
                                actualStatus.contains("Cancelled")
                );
                logger.info("Completed Orders filtresini sectiginde urunlerin Delivery Status durumlarina uygun sekilde listelendigini dogruladi");
                break;
            case "CancelledOrders":
                filtre = purchaseHistoryPage.purchaseHistoryFilterRefusedCancelledOrders;
                basePage.click(filtre);
                actualStatus = purchaseHistoryPage.purchaseHistoryOrderDeliveryStatus.getText();
                Assert.assertFalse(
                        actualStatus.contains("Completed") &&
                                actualStatus.contains("Pending") &&
                                actualStatus.contains("Processing")
                );
                logger.info("Cancelled Orders filtresini sectiginde urunlerin Delivery Status durumlarina uygun sekilde listelendigini dogruladi");
                break;
        }

    }

    @When("action basligi altinda faturayi indirir")
    public void actionBasligiAltindaFaturayiIndirir() {
        basePage.click(purchaseHistoryPage.purchaseHistoryDownloadInvoice);
        logger.info("Action basligi altinda faturayi indirdi");
    }

    @Then("faturanin indirildigini dogrular")
    public void faturaninIndirildiginiDogrular() {
        String fileName = purchaseHistoryPage.purchaseHistoryOrderCode.getText().replaceAll("\\D", "");
        System.out.println(fileName);
        ReusableMethods.bekle(2);
        String dinamikDosyaYolu = System.getProperty("user.home") + "/Downloads/" +fileName + ".pdf";
        Assertions.assertTrue(Files.exists(Paths.get(dinamikDosyaYolu)));
        logger.info("Faturanin indirildigini dogruladi");
    }

    @When("action basligi altinda butona tiklayarak faturayi goruntuler")
    public void actionBasligiAltindaButonaTiklayarakFaturayiGoruntuler() {
        basePage.click(purchaseHistoryPage.purchaseHistoryShowInvoice);
        logger.info("Action basligi altinda butona tiklayarak faturayi goruntuledi");
    }

    @Then("faturanin goruntulendigini dogrular")
    public void faturaninGoruntulendiginiDogrular() {
        purchaseHistoryPage.purchaseHistoryInvoiceOrderCode.isDisplayed();
        logger.info("Faturanin goruntulendigini dogruladi");
    }

    @Then("faturada Order code,Package code,Delivery Process,Order Details,Order Summary,Payment Type bilgilerinin goruntulendigini dogrular")
    public void faturadaOrderCodePackageCodeDeliveryProcessOrderDetailsOrderSummaryPaymentTypeBilgilerininGoruntulendiginiDogrular() {
        ReusableMethods.bekle(1);

        boolean isOrderCodeDisplayed = purchaseHistoryPage.purchaseHistoryInvoiceOrderCode.isDisplayed();
        boolean isPackageCodeDisplayed = purchaseHistoryPage.purchaseHistoryInvoicePackageCode.isDisplayed();
        boolean isDeliveryProcessDisplayed = purchaseHistoryPage.purchaseHistoryOrderInvoiceDeliveryProcess.isDisplayed();
        boolean isOrderDetailsDisplayed = purchaseHistoryPage.purchaseHistoryInvoiceOrderDetails.isDisplayed();
        boolean isOrderSummaryDisplayed = purchaseHistoryPage.purchaseHistoryInvoiceOrderSummary.isDisplayed();
        boolean isPaymentTypeDisplayed = purchaseHistoryPage.purchaseHistoryInvoicePaymentType.isDisplayed();

        if (isOrderCodeDisplayed && isPackageCodeDisplayed && isDeliveryProcessDisplayed && isOrderDetailsDisplayed && isOrderSummaryDisplayed && isPaymentTypeDisplayed) {
            logger.info("Faturada Order code, Package code, Delivery Process, Order Details, Order Summary, Payment Type bilgilerinin goruntulendigini dogruladi");
        } else {
            if (!isOrderCodeDisplayed) {
                logger.error("Faturada Order code bilgisi goruntulenemedi");
            }
            if (!isPackageCodeDisplayed) {
                logger.error("Faturada Package code bilgisi goruntulenemedi");
            }
            if (!isDeliveryProcessDisplayed) {
                logger.error("Faturada Delivery Process bilgisi goruntulenemedi");
            }
            if (!isOrderDetailsDisplayed) {
                logger.error("Faturada Order Details bilgisi goruntulenemedi");
            }
            if (!isOrderSummaryDisplayed) {
                logger.error("Faturada Order Summary bilgisi goruntulenemedi");
            }
            if (!isPaymentTypeDisplayed) {
                logger.error("Faturada Payment Type bilgisi goruntulenemedi");
            }
        }
        Assert.assertTrue(isOrderCodeDisplayed);
        Assert.assertTrue(isPackageCodeDisplayed);
        Assert.assertTrue(isDeliveryProcessDisplayed);
        Assert.assertTrue( isOrderDetailsDisplayed);
        Assert.assertTrue(isOrderSummaryDisplayed);
        Assert.assertTrue(isPaymentTypeDisplayed);
    }


}
