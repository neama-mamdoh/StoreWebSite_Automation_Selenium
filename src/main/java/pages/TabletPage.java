package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TabletPage {
    private WebDriver driver;

    private By lastLinkInBreadcrumb = By.xpath("(//ul[contains(@class, 'breadcrumb')]/li/a) [last()]");
    private By activeLeftTab = By.xpath("//*[@class='list-group-item active']");
    private By addSamsungToCart = By.xpath("//button[contains(@onclick, 'cart.add')]");
    private By price = By.xpath("(//p[contains(@class, 'price')])");


    public TabletPage(WebDriver driver) {
        this.driver = driver;
    }

    public String assertTabletinBreadcrumb() {
        return driver.findElement(lastLinkInBreadcrumb).getText();
    }

    public String assertTabletinLeftMenu() {
        return driver.findElement(activeLeftTab).getText();
    }

    public String addToCart() {
        driver.findElement(addSamsungToCart).click();
        return driver.findElement(price).getText();
    }


}


