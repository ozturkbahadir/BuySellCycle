package stepdefinitions.full_tst_007;

import io.cucumber.java.en.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.*;
import org.openqa.selenium.interactions.Actions;

import org.openqa.selenium.support.ui.WebDriverWait;

import pages.AddProductPage;
import pages.AdminProductsPage;
import pages.BasePage;
import stepdefinitions.Hooks;

import utils.ExcelReader;
import utils.JSUtilities;
import utils.ReusableMethods;

import java.awt.*;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.util.List;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertTrue;

public class US_38_Stepdefinition {


    private static final Logger logger = LogManager.getLogger(US_38_Stepdefinition.class);
    WebDriver driver = Hooks.getDriver();
    protected WebDriverWait wait;

    ExcelReader excelReader = new ExcelReader("src/test/resources/TestData.xlsx");

    List<List<String>> addProductData = excelReader.readSheet("US_038");

    BasePage basePage = new BasePage(driver);
    AddProductPage addProductPage = new AddProductPage(driver);
    AdminProductsPage adminProductsPage = new AdminProductsPage(driver);

    Actions actions = new Actions(driver);


    @Then("Dashboard Sidebarda Product title'inin gorunurlugunu dogrular")
    public void dashboard_sidebarda_product_title_inin_gorunurlugunu_dogrular() {

        assertTrue(addProductPage.productSideBar.isDisplayed());
        logger.info("Admin dashboard sidebar'da product title'ini görüntüledi.");

    }

    @Then("Dashboard Sidebar'da product'a tiklar")
    public void dashboard_sidebar_da_product_a_tiklar() {

        addProductPage.productSideBar.click();
        logger.info("Admin dashboard sidebar'da product title'ini görüntüledi.");


    }

    @Then("Add New Product gorunurlugunu dogrular")
    public void add_new_product_gorunurlugunu_dogrular() throws InterruptedException {

        actions.sendKeys(Keys.PAGE_DOWN).perform();
        ReusableMethods.bekle(2);
        assertTrue(addProductPage.addNewProductSb.isDisplayed());
        logger.info("Admin dashboard sidebar'da Add New Product'i görüntüledi.");


    }

    @Then("Add New Product'a tiklar")
    public void add_new_product_a_tiklar() {

        //JSUtilities.scrollToElement(driver, addProductPage.addNewProductSb);
        actions.sendKeys(Keys.PAGE_DOWN).perform();
        ReusableMethods.bekle(2);
        basePage.click(addProductPage.addNewProductSb);
        logger.info("Admin dashboard sidebar'daki Add New Product'a Tikladı");
        ReusableMethods.bekle(2);
    }

    @Then("Add New Product sayfasina erisildigini dogrular.")
    public void add_new_product_sayfasina_erisildigini_dogrular() {

        assertTrue(addProductPage.prodInfo.isDisplayed());
        logger.info("Add New Product sayfasına erişildi.");

    }


    @Then("Sayfadaki {string} gorunurlugunu dogrular")
    public void sayfadakiGorunurlugunuDogrular(String Linkler) {

        ReusableMethods.bekle(2);
        List<WebElement> AddProductsLinkList = addProductPage.links;
        List<String> BaslikLinks = ReusableMethods.stringListeyeDonustur(AddProductsLinkList);
        assertTrue(BaslikLinks.contains(Linkler));
        logger.info("Linkler eslesti, gorunur");




        /*
        assertTrue(addProductPage.typeText.isDisplayed());
        logger.info("Add New product sayfasında type title'ini görüntüledi.");
        assertTrue(addProductPage.singleCheck.isDisplayed());
        logger.info("Add New product sayfasında single checkBox'i görüntüledi.");
        assertTrue(addProductPage.variantCheck.isDisplayed());
        logger.info("Add New product sayfasında variant checkBox'ı görüntüledi.");
        assertTrue(addProductPage.variantCheck.isEnabled());
        logger.info("Add New product sayfasında variant checkBox'ın aktifligini dogruladı");
        assertTrue(addProductPage.singleCheck.isEnabled());
        logger.info("Add New product sayfasında single checkBox'ın aktifligini dogruladı");

         */
    }

