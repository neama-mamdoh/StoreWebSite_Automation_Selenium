package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import java.time.Duration;

public class HomePage {
    private WebDriver driver;
    //private By listOfLogOpts = By.cssSelector("a[title='My Account']");

    private By myAccount = By.cssSelector("#top-links a.dropdown-toggle");
    private By registerLink = By.linkText("Register");
    private By longinLink = By.linkText("Login");
    private By logoutBtn = By.linkText("Logout");
    private By Desktops = By.linkText("Desktops");
    private By allDesktops = By.linkText("Show All Desktops");
    private By Tablets = By.linkText("Tablets");
    private By searchField=By.name("search");
    private By searchBtn = By.cssSelector("button.btn-default");
    //private By cartDropdown = By.cssSelector("#cart button.btn-inverse");
    private By cartLink = By.xpath("//*[@id='top-links']/ul/li[4]/a");
    private By msgForAddToCart = By.xpath("(//div[contains(@class, 'alert-success')]/a) [1]");
    private By Laptops = By.linkText("Laptops & Notebooks");
    private By allLaptops = By.linkText("Show All Laptops & Notebooks");
    private By MP3Link = By.linkText("MP3 Players");
    private By AllMP3 = By.linkText("Show All MP3 Players");
    private By phoneAndPDA = By.linkText("Phones & PDAs");


    public HomePage(WebDriver driver){
        this.driver = driver;
    }


    public RegisterPage navigateToRegisterPage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(myAccount));
        element.click();
        driver.findElement(registerLink).click();
        return new RegisterPage(driver);
    }

    public LoginPage navigateToLoginPage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement element = wait.until(ExpectedConditions.elementToBeClickable(myAccount));
        element.click();
        driver.findElement(longinLink).click();
        return new LoginPage(driver);
    }

    public DesktopsSearchPage showAllDesktops(){
        driver.findElement(Desktops).click();
        driver.findElement(allDesktops).click();
        return new DesktopsSearchPage(driver);
    }

    public LaptopPage showAllLaptops(){
        driver.findElement(Laptops).click();
        driver.findElement(allLaptops).click();
        return new LaptopPage(driver);
    }
    public TabletPage navigateToTabletPage(){
        driver.findElement(Tablets).click();
        return new TabletPage(driver);
    }
    public SearchPage navigateToSearch(String searchKeyword){
        driver.findElement(searchField).sendKeys(searchKeyword);
        driver.findElement(searchBtn).click();
        return new SearchPage(driver);
    }
    public CartPage navigateToCart() {
        //driver.findElement(cartDropdown).click();
        driver.findElement(cartLink).click();
        return new CartPage(driver);
    }
    public String validateAdditionToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(msgForAddToCart));
        return element.getText();
    }

    public MP3Page navigateToMP3Page() {
        driver.findElement(MP3Link).click();
        driver.findElement(AllMP3).click();
        return new MP3Page(driver);
    }

    public void logout(){
        driver.findElement(myAccount).click();
        driver.findElement(logoutBtn).click();
    }


    public PhonesPage navigateToPhonePage() {
        driver.findElement(phoneAndPDA).click();
        return new PhonesPage(driver);
    }
}
