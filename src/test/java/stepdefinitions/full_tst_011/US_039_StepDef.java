package stepdefinitions.full_tst_011;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Keys;
import pages.AdminProductsPage;
import pages.AddProductPage;
import pages.BasePage;
import stepdefinitions.Hooks;
import utils.JSUtilities;
import utils.ReusableMethods;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;



import static org.junit.Assert.*;

public class US_039_StepDef {

    private static final Logger logger = LogManager.getLogger(US_039_StepDef.class);
    WebDriver driver = Hooks.getDriver();
    protected WebDriverWait wait;


    Actions actions = new Actions(driver);
    AdminProductsPage adminProductsPage = new AdminProductsPage(driver);
    AddProductPage addProductPage = new AddProductPage(driver);
    BasePage basePage = new BasePage(driver);

    //public US_039_StepDef(WebDriver driver) {
    //   super(driver);
    //}

    // ------------------ 01: Sayfa Navigasyon ------------------


    @Then("Dashboard Sidebarda Product 'inn gorunurlugunu dogrular")
    public void dashboard_sidebar_product_gorunurlugunu_dogrular() {
        assertTrue(addProductPage.productSideBar.isDisplayed());

    }

    @And("Dashboard Sidebar''da product'a tiklar")
    public void dashboard_sidebar_productaa_tiklar() {
        ReusableMethods.bekle(1);
        JSUtilities.scrollToElement(driver, adminProductsPage.products);
        wait.until(ExpectedConditions.elementToBeClickable(adminProductsPage.products));
        addProductPage.productSideBar.click();
        ReusableMethods.bekle(1);
    }


    @Then("Product List'e tiklar")
    public void product_list_e_tiklar() {

        JSUtilities.clickWithJS(driver,adminProductsPage.productList);

        logger.info("Product List'e tiklanir");

    }

    @Then("Product List sayfasina erisildiginii dogrular")
    public void product_list_sayfasina_erisildiginii_dogrular() {
        assertTrue(adminProductsPage.productList.isEnabled());
        logger.info("Product List sayfasina erisildi ve doğrulandı");
        ReusableMethods.bekle(1);
    }

    // ------------------ 02: Link Görünürlükleri ------------------
    @Then("Sayfadaki {string} gorunurlugunu dogrular")
    public void sayfadaki_gorunurlugunu_dogrular(String linkAdi) {
        WebElement hedefElement = null;

        switch (linkAdi) {
            case "PRODUCT LIST":
                hedefElement = adminProductsPage.productListLink;
                ReusableMethods.bekle(1);
                break;

            case "SELLER REQUEST PRODUCT":
                hedefElement = adminProductsPage.sellerRequestProduct;
                break;

            case "DISABLED PRODUCT LIST":
                hedefElement = adminProductsPage.disabledProductList;
                break;

            case "PRODUCT BY SKU":
                hedefElement = adminProductsPage.productBySKU;
                ReusableMethods.bekle(1); // Gerekirse kullanılabilir
                break;

            default:
                String hataMesaji = " Hatalı link adı: '" + linkAdi + "'. Tanımlı linkler: " +
                        "[PRODUCT LIST, SELLER REQUEST PRODUCT, DISABLED PRODUCT LIST, PRODUCT BY SKU]";
                logger.error(hataMesaji);
                throw new IllegalArgumentException(hataMesaji);
        }

        assertNotNull(String.valueOf(hedefElement), "Hedef element null döndü!");
        assertTrue(linkAdi + " görünür değil!", hedefElement.isDisplayed());
        logger.info(linkAdi + " linkinin görünür olduğu doğrulandı ✅");
    }

    // ------------------ 03: Product List Checkbox ve Başlıklar ------------------

