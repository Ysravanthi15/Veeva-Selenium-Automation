
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class Home {

    WebDriver driver;

    // Constructor
    public Home(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By pageTitle = By.className("title");
    By backpack = By.id("add-to-cart-sauce-labs-backpack");
    By cart = By.className("shopping_cart_link");
    By productName = By.className("inventory_item_name");
    By checkout = By.id("checkout");
    By firstName = By.id("first-name");

    // Verify home page
    public String getHomeTitle() {
        return driver.findElement(pageTitle).getText();
    }

    // Add product
    public void addProduct() {
        driver.findElement(backpack).click();
    }

    // Open cart
    public void openCart() {
        driver.findElement(cart).click();
    }

    // Get cart product name
    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    // Click checkout
    public void clickCheckout() {
        driver.findElement(checkout).click();
    }

    // Verify checkout page
    public boolean isCheckoutPageDisplayed() {
        return driver.findElement(firstName).isDisplayed();
    }
}