    @Then("Type Title'ın, checkboxların gorunurlugu ve aktifligini dogrular")
    public void typeTitleInCheckboxlarınGorunurluguVeAktifliginiDogrular() {

        assertTrue(addProductPage.typeText.isDisplayed());
        logger.info("type text gorunurlugu dogrulandı");
        assertTrue(addProductPage.variantCheck.isDisplayed());
        ReusableMethods.bekle(1);
        logger.info("Variant gorunurlugu dogrulandı");
        assertTrue(addProductPage.variantCheck.isEnabled());
        logger.info("single varian check box ın gorunurlugunu dogrulandı");
        ReusableMethods.bekle(1);
        assertTrue(addProductPage.singleCheck.isDisplayed());
        logger.info("Single check gorunurlugu dogrulandı");
        ReusableMethods.bekle(1);
        assertTrue(addProductPage.singleCheck.isEnabled());
        logger.info("single check box ın gorunurlugunu dogrulandı");


    }

    @Then("Text boxlarin gorunurlugunu dogrular")
    public void textBoxlarinGorunurlugunuDogrular() {


        assertTrue(addProductPage.nameTextBox.isDisplayed());
        assertTrue(addProductPage.skuTextBox.isDisplayed());
        assertTrue(addProductPage.categoryBox.isDisplayed());
        assertTrue(addProductPage.brandBox.isDisplayed());
        assertTrue(addProductPage.unitBox.isDisplayed());
        assertTrue(addProductPage.tagsBox.isDisplayed());
        assertTrue(addProductPage.modelnumberBox.isDisplayed());
        assertTrue(addProductPage.barkodCodeBox.isDisplayed());
        assertTrue(addProductPage.minOrder.isDisplayed());


    }






        /*


    @Then("Product Information bolumundeki {string} gorunurlugunu kontrol eder.")
    public void productInformationBolumundekiGorunurlugunuKontrolEder(String TextBoxes) {



        List<WebElement> AllTextBoxesList = addProductPage.AllPage;
        List<String>Alltextboxes= ReusableMethods.stringListeyeDonustur(AllTextBoxesList);
        ReusableMethods.bekle(3);
        System.out.println("text box:   " + Alltextboxes);
        System.out.println("outline:    " + TextBoxes);
        assertTrue(Alltextboxes.contains(TextBoxes));
        logger.info("Tum text boxların gorunurlugu dogrulandı");

}

         */


    @When("Categori ekleme butonuna tiklar")
    public void categori_ekleme_butonuna_tiklar() {

        basePage.click(addProductPage.addCategory);
        logger.info("Category ekleme butonuna tıkladı.");

        ReusableMethods.bekle(3);

    }

    @Then("CreateCategory sayfasinda oldugunu dogrular")
    public void create_category_sayfasinda_oldugunu_dogrular() {

        assertTrue(addProductPage.createCategory.isDisplayed());
        logger.info("Create category sayfasına yönlendirildigini dogruladı.");

    }


    @When("Brand ekleme butonuna tiklar")
    public void brand_ekleme_butonuna_tiklar() {

        actions.click(addProductPage.addBrand).perform();
        ReusableMethods.bekle(1);
        logger.info("Brand ekleme butonuna tikaldi");

    }


    @Then("CreateBrand sayfasinda oldugunu dogrular")
    public void create_brand_sayfasinda_oldugunu_dogrular() {

        assertTrue(addProductPage.createBrand.isDisplayed());
        logger.info("CreateBrand sayfasinda oldugunu dogrulandi");

    }


    @When("Unit ekleme butonuna tiklar")
    public void unit_ekleme_butonuna_tiklar() {

        actions.click(addProductPage.addUnit).build().perform();
        ReusableMethods.bekle(2);

    }

    @Then("CreateUnit sayfasinda oldugunu dogrular")
    public void create_unit_sayfasinda_oldugunu_dogrular() {

        assertTrue(addProductPage.createUnit.isDisplayed());
        logger.info("CreateUnit sayfasinda oldugunu dogrulandi");
    }


    @Then("Is physical Product? yazisinin goruntulendigini dogrular")
    public void isPhysicalProductYazisininGoruntulendiginiDogrular() {

        assertTrue(addProductPage.isPhysical.isDisplayed());
        logger.info("Is physical Product? yazisinin goruntulendi");

    }

    @Then("Is physical Product? checbox'inin aktif oldugunu dogrular")
    public void isPhysicalProductChecboxIninAktifOldugunuDogrular() {

        assertTrue(addProductPage.isPhysicalcheckBox.isEnabled());
        logger.info("Is physical Product? checbox'inin aktif oldugunu dogruladi.");

    }

