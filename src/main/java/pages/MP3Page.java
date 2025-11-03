package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class MP3Page {
    private WebDriver driver;
    private By addiPodToCart=By.xpath("(//button[contains(@onclick, 'cart.add')])[3]");
    public MP3Page(WebDriver driver) {
        this.driver = driver;
    }

    public void addToCart() {
        driver.findElement(addiPodToCart).click();
    }
}
