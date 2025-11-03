package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {
    private WebDriver driver;
    private By fname = By.id("input-payment-firstname");
    private By lname = By.id("input-payment-lastname");
    private By address = By.id("input-payment-address-1");

    private By city = By.id("input-payment-city");

    private By postCode = By.id("input-payment-postcode");
    private By country = By.id("input-payment-country");
    private By region = By.id("input-payment-zone");
    private By ctnBTNOnPay = By.id("button-payment-address");
    private By ctnBTNOnship = By.id("button-shipping-address");
    private By comment = By.name("comment");
    private By ctnBTNOnshipMethod = By.id("button-shipping-method");
    private By termAndCond = By.name("agree");
    private By ctnBTNOnPayment = By.id("button-payment-method");
    private By priceOfItem = By.xpath("//table/tfoot/tr[1]/td[2]");
    private By flatShip = By.xpath("//table/tfoot/tr[2]/td[2]");
    public String ItemPrice(){return driver.findElement(priceOfItem).getText();}
    public String flatShipFee(){return driver.findElement(flatShip).getText();}
    private By total = By.xpath("//table/tfoot/tr[3]/td[2]");
    private By confirmBTN = By.id("button-confirm");
    private By assertConfirmationMessage = By.cssSelector("#content h1");
    private By assertEmptyCart = By.id("cart-total");



    public CheckoutPage(WebDriver driver){
        this.driver = driver;
    }
     public void addPaymentAddress(String first,String second,String address1,String cityToDeliver, String post){
         WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
         WebElement firstName = wait.until(
                 ExpectedConditions.visibilityOfElementLocated(fname)
         );
         firstName.sendKeys(first);
         driver.findElement(lname).sendKeys(second);
         driver.findElement(address).sendKeys(address1);
         driver.findElement(city).sendKeys(cityToDeliver);
         driver.findElement(postCode).sendKeys(post);
    }
    public void selectCountry(String deliverCountry) throws InterruptedException {
        Thread.sleep(2000);
        WebElement dropdown = driver.findElement(country);
        Select select = new Select(dropdown);
        select.selectByVisibleText(deliverCountry);
    }

    public void selectRegion(String deliverRegion) throws InterruptedException {
        Thread.sleep(2000);

        WebElement droplist = driver.findElement(region);
        Select select = new Select(droplist);
        select.selectByVisibleText(deliverRegion);
        driver.findElement(ctnBTNOnPay).click();
    }
    public void ClickCTNOnShip() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(ctnBTNOnship).click();
    }
    public void ClickCTNOnShipMethod() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(comment).sendKeys("address added");
        driver.findElement(ctnBTNOnshipMethod).click();
    }
    public void ClickCTNOnPayment() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(termAndCond).click();
        driver.findElement(ctnBTNOnPayment).click();
    }
    public String priceOnCheckout() throws InterruptedException {
        Thread.sleep(2000);
        return driver.findElement(priceOfItem).getText();

    }
    public double convertPricesToDouble(String Stringprice) {

        String numericString = Stringprice.replaceAll("[^\\d.]", "");

        double price = Double.parseDouble(numericString);
        return price;
    }
    public boolean checkTotal() throws InterruptedException {
        Thread.sleep(2000);
        double Total= convertPricesToDouble(ItemPrice())+convertPricesToDouble(flatShipFee());
        String strPrice = String.valueOf(Total);
        String lastTotal=driver.findElement(total).getText();
        boolean result = lastTotal.contains(strPrice);
        return result;

    }

    public void confirmOrder() throws InterruptedException {
        Thread.sleep(2000);
        driver.findElement(confirmBTN).click();

    }
    public String msgOnConfirmation() {
        return driver.findElement(assertConfirmationMessage).getText();

    }
    public String ItemsOnCart() {
        return driver.findElement(assertEmptyCart).getText();

    }

}
