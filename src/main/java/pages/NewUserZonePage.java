package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class NewUserZonePage {

    protected WebDriver driver;

    public NewUserZonePage(WebDriver driver) {

        this.driver = driver;
        PageFactory.initElements(driver, this);

    }

    @FindBy(xpath = "//h3[text()='Surprises for new users']")
    public WebElement surprisesForNewUsersText;




}
