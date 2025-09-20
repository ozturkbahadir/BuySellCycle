package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.util.ArrayList;
import java.util.List;

public class AdminProductsPage extends BasePage {


    public AdminProductsPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver,this);


    }

    @FindBy(xpath = "//*[@id='sidebar_menu']/li[13]/a")
    public static WebElement products;



    @FindBy (xpath = "//*[text()='Product List']")
    public WebElement productList;

    @FindBy(xpath = "//*[*='Products']")
    public WebElement productSideBar;



    @FindBy (xpath = "//div[@class='col-md-12 mb-20']")
    public List<WebElement> AllPage;

    @FindBy (xpath = "//*[@id='mainProductTable']/thead/tr")
    public List<WebElement> AllPageProductList;


    @FindBy (xpath = "//*[@id='disabledProductTable']")
    public List<WebElement> disabledAllPage;




    @FindBy (xpath = "(//*[@class='col-md-12 mb-20'])")
    public List<WebElement> links;

    @FindBy(xpath = "(//*[@class='mb-0 mr-30 mb_xs_15px mb_sm_20px'])[1]")
    public  WebElement productList2;



    @FindBy(xpath = "//*[@class='nav-link show']")
    public  WebElement productListLink;

    @FindBy(xpath = "(//*[.='Seller Request Product'])[1]")
    public WebElement sellerRequestProduct;

    @FindBy(xpath = "(//*[text()='Disabled Product List'])[1]")
    public WebElement disabledProductList;

    @FindBy(xpath = "(//*[@role='tab'])[4]")
    public WebElement productBySKU;

    // Add New Product

    @FindBy(xpath = "//*[@class='primary-btn radius_30px mr-10 fix-gr-bg']")
    public WebElement addNewProduct;


    @FindBy(xpath = "(//*[@type='search'])[1]")
    public  WebElement quickSearch;


    @FindBy(xpath = "(//*[@class='odd'])[1]")
    public  WebElement searchResult;



    @FindBy (xpath = "//*[@id='mainProductTable']/thead/tr")
    public List<WebElement> SLlinks;

    @FindBy(xpath = "//*[@class='fa fa-files-o']")
    public WebElement copy;

    @FindBy(xpath = "(//*[@class='fa fa-file-excel-o'])[1]")
    public WebElement excel;

    @FindBy(xpath = "(//*[@class='fa fa-file-text-o'])[1]")
    public WebElement csv;

    @FindBy(xpath = "(//*[@class='fa fa-file-pdf-o'])[1]")
    public WebElement pdf;

    @FindBy(xpath = "(//*[@class='fa fa-print'])[1]")
    public WebElement print;

    @FindBy(xpath = "(//*[@class='fa fa-columns'])[1]")
    public WebElement actions;



    @FindBy(xpath = "//*[@id='mainProductTable']/thead/tr/th[1]")
    public  WebElement SL;

    @FindBy(xpath = "(//*[@class='sorting'])")
    public  WebElement name;

    @FindBy(xpath = "(//th['sorting_desc'])[3] ")
    public  WebElement productType;

    @FindBy(xpath = "(//th['sorting_desc'])[4] ")
    public  WebElement brand;

    @FindBy(xpath = "(//th['sorting_desc'])[5] ")
    public  WebElement image;

    @FindBy(xpath = "//*[@id='mainProductTable']/tbody/tr[1]/td[1]")
    public  WebElement plus;

    // select- status

    @FindBy(xpath = "(//*[@class='slider round'])[2]")
    public  WebElement status;

    @FindBy(xpath = "(//*[@type='button'])[8]")
    public  WebElement select;






    @FindBy(xpath = "(//*[@class='dropdown-item product_detail'])[2]")
    public  WebElement view;


    @FindBy(xpath = "(//*[@class='modal-header'])[2]")
    public  WebElement viewPackage;


    @FindBy(xpath = "(//*[@class='dropdown-item edit_brand'])[3]")
    public  WebElement edit;

    @FindBy(xpath = "(//*[@class='container-fluid p-20 white_box'])")
    public  WebElement editPackage;


    @FindBy(xpath = "(//*[@class='dropdown-item edit_brand'])[4]")
    public  WebElement clone;
// tüm sayfa clon


    @FindBy(xpath = "(//*[@class='tab-content'])")
    public List<WebElement> cloneAllPage;
    // silme işlemi

    @FindBy(xpath = "(//*[@class='dropdown-item delete_product'])[2]")
    public  WebElement delete;

    @FindBy(xpath = "(//*[@class='primary-btn fix-gr-bg'])[2]")
    public  WebElement deleteButton;


    //image görünürlüğü

    @FindBy(xpath = "(//*[@class='products_image_div mb-25'])")
    public  WebElement imageVisibility;

// buton X

    @FindBy(xpath = "(//*[@class='close '])")
    public  WebElement buttonX;

