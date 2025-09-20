package pages;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.List;


public class RefundDisputePage extends BasePage {
    protected WebDriver driver;

    public RefundDisputePage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver,this);
    }

    @FindBy (xpath = "//a[@href='https://qa.buysellcycle.com/refund/my-refund-list']")
    public WebElement refundDispute;


    @FindBy (xpath = "//*[@class='amazy_dashboard_area dashboard_bg section_spacing6']")
    public WebElement refundDisputeUrunler;

    @FindBy (xpath = "(//*[@class='row'])[5]")
    public WebElement refundDisputeUrunDetayi;


    @FindBy (xpath = "//*[@class='amazy_dashboard_area dashboard_bg section_spacing6']")
    public WebElement pageElement;



    @FindBy (xpath = "//*[@class='d-flex justify-content-end']")
    public WebElement viewDetails;

    // orderId listesi     RefundStatus
    @FindBy (xpath = "/html/body/div[3]/div/div/div[1]/div/div/div[4]")
    public List<WebElement> orderIDList;

    /// hem start için kullan RefundStatusTick

    @FindBy (xpath = "//*[@class='dashboard_white_box_body dashboard_orderDetails_body']")
    public List<WebElement> startProcesingComplate;


/// PİCK UP İNFO

    @FindBy (xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[1]")
    public List<WebElement> pickUpInfo;

    @FindBy (xpath = "(//*[@class='d-flex align-items-center flex-wrap gap_5'])[1]")
    public List<WebElement> orderId;


    @FindBy (xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[2]")
    public List<WebElement> orderDate;


    @FindBy (xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[3]")
    public List<WebElement> status;


    @FindBy (xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[4]")
    public List<WebElement> requestSentDate;




    @FindBy (xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[5]")
    public List<WebElement> orderAmount;

//--------------


    @FindBy (xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[6]")
    public List<WebElement> orderId2;

    @FindBy (xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[7]")
    public List<WebElement> orderDate2;

    @FindBy (xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[8]")
    public List<WebElement> picrefundMethod;


    @FindBy (xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[9]")
    public List<WebElement> status2;


    @FindBy (xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[10]")
    public List<WebElement> requestSentDate2;


    @FindBy (xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[11]")
    public List<WebElement> shippingMethod;



    @FindBy (xpath = "(//*[@class='font_14 f_w_500 m-0 lh-base'])[12]")
    public List<WebElement> orderAmount2;




    @FindBy (xpath = "(//*[@class='single_order_progress position-relative d-flex align-items-center flex-column'])[1]")
    public List<WebElement> start;


    @FindBy (xpath = "(//*[@class='single_order_progress position-relative d-flex align-items-center flex-column'])[2]")
    public List<WebElement> processing;



    @FindBy (xpath = "(//*[@class='single_order_progress position-relative d-flex align-items-center flex-column'])[3]")
    public List<WebElement> complete;

    //_________------------

    @FindBy (xpath = "(//h5[@class='font_14 f_w_500 m-0'])[2]")
    public List<WebElement> name;


    @FindBy (xpath = "(//h5[@class='font_14 f_w_500 m-0'])[4]")
    public List<WebElement> phone;


    @FindBy (xpath = "(//h5[@class='font_14 f_w_500 m-0'])[5]")
    public List<WebElement> adress;


    @FindBy (xpath = "(//h5[@class='font_14 f_w_500 m-0'])[6]")
    public List<WebElement> city;


    @FindBy (xpath = "(//h5[@class='font_14 f_w_500 m-0'])[8]")
    public List<WebElement> postalcode;



}
