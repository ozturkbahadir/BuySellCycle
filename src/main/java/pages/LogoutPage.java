package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LogoutPage extends BasePage {

    public LogoutPage(WebDriver driver) {

        super(driver);

        PageFactory.initElements(driver,this);

    }


    @FindBy(xpath = "//*[@class='log_out']")
    public WebElement kullaniciLogOut;

    @FindBy (xpath = "//*[@class='position-relative d-flex align-items-center log_out']']")
    public WebElement sidebarLogOut;
    @FindBy(xpath = "//*[text()='Sign In ']")
    public WebElement Signin;

}