    @Then("Ilgili kutulara data girilebildigini dogrular")
    public void ilgiliKutularaDataGirilebildiginiDogrular() {

        basePage.type(addProductPage.weightBox, "3000");
        ReusableMethods.bekle(2);
        String expectedData = "3000";
        String actualData = addProductPage.weightBox.getAttribute("value");
        System.out.println(actualData);
        assertEquals(expectedData, actualData);
        ReusableMethods.bekle(2);


        basePage.type(addProductPage.lenghtBox, "35");
        String expectedData2 = "35";
        String actualData2 = addProductPage.lenghtBox.getAttribute("value");
        assertEquals(expectedData2, actualData2);
        ReusableMethods.bekle(2);

        basePage.type(addProductPage.breadthBox, "35");
        String expectedData3 = "35";
        String actualData3 = addProductPage.breadthBox.getAttribute("value");
        assertEquals(expectedData, actualData);
        ReusableMethods.bekle(2);


        basePage.type(addProductPage.heightBox, "45");
        String expectedData4 = "45";
        String actualData4 = addProductPage.weightBox.getAttribute("value");
        assertEquals(expectedData, actualData);
        ReusableMethods.bekle(2);


        addProductPage.ascBox.sendKeys("3");
        String expectedData5 = "3";
        String actualData5 = addProductPage.weightBox.getAttribute("value");
        assertEquals(expectedData, actualData);
        ReusableMethods.bekle(2);


    }


    @Then("Price Info And Stock title'ini dogrular")
    public void priceInfoAndStockTitleIniDogrular() {

        assertTrue(addProductPage.PIASText.isDisplayed());
        logger.info("Price Info And Stock title'ini dogruladi");
    }

    @Then("Selling price,Discount, Discount type, tax  boxlarinin gorunurlugunu dogrular")
    public void sellingPriceDiscountDiscountTypeTaxBoxlarininGorunurlugunuDogrular() {

        assertTrue(addProductPage.priceBox.isDisplayed());
        logger.info("Price box gorunur oldugunu dogruladi");
        assertTrue(addProductPage.discountBox.isDisplayed());
        logger.info(".discountBox gorunur oldugunu dogruladi");
        assertTrue(addProductPage.discounttypeBox.isDisplayed());
        logger.info("Discount typegorunur oldugunu dogruladi");
        assertTrue(addProductPage.taxBox.isDisplayed());
        logger.info("tax butonunun gorunur oldugunu dogrulardi");
    }

    @Then("Selling price,Discount, Discount type, tax  boxlarinin islevselligini dogrular")
    public void sellingPriceDiscountDiscountTypeTaxBoxlarininIslevselliginiDogrular() {

        addProductPage.priceBox.sendKeys("23");
        addProductPage.discountBox.sendKeys("1");
        basePage.click(addProductPage.discountBox);
        basePage.click(addProductPage.taxBox);


    }

    @When("Cross sale linkine tiklar")
    public void crossSaleLinkineTiklar() {
        actions.sendKeys(Keys.PAGE_UP).perform();
        JSUtilities.clickWithJS(driver, addProductPage.crossSale);
        logger.info("Cross sale linkine tikladi");
        ReusableMethods.bekle(3);
    }

    @And("İlgili urunu secer.")
    public void i̇lgiliUrunuSecer() {
        basePage.click(addProductPage.crossSaleProdd);
        logger.info("\"İlgili urunu secti.");
    }

    @When("Up Sale linkine tiklar")
    public void upSaleLinkineTiklar() {
        actions.sendKeys(Keys.PAGE_UP).perform();
        JSUtilities.clickWithJS(driver, addProductPage.upSale);
        logger.info("Up sale linkine tikladi");
        ReusableMethods.bekle(3);
    }

    @And("ıstenilen urunu secer")
    public void ıstenilenUrunuSecer() {
        basePage.click(addProductPage.UPPPSaleProduct);
        logger.info("istenilen ürün secildi.");
    }

    @Then("Save & Publish ve Save butonlarinin gorunur oldugunu dogrular")
    public void savePublishVeSaveButonlarininGorunurOldugunuDogrular() {
        assertTrue(addProductPage.saveButton.isDisplayed());
        logger.info("Save butonunun gorunur oldugunu dogrular");
        assertTrue(addProductPage.publishButton.isDisplayed());
        logger.info("Save & Publish butonunun gorunur oldugunu dogrular");
    }

