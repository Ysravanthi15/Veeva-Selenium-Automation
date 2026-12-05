
package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OrderCompletePage {

    WebDriver driver;

    public OrderCompletePage(WebDriver driver) {
        this.driver = driver;
    }

    By confirmationMessage = By.className("complete-header");
    By menuButton = By.id("react-burger-menu-btn");
    By logoutButton = By.id("logout_sidebar_link");

    public String getConfirmationMessage() {
        return driver.findElement(confirmationMessage).getText();
    }

    public void logout() {

        driver.findElement(menuButton).click();

        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new RuntimeException(e);
        }

        driver.findElement(logoutButton).click();
    }
}
