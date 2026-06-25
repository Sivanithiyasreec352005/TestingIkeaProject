package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;

import base.BasePage;
import org.openqa.selenium.interactions.Actions;

public class HomePage extends BasePage {

    public HomePage(WebDriver driver) {
        super(driver);
    }

    By searchBox = By.id("ikea-search-input");


    public void searchProduct(String product) {
        type(searchBox, product);

        Actions action = new Actions(driver);

        action.sendKeys(Keys.ENTER).perform();
    }
}