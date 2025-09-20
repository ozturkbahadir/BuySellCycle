package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;

public class AddProductPage extends  BasePage{


    public AddProductPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver,this);

    }



    @FindBy ( xpath = "//*[@id='sidebar_menu']")
    public WebElement sidebar;

    @FindBy(xpath = "//*[*='Products']")
    public WebElement productSideBar;

    @FindBy (xpath = "//*[text()='Add New Product']")
    public WebElement addNewProductSb;

    @FindBy (xpath = "//*[@class='main-title d-flex']")
    public WebElement prodInfo;

    @FindBy (xpath = "//*[@class='primary_input_label']")
    public WebElement typeText;

    @FindBy (xpath = "(//*[@class='checkmark'])[1]")
    public WebElement   singleCheck  ;

    @FindBy (xpath = "(//*[@class='checkmark'])[2]")
    public WebElement   variantCheck  ;

    @FindBy (xpath = "//div[@class='white_box pt-0 box_shadow_white mb-20 p-15']")
    public List<WebElement> AllPage;

    @FindBy  (xpath = "//*[@name='product_name']")
    public WebElement  nameTextBox  ;

    @FindBy  (xpath = "//*[@name='product_sku']")
    public WebElement  skuTextBox  ;

    @FindBy  (xpath = "//*[@class='select2-selection select2-selection--multiple']")
    public WebElement  categoryBox  ;

    @FindBy  (xpath = "//*[@title='Select One']")
    public WebElement   brandBox ;

    @FindBy  (xpath = "(//*[@type='search'])[3]")
    public WebElement  brandSearch  ;

    @FindBy  (xpath = "(//*[@class='current'])[2]")
    public WebElement   unitBox ;

    @FindBy (xpath = "(//*[text()='Check unit'])[2]")
    public WebElement checktUnit;

    @FindBy  (xpath = "//*[@id='add_new_category']")
    public WebElement  addCategory  ;

    @FindBy  (xpath = "//*[@id='add_new_brand']")
    public WebElement  addBrand  ;

    @FindBy  (xpath = "//*[@id='add_new_unit']")
    public WebElement  addUnit  ;

    @FindBy  (xpath = "//*[@type='number']")
    public WebElement  minOrder  ;

    @FindBy  (xpath = "//*[@class='bootstrap-tagsinput']")
    public WebElement  tagsBox  ;

    @FindBy (xpath = "//*[@class='nav-link active show']")
    public WebElement   generalInfo  ;

    @FindBy (xpath = "//*[@class='nav-item']")
    public List<WebElement> links;

    @FindBy (xpath = "(//*[@class='nav-link show'])[1]")
    public WebElement relatedProduct    ;

    @FindBy (xpath = "(//*[text()='Up Sale'])[1]")
    public WebElement  upSale   ;

    @FindBy (xpath = "(//*[text()='Cross sale'])[1]")
    public WebElement   crossSale  ;

    @FindBy (xpath = "//*[@id='model_number']")
    public WebElement  modelnumberBox;

    @FindBy (xpath = "//*[@class='nice-select primary_select mb-15']")
    public WebElement   barkodCodeBox  ;

    @FindBy (xpath = "//*[@name='max_order_qty']")
    public WebElement   maxOrder  ;

    @FindBy (xpath = "//h4[text()='Create Category']")
    public WebElement   createCategory  ;

    @FindBy (xpath = "(//*[@class='modal-title'])[10]")
    public WebElement   createBrand  ;

    @FindBy (xpath = "(//*[@class='modal-title'])[15]")
    public WebElement  createUnit   ;

    @FindBy (xpath = "//*[@name='weight']")
    public WebElement  weightBox   ;

    @FindBy (xpath = "//*[@name='length']")
    public WebElement  lenghtBox   ;

    @FindBy (xpath = "//*[@name='breadth']")
    public WebElement breadthBox ;

    @FindBy (xpath = "//*[@name='height']")
    public WebElement  heightBox  ;

    @FindBy (xpath = "//*[@name='additional_shipping']")
    public WebElement   ascBox ;

    @FindBy ( xpath = "//*[text()='Price Info And Stock']")
    public WebElement PIASText;

    @FindBy (xpath = "//*[@name='selling_price']")
    public WebElement   priceBox ;

    @FindBy (xpath = "//*[@name='discount']")
    public WebElement  discountBox  ;

    @FindBy (xpath = "(//*[@class='current'])[5]")
    public WebElement  discounttypeBox ;

    @FindBy (xpath = "(//*[@class='nice-select-search'])[5]")
    public WebElement   amountSearchBox ;

    @FindBy (xpath = "//*[@class='nice-select primary_select mb-25']")
    public WebElement  taxBox  ;

    @FindBy (xpath = "(//*[@class='primary-btn small fix-gr-bg'])[3]")
    public WebElement  browseButton   ;

    @FindBy (xpath = "(//*[@class='primary_btn_2'])[3]")
    public WebElement  addFilesButton  ;

    @FindBy (xpath = "(//*[@role='tab'])[6]")
    public WebElement uploadNew  ;

    @FindBy (xpath = "//*[text()='browse files']")
    public WebElement  browseFiles ;

    @FindBy (xpath = "//*[@class='uppy-u-reset uppy-c-btn uppy-StatusBar-actionBtn uppy-StatusBar-actionBtn--done']")
    public WebElement  doneButton ;

    @FindBy (xpath = "//*[@id='product_list_id']")
    public WebElement  selectFilesButton ;


    @FindBy (xpath = "(//*[@class='primary_btn_2 mt-5 text-center saveBtn'])[1]")
    public WebElement saveButton;

    @FindBy (xpath = "//*[text()='Save & Publish']")
    public WebElement publishButton ;

    @FindBy (xpath = "//*[@id='error_category_ids']")
    public WebElement dangerText;

    @FindBy (xpath = "//*[text()='Is physical Product?']")
    public WebElement isPhysical;

    @FindBy (xpath = "(//*[@class='primary_checkbox d-flex mr-12'])[3]")
    public WebElement isPhysicalcheckBox;


    @FindBy ( xpath = "//*[text()='Product Image Info']")
    public  WebElement productImg;

    @FindBy (xpath = "//*[@class='img-box']")
    public WebElement newestImg;

    @FindBy (xpath = "//*[@id='rsearch_products']")
    public WebElement relatedSearch;

    @FindBy (xpath = "(//*[@class='checkmark'])[10]")
    public WebElement relatedprod;

    @FindBy (xpath = "//*[@class='alert alert-warning mt-30 text-center']")
    public WebElement warningMsg;


    @FindBy(xpath = "//*[text()='Added successfully']")
    public WebElement successMessage;

    @FindBy (xpath = "(//*[@class='checkmark'])[31]")
    public WebElement UPPPSaleProduct;

    @FindBy (xpath = "(//*[@class='checkmark'])[51]")
    public WebElement crossSaleProdd;

    @FindBy (xpath = "//*[@data-value='save_publish']")
    public WebElement crossSavePublish;

    @FindBy (xpath = "//*[@class='select2-results__option select2-results__option--highlighted']")
    public  WebElement babyToys;

    @FindBy (xpath = "//td[text()='Baby Walkers']")
    public WebElement verification;


}
