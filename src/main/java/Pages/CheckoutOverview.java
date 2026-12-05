
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckoutOverview {

    WebDriver driver;

    public CheckoutOverview(WebDriver driver) {
        this.driver = driver;
    }

    By pageTitle = By.className("title");
    By productName = By.className("inventory_item_name");
    By itemTotal = By.className("summary_subtotal_label");
    By finishButton = By.id("finish");

    public String getTitle() {
        return driver.findElement(pageTitle).getText();
    }

    public String getProductName() {
        return driver.findElement(productName).getText();
    }

    public String getItemTotal() {
        return driver.findElement(itemTotal).getText();
    }

    public void clickFinish() {
        driver.findElement(finishButton).click();
    }
}