    @Then("Save & Publish ve Save butonlarinin  aktifligini dogrular")
    public void savePublishVeSaveButonlarininAktifliginiDogrular() {
        assertTrue(addProductPage.publishButton.isEnabled());
        logger.info("Save & Publish aktif oldugunu dogruladi");
        assertTrue(addProductPage.saveButton.isEnabled());
        logger.info("Save aktif oldugunu dogruladi");
    }

    @When("Zorunlu alanlarin birini bos birakir")
    public void zorunluAlanlarinBiriniBosBirakir() {
        List<List<String>> addProductData = excelReader.readSheet("US_038");
        for (int i = 1; i < addProductData.size(); i++) {
            String dataName = addProductData.get(i).get(0);
            String name = addProductData.get(1).get(1);
            if (dataName.contains("Name")) {
                basePage.type(addProductPage.nameTextBox, name);
                logger.info("Name box'a " + name + "girildi");
                addProductPage.unitBox.click();
                logger.info("Unitbox'a tiklandi");
                ReusableMethods.bekle(2);
                addProductPage.checktUnit.click();
                String minOrder = addProductData.get(4).get(1);
                basePage.type(addProductPage.minOrder, minOrder);
                logger.info("min Oeder box'a " + minOrder + "girildi");
                actions.moveToElement(addProductPage.tagsBox).click().sendKeys(addProductData.get(5).get(1)).build().perform();
                ReusableMethods.bekle(2);
                String price = addProductData.get(6).get(1);
                basePage.type(addProductPage.priceBox, price);
                logger.info("Selling price box'a " + price + "girildi");
                ReusableMethods.bekle(2);
            }
        }
    }

    @Then("Bos birakilan zorunlu alanda uyari mesaji gorur")
    public void bosBirakilanZorunluAlandaUyariMesajiGorur() {
        assertTrue(addProductPage.dangerText.isDisplayed());
        logger.info("Bos birakilan zorunlu alanda uyari mesaji goruldu");
    }

    @Then("Save After Fillup All General Information & Related Product, Up Sale, Cross Sale uyari mesaji goruntulendigini dogrular")
    public void saveAfterFillupAllGeneralInformationRelatedProductUpSaleCrossSaleUyariMesajiGoruntulendiginiDogrular() {
        assertTrue(addProductPage.dangerText.isDisplayed());
        logger.info("Save After Fillup All General Information & Related Product, Up Sale, Cross Sale uyari mesaji goruntulendigini dogruladi");
    }

    @Then("Product Image Info yazisinin goruldugunu dogrular")
    public void product_ımage_ınfo_yazisinin_goruldugunu_dogrular() {
        assertTrue(addProductPage.productImg.isDisplayed());
        logger.info("Product Image Info yazisinin goruldugunu dogruladi");
    }

    @When("Browse butonuna tiklar")
    public void browse_butonuna_tiklar() {
        actions.sendKeys(Keys.PAGE_UP).perform();
        basePage.click(addProductPage.browseButton);
        logger.info("Browse butonuna tikladi");
    }

    @When("Upload New butonuna tiklar")
    public void upload_new_butonuna_tiklar() {
        basePage.click(addProductPage.uploadNew);
        logger.info("Upload New butonuna tikladi");
    }

    @When("Browse files linkine tiklar ve fotografi yukler")
    public void browse_files_linkine_tiklar_ve_fotografi_yukler() throws AWTException {
        basePage.click(addProductPage.browseFiles);
        logger.info("Browse Files linkine tikladi");
        ReusableMethods.bekle(2);
        Robot robot = new Robot(); // Robot class'i ile dosya yolu girilir
        String filePath = System.getProperty("user.home") + "\\Desktop\\proje.png";
        // Dosya yolu kopyalanir
        StringSelection stringSelection = new StringSelection(filePath);
        Toolkit.getDefaultToolkit().getSystemClipboard().setContents(stringSelection, null);
        // CTRL+V ile yapistirilir
        robot.keyPress(KeyEvent.VK_CONTROL);
        ReusableMethods.bekle(1);
        robot.keyPress(KeyEvent.VK_V);
        robot.keyRelease(KeyEvent.VK_V);
        ReusableMethods.bekle(1);
        robot.keyRelease(KeyEvent.VK_CONTROL);
        // 'Enter' tusuna basilir
        ReusableMethods.bekle(1);
        robot.keyPress(KeyEvent.VK_ENTER);
        robot.keyRelease(KeyEvent.VK_ENTER);
        ReusableMethods.bekle(3);
        logger.info("fotograf yuklendi");
    }

