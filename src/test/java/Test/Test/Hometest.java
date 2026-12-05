
package Test;

import Pages.LoginPage;
import Pages.Home;
import Pages.CartPage;
import Pages.CheckoutPage;
import Pages.CheckoutOverview;
import Pages.OrderCompletePage;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Hometest {

    public static void main(String[] args) throws InterruptedException {

        WebDriver driver = new ChromeDriver();

        try {

            driver.manage().window().maximize();

            // 1. Open website
            driver.get("https://www.saucedemo.com/");

            Thread.sleep(2000);

            // 2. Login
            LoginPage login = new LoginPage(driver);

            login.login("standard_user", "secret_sauce");

            Thread.sleep(2000);

            System.out.println("Login successful");

            // 3. Home page
            Home home = new Home(driver);

            System.out.println("Home page: " + home.getHomeTitle());

            Thread.sleep(2000);

            // 4. Add product to cart
            home.addProduct();

            System.out.println("Product added to cart");

            Thread.sleep(2000);

            // 5. Open cart
            home.openCart();

            Thread.sleep(2000);

            // 6. Verify cart
            CartPage cart = new CartPage(driver);

            System.out.println("Cart: " + cart.getCartTitle());

            System.out.println("Product: " + cart.getProductName());

            Thread.sleep(2000);

            // 7. Click checkout
            cart.clickCheckout();

            Thread.sleep(2000);

            // 8. Enter checkout details
            CheckoutPage checkout = new CheckoutPage(driver);

            checkout.enterDetails("Sravanthi", "Yedla", "533103");

            System.out.println("Checkout details entered");

            Thread.sleep(2000);

            // 9. Click Continue
            checkout.clickContinue();

            Thread.sleep(2000);

            // 10. Checkout overview
            CheckoutOverview overview =
                    new CheckoutOverview(driver);

            System.out.println("Overview: " + overview.getTitle());

            System.out.println("Product: " + overview.getProductName());

            System.out.println("Price: " + overview.getItemTotal());

            Thread.sleep(3000);

            // 11. Click Finish
            overview.clickFinish();

            Thread.sleep(3000);

            // 12. Order confirmation
            OrderCompletePage complete =
                    new OrderCompletePage(driver);

            System.out.println(
                    "Order status: " +
                            complete.getConfirmationMessage()
            );

            Thread.sleep(3000);

            // 13. Logout
            complete.logout();

            Thread.sleep(2000);

            System.out.println("Logout successful");

        } catch (Exception e) {

            System.out.println("Test failed: " + e.getMessage());

            e.printStackTrace();

        } finally {

            Thread.sleep(2000);

            driver.quit();
        }
    }
}
