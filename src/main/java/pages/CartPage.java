package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {
    private WebDriver driver;
    private By priceInCart = By.xpath("//*[@id=\"content\"]/form/div/table/tbody/tr/td[5]");
    private By firstItem = By.xpath("(//tr[1]/td[6])[2]");
    private By secondItem = By.xpath("(//tr[2]/td[6])[1]");
    public String firstItemPrice(){return driver.findElement(firstItem).getText();}
    public String secondItemPrice(){return driver.findElement(secondItem).getText();}
    private By total = By.xpath("//div[2]/div/table/tbody/tr[2]/td[2]");
    private By iPodInCart = By.linkText("iPod Shuffle");
    private By checkoutLink = By.linkText("Checkout");


    public CartPage(WebDriver driver){
        this.driver = driver;
    }
    public String validatePriceOnCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        WebElement element = wait.until(ExpectedConditions.visibilityOfElementLocated(priceInCart));
        return element.getText();
    }
    public double convertPricesToDouble(String Stringprice) {

        String numericString = Stringprice.replaceAll("[^\\d.]", "");

        double price = Double.parseDouble(numericString);
        return price;
    }
    public boolean checkTotal() {
        double Total= convertPricesToDouble(firstItemPrice())+convertPricesToDouble(secondItemPrice());
        String strPrice = String.valueOf(Total);
        String lastTotal=driver.findElement(total).getText();
        boolean result = lastTotal.contains(strPrice);
        return result;

    }

    public String validateItemAdditionToCart() {
        return driver.findElement(iPodInCart).getText();
    }

    public CheckoutPage checkout() {
        driver.findElement(checkoutLink).click();
        return new CheckoutPage(driver);
    }
}


