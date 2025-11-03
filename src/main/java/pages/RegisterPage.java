package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class RegisterPage {
    private WebDriver driver;
    private By fName = By.cssSelector("input[name='firstname']");

    private By lName = By.cssSelector("input[name='lastname']");

    private By mail = By.cssSelector("input[name='email']");
    private By phone = By.cssSelector("input[name='telephone']");
    private By pass = By.cssSelector("input[name='password']");
    private By confirmPass = By.cssSelector("input[name='confirm']");
    private By privacyCheck = By.cssSelector("input[name='agree']");
    private By submitBTN = By.cssSelector("input[type='submit']");
    private By assertRegisterMessage = By.cssSelector("#content p");
    private By erroronmail=By.xpath("(//*[contains(@class, 'text-danger')])[1]");
    private By erroronphone=By.xpath("(//*[contains(@class, 'text-danger')])[2]");
    private By erroronpass=By.xpath("(//*[contains(@class, 'text-danger')])[3]");
    private By erroronprivacy=By.xpath("//*[contains(@class, 'alert alert-danger alert-dismissible')]");
    public RegisterPage(WebDriver driver){
        this.driver = driver;
    }

    public void doSignup(String firstname,String lastname,String email,String telephone,String password) {

        WebDriverWait waitForForm = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement firstNameInput = waitForForm.until(
                ExpectedConditions.visibilityOfElementLocated(fName)
        );
        firstNameInput.sendKeys(firstname);
        driver.findElement(lName).sendKeys(lastname);
        driver.findElement(mail).sendKeys(email);
        driver.findElement(phone).sendKeys(telephone);
        driver.findElement(pass).sendKeys(password);
        driver.findElement(confirmPass).sendKeys(password);
        driver.findElement(privacyCheck).click();
    }

    public void doSignup(String firstname,String lastname) {

        WebDriverWait waitForForm = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement firstNameInput = waitForForm.until(
                ExpectedConditions.visibilityOfElementLocated(fName)
        );
        firstNameInput.sendKeys(firstname);
        driver.findElement(lName).sendKeys(lastname);
       clickSubmit();
    }

    public String clickSubmit() {

        driver.findElement(submitBTN).click();
        return driver.findElement(assertRegisterMessage).getText();
    }
    public String returnErrOnMail() {
        return driver.findElement(erroronmail).getText();
    }
    public String returnErrOnphone() {
        return driver.findElement(erroronphone).getText();
    }
    public String returnErrOnpass() {
        return driver.findElement(erroronpass).getText();
    }
    public String returnErrOnprivacy() {
        return driver.findElement(erroronprivacy).getText();
    }

}