    @Then("Product Type Title'ın, checkboxların gorunurlugu ve aktifliğini dogrular")
    public void product_type_title_ın_checkboxların_gorunurlugu_ve_aktifliğini_dogrular() {
        // Görünürlük kontrolleri
        assertTrue(adminProductsPage.productList.isDisplayed());
        assertTrue(adminProductsPage.sellerRequestProduct.isDisplayed());
        assertTrue(adminProductsPage.disabledProductList.isDisplayed());
        assertTrue(adminProductsPage.productBySKU.isDisplayed());

        // Erişilebilirlik kontrolleri
        assertTrue(adminProductsPage.productList.isEnabled());
        assertTrue(adminProductsPage.sellerRequestProduct.isEnabled());
        assertTrue(adminProductsPage.disabledProductList.isEnabled());
        assertTrue(adminProductsPage.productBySKU.isEnabled());
    }
    @And("Status dropdown'undan {string} secilir")
    public void status_dropdown_sec(String status) {
        Select select = new Select(adminProductsPage.status);
        select.selectByVisibleText(status);
    }

    @Then("Status'un degistigi dogrulanir")
    public void status_degisti_mi() {
        String currentStatus = adminProductsPage.status.getAttribute("value");
        assertEquals("disabled", currentStatus);
        logger.info("Status başarıyla değiştirildi.");
    }

    // ------------------ 04: Disabled Product List ------------------

    @Then("Disabled Product Type Title'ın, checkboxların gorunurlugu ve aktifliğini dogrular")
    public void disabled_product_type_title_ın_checkboxların_gorunurlugu_ve_aktifliğini_dogrular() {
        // Görünürlük kontrolleri
        assertTrue(adminProductsPage.SL.isDisplayed());
        assertTrue(adminProductsPage.name.isDisplayed());
        assertTrue(adminProductsPage.productType.isDisplayed());
        assertTrue(adminProductsPage.brand.isDisplayed());
        assertTrue(adminProductsPage.image.isDisplayed());
        assertTrue(adminProductsPage.status.isDisplayed());

        // Erişilebilirlik kontrolleri
        assertTrue(adminProductsPage.SL.isEnabled());
        assertTrue(adminProductsPage.name.isEnabled());
        assertTrue(adminProductsPage.productType.isEnabled());
        assertTrue(adminProductsPage.brand.isEnabled());
        assertTrue(adminProductsPage.image.isEnabled());
        assertTrue(adminProductsPage.status.isEnabled());
    }


    @When("Disabled Product List'e tiklanir")
    public void disabled_product_list_e_tiklanir() {

        JSUtilities.clickWithJS(driver,adminProductsPage.productList);

        logger.info("Disabled Product List'e tiklandi.");

    }


    // ------------------ 05: Product Bilgisi Textbox Görünürlükleri ------------------

    @Then("Product Information bolumundeki {string} gorunurlugunu kontrol eder.")
    public void product_information_bolumundeki_gorunurlugu_kontrol_eder(String textboxAdi) {
        WebElement hedefTextbox = null;

        // Textbox adlarına göre doğru elementi seçiyoruz
        switch (textboxAdi) {
            case "SL":
                hedefTextbox = adminProductsPage.SL;
                break;

            case "NAME":
                hedefTextbox = adminProductsPage.name;
                break;

            case "PRODUCT TYPE":
                hedefTextbox = adminProductsPage.productType;
                break;

            case "BRAND":
                hedefTextbox = adminProductsPage.brand;
                break;

            case "IMAGE":
                hedefTextbox = adminProductsPage.image;
                break;

            case "STATUS":
                hedefTextbox = adminProductsPage.status;
                break;

            default:
                String hataMesaji = "Hatalı textbox adı: '" + textboxAdi + "'. Tanımlı alanlar: " +
                        "[SL, NAME, PRODUCT TYPE, BRAND, IMAGE, STATUS]";
                logger.error(hataMesaji);
                throw new IllegalArgumentException(hataMesaji);
        }

        // Textbox elementinin null olup olmadığını kontrol ediyoruz
        assertNotNull("Textbox elementi null geldi, locate kontrol edilmeli!", hedefTextbox);

        // Textbox'ın görünür olduğunu doğruluyoruz
        assertTrue(textboxAdi + " textbox'ı görünür değil!", hedefTextbox.isDisplayed());
        logger.info(textboxAdi + " textbox'ının görünür olduğu doğrulandı ✅");
    }







