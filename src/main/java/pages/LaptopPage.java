package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LaptopPage{
    private WebDriver driver;

    private By addHPToCart=By.xpath("(//button[contains(@onclick, 'cart.add')])[1]");
    private By deliveryDate=By.name("option[225]");
    private By cartBTN=By.id("button-cart");
    private By dateInCart=By.xpath("(//small[1])[2]");
    public LaptopPage(WebDriver driver){
        this.driver = driver;
    }
    public void addHPLaptopToCart(String date) {
        driver.findElement(addHPToCart).click();
        WebDriverWait waitForForm = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement deliveryDT = waitForForm.until(
                ExpectedConditions.visibilityOfElementLocated(deliveryDate)
        );
        deliveryDT.clear();
        driver.findElement(deliveryDate).sendKeys(date);
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement cartadd = wait.until(
                ExpectedConditions.visibilityOfElementLocated(cartBTN)
        );
        cartadd.click();
    }

    public String addToCart() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        WebElement deliveryDTinCart = wait.until(
                ExpectedConditions.visibilityOfElementLocated(dateInCart)
        );
        System.out.println(deliveryDTinCart.getText());
        return deliveryDTinCart.getText();
    }
}