// Action Edit , Clone


    @FindBy (xpath = "//div[@class='box_header common_table_header']")
    public List<WebElement> EditAllPage;

    @FindBy(xpath = "(//*[@class='box_header common_table_header'])[1]")
    public  WebElement infomtName;


    @FindBy(xpath = "(//*[@data-id='bg_option'])[1]")
    public  WebElement singleTick;


    @FindBy(xpath = "(//*[@data-id='color_option'])[1]")
    public  WebElement variantTick;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[3]")
    public  WebElement infomtSubtitle1;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[4]")
    public  WebElement infomtSubtitle2;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[5]")
    public  WebElement infomtVariantSKU;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[6]")
    public  WebElement infomtModelNumber;


    @FindBy(xpath = "(//*[@class='select2-search__field'])[1]")
    public  WebElement infomtCategory;

    @FindBy(xpath = "(//*[@class='select2-search__field'])[2]")
    public  WebElement infomtBrand;


    @FindBy(xpath = "(//*[@class='nice-select-search'])[2]")
    public  WebElement infomtUnit;


    @FindBy(xpath = "(//*[@class='nice-select-search'])[3]")
    public  WebElement infomtBarcodeType;

    @FindBy(xpath = "(//*[@class='primary_input_field'])[7]")
    public  WebElement infomtMimimumOrder;

    @FindBy(xpath = "(//*[@class='primary_input_field'])[8]")
    public  WebElement infomtMaxOrder;


    @FindBy(xpath = "(//*[@class='bootstrap-tagsinput'])")
    public  WebElement infomtTags;

    @FindBy(xpath = "(//*[@class='nice-select-search'])[4]")
    public  WebElement infomtAttribute;

    @FindBy(xpath = "(//*[@data-id='bg_option'])[2]")
    public  WebElement isPhysicalTick;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[9]")
    public  WebElement infomtWeight;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[10]")
    public  WebElement infomtLength;

    @FindBy(xpath = "(//*[@class='primary_input_field'])[11]")
    public  WebElement infomtBreadth;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[12]")
    public  WebElement infomtHeight;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[13]")
    public  WebElement infomtAdditionalShip;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[14]")
    public   WebElement infomtDiscount;


    @FindBy(xpath = "(//*[@class='nice-select-search'])[5]")
    public   WebElement infomtDiscountType;

    @FindBy(xpath = "(//*[@class='nice-select-search'])[6]")
    public   WebElement infomtTax;


    @FindBy(xpath = "(//*[@class='primary-btn small fix-gr-bg'])[2]")
    public   WebElement infomtMetaImage;

    @FindBy(xpath = "(//*[@class='primary-btn small fix-gr-bg'])[3]")
    public   WebElement infomtProductImage;

    @FindBy(xpath = "(//*[@class='primary-btn small fix-gr-bg'])[4]")
    public   WebElement infomtPdfSpec;


    @FindBy(xpath = "(//*[@class='nice-select-search'])[7]")
    public   WebElement infomtVideoProvider;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[16]")
    public   WebElement infomtVideoLink;


    @FindBy(xpath = "(//*[@data-id='bg_option'])[4]")
    public   WebElement infomtStatusPublish;

    @FindBy(xpath = "(//*[@data-id='color_option'])[2]")
    public   WebElement infomtStatusPending;

    @FindBy(xpath = "(//*[@class='checkmark'])[6]")
    public   WebElement infomtMakeDisplayUpSale;

    @FindBy(xpath = "(//*[@class='checkmark'])[7]")
    public   WebElement infomtMakeDisplayCrosSale;


    @FindBy(xpath = "//button[@class='primary_btn_2 mt-5 text-center saveBtn']")
    public   WebElement infomtUpdateButton;


    @FindBy (xpath = "(//*[@role='row'])[2]")
    public List<WebElement> addedProductControl;



//-------------------------------------------------------


    @FindBy(xpath = "(//*[@class='odd'])[1]")
    public  WebElement searchResultRow;



    @FindBy(xpath = "(//*[@class='primary_input_field'])[1]")
    public  WebElement cloneName;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[2]")
    public  WebElement cloneProductSKU;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[6]")
    public  WebElement cloneModelNumber;


    @FindBy(xpath = "(//*[@class='select2-selection select2-selection--multiple'])")
    public  WebElement cloneCategory;


    @FindBy(xpath = "(//*[@class='select2-selection__rendered'])[2]")
    public  WebElement cloneBrand;


    @FindBy(xpath = "(//*[@class='nice-select primary_select mb-15'])[1]")
    public  WebElement cloneBarcodeType;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[8]")
    public  WebElement cloneMaxOrderQty;


    @FindBy(xpath = "(//*[@type='text'])[11]")
    public  WebElement cloneTagsField;


    @FindBy(xpath = "(//*[@class='toast-message'])")
    public  WebElement deletedNot;




    @FindBy(xpath = "(//*[@class='primary_input_field'])[2]")
    public  WebElement productSKUField;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[6]")
    public  WebElement modelNumberField;


    @FindBy(xpath = "(//*[@class='select2-search__field'])[1]")
    public  WebElement categoryField;

    @FindBy(xpath = "(//*[@class='select2-search__field'])[2]")
    public  WebElement brandField;


    @FindBy(xpath = "(//*[@class='nice-select-search'])[2]")
    public  WebElement unitField;


    @FindBy(xpath = "(//*[@class='nice-select-search'])[3]")
    public  WebElement barcodeTypeField;


    @FindBy(xpath = "(//*[@class='primary_input_field'])[8]")
    public  WebElement maxOrderQtyField;


    @FindBy(xpath = "(//*[@class='bootstrap-tagsinput'])")
    public  WebElement tagsField;


    @FindBy(xpath = "(//*[@class='dropdown-item edit_brand'])[4]")
    public  WebElement cloneButton;







}
