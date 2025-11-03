package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class DesktopsSearchPage {
    private WebDriver driver;

    private By Currency=By.xpath("//button[contains(@class, 'btn-link dropdown-toggle')]");
    private By Euro=By.xpath("(//button[contains(@class, 'currency-select')]) [1]");
    private By EuroinPrices=By.xpath("(//p[contains(@class, 'price')]) [1]");
    public DesktopsSearchPage(WebDriver driver){
        this.driver = driver;
    }

    public void changeCurrencyToEuro(){
        driver.findElement(Currency).click();
        driver.findElement(Euro).click();
    }
    public String assertChangeOfCurr() {
        return driver.findElement(EuroinPrices).getText();
    }
}
