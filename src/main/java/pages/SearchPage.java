package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class SearchPage {
    private WebDriver driver;


    private By searchResult=By.xpath("//*[@class='caption']");
    private By criteriaDropdown=By.name("category_id");
    private By searchBtn= By.id("button-search");
    private By subcategoryBtn =By.name("sub_category");

    public SearchPage(WebDriver driver){
        this.driver = driver;
    }

    public String assertSearchResult() {
        List<WebElement> listOfProducts = driver.findElements(searchResult);
        String SearchProduct = listOfProducts.get(0).getText();
        return SearchProduct;
    }
    public boolean isElementPresent() {
        return driver.findElements(searchResult).size() > 0;
    }

    public void searchCriteria(String criteria) {
        WebElement dropdown = driver.findElement(criteriaDropdown);
        Select select = new Select(dropdown);
        select.selectByVisibleText(criteria);
    }

    public void clickSearch() {
        driver.findElement(searchBtn).click();
    }

    public void searchInSubCategory() {
        driver.findElement(subcategoryBtn).click();
    }
}
