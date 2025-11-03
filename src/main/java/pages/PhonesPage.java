package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class PhonesPage {
    private WebDriver driver;
    private By sortField = By.id("input-sort");
    private By listOfItems =By.xpath("//div/div[2]/div[1]/h4/a");

    public PhonesPage(WebDriver driver){
        this.driver = driver;
    }


    public Boolean sortFromAtoZ() {
        WebElement droplist = driver.findElement(sortField);
        Select select = new Select(droplist);
        select.selectByVisibleText("Name (A - Z)");
        List<WebElement> productsAZ = driver.findElements(listOfItems);
        List<String> actualAZ = productsAZ.stream()
                .map(el -> {
                    String text = el.getText();   // call getText() once
                    return text.trim().toUpperCase();
                })
                .collect(Collectors.toList());
        List<String> expectedAZ = new ArrayList<>(actualAZ);
        Collections.sort(expectedAZ);
        return actualAZ.equals(expectedAZ);
    }

    public Boolean sortFromZtoA() {
        WebElement droplist = driver.findElement(sortField);
        Select select = new Select(droplist);
        select.selectByVisibleText("Name (Z - A)");
        List<WebElement> productsAZ = driver.findElements(listOfItems);
        List<String> actualZA = productsAZ.stream()
                .map(el -> {
                    String text = el.getText();   // call getText() once
                    return text.trim().toUpperCase();
                })
                .collect(Collectors.toList());
        List<String> expectedZA = new ArrayList<>(actualZA);
        Collections.sort(expectedZA, Collections.reverseOrder());
        return actualZA.equals(expectedZA);
    }
}