    @Then("Başlık altında bir ürün bilgisi olduğunu kontrol eder")
    public void baslik_altinda_bir_urun_bilgisi_oldugunu_kontrol_eder() {
        // Textbox'ların görünürlük ve etkinlik kontrolü
        assertTrue("SL textbox'ı görünür değil veya etkin değil!", adminProductsPage.SL.isDisplayed() && adminProductsPage.SL.isEnabled());
        assertTrue("NAME textbox'ı görünür değil veya etkin değil!", adminProductsPage.name.isDisplayed() && adminProductsPage.name.isEnabled());
        assertTrue("PRODUCT TYPE textbox'ı görünür değil veya etkin değil!", adminProductsPage.productType.isDisplayed() && adminProductsPage.productType.isEnabled());
        assertTrue("BRAND textbox'ı görünür değil veya etkin değil!", adminProductsPage.brand.isDisplayed() && adminProductsPage.brand.isEnabled());
        assertTrue("IMAGE textbox'ı görünür değil veya etkin değil!", adminProductsPage.image.isDisplayed() && adminProductsPage.image.isEnabled());
        assertTrue("STATUS textbox'ı görünür değil veya etkin değil!", adminProductsPage.status.isDisplayed() && adminProductsPage.status.isEnabled());

        // Ürün satırının görünür olup olmadığını kontrol ediyoruz
        WebElement urunSatiri = adminProductsPage.searchResultRow;
        assertTrue("Ürün satırı görünür değil!", urunSatiri.isDisplayed());
        logger.info("Ürün satırı görünür durumda.");

        // Sayfa yüklenmesi için bekleme ekliyoruz
        ReusableMethods.bekle(1);
    }






    // ------------------ 06: Quick Search ------------------


    @And("Quick Search kutusuna geçerli bir kelime girilir")
    public void quick_search_kutusuna_kelime_girilir() {

        adminProductsPage.quickSearch.sendKeys("dress", Keys.ENTER);
        ReusableMethods.bekle(2);
        logger.info("Quick search kutusuna 'dress' kelimesi girildi.");

    }


    @Then("Aramanın sonucu görüntülenir")
    public void arama_sonucu_goruntulenir() {

        assertTrue(adminProductsPage.searchResultRow.isDisplayed());
        logger.info("Arama sonucu başarıyla görüntülendi.");
    }

    // ------------------ 07: View Ürün ------------------

    @When("Plus butonuna ve ardindan viewe tiklanir")
    public void plus_viewe_tikla() {
        adminProductsPage.plus.click();
        adminProductsPage.select.click();

    }

    @Then("View butonunun gorunurlugunu dogrular")
    public void view_butonunun_gorunurlugunu_dogrular() {

        assertTrue(adminProductsPage.view.isDisplayed());

    }

    @When("View butonuna tiklar")
    public void view_butonuna_tiklar() {

        adminProductsPage.view.click();

    }

    @Then("Ürünün detayı goruntulenir")
    public void ürünun_detayi_goruntulenir() {


        try {
            ReusableMethods.bekle(2);

            assertTrue(adminProductsPage.viewPackage.isDisplayed());
            logger.info(" Ürün detay sayfası başarıyla görüntülendi.");

        } catch (Exception e) {
            logger.error(" Ürün detay sayfası görüntülenemedi: " + e.getMessage());
            fail("Detay sayfası görüntülenemedi. Hata: " + e.getMessage());
        }



    }



    // ------------------ 08: Edit Ürün ------------------
    @When("Plus butonuna tiklar")
    public void plus_butonuna_tiklar() {
        adminProductsPage.plus.click();
    }

    @And("Select butonuna tiklar")
    public void select_butonuna_tiklar() {
        adminProductsPage.select.click();
    }


    @Then("Edit butonunun gorunurlugunu dogrular")
    public void edit_butonunun_gorunurlugunu_dogrular() {
        assertTrue(adminProductsPage.edit.isDisplayed());
    }

    @When("Edit butonuna tiklar")
    public void edit_butonuna_tiklar() {
        adminProductsPage.edit.click();
    }


    @Then("Acilan sayfada urun editlenebildigini dogrular")
    public void acilan_sayfada_urun_editlenebildigini_dogrular() {

        ReusableMethods.bekle(2);
        assertTrue(adminProductsPage.editPackage.isDisplayed());
        logger.info("Edit formu görüntülendi, ürün düzenlenebilir.");

    }