    @When("Done'a tiklar")
    public void done_a_tiklar() {
        basePage.click(addProductPage.doneButton);
        logger.info("Done butonuna tiklar");
        ReusableMethods.bekle(2);
    }

    @When("Select files butonuna tiklar")
    public void select_files_butonuna_tiklar() {
        basePage.click(addProductPage.selectFilesButton);
        logger.info("Select files butonuna tikladi");
        ReusableMethods.bekle(1);
    }

    @When("Son yuklenen fotografa tiklar")
    public void son_yuklenen_fotografa_tiklar() {
        basePage.click(addProductPage.newestImg);
        logger.info("Son yuklenen fotografa tikladi");
    }

    @When("Add files butonuna tiklar")
    public void add_files_butonuna_tiklar() {
        basePage.click(addProductPage.addFilesButton);
        logger.info("Add files butonuna tikladi");
        ReusableMethods.bekle(3);
    }

    @When("Zorunlu alanlara test data dosyasinda verilen datalari girer")
    public void zorunlu_alanlara_test_data_dosyasinda_verilen_datalari_girer() {
        for (int i = 1; i < addProductData.size(); i++) {
            String dataName = addProductData.get(i).get(0);
            String name = addProductData.get(1).get(1);
            if (dataName.contains("Name")) {
                basePage.type(addProductPage.nameTextBox, name);
                logger.info("Name box'a " + name + "girildi");
                ReusableMethods.bekle(2);
                //  String category = addProductData.get(2).get(1);
                actions.click(addProductPage.categoryBox).sendKeys("baby toys").build().perform();
                addProductPage.babyToys.click();
                ReusableMethods.bekle(1);
                logger.info("category box'a data girildi");
                addProductPage.unitBox.click();
                logger.info("Unitbox'a tiklandi");
                ReusableMethods.bekle(2);
                addProductPage.checktUnit.click();
                String minOrder = addProductData.get(4).get(1);
                basePage.type(addProductPage.minOrder, minOrder);
                logger.info("min Oeder box'a " + minOrder + "girildi");
                actions.moveToElement(addProductPage.tagsBox).click().sendKeys(addProductData.get(5).get(1)).build().perform();
                ReusableMethods.bekle(2);
                String price = addProductData.get(6).get(1);
                basePage.type(addProductPage.priceBox, price);
                logger.info("Selling price box'a " + price + "girildi");
                ReusableMethods.bekle(2);
            }
        }
    }

    @When("Save & Publish butonuna tiklar")
    public void save_publish_butonuna_tiklar() {
        ReusableMethods.bekle(1);
        addProductPage.publishButton.click();
        logger.info("Save & Publish butonuna tikladi");
        ReusableMethods.bekle(2);
    }

    @Then("Success mesajinin gorundugunu dogrular")
    public void success_mesajinin_gorundugunu_dogrular() {
        assertTrue(addProductPage.successMessage.isDisplayed());
        logger.info("Success mesajinin gorundugunu dogruladi");
    }

    @When("Related products linkine tiklar")
    public void relatedProductsLinkineTiklar() {
        basePage.click(addProductPage.relatedProduct);
        logger.info("Related products linkine tikladi");
    }

    @And("baby play mat urununu secer")
    public void babyPlayMatUrununuSecer() {
        basePage.click(addProductPage.relatedprod);
        logger.info("baby play mat urununu secti");
    }

    @Then("Save After Fillup All General Information & Related Product, Up Sale, Cross Sale uyari mesajinin goruldugunu dogrular")
    public void saveAfterFillupAllGeneralInformationRelatedProductUpSaleCrossSaleUyariMesajininGoruldugunuDogrular() {
        assertTrue(addProductPage.warningMsg.isDisplayed());
        logger.info("Uyari mesaji goruntulendi.");
    }

    @Then("acilan sayfada eklenen urunun bulundugunu dogrular")
    public void acilanSayfadaEklenenUrununBulundugunuDogrular() {
        adminProductsPage.quickSearch.sendKeys(addProductData.get(1).get(1) + Keys.ENTER);
        ReusableMethods.bekle(3);
        assertTrue(addProductPage.verification.isDisplayed());
    }

    @And("Cross sale Save & Publish butonuna tiklar")
    public void crossSaleSavePublishButonunaTiklar() {
        basePage.click(addProductPage.crossSavePublish);
    }
}