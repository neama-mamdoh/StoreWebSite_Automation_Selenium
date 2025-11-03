package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;

    private By mail = By.cssSelector("input[name='email']");
    private By pass = By.cssSelector("input[name='password']");
    private By submitBTN = By.cssSelector("input[type='submit']");
    private By assertLoginMessage = By.xpath("//div/h2 [1]");
    private By msgForWrongData=By.xpath("//*[contains(@class, 'alert alert-danger alert-dismissible')]");
    private String validLoginMsg;
    private String inValidLoginMsg;
    public LoginPage(WebDriver driver){
        this.driver = driver;
    }

    public void doLogin(String email,String password) {
        driver.findElement(mail).sendKeys(email);
        driver.findElement(pass).sendKeys(password);
    }


    public void clickSubmit() {

        driver.findElement(submitBTN).click();
    }
    public DesktopsSearchPage clickSubmit(WebDriver driver) {
        driver.findElement(submitBTN).click();
        return new DesktopsSearchPage(driver);
    }

    public String assertValidLogin() {
        WebDriverWait waitForForm = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement msg = waitForForm.until(
                ExpectedConditions.visibilityOfElementLocated(assertLoginMessage)
        );
        return msg.getText();
    }

    public String assertInValidLogin() {
        WebDriverWait waitForForm = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement msg = waitForForm.until(
                ExpectedConditions.visibilityOfElementLocated(msgForWrongData)
        );
        return msg.getText();
    }


}