    // ------------------ 09: Clone Sayfasındaki Bilgiler ------------------

    @Then("Clone butonunun gorunurlugunu dogrular")
    public void cloneButonununGorunurlugunuDogrular() {
        WebElement cloneButton = adminProductsPage.cloneButton;

        assertNotNull("Clone butonu null geldi, locate kontrol edilmeli!", cloneButton);
        assertTrue("Clone butonu görünür değil!", cloneButton.isDisplayed());
        logger.info("Clone butonunun görünür olduğu doğrulandı ✅");
    }

    @When("Clone butonuna tiklanir")
    public void cloneButonunaTiklanir() {
        ReusableMethods.bekle(2);
        adminProductsPage.cloneButton.click();
        logger.info("Clone butonuna tıklandı ✅");
    }

    @Then("Clone sayfasinda {string} gorunurlugunu kontrol eder.")
    public void clone_sayfasinda_gorunurlugunu_kontrol_eder(String expectedText) {
        WebElement hedefElement = null;

        switch (expectedText) {
            case "Name":
                hedefElement = adminProductsPage.cloneName;
                break;
            case "Product SKU":
                hedefElement = adminProductsPage.cloneProductSKU;
                break;
            case "Model Number":
                hedefElement = adminProductsPage.cloneModelNumber;
                break;
            case "Category":
                hedefElement = adminProductsPage.cloneCategory;
                break;
            case "Brand":
                hedefElement = adminProductsPage.cloneBrand;
                break;
            case "Barcode Type":
                hedefElement = adminProductsPage.cloneBarcodeType;
                break;
            case "Max Order QTY":
                hedefElement = adminProductsPage.cloneMaxOrderQty;
                break;
            case "Tags(Comma Separated)":
                hedefElement = adminProductsPage.cloneTagsField;
                break;
            default:
                String hataMesaji = "Hatalı alan adı: '" + expectedText + "'. Tanımlı alanlar: " +
                        "[Name, Product SKU, Model Number, Category, Brand, Unit, Barcode Type, Max Order QTY, Tags(Comma Separated)]";
                logger.error(hataMesaji);
                throw new IllegalArgumentException(hataMesaji);
        }

        assertNotNull("Element null geldi, locate edilmeli!", hedefElement);
        assertTrue(expectedText + " alanı görünür değil!", hedefElement.isDisplayed());
        logger.info(expectedText + " alanının görünür olduğu doğrulandı ✅");
    }

    // ------------------ 10: Delete İşlemi ------------------

    @Then("Delete butonunun gorunurlugunu dogrular")
    public void delete_butonunun_gorunurlugunu_dogrular() {

        assertTrue(adminProductsPage.delete.isDisplayed());
        logger.info("Delete sayfası başarıyla görüntülendi.");

    }
    @When("Delete butonuna tiklar")
    public void delete_butonuna_tiklar() {
        adminProductsPage.click(adminProductsPage.delete);
        ReusableMethods.bekle(2);
    }


    @Then("Delete onay butonuna tiklanir")
    public void delete_onay_butonuna_tiklar() {

        ReusableMethods.bekle(2);
        JSUtilities.clickWithJS(driver,adminProductsPage.deleteButton);  }


    @Then("Ilgi-li alanlar tiklandiktan sonra silinebildigini dogrular")
    public void ılgi_li_alanlar_tiklandiktan_sonra_silinebildigini_dogrular() {

        ReusableMethods.bekle(2);


        String actualMessage = adminProductsPage.deletedNot.getText();
        logger.info("Görünen mesaj: " + actualMessage);

        if (actualMessage.contains("başarıyla silindi")) {
            logger.info("Ürün başarıyla silindiği doğrulandı.");
        } else if (actualMessage.contains("silmek mümkün değil")) {
            fail("Ürün silinemedi! Sistem hata mesajı döndü: " + actualMessage);
        } else {
            fail("Beklenmeyen bir mesaj geldi: " + actualMessage);
        }
    }


}
